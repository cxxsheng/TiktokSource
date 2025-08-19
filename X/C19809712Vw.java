package X;

import Y.ARunnableS170S0200000_39;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12Vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19809712Vw {
    public static volatile boolean LIZ;

    @JvmStatic
    public static final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.OpenWechatUtils", "isWechatAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.tencent.mm", 0) == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL(C19807512Va nativeAppLinkModel, C12WV wechatLinkCallback) {
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "wechatLinkCallback");
        if (LIZ) {
            C19808612Vl.LJIIIIZZ(nativeAppLinkModel, 2);
            return;
        }
        LIZ = true;
        C19808612Vl.LJIIIIZZ(nativeAppLinkModel, 1);
        wechatLinkCallback.onSuccess();
    }

    @JvmStatic
    public static final void LIZJ(C19807512Va nativeAppLinkModel, int i, C12WV wechatLinkCallback) {
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "wechatLinkCallback");
        if (LIZ) {
            C19808612Vl.LJII(nativeAppLinkModel, 8);
            return;
        }
        LIZ = true;
        C19808612Vl.LJII(nativeAppLinkModel, i);
        wechatLinkCallback.onFailed();
    }

    @JvmStatic
    public static final void LIZIZ(Context context, C12WV wechatLinkCallback, C19807512Va nativeAppLinkModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nativeAppLinkModel, "nativeAppLinkModel");
        Intrinsics.checkNotNullParameter(wechatLinkCallback, "wechatLinkCallback");
        C12VM c12vm = nativeAppLinkModel.LIZLLL.LJIIJJI;
        if (c12vm != null && c12vm.LJIIIIZZ.length() > 0) {
            try {
                if (!LIZ) {
                    C12W1.LIZ.getClass();
                    if (C12W1.LJII == null) {
                        C12W1.LJII = new C19807812Vd();
                    }
                    C12WI c12wi = C12W1.LJII;
                    Intrinsics.checkNotNull(c12wi);
                    if (c12wi.LIZIZ(context, nativeAppLinkModel.LIZLLL, c12vm)) {
                        C19808612Vl.LJIIIZ("bdal_applink_open_wechat_success", new JSONObject());
                        C0H8V.LIZIZ(new ARunnableS170S0200000_39(nativeAppLinkModel, wechatLinkCallback, 1), 1000L);
                        return;
                    }
                }
                LIZJ(nativeAppLinkModel, 2, wechatLinkCallback);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.app65.co.OpenWechatUtils", "openWechat", "java/lang/Exception", ProfileManager.VERSION);
                LIZJ(nativeAppLinkModel, 2, wechatLinkCallback);
                return;
            }
        }
        LIZJ(nativeAppLinkModel, 7, wechatLinkCallback);
    }
}
