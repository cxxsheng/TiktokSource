package X;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487480ohb implements InterfaceC1487550ohi {
    public static final ArrayList<Integer> LJIIJ = CollectionsKt__CollectionsKt.arrayListOf(1);
    public final Context LIZ;
    public final InterfaceC1487560ohj LIZIZ;
    public final PrivacyConfig LIZJ;
    public final InterfaceC1487540ohh LIZLLL;
    public final C1487490ohc LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public final HashMap<String, Boolean> LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final boolean LJ() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Iterator<Integer> it = LJIIJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Integer next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            int iIntValue = next.intValue();
            try {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.media.AudioSystem").getDeclaredMethod("isSourceActive", Integer.TYPE), null, new Object[]{Integer.valueOf(iIntValue)});
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.pri.av.im.aud17", "chmic1occ", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZLLL.LIZIZ(e, "check mic failed");
            }
            if (((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue()) {
                InterfaceC1487540ohh interfaceC1487540ohh = this.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check mic by audioSourceList; i=");
                sb.append(iIntValue);
                interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
                return true;
            }
            continue;
        }
        return false;
    }

    @Override // X.InterfaceC1487550ohi
    public final boolean LIZ(boolean z) {
        if (LiveInfraSettingKeys.MOCK_DISABLE_STOP_AUDIO_CAPTURE.getValue().booleanValue()) {
            this.LIZLLL.LIZIZ(null, "call stopVideoCapture, but mock disable");
            return false;
        }
        if (z) {
            return !LJ();
        }
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1487550ohi
    public final boolean LIZIZ(boolean z) {
        if (LiveInfraSettingKeys.MOCK_DISABLE_STOP_VIDEO_CAPTURE.getValue().booleanValue()) {
            this.LIZLLL.LIZIZ(null, "call stopVideoCapture, but mock disable");
            return true;
        }
        if (z) {
            return this.LJFF;
        }
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC1487550ohi
    public final boolean LIZJ(boolean z) {
        if (LiveInfraSettingKeys.MOCK_DISABLE_STOP_VIDEO_CAPTURE.getValue().booleanValue()) {
            this.LIZLLL.LIZIZ(null, "call stopVideoCapture, but mock disable");
            return false;
        }
        if (z) {
            return !this.LJFF;
        }
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC1487550ohi
    public final boolean LIZLLL(boolean z) {
        if (LiveInfraSettingKeys.MOCK_DISABLE_STOP_AUDIO_CAPTURE.getValue().booleanValue()) {
            this.LIZLLL.LIZIZ(null, "call stopVideoCapture, but mock disable");
            return true;
        }
        if (z) {
            return LJ();
        }
        return this.LIZIZ.LIZLLL();
    }

    public final void LJFF(String str, boolean z) {
        this.LJIIIIZZ.put(str, Boolean.valueOf(z));
        Collection<Boolean> collectionValues = this.LJIIIIZZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue()) {
                z2 = true;
            }
        }
        this.LJFF = z2;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0ohc] */
    public C1487480ohb(Context context, PrivacyConfig config, InterfaceC1487540ohh logger) {
        C1487500ohd liveCore = C1487500ohd.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveCore, "liveCore");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.LIZ = context;
        this.LIZIZ = liveCore;
        this.LIZJ = config;
        this.LIZLLL = logger;
        this.LJI = "";
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 455));
        try {
            this.LJ = new CameraManager.AvailabilityCallback() { // from class: X.0ohc
                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onCameraAvailable(String cameraId) {
                    List<String> listLIZLLL;
                    Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                    this.LIZ.LJFF(cameraId, false);
                    InterfaceC1487540ohh interfaceC1487540ohh = this.LIZ.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCameraStatusChanged; isPermissionOnUse=");
                    sb.append(this.LIZ.LJFF);
                    sb.append(", cameraId=");
                    sb.append(cameraId);
                    interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
                    super.onCameraAvailable(cameraId);
                    if (this.LIZ.LIZJ.LJII() && (listLIZLLL = this.LIZ.LIZJ.LIZLLL()) != null && listLIZLLL.contains("av_status_change")) {
                        this.LIZ.LIZLLL.LIZJ(new C1458600nx1("av_status_change", "onCameraAvailable", 0, "", "", "", "", MapsKt__MapsKt.mapOf(new Pair("cameraId", String.valueOf(cameraId)), new Pair("isCapturePermissionOnUse", String.valueOf(this.LIZ.LJFF)))));
                    }
                }

                @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
                public final void onCameraUnavailable(String cameraId) {
                    List<String> listLIZLLL;
                    Intrinsics.checkNotNullParameter(cameraId, "cameraId");
                    C1487480ohb c1487480ohb = this.LIZ;
                    if (c1487480ohb.LJII) {
                        c1487480ohb.LIZLLL.LIZ("onCameraStatusChanged; onCameraUnavailable cant change when releasing");
                        return;
                    }
                    c1487480ohb.LJFF(cameraId, true);
                    InterfaceC1487540ohh interfaceC1487540ohh = this.LIZ.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onCameraStatusChanged; isPermissionOnUse=");
                    sb.append(this.LIZ.LJFF);
                    sb.append(", cameraId=");
                    sb.append(cameraId);
                    interfaceC1487540ohh.LIZ(StringBuilderCache.release(sb));
                    super.onCameraUnavailable(cameraId);
                    if (this.LIZ.LIZJ.LJII() && (listLIZLLL = this.LIZ.LIZJ.LIZLLL()) != null && listLIZLLL.contains("av_status_change")) {
                        this.LIZ.LIZLLL.LIZJ(new C1458600nx1("av_status_change", "onCameraUnavailable", 0, "", "", "", "", MapsKt__MapsKt.mapOf(new Pair("cameraId", String.valueOf(cameraId)), new Pair("isCapturePermissionOnUse", String.valueOf(this.LIZ.LJFF)))));
                    }
                }
            };
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.pri.av.im.aud17", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.LJFF = false;
            InterfaceC1487540ohh interfaceC1487540ohh = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("camera registerSystemCallBack onCameraUnavailable cameraId Exception = ");
            sb.append(e);
            interfaceC1487540ohh.LIZIZ(null, StringBuilderCache.release(sb));
        }
    }
}
