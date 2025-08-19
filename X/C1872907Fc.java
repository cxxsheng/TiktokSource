package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.dito.baseview.RoundRelativeLayout;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1872907Fc extends RecyclerView.ViewHolder {
    public final RoundRelativeLayout a;
    public final SimpleDraweeView b;
    public final DuxTextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1872907Fc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pqt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.photo_container)");
        this.a = (RoundRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.s_8_res_0x7f0a7f25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.photo_imageview)");
        this.b = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ta7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.id.photo_type)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
