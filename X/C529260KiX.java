package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.data.model.MemoriesThemeVideoComposeInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KiX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529260KiX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(MemoriesThemeVideoServerInfo serverInfo) {
        Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
        Keva keva = C535270KsE.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_theme_video_assets_");
        sb.append(serverInfo.hashCode());
        keva.erase(StringBuilderCache.release(sb));
    }

    public static MemoriesThemeVideoComposeInfo LIZ(MemoriesThemeVideoServerInfo serverInfo) {
        Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
        try {
            return (MemoriesThemeVideoComposeInfo) CukaieManifest.LJ().fromJson(C535270KsE.LIZIZ.getString("key_theme_video_assets_" + serverInfo.hashCode(), ""), MemoriesThemeVideoComposeInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ut.mem14", "glascom4res", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(MemoriesThemeVideoServerInfo serverInfo, MemoriesThemeVideoComposeInfo info) {
        Intrinsics.checkNotNullParameter(serverInfo, "serverInfo");
        Intrinsics.checkNotNullParameter(info, "info");
        if (serverInfo.getAssetIDs() != null) {
            Keva keva = C535270KsE.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_theme_video_assets_");
            sb.append(serverInfo.hashCode());
            keva.storeString(StringBuilderCache.release(sb), GsonProtectorUtils.toJson(CukaieManifest.LJ(), info));
        }
    }
}
