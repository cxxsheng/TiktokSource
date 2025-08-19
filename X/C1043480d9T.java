package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLoginGuideSettings;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLoginGuideStyle;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043480d9T extends RecyclerView.ViewHolder {
    public VideoCommentPageParam a;
    public final CommentColorMode b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1043480d9T(View itemView) {
        CommentColorMode commentColorModeYk1;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
        this.b = commentColorMode;
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context = itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
            if (commentColorViewModelLIZIZ != null && (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) != null) {
                commentColorMode = commentColorModeYk1;
            }
            this.b = commentColorMode;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("colorMode: ");
            sb.append(commentColorMode);
            C1052960dOl.LJI(StringBuilderCache.release(sb));
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (((Number) NotLoginCommentLoginGuideStyle.LIZ.getValue()).intValue() == 3 && C1052960dOl.LJ() && C1052960dOl.LJII()) {
            View view = this.itemView;
            AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.image_view);
            if (appCompatImageView != null) {
                appCompatImageView.setImageDrawable(CommentColorUtil.tintDrawable(applicationContext, R.drawable.__res_0x7f082bb0, R.color.__res_0x7f0600fd, this.b));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text_view);
            if (textView != null) {
                textView.setTextColor(CommentColorUtil.LIZ(applicationContext, R.color.__res_0x7f0600fd, this.b));
            }
            Intrinsics.checkNotNullExpressionValue(view, "apply(...)");
            ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS908S0100000_24(this, 138));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ear);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text_view);
            if (textView2 != null) {
                String strLIZ = ((C1043490d9U) NotLoginCommentLoginGuideSettings.LIZIZ.getValue()).LIZ();
                textView2.setText(strLIZ == null ? "登录看更多精彩评论" : strLIZ);
            }
        }
    }
}
