package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13361054q extends RecyclerView.ViewHolder {
    public final boolean a;
    public final InterfaceC13360054p b;
    public final HSImageView c;
    public final ImageView d;
    public final View e;
    public final TextView f;

    public final void h2(C409370Fue c409370Fue, C409370Fue c409370Fue2) {
        Long lLIZIZ;
        if (c409370Fue != null) {
            lLIZIZ = c409370Fue.LIZIZ();
        } else {
            lLIZIZ = null;
        }
        if (Intrinsics.areEqual(lLIZIZ, c409370Fue2.LIZIZ())) {
            InterfaceC13360054p interfaceC13360054p = this.b;
            if (interfaceC13360054p != null) {
                interfaceC13360054p.selectedCurrent(null, false);
                return;
            }
            return;
        }
        InterfaceC13360054p interfaceC13360054p2 = this.b;
        if (interfaceC13360054p2 == null) {
            return;
        }
        interfaceC13360054p2.selectedCurrent(c409370Fue2, true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13361054q(View itemView, boolean z, InterfaceC13360054p interfaceC13360054p) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        this.b = interfaceC13360054p;
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_4_res_0x7f0a52a6);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.md9);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._38w_res_0x7f0ac3db);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_j_res_0x7f0a531b);
    }
}
