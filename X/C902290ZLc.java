package X;

import android.os.Build;
import android.view.ViewParent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ZLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902290ZLc {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh", "homepage_xlive", "homepage_tablive", "ad_toplive", "ad_feedslive", "ad_link", "ad_union"});

    @JvmStatic
    public static final long LJI() {
        if (Build.VERSION.SDK_INT >= 29) {
            return C0ZLM.LIZ.getValue().LIZIZ();
        }
        return 0L;
    }

    @JvmStatic
    public static final boolean LIZIZ(ILivePlayerClient iLivePlayerClient) {
        boolean z = C0ZLM.LIZ.getValue().LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canSmoothEnter() >>> abConfig=");
        sb.append(z);
        ALogger.i("SmoothDoubleRender_Helper", StringBuilderCache.release(sb));
        if (z && LJ(iLivePlayerClient)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(ILivePlayerClient iLivePlayerClient) {
        if (!iLivePlayerClient.gameExtraRenderController().isEnable() && !iLivePlayerClient.extraRenderController().isEnable() && !iLivePlayerClient.multiRenderController().isEnable()) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(ILivePlayerClient iLivePlayerClient) {
        if (!iLivePlayerClient.gameExtraRenderController().isEnable() && !iLivePlayerClient.extraRenderController().LJIL() && !iLivePlayerClient.multiRenderController().isEnable()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(ILivePlayerClient iLivePlayerClient) {
        LivePlayerView livePlayerView;
        IRenderView renderView;
        boolean z = C0ZLM.LIZ.getValue().LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canSmoothLeave() >>> abConfig=");
        sb.append(z);
        ALogger.i("SmoothDoubleRender_Helper", StringBuilderCache.release(sb));
        if (!z || !LJ(iLivePlayerClient)) {
            return false;
        }
        ViewParent parent = null;
        if (iLivePlayerClient != null && (renderView = iLivePlayerClient.getRenderView()) != null) {
            parent = renderView.getParent();
        }
        if (!(parent instanceof LivePlayerView) || (livePlayerView = (LivePlayerView) parent) == null || !livePlayerView.isEnableDelayStopOrRelease()) {
            return false;
        }
        return true;
    }

    public static boolean LJ(ILivePlayerClient iLivePlayerClient) {
        IRenderView renderView;
        if (iLivePlayerClient == null) {
            ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> player is NULL, return FALSE");
            return false;
        }
        if (!iLivePlayerClient.context().LIZ()) {
            ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> player is NOT shareClient, return FALSE");
            return false;
        }
        if (!iLivePlayerClient.isPlaying()) {
            ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> player is NOT playing, return FALSE");
            return false;
        }
        if (!Intrinsics.areEqual(iLivePlayerClient.getEventHub().getFirstFrame().getValue(), Boolean.TRUE)) {
            ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> player is NOT firstFrame, return FALSE");
            return false;
        }
        if (!iLivePlayerClient.isTextureRender()) {
            ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> player is NOT textureRender, try check HardwareBufferOutput");
            if (!iLivePlayerClient.supportHardwareBufferOutput() || (renderView = iLivePlayerClient.getRenderView()) == null || renderView.getSurfaceHolder() == null || LIZLLL(iLivePlayerClient) || iLivePlayerClient.isVrLive()) {
                ALogger.w("SmoothDoubleRender_Helper", "enableDoubleRender() >>> hardwareBufferOutput is DISABLE, return FALSE");
                return false;
            }
        }
        if (LIZLLL(iLivePlayerClient) && !LJFF(iLivePlayerClient)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enableDoubleRender() >>> player#extraRenderController=");
            sb.append(LIZLLL(iLivePlayerClient));
            sb.append(" extraRenderSmoothEnterEnable=");
            sb.append(LJFF(iLivePlayerClient));
            sb.append(", return FALSE");
            ALogger.w("SmoothDoubleRender_Helper", StringBuilderCache.release(sb));
            return false;
        }
        ALogger.i("SmoothDoubleRender_Helper", "enableDoubleRender() >>> return TRUE");
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(boolean z, LiveMode liveMode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canByRoomScene() >>> isVsRoom=");
        sb.append(z);
        sb.append(", type=");
        sb.append(liveMode);
        ALogger.i("SmoothDoubleRender_Helper", StringBuilderCache.release(sb));
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            if (z) {
                return C0ZLM.LIZ.getValue().LIZJ;
            }
            if (liveMode != null) {
                int i2 = C1133704Ou.LIZ[liveMode.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                    return true;
                }
                return false;
            }
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canByRoomScene() >>> api=");
        sb2.append(i);
        sb2.append(" < 29, return FALSE");
        ALogger.w("SmoothDoubleRender_Helper", StringBuilderCache.release(sb2));
        return false;
    }

    @JvmStatic
    public static final boolean LJII(String str, String str2) {
        boolean zContains;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFeedPreviewScene() >>> enterMethod=");
        sb.append(str);
        sb.append(", enterFromMerge=");
        sb.append(str2);
        ALogger.i("SmoothDoubleRender_Helper", StringBuilderCache.release(sb));
        if (str == null || str2 == null) {
            return false;
        }
        C0ZLM c0zlm = C0ZLM.LIZ;
        String strLIZ = c0zlm.getValue().LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('|');
        sb2.append(str);
        sb2.append('|');
        if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) StringBuilderCache.release(sb2), false, 2, (Object) null)) {
            ALogger.i("SmoothDoubleRender_Helper", "isFeedPreviewScene() >>> enterMethod NOT match, return FALSE");
            return false;
        }
        String strLIZJ = c0zlm.getValue().LIZJ();
        if (strLIZJ.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('|');
            sb3.append(str2);
            sb3.append('|');
            zContains = StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) StringBuilderCache.release(sb3), false, 2, (Object) null);
        } else {
            zContains = LIZ.contains(str2);
        }
        if (zContains) {
            return true;
        }
        ALogger.i("SmoothDoubleRender_Helper", "isFeedPreviewScene() >>> enterFromMerge NOT match, return FALSE");
        return false;
    }
}
