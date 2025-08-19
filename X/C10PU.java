package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PU, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PU extends RecyclerView.ViewHolder {
    public final TextView a;
    public final TextView b;
    public final RemoteImageView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10PU(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dzi);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dy_);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dy__res_0x7f0a1dcf);
    }
}
