package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19688911ts extends RecyclerView.ViewHolder {
    public final String a;
    public final GameDetailLynxCard b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19688911ts(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = "CommentFeedbackViewHolder";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.do4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qax);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (GameDetailLynxCard) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
