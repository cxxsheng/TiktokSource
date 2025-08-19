package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706570uOy extends RecyclerView.ViewHolder {
    public final LinearLayout a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxImageView d;
    public final /* synthetic */ C1706500uOr e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1706570uOy(C1706500uOr c1706500uOr, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = c1706500uOr;
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0_res_0x7f0a066d);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._x_res_0x7f0a0669);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._w_res_0x7f0a0668);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_res_0x7f0a066e);
    }
}
