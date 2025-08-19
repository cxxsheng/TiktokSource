package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6M, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B6M extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public final C08TT a;
    public final TextView b;
    public C288140BAz c;
    public String d;
    public final View e;
    public String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B6M(View itemView, C08TT c08tt) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08tt;
        this.d = "";
        this.f = "";
        this.itemView.getContext();
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3cg_res_0x7f0abebc);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kbl);
    }
}
