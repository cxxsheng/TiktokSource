package X;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ad0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946470ad0 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final SmartCircleImageView c;
    public final CircleImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946470ad0(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_t_res_0x7f0a5f91);
        this.b = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1qp_res_0x7f0ab462);
        this.c = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iv_avatar);
        this.d = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nth);
    }
}
