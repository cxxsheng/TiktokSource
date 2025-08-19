package X;

import Y.ACListenerS42S0100000_4;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager;
import com.ss.android.ugc.aweme.comment.ui.RewardCommentEditManager_ViewBinding;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.feed.experiment.FeedProfileRewardEntranceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdmireAuth;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0dRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054890dRs extends NormalCommentEditManager {
    public LinearLayout LJIILIIL;
    public FadeImageView LJIILJJIL;
    public LinearLayout LJIILL;
    public String LJIILLIIL;
    public final int LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void i3() {
        Aweme awemeLIZIZ;
        AdmireAuth admireAuth;
        CommentRoot<?> commentRootLJIIJJI;
        Aweme awemeLIZIZ2;
        super.i3();
        CommentRoot<?> commentRootLJIIJJI2 = this.LIZ.LJIIJJI();
        boolean z = false;
        if (commentRootLJIIJJI2 != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI2)) != null && (admireAuth = awemeLIZIZ.admireAuth) != null && admireAuth.isAdmire == 1 && ((commentRootLJIIJJI = this.LIZ.LJIIJJI()) == null || (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI)) == null || !awemeLIZIZ2.isStory())) {
            z = true;
            LinearLayout linearLayout = this.LJIILIIL;
            if (linearLayout != null) {
                TimonTransmit.android_view_View_postDelayed(linearLayout, new Runnable() { // from class: X.096h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout2;
                        Activity activity;
                        Keva repo = Keva.getRepo("feed_profile_reward");
                        if (!repo.getBoolean("comment_reward_btn_has_show", false) && (linearLayout2 = this.a.LJIILIIL) != null && ViewExtensionsKt.isVisibile(linearLayout2)) {
                            LinearLayout linearLayout3 = this.a.LJIILIIL;
                            Context context = null;
                            if (linearLayout3 != null) {
                                context = linearLayout3.getContext();
                            }
                            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                                C1054890dRs c1054890dRs = this.a;
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f0601d2));
                                builder.setBubbleText("赞赏后作品将获得更多曝光");
                                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                                builder.setArrowOffset(FunctoolsKt.LIZJ(151.0f));
                                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                DuxPopover duxPopoverBuild = builder.build();
                                duxPopoverBuild.setXOffset(c1054890dRs.LJIIZILJ - duxPopoverBuild.getBubbledWidth());
                                duxPopoverBuild.show(c1054890dRs.LJIILIIL, 48, false);
                                repo.storeBoolean("comment_reward_btn_has_show", true);
                            }
                        }
                    }
                }, 200L);
            }
        }
        LinearLayout linearLayout2 = this.LJIILIIL;
        if (linearLayout2 != null) {
            ViewExtentionKt.LIZIZ(linearLayout2, z);
        }
        LinearLayout linearLayout3 = this.LJIILL;
        if (linearLayout3 != null) {
            ViewExtentionKt.LIZIZ(linearLayout3, true ^ z);
        }
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        new RewardCommentEditManager_ViewBinding(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1054890dRs(C1052650dOG dependency) {
        float f;
        DisplayMetrics displayMetrics;
        super(dependency);
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        this.LJIILLIIL = "";
        if (((Number) FeedProfileRewardEntranceExperiment.LIZ.getValue()).intValue() == 2) {
            f = 92;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 80;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        this.LJIIZILJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager, X.InterfaceC1048630dHm
    public final void v1(boolean z) {
        Aweme awemeLIZIZ;
        AdmireAuth admireAuth;
        boolean z2;
        CommentRoot<?> commentRootLJIIJJI = this.LIZ.LJIIJJI();
        if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && (admireAuth = awemeLIZIZ.admireAuth) != null && admireAuth.authorCanAdmire == 1) {
            Lazy lazy = FeedProfileRewardEntranceExperiment.LIZ;
            if (((Number) lazy.getValue()).intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 || ((Number) lazy.getValue()).intValue() == 2) {
                if (((Number) lazy.getValue()).intValue() == 1) {
                    LJ(false);
                    this.LJIILLIIL = "Internal_flow_bar";
                    return;
                } else {
                    if (((Number) lazy.getValue()).intValue() != 2) {
                        return;
                    }
                    LJ(true);
                    return;
                }
            }
        }
        super.v1(z);
    }

    public final void LJ(boolean z) {
        String str;
        Object objLIZ;
        Aweme awemeLIZIZ;
        AdmireAuth admireAuth;
        LinearLayout linearLayout = this.LJIILL;
        if (linearLayout != null) {
            ViewExtensionsKt.LJII(linearLayout);
        }
        LinearLayout linearLayout2 = this.LJIILIIL;
        if (linearLayout2 != null) {
            ViewExtensionsKt.LJIIIIZZ(linearLayout2);
        }
        if (z) {
            FadeImageView fadeImageView = this.LJIILJJIL;
            if (fadeImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(fadeImageView);
            }
            ViewExtensionFunctionsKt.updateLayoutSize(this.LJIIZILJ, -1, this.LJIILIIL);
            CommentRoot<?> commentRootLJIIJJI = this.LIZ.LJIIJJI();
            if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && (admireAuth = awemeLIZIZ.admireAuth) != null && admireAuth.isClickAdmireIconRecently == 1) {
                FadeImageView fadeImageView2 = this.LJIILJJIL;
                if (fadeImageView2 != null) {
                    fadeImageView2.setImageResource(R.drawable.__res_0x7f081435);
                }
                FadeImageView fadeImageView3 = this.LJIILJJIL;
                if (fadeImageView3 != null) {
                    ViewExtensionFunctionsKt.updateLayoutSize(-1, -1, fadeImageView3);
                }
                this.LJIILLIIL = "Internal_flow_bar_icon_flower";
            } else {
                FadeImageView fadeImageView4 = this.LJIILJJIL;
                if (fadeImageView4 != null) {
                    fadeImageView4.setImageResource(R.drawable.__res_0x7f082bdd);
                }
                FadeImageView fadeImageView5 = this.LJIILJJIL;
                if (fadeImageView5 != null) {
                    float f = 19;
                    ViewExtensionFunctionsKt.updateLayoutSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), fadeImageView5);
                }
                FadeImageView fadeImageView6 = this.LJIILJJIL;
                if (fadeImageView6 != null) {
                    fadeImageView6.setImageTintList(ColorStateList.valueOf(C1044620dBJ.LJJJJLL(R.color.__res_0x7f060095)));
                }
                this.LJIILLIIL = "Internal_flow_bar_icon";
            }
        } else {
            FadeImageView fadeImageView7 = this.LJIILJJIL;
            if (fadeImageView7 != null) {
                ViewExtensionsKt.makeGone(fadeImageView7);
            }
            ViewExtensionFunctionsKt.updateLayoutSize(this.LJIIZILJ, -1, this.LJIILIIL);
        }
        LinearLayout linearLayout3 = this.LJIILIIL;
        if (linearLayout3 != null) {
            linearLayout3.requestLayout();
        }
        LinearLayout linearLayout4 = this.LJIILIIL;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS42S0100000_4(this, 194));
        }
        i3();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        CommentRoot<?> commentRootLJIIJJI2 = this.LIZ.LJIIJJI();
        if (commentRootLJIIJJI2 == null || (str = commentRootLJIIJJI2.LIZ) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        CommentRoot<?> commentRootLJIIJJI3 = this.LIZ.LJIIJJI();
        if (commentRootLJIIJJI3 == null || (objLIZ = C1052020dNF.LIZ(commentRootLJIIJJI3)) == null) {
            objLIZ = 0;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", objLIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", this.LJIILLIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_zanshang_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.ui.RewardCommentEditManager", "com.ss.android.ugc.aweme.comment.ui.RewardCommentEditManager", "logRewardBtnShow", "()V", "0");
    }
}
