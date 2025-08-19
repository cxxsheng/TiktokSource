package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentNpsCardView;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15TD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15TD extends RecyclerView.ViewHolder {
    public final CommentNpsCardView a;
    public final RoundFrameLayout b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15TD(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (CommentNpsCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eba);
        this.b = (RoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sfz);
    }
}
