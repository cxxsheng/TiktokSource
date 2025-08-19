package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2227808hN extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final DuxTextView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2227808hN(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lxd);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0a8_res_0x7f0aab92);
    }
}
