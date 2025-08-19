package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGS extends RecyclerView.ViewHolder {
    public final C0BGW a;
    public final View b;
    public final RemoteImageView c;
    public final DuxTextView d;
    public final DuxTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BGS(View itemView, C0BGW interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pn0);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nc__res_0x7f0a59fb);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vs_res_0x7f0abb79);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2vt_res_0x7f0abb7a);
    }
}
