package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.experiment.CommentAiGuideTextConfigSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037350cza extends AbstractC1037950d0Y {
    public View LJII;
    public View LJIIIIZZ;
    public Comment LJIIIZ;

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) {
        Comment comment;
        boolean zLIZ;
        Comment comment2;
        View view;
        View viewLIZJ;
        TextView textView;
        AppCompatImageView appCompatImageView;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        this.LJIIIZ = comment;
        CommentItemViewState commentItemViewState2 = state.LIZ;
        int i = 0;
        if (commentItemViewState2 != null && (comment2 = commentItemViewState2.getComment()) != null) {
            zLIZ = C1039590d3C.LIZ(comment2);
            if (zLIZ && this.LJII == null && (view = this.LJIIIIZZ) != null) {
                Intrinsics.checkNotNull(view);
                ViewStubDelegate viewStubDelegateLIZ = C1037840d0N.LIZ(R.id.abt, view, false);
                if (viewStubDelegateLIZ != null) {
                    viewLIZJ = viewStubDelegateLIZ.LIZJ();
                } else {
                    viewLIZJ = null;
                }
                this.LJII = viewLIZJ;
                FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
                if (foldableViewComponent != null) {
                    foldableViewComponent.LJJ(this.LJII);
                }
                View view2 = this.LJII;
                if (view2 != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.abs);
                } else {
                    textView = null;
                }
                if (textView != null) {
                    textView.setText((String) CommentAiGuideTextConfigSetting.LIZ.getValue());
                    Context contextLJIIIZ = LJIIIZ();
                    CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
                    if (commentColorModeLIZ == null) {
                        commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
                    }
                    textView.setTextColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f060198, commentColorModeLIZ));
                }
                View view3 = this.LJII;
                if (view3 != null && (appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.abq)) != null) {
                    try {
                        Drawable drawable = ResourcesCompat.getDrawable(LJIIIZ().getResources(), R.drawable.__res_0x7f08300d, null);
                        if (drawable != null) {
                            View view4 = this.LJIIIIZZ;
                            Intrinsics.checkNotNull(view4);
                            Context context = view4.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            CommentColorMode commentColorModeLIZ2 = C1038390d1G.LIZ(this);
                            if (commentColorModeLIZ2 == null) {
                                commentColorModeLIZ2 = CommentColorMode.MODE_LIGHT;
                            }
                            drawable.setTint(CommentColorUtil.LIZ(context, R.color.__res_0x7f060198, commentColorModeLIZ2));
                            double d = 10;
                            drawable.setBounds(0, 0, UnitUtils.dp2px(d), UnitUtils.dp2px(d));
                            appCompatImageView.setImageDrawable(drawable);
                        }
                    } catch (Resources.NotFoundException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.AiReplyInfoComponent", "initInfoDrawable", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                    }
                }
                View view5 = this.LJII;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS26S0200000_13(view5, this, 11));
                }
            }
        } else {
            zLIZ = false;
        }
        View view6 = this.LJII;
        if (view6 != null) {
            if (!zLIZ) {
                i = 8;
            }
            view6.setVisibility(i);
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIIIIZZ = itemView;
    }
}
