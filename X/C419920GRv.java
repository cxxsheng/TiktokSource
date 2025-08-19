package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.AICreationCancelInProgressTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419920GRv extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final DuxTextView c;
    public final View d;
    public final /* synthetic */ C419900GRt e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C419920GRv(C419900GRt c419900GRt, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.e = c419900GRt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uct);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ucs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.px__res_0x7f0a69e0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        if (AICreationCancelInProgressTask.LIZIZ() && !c419900GRt.i) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
    }
}
