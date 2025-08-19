package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentPublishTipsItem;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044270dAk extends AbstractC1044290dAm<CommentPublishTipsItem> {
    public final ViewGroup c;
    public final C1044280dAl d;
    public DuxTextView e;
    public DuxTextView f;
    public ImageView g;
    public View h;
    public View i;

    public final void h2(String str) {
        Comment commentLIZ;
        CommentViewDelegate commentViewDelegate;
        AbstractC1045160dCB abstractC1045160dCBTc1;
        CommentPublishTipsItem commentPublishTipsItem = (CommentPublishTipsItem) this.b;
        if (commentPublishTipsItem != null && (commentLIZ = commentPublishTipsItem.LIZ()) != null) {
            boolean z = C1044770dBY.LIZ;
            C1044280dAl c1044280dAl = this.d;
            Fragment fragment = c1044280dAl.LIZIZ;
            C1043750d9u c1043750d9u = c1044280dAl.LIZ;
            CommentRoot<?> commentRootLIZIZ = null;
            if (c1043750d9u != null) {
                commentViewDelegate = c1043750d9u.F;
            } else {
                commentViewDelegate = null;
            }
            InterfaceC1043310d9C interfaceC1043310d9CLIZLLL = C1044770dBY.LIZLLL(fragment, commentViewDelegate);
            if (interfaceC1043310d9CLIZLLL != null && (abstractC1045160dCBTc1 = interfaceC1043310d9CLIZLLL.Tc1()) != null) {
                CommentPublishTipsItem commentPublishTipsItem2 = (CommentPublishTipsItem) this.b;
                if (commentPublishTipsItem2 != null) {
                    commentRootLIZIZ = commentPublishTipsItem2.LIZIZ();
                }
                abstractC1045160dCBTc1.LIZJ(new C1045050dC0(commentRootLIZIZ, commentLIZ, str));
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1044270dAk(ViewGroup viewGroup, C1044280dAl params) throws Throwable {
        FragmentActivity activity;
        CommentColorMode commentColorMode;
        CommentColorMode commentColorMode2;
        Drawable drawableMutate;
        CommentColorMode commentColorMode3;
        CommentColorMode commentColorMode4;
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0464, viewGroup, false);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        this.c = viewGroup;
        this.d = params;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zpi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dhl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dyk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0x2_res_0x7f0aaf40);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b7b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DuxTextView duxTextView = this.f;
        View view = null;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkDetail");
            duxTextView = null;
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, duxTextView, new ALambdaS908S0100000_24(this, 155));
        ImageView imageView = this.g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeTips");
            imageView = null;
        }
        ViewExtensionFunctionsKt.onDebounceClick(500L, imageView, new ALambdaS908S0100000_24(this, 156));
        Context context = viewGroup.getContext();
        Fragment fragment = params.LIZIZ;
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(activity);
        CommentColorMode commentColorModeYk1 = (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) ? CommentColorMode.MODE_LIGHT : commentColorModeYk1;
        DuxTextView duxTextView2 = this.e;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipsText");
            duxTextView2 = null;
        }
        Intrinsics.checkNotNull(context);
        if (commentColorModeYk1 == null) {
            commentColorMode = CommentColorMode.MODE_LIGHT;
        } else {
            commentColorMode = commentColorModeYk1;
        }
        duxTextView2.setTextColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f060198, commentColorMode));
        DuxTextView duxTextView3 = this.f;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checkDetail");
            duxTextView3 = null;
        }
        if (commentColorModeYk1 == null) {
            commentColorMode2 = CommentColorMode.MODE_LIGHT;
        } else {
            commentColorMode2 = commentColorModeYk1;
        }
        duxTextView3.setTextColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f0601f2, commentColorMode2));
        ImageView imageView2 = this.g;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeTips");
            imageView2 = null;
        }
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082ecc);
        if (drawable == null) {
            drawableMutate = null;
        } else {
            DrawableCompat.wrap(drawable);
            drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (commentColorModeYk1 == null) {
                commentColorMode3 = CommentColorMode.MODE_LIGHT;
            } else {
                commentColorMode3 = commentColorModeYk1;
            }
            DrawableCompat.setTint(drawableMutate, CommentColorUtil.LIZ(context, R.color.__res_0x7f060198, commentColorMode3));
        }
        imageView2.setImageDrawable(drawableMutate);
        View view2 = this.h;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topDividerLine");
            view2 = null;
        }
        if (commentColorModeYk1 == null) {
            commentColorMode4 = CommentColorMode.MODE_LIGHT;
        } else {
            commentColorMode4 = commentColorModeYk1;
        }
        view2.setBackgroundColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f0600f2, commentColorMode4));
        View view3 = this.i;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDividerLine");
        } else {
            view = view3;
        }
        view.setBackgroundColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f0600f2, commentColorModeYk1 == null ? CommentColorMode.MODE_LIGHT : commentColorModeYk1));
    }
}
