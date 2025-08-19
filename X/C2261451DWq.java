package X;

import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261451DWq extends AbstractC19264310Ic {
    public C1DWZ LJII;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        C1DWZ c1dwz;
        int i;
        C19264210Ib state = (C19264210Ib) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Aweme aweme = state.LIZ;
        if (aweme != null && (c1dwz = this.LJII) != null) {
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            boolean z = false;
            if (c1dxtLIZ != null) {
                i = c1dxtLIZ.LJIIIIZZ;
            } else {
                i = 0;
            }
            C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
            if (c1dxtLIZ2 != null && aweme.getIsTop() == 1 && c1dxtLIZ2.LJIIIIZZ == 0) {
                z = true;
            }
            c1dwz.LIZ(i, aweme, z);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_z_res_0x7f0aa49c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJII = new C1DWZ(new C1693150u3K((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
    }
}
