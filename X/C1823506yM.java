package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.06yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1823506yM extends BaseStatefulMethod<C1823606yN, Object> {
    public C1438100nPx a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1823606yN c1823606yN, CallContext callContext) {
        Map<ExtendedToolbarButton, View> map;
        ToolbarButton toolbarButton;
        C1823606yN c1823606yN2 = c1823606yN;
        C078V c078vLJFF = C1673506aA.LJFF();
        if ((c078vLJFF instanceof C078V) && (map = c078vLJFF.LIZJ) != null && "pk".equals(c1823606yN2.LIZ) && ToolbarButton.PK != null) {
            if ("pk".equals(c1823606yN2.LIZ)) {
                toolbarButton = ToolbarButton.PK;
            } else {
                toolbarButton = null;
            }
            View view = (View) ((HashMap) map).get(ExtendedToolbarButton.LIZ(toolbarButton));
            if (view != null) {
                String str = c1823606yN2.LIZIZ;
                C1438100nPx c1438100nPx = this.a;
                if (c1438100nPx != null && c1438100nPx.LJII()) {
                    this.a.LIZLLL();
                }
                View viewInflate = LayoutInflater.from(getCallContext().getContext()).inflate(R.layout.__res_0x7f0d38de, (ViewGroup) null);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a)).setText(str);
                C1438100nPx c1438100nPx2 = new C1438100nPx(getCallContext().getContext());
                c1438100nPx2.f6901m = 5L;
                c1438100nPx2.d = viewInflate;
                c1438100nPx2.e = 0;
                c1438100nPx2.n = true;
                c1438100nPx2.l = true;
                c1438100nPx2.LIZ();
                this.a = c1438100nPx2;
                c1438100nPx2.LJIIIIZZ(view, 1, 0, C1621630sBy.LIZJ(1.0f), C1621630sBy.LIZJ(-4.0f));
            }
        }
        finishWithSuccess();
    }
}
