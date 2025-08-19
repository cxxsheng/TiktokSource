package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858960Xg3 extends RecyclerView.ViewHolder implements InterfaceC1051880dN1 {
    public SmartAvatarImageView a;
    public DuxTextView b;

    @Override // X.InterfaceC1051880dN1
    public final void LJLIIL(int i) {
    }

    @Override // X.InterfaceC1051880dN1
    public final void LLLLZI(C1051680dMh c1051680dMh) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C858960Xg3(View view) {
        DuxTextView duxTextView;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.a = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar_iv);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_x_res_0x7f0a203b);
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentColorMode commentColorModeLLIL = commentServiceLLLL.LLIL((FragmentActivity) context);
        commentColorModeLLIL = commentColorModeLLIL == null ? CommentColorMode.MODE_LIGHT : commentColorModeLLIL;
        if (commentColorModeLLIL == CommentColorMode.MODE_DARK) {
            DuxTextView duxTextView2 = this.b;
            if (duxTextView2 != null) {
                duxTextView2.setBackgroundResource(R.drawable.__res_0x7f08118d);
            }
        } else if (commentColorModeLLIL == CommentColorMode.MODE_LIGHT && (duxTextView = this.b) != null) {
            duxTextView.setBackgroundResource(R.drawable.__res_0x7f08118c);
        }
        DuxTextView duxTextView3 = this.b;
        if (duxTextView3 != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            duxTextView3.setTextColor(CommentColorUtil.LIZ(context2, R.color.__res_0x7f060187, commentColorModeLLIL));
        }
    }
}
