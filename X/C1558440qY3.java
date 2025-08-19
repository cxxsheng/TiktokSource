package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qY3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558440qY3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JsMsg msg, JSONObject res, Context context, C1558430qY2 c1558430qY2) throws JSONException {
        C1567870qnG c1567870qnG;
        ViewGroup.LayoutParams layoutParams;
        View viewRealView;
        View viewRealView2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(res, "res");
        int iHashCode = 0;
        res.put("code", 0);
        int iOptInt = msg.params.optInt("width", 0);
        int iOptInt2 = msg.params.optInt("height", 0);
        if (c1558430qY2 != null && (c1567870qnG = c1558430qY2.LIZIZ) != null && c1567870qnG.LIZ()) {
            InterfaceC21510018zv interfaceC21510018zv = c1558430qY2.LIZJ;
            if (interfaceC21510018zv != null) {
                IComponentView iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ();
                if (iComponentViewLJIIJ != null && (viewRealView2 = iComponentViewLJIIJ.realView()) != null) {
                    layoutParams = viewRealView2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (iOptInt != 0 && layoutParams != null) {
                    layoutParams.width = UnitUtils.csspx2px(context, iOptInt);
                }
                if (iOptInt2 != 0 && layoutParams != null) {
                    layoutParams.height = UnitUtils.csspx2px(context, iOptInt2);
                }
                if (context != null) {
                    C1564920qiV.LIZ(context, "Deprecated, setLayout is recommended");
                }
                if (layoutParams != null) {
                    IComponentView iComponentViewLJIIJ2 = interfaceC21510018zv.LJIIJ();
                    if (iComponentViewLJIIJ2 != null && (viewRealView = iComponentViewLJIIJ2.realView()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRealView, layoutParams);
                    }
                    res.put("data", "success");
                    if (res.put("code", 1) != null) {
                        return;
                    }
                }
                new ALambdaS850S0100000_19(res, 394);
                return;
            }
            return;
        }
        int iOptInt3 = msg.params.optInt("crossOffsetTop", 0);
        String strOptString = msg.params.optString("feed_card_style_type", "");
        C1558450qY4 c1558450qY4 = new C1558450qY4(iOptInt2, iOptInt, 1);
        if (context != null) {
            iHashCode = context.hashCode();
        }
        c1558450qY4.LIZLLL = iHashCode;
        c1558450qY4.LJ = iOptInt3;
        c1558450qY4.LJFF = strOptString;
        EventBusWrapper.post(c1558450qY4);
        res.put("code", 1);
    }
}
