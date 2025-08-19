package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G9S {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("text_template_cache", 0);
    public static final Map<String, PanelInfoModel> LIZIZ = new LinkedHashMap();

    public static PanelInfoModel LIZ() {
        try {
            return (PanelInfoModel) GsonUtil.fromJson(LIZ.getString("response", "{}"), PanelInfoModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.new13.tex35", "gca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static void LIZIZ(PanelInfoModel response) {
        Intrinsics.checkNotNullParameter(response, "response");
        try {
            LIZ.storeString("response", FormatExtensionKtKt.toJSONString(response));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.tex.new13.tex35", "saca", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
