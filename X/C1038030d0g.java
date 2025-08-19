package X;

import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.base.ElementComponentType;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038030d0g extends AbstractC1038310d18<C1038050d0i> {
    public AppCompatImageView LJI;
    public Comment LJII;
    public InterfaceC1029900cnZ LJIIIIZZ;
    public CommentRoot<?> LJIIIZ;
    public VideoCommentPageParam LJIIJ;
    public String LJIIJJI;

    @Override // X.AbstractC1038310d18
    public final ElementComponentType LJJI() {
        return ElementComponentType.SHARE;
    }

    @Override // X.AbstractC1040350d4Q
    public final InterfaceC961310b0w LJIJI(Object obj) {
        C1038060d0j c1038060d0j;
        if (!(obj instanceof C1038060d0j) || (c1038060d0j = (C1038060d0j) obj) == null) {
            return null;
        }
        return new C1038050d0i(c1038060d0j.LIZ, c1038060d0j.LIZIZ, c1038060d0j.LIZJ, c1038060d0j.LIZLLL, c1038060d0j.LJFF);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        String cid;
        String cid2;
        String cid3;
        VideoCommentPageParam videoCommentPageParam;
        InterfaceC1038040d0h interfaceC1038040d0h;
        CommentListPanelConfig commentListPanelConfig;
        C1038060d0j state = (C1038060d0j) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJIIIZ = state.LIZIZ;
        this.LJIIJ = state.LIZJ;
        CommentItemViewState commentItemViewState = state.LIZ;
        AppCompatImageView appCompatImageView = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJII = comment;
        String str = this.LJIIJJI;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        if (!Intrinsics.areEqual(str, cid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update share: lastCommentId: [");
            sb.append(this.LJIIJJI);
            sb.append("], currentCommentId: [");
            Comment comment2 = this.LJII;
            if (comment2 != null) {
                cid2 = comment2.getCid();
            } else {
                cid2 = null;
            }
            sb.append(cid2);
            sb.append(']');
            StringBuilderCache.release(sb);
            Comment comment3 = this.LJII;
            if (comment3 != null) {
                cid3 = comment3.getCid();
            } else {
                cid3 = null;
            }
            this.LJIIJJI = cid3;
            if (!C1047100dFJ.LJII(this.LJIIIZ) && (((videoCommentPageParam = this.LJIIJ) == null || (commentListPanelConfig = videoCommentPageParam.getCommentListPanelConfig()) == null || commentListPanelConfig.isHasItemBury()) && (interfaceC1038040d0h = (InterfaceC1038040d0h) LJIILIIL(InterfaceC1038040d0h.class)) != null)) {
                interfaceC1038040d0h.LJI(0);
            }
            AppCompatImageView appCompatImageView2 = this.LJI;
            if (appCompatImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareView");
            } else {
                appCompatImageView = appCompatImageView2;
            }
            UtilityKotlinExtentionsKt.setVisibilityGone(appCompatImageView);
        }
    }

    @Override // X.AbstractC1038310d18
    public final View LJJ(View itemView, RecyclerView.ViewHolder holder) {
        FragmentActivity fragmentActivity;
        CommentColorMode commentColorModeYk1;
        C1033860ctx c1033860ctxA9;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        AppCompatImageView appCompatImageView = new AppCompatImageView(itemView.getContext());
        double d = 13;
        double d2 = 8;
        appCompatImageView.setPadding(UnitUtils.dp2px(d), UnitUtils.dp2px(d2), UnitUtils.dp2px(d), UnitUtils.dp2px(d2));
        appCompatImageView.setAlpha(0.8f);
        appCompatImageView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatImageView, new ViewGroup.LayoutParams(UnitUtils.dp2px(42), UnitUtils.dp2px(32)));
        Context context = appCompatImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(fragmentActivity);
        if (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) {
            commentColorModeYk1 = CommentColorMode.MODE_LIGHT;
        }
        appCompatImageView.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082ad5, R.color.__res_0x7f06028c, commentColorModeYk1));
        this.LJI = appCompatImageView;
        int iDp2px = DuxUnitExtensionKt.dp2px(18);
        AppCompatImageView appCompatImageView2 = this.LJI;
        if (appCompatImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareView");
            appCompatImageView2 = null;
        }
        int i = (appCompatImageView2.getLayoutParams().width - iDp2px) / 2;
        AppCompatImageView appCompatImageView3 = this.LJI;
        if (appCompatImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareView");
            appCompatImageView3 = null;
        }
        int i2 = (appCompatImageView3.getLayoutParams().height - iDp2px) / 2;
        if (i > 0 && i2 > 0) {
            AppCompatImageView appCompatImageView4 = this.LJI;
            if (appCompatImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareView");
                appCompatImageView4 = null;
            }
            appCompatImageView4.setPadding(i, i2, i, i2);
        }
        InterfaceC1038070d0k interfaceC1038070d0k = (InterfaceC1038070d0k) LJIILIIL(InterfaceC1038070d0k.class);
        if (interfaceC1038070d0k != null) {
            c1033860ctxA9 = interfaceC1038070d0k.a9();
        } else {
            c1033860ctxA9 = null;
        }
        this.LJIIIIZZ = c1033860ctxA9;
        AppCompatImageView appCompatImageView5 = this.LJI;
        if (appCompatImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareView");
            appCompatImageView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView5, new ACListenerS61S0100000_24(this, 29));
        AppCompatImageView appCompatImageView6 = this.LJI;
        if (appCompatImageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareView");
            return null;
        }
        return appCompatImageView6;
    }
}
