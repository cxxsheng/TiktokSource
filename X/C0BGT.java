package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGT extends RecyclerView.ViewHolder {
    public final C0BGW a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BGT(View itemView, C0BGW interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nc__res_0x7f0a59fb);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vs_res_0x7f0abb79);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vt_res_0x7f0abb7a);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vv_res_0x7f0abb7c);
    }
}
