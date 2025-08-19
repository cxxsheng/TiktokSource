package X;

import android.content.Context;
import android.graphics.Typeface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ISceneConfig;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599570rcO implements InterfaceC1599890rcu {
    public static final /* synthetic */ int LIZ = 0;

    @Override // X.InterfaceC1599890rcu
    public final C1599290rbw LIZ(C1599290rbw config, ISceneConfig iSceneConfig) {
        String scene;
        Intrinsics.checkNotNullParameter(config, "config");
        Typeface typefaceCreateFromAsset = null;
        if (iSceneConfig != null) {
            scene = iSceneConfig.getScene();
        } else {
            scene = null;
        }
        if (Intrinsics.areEqual(scene, "traffic_strategy")) {
            config.LIZ.LIZJ = 0;
            return config;
        }
        if (iSceneConfig != null && C1599690rca.LIZ(iSceneConfig)) {
            config.LIZ.LIZ = UtilityKotlinExtentionsKt.LJIIIZ(15);
            config.LIZ.LIZIZ = Float.valueOf(UtilityKotlinExtentionsKt.LJIIIZ(16));
            C1599560rcN c1599560rcN = config.LIZ;
            c1599560rcN.LJIIIZ = true;
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            C1599770rci c1599770rci = C0UXE.LIZ.get("fonts/douyin_number_abc_bold.otf");
            if (c1599770rci != null) {
                typefaceCreateFromAsset = c1599770rci.LIZ;
            } else {
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset(contextLJI.getAssets(), "fonts/douyin_number_abc_bold.otf");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.com.ut.dou64", "gfonsy", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                C0UXE.LIZ.put("fonts/douyin_number_abc_bold.otf", new C1599770rci(typefaceCreateFromAsset));
            }
            c1599560rcN.LJIIJ = typefaceCreateFromAsset;
            config.LIZIZ.LIZ = UtilityKotlinExtentionsKt.LJIIJ(25);
            config.LIZIZ.LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(25);
            C1599650rcW c1599650rcW = config.LIZIZ;
            c1599650rcW.LIZJ = false;
            c1599650rcW.LIZLLL = UtilityKotlinExtentionsKt.LJIIIZ(6);
            config.LIZIZ.LJ = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086677);
            return config;
        }
        config.LIZ.LIZJ = null;
        return config;
    }
}
