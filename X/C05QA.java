package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05QA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05QA extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final DuxTextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05QA(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._060_res_0x7f0ab0a8);
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._06z_res_0x7f0ab0a7);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._065_res_0x7f0ab0ad);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._06y_res_0x7f0ab0a6);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._064_res_0x7f0ab0ac);
        if (roundedFrameLayout != null) {
            roundedFrameLayout.setRadius(itemView.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070ae2));
        }
    }
}
