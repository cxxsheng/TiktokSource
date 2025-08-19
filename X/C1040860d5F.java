package X;

import Y.ACListenerS37S0200000_24;
import Y.ARunnableS39S0201000_24;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentFoldText;
import com.ss.android.ugc.aweme.comment.experiment.CommentFoldTipsSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentTwoDividerFoldCommentFixSetting;
import com.ss.android.ugc.aweme.comment.model.CommentFoldTipsStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.experiment.CommentAdjustPanelBtnHotSpotExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040860d5F extends RecyclerView.ViewHolder implements InterfaceC1041650d6W<CommentFoldTipsStruct>, InterfaceC1043230d94 {
    public static final /* synthetic */ int j = 0;
    public final CommentColorViewModel a;
    public LinearLayout b;
    public DuxTextView c;
    public DuxTextView d;
    public DuxImageView e;
    public DmtLoadingLayout f;
    public View g;
    public CommentFoldTipsStruct h;
    public VideoCommentPageParam i;

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1041650d6W
    public final void onUnbind() {
        CommentFoldTipsStruct commentFoldTipsStruct = this.h;
        if (commentFoldTipsStruct != null) {
            commentFoldTipsStruct.setShowInList(false);
        }
    }

    @Override // X.InterfaceC1043230d94
    public final int i0() {
        Integer commentFoldTipsStatus;
        CommentFoldTipsStruct commentFoldTipsStruct = this.h;
        if (commentFoldTipsStruct != null && (commentFoldTipsStatus = commentFoldTipsStruct.getCommentFoldTipsStatus()) != null) {
            return commentFoldTipsStatus.intValue();
        }
        return -1;
    }

    public final void i2() {
        Integer commentFoldTipsStatus;
        DuxImageView duxImageView;
        DuxImageView duxImageView2;
        CommentFoldTipsStruct commentFoldTipsStruct = this.h;
        if (commentFoldTipsStruct != null && (commentFoldTipsStatus = commentFoldTipsStruct.getCommentFoldTipsStatus()) != null) {
            if (commentFoldTipsStatus.intValue() == 0) {
                CommentColorViewModel commentColorViewModel = this.a;
                if (commentColorViewModel != null && (duxImageView2 = this.e) != null) {
                    duxImageView2.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082acc, R.color.__res_0x7f060187, commentColorViewModel.Yk1()));
                }
                DuxTextView duxTextView = this.c;
                if (duxTextView != null) {
                    String commentFoldText = ((CommentFoldText) CommentFoldTipsSettings.LIZIZ.getValue()).getCommentFoldText();
                    if (commentFoldText == null) {
                        commentFoldText = "已为你折叠疑似低质的评论";
                    }
                    duxTextView.setText(commentFoldText);
                }
                DuxTextView duxTextView2 = this.d;
                if (duxTextView2 != null) {
                    duxTextView2.setText("展开");
                }
                LinearLayout linearLayout = this.b;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                DmtLoadingLayout dmtLoadingLayout = this.f;
                if (dmtLoadingLayout != null) {
                    dmtLoadingLayout.setVisibility(8);
                    return;
                }
                return;
            }
            if (commentFoldTipsStatus.intValue() == 1) {
                CommentColorViewModel commentColorViewModel2 = this.a;
                if (commentColorViewModel2 != null && (duxImageView = this.e) != null) {
                    duxImageView.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082af6, R.color.__res_0x7f060187, commentColorViewModel2.Yk1()));
                }
                DuxTextView duxTextView3 = this.c;
                if (duxTextView3 != null) {
                    String commentCollapseText = ((CommentFoldText) CommentFoldTipsSettings.LIZIZ.getValue()).getCommentCollapseText();
                    if (commentCollapseText == null) {
                        commentCollapseText = "以下是被折叠的评论";
                    }
                    duxTextView3.setText(commentCollapseText);
                }
                DuxTextView duxTextView4 = this.d;
                if (duxTextView4 != null) {
                    duxTextView4.setText("收起");
                }
                LinearLayout linearLayout2 = this.b;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                DmtLoadingLayout dmtLoadingLayout2 = this.f;
                if (dmtLoadingLayout2 == null) {
                    return;
                }
                dmtLoadingLayout2.setVisibility(8);
                return;
            }
            if (commentFoldTipsStatus.intValue() == 2) {
                LinearLayout linearLayout3 = this.b;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                DmtLoadingLayout dmtLoadingLayout3 = this.f;
                if (dmtLoadingLayout3 == null) {
                    return;
                }
                dmtLoadingLayout3.setVisibility(0);
                return;
            }
            if (commentFoldTipsStatus.intValue() != 3) {
                return;
            }
            DmtLoadingLayout dmtLoadingLayout4 = this.f;
            if (dmtLoadingLayout4 != null) {
                dmtLoadingLayout4.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.b;
            if (linearLayout4 == null) {
                return;
            }
            linearLayout4.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1041650d6W
    public final /* bridge */ /* synthetic */ void onBind(CommentFoldTipsStruct commentFoldTipsStruct) {
        h2(null);
    }

    @Override // X.InterfaceC1043230d94
    public final void v1(int i) {
        CommentFoldTipsStruct commentFoldTipsStruct = this.h;
        if (commentFoldTipsStruct != null) {
            commentFoldTipsStruct.setCommentFoldTipsStatus(Integer.valueOf(i));
        }
        i2();
    }

    public final void h2(CommentFoldTipsStruct commentFoldTipsStruct) {
        this.h = commentFoldTipsStruct;
        if (((Boolean) CommentTwoDividerFoldCommentFixSetting.LIZ.getValue()).booleanValue()) {
            if (commentFoldTipsStruct != null && commentFoldTipsStruct.getShowDivider()) {
                View view = this.g;
                if (view != null) {
                    view.setVisibility(0);
                }
            } else {
                View view2 = this.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
        }
        if (commentFoldTipsStruct != null && commentFoldTipsStruct.getFoldedCommentCount() > 0) {
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                String commentFoldText = ((CommentFoldText) CommentFoldTipsSettings.LIZIZ.getValue()).getCommentFoldText();
                if (commentFoldText == null) {
                    commentFoldText = "已为你折叠疑似低质的评论";
                }
                duxTextView.setText(commentFoldText);
            }
            i2();
            C1031230cpi.LIZ(this.i, "show");
            CommentFoldTipsStruct commentFoldTipsStruct2 = this.h;
            if (commentFoldTipsStruct2 != null) {
                commentFoldTipsStruct2.setShowInList(true);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1040860d5F(ViewGroup viewGroup, C644350P9a c644350P9a) throws Throwable {
        View itemView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0489, viewGroup, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super(itemView);
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ((FragmentActivity) context);
        this.a = commentColorViewModelLIZIZ;
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_k_res_0x7f0a202e);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eah);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ja4);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ja3);
        this.f = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ja5);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        if (((Boolean) CommentAdjustPanelBtnHotSpotExp.LIZ.getValue()).booleanValue()) {
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0d5G
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup2;
                    int width = this.a.itemView.getWidth();
                    C1040860d5F c1040860d5F = this.a;
                    DuxTextView duxTextView = c1040860d5F.d;
                    View view = c1040860d5F.itemView;
                    if (view instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) view;
                    } else {
                        viewGroup2 = null;
                    }
                    int i = C1065250dia.LIZ;
                    if (duxTextView != null && viewGroup2 != null) {
                        TimonTransmit.android_view_View_post(viewGroup2, new ARunnableS39S0201000_24(width, duxTextView, viewGroup2, 0));
                    }
                }
            });
        } else {
            C1065250dia.LIZ(this.d, 0, DuxUnitExtensionKt.dp2px(16), 0, 0);
        }
        if (commentColorViewModelLIZIZ != null) {
            DuxImageView duxImageView = this.e;
            if (duxImageView != null) {
                duxImageView.setImageDrawable(CommentColorUtil.tintDrawable(getContext(), R.drawable.__res_0x7f082acc, R.color.__res_0x7f060198, commentColorViewModelLIZIZ.Yk1()));
            }
            DuxTextView duxTextView = this.c;
            if (duxTextView != null) {
                duxTextView.setTextColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060198, commentColorViewModelLIZIZ.Yk1()));
            }
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f060198, commentColorViewModelLIZIZ.Yk1()));
            }
            View view = this.g;
            if (view != null) {
                view.setBackgroundColor(CommentColorUtil.LIZ(getContext(), R.color.__res_0x7f0600f2, commentColorViewModelLIZIZ.Yk1()));
            }
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView3, new ACListenerS37S0200000_24(c644350P9a, this, 20));
        }
    }
}
