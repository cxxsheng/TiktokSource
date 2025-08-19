package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXI extends AbstractC19264310Ic {
    public View LJII;
    public TextView LJIIIIZZ;
    public C1693150u3K LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        View viewLIZ;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            Context contextLJIIIZ = LJIIIZ();
            c2261691DXo.getClass();
            if (!TextUtils.isEmpty(C2261691DXo.LJIIIZ(contextLJIIIZ, aweme)) && this.LJII == null) {
                C1693150u3K c1693150u3K = this.LJIIIZ;
                TextView textView = null;
                if (c1693150u3K != null) {
                    viewLIZ = c1693150u3K.LIZ(R.id.yxs);
                } else {
                    viewLIZ = null;
                }
                this.LJII = viewLIZ;
                C1693150u3K c1693150u3K2 = this.LJIIIZ;
                if (c1693150u3K2 != null) {
                    textView = (TextView) c1693150u3K2.LIZ(R.id.yxq);
                }
                this.LJIIIIZZ = textView;
            }
            C2261691DXo.LJIJ(aweme, this.LJII, this.LJIIIIZZ, LJIIIZ());
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yxt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIIZ = new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }
}
