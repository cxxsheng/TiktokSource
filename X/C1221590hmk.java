package X;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.feelgood.wrapper.DialogWrapper;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;

/* renamed from: X.0hmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1221590hmk {
    public final DialogWrapper LIZ;
    public final InterfaceC1221540hmf LIZIZ;
    public final InterfaceC1221600hml LIZJ;

    @JavascriptInterface
    public void call(String str, String str2) {
        boolean z;
        if (!TextUtils.isEmpty(str) && str2 != null) {
            if ("closeContainer".equals(str)) {
                C0WC4 c0wc4LIZ = C0WC4.LIZ(str2);
                if (c0wc4LIZ != null) {
                    try {
                        z = JSONObjectProtectorUtils.getBoolean(c0wc4LIZ.LIZIZ, "success");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fee63.we.FeelgoodJsBridge", "actionCloseWindow", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else {
                    z = false;
                }
                DialogWrapper dialogWrapper = this.LIZ;
                if (dialogWrapper != null) {
                    dialogWrapper.resetCurrentSurveyResult(z);
                    this.LIZ.dismiss();
                    return;
                }
                return;
            }
            if ("getParams".equals(str)) {
                if (this.LIZIZ != null) {
                    this.LIZIZ.LIZ(C0WC4.LIZ(str2));
                    return;
                }
                return;
            }
            if ("postMessage".equals(str)) {
                if (this.LIZJ != null) {
                    C0WC4 c0wc4LIZ2 = C0WC4.LIZ(str2);
                    this.LIZJ.LIZ(c0wc4LIZ2.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0wc4LIZ2.LIZIZ));
                    return;
                }
                return;
            }
            if ("setContainerHeight".equals(str) && this.LIZJ != null) {
                this.LIZJ.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0WC4.LIZ(str2).LIZIZ));
            }
        }
    }

    public C1221590hmk(DialogWrapper dialogWrapper, InterfaceC1221600hml interfaceC1221600hml, InterfaceC1221540hmf interfaceC1221540hmf) {
        this.LIZ = dialogWrapper;
        this.LIZJ = interfaceC1221600hml;
        this.LIZIZ = interfaceC1221540hmf;
    }
}
