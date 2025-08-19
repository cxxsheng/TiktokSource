package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileHolderMethodCostOptExp;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "PRIORITY_EPISODE_RANK 下线")
/* renamed from: X.1DWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261461DWr extends AbstractC19264310Ic {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public TextView LJII;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w state) {
        Intrinsics.checkNotNullParameter(state, "state");
        TextView textView = this.LJII;
        if (textView != null) {
            ViewExtensionsKt.makeGone(textView);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        if (ProfileHolderMethodCostOptExp.LIZ()) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._19q_res_0x7f0ab75d);
            if (viewStub != null) {
                new C1693150u3K(viewStub);
                return;
            }
            return;
        }
        this.LJII = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._19p_res_0x7f0ab75c);
    }
}
