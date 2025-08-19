package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X30, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X30 extends RecyclerView.ViewHolder {
    public final CommentColorMode a;
    public InterfaceC1421005aX b;
    public final View c;

    public final CommentColorMode h2() {
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        CommentColorMode commentColorMode = this.a;
        if (commentColorMode == null) {
            Context context = this.itemView.getContext();
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
            if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
                return CommentColorMode.MODE_LIGHT;
            }
            return commentColorModeYk1;
        }
        return commentColorMode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X30(View itemView, CommentColorMode commentColorMode) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = commentColorMode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4u_res_0x7f0a0525);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._5b_res_0x7f0a053a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4513));
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1317904z0LIZ.LIZJ.setColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060133, h2()));
            c1317904z0LIZ.LIZJ.setCornerRadius(TypedValue.applyDimension(1, (float) 4.0d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1317904z0LIZ.LIZJ();
        }
        if (duxImageView != null) {
            CommentColorUtil commentColorUtil = CommentColorUtil.LIZ;
            CommentColorMode commentColorModeH2 = h2();
            commentColorUtil.getClass();
            CommentColorUtil.LJ(duxImageView, R.color.TextPrimary, commentColorModeH2);
        }
    }
}
