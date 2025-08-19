package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.android.ec.model.response.LynxCellDataConfig;
import com.bytedance.android.shopping.anchorv3.commentv2.view.CommentLynxCardView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DU6, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DU6 extends RecyclerView.ViewHolder {
    public final CommentLynxCardView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DU6(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (CommentLynxCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qak);
    }

    public void h2(C0DU5 vo) {
        int height;
        Intrinsics.checkNotNullParameter(vo, "vo");
        LynxCellDataConfig config = vo.a.getConfig();
        if (config != null) {
            height = config.getHeight();
        } else {
            height = 0;
        }
        CommentLynxCardView commentLynxCardView = this.a;
        if (commentLynxCardView != null) {
            commentLynxCardView.setMinimumHeight(CJPayBasicExtensionKt.dp(height));
        }
        CommentLynxCardView commentLynxCardView2 = this.a;
        if (commentLynxCardView2 != null) {
            commentLynxCardView2.LIZ(vo);
        }
    }
}
