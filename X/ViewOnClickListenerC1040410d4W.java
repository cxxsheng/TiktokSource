package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.BaseCommentAdapter;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentImageViewWrapper;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.DiggBuryViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggNewView;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.DiggOldView;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.DynamicLabelTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RtlHelperKt;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0d4W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1040410d4W extends AbstractC1040360d4R implements InterfaceC1041550d6M, InterfaceC1042800d8N, InterfaceC1041660d6X, View.OnClickListener, InterfaceC1038220d0z {
    public ViewStubDelegate<ConstraintLayout> A;
    public ViewStubDelegate<LinearLayout> B;
    public View C;
    public final int C1;
    public TextView D;
    public TextView E;
    public CircularProgressView F;
    public RemoteImageView G;
    public CircularProgressView H;
    public TextView H0;
    public final int H1;
    public TextView I;

    /* renamed from: J, reason: collision with root package name */
    public View f2829J;
    public TextView K;
    public DiggBuryViewDelegate L;
    public View L0;
    public final int L1;
    public TextView M;
    public View N;

    /* renamed from: O, reason: collision with root package name */
    public TextView f2830O;
    public RelationLabelTextView P;
    public ImageView P0;
    public final int P1;
    public RelationLabelTextView Q;
    public TextView R;
    public TextView S;
    public DynamicLabelTextView T;
    public BaseCommentAdapter<ICommentItem> T1;
    public TextView U;
    public C1053350dPO V;
    public DmtTextView V0;
    public C678750Qd4 W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f2831X;

    /* renamed from: Y, reason: collision with root package name */
    public final CommentOrientationViewModel f2832Y;
    public C1041510d6I Z;
    public View b1;
    public final C644350P9a c;
    public Comment d;
    public ICommentItem e;
    public final CommentColorViewModel f;
    public View g;
    public ImageView g1;
    public SmartCircleImageView h;
    public TextView i;
    public CommentTextView j;
    public View k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public CommentTextView f2833m;
    public View n;
    public int o;
    public String p;
    public DmtTextView p1;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public View f2834t;
    public TextView u;
    public View u1;
    public int v;
    public ImageView v1;
    public ViewStubDelegate<RemoteImageView> w;
    public ViewStubDelegate<ConstraintLayout> x;
    public DmtTextView x1;
    public RemoteImageView y;
    public final List<CommentImageViewWrapper> y1;
    public ImageView z;

    @Override // X.InterfaceC1038220d0z
    public final void LLJI() {
    }

    @Override // X.InterfaceC1041550d6M
    public final void LLLL() {
    }

    @Override // X.InterfaceC1041550d6M
    public final void V() {
    }

    @Override // X.InterfaceC1041660d6X
    public final View getAnchorView() {
        return null;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAweme(Aweme aweme) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPageType(int i) {
    }

    @Override // X.InterfaceC1041550d6M
    public final void t1(C1040310d4M c1040310d4M) {
    }

    @Override // X.InterfaceC1041550d6M
    public final ICommentItem LLJJ() {
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:414:0x0a2d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02bc  */
    /* JADX WARN: Type inference failed for: r6v147, types: [X.0Qd4] */
    /* JADX WARN: Type inference failed for: r7v106, types: [X.0dPO] */
    @Override // X.InterfaceC1041550d6M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILZIL(com.ss.android.ugc.aweme.comment.api.ICommentItem r26, android.graphics.Rect r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1040410d4W.LLILZIL(com.ss.android.ugc.aweme.comment.api.ICommentItem, android.graphics.Rect):void");
    }

    @Override // X.InterfaceC1041550d6M
    public final Comment getComment() {
        Comment comment = this.d;
        Intrinsics.checkNotNull(comment);
        return comment;
    }

    @Override // X.InterfaceC1041550d6M
    public final View getItemView() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final boolean isDarkMode() {
        CommentColorViewModel commentColorViewModel = this.f;
        if (commentColorViewModel == null || !commentColorViewModel.Zk1()) {
            return false;
        }
        return true;
    }

    public final CommentColorMode m2() {
        CommentColorMode commentColorModeYk1;
        CommentColorViewModel commentColorViewModel = this.f;
        if (commentColorViewModel == null || (commentColorModeYk1 = commentColorViewModel.Yk1()) == null) {
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorModeYk1;
    }

    public final boolean p2() {
        CommentColorViewModel commentColorViewModel = this.f;
        if (commentColorViewModel == null || !commentColorViewModel.al1()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1041550d6M
    public final void LJJIIJ() {
        DiggBuryViewDelegate diggBuryViewDelegate;
        CommentItemViewState commentItemViewState;
        if (this.d != null && (diggBuryViewDelegate = this.L) != null) {
            Intrinsics.checkNotNull(diggBuryViewDelegate);
            ICommentItem iCommentItem = this.e;
            if (iCommentItem instanceof CommentItemViewState) {
                commentItemViewState = (CommentItemViewState) iCommentItem;
            } else {
                commentItemViewState = null;
            }
            diggBuryViewDelegate.h = commentItemViewState;
            DiggBuryViewDelegate diggBuryViewDelegate2 = this.L;
            Intrinsics.checkNotNull(diggBuryViewDelegate2);
            Comment comment = this.d;
            diggBuryViewDelegate2.LJI(comment, C1047160dFP.LIZ.LJFF(comment));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023c  */
    @Override // X.InterfaceC1041550d6M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLI() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1040410d4W.LLLI():void");
    }

    @Override // X.InterfaceC1041550d6M
    public final void d1(String str) {
        this.q = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAuthorId(String str) {
        this.s = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAwemeId(String str) {
        this.r = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPreviousPage(String str) {
        this.p = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void D0(ICommentItem iCommentItem) throws Resources.NotFoundException {
        LLILZIL(iCommentItem, null);
    }

    public final boolean j2(int i) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapter = this.T1;
        if (baseCommentAdapter == null) {
            return false;
        }
        Intrinsics.checkNotNull(baseCommentAdapter);
        CommentRoot<?> commentRootLLLZ = baseCommentAdapter.LLLZ();
        BaseCommentAdapter<ICommentItem> baseCommentAdapter2 = this.T1;
        Intrinsics.checkNotNull(baseCommentAdapter2);
        return C1068710doA.LIZ(commentRootLLLZ, baseCommentAdapter2.LLLZIL(), i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            l2(view, this);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1040410d4W.class.getName());
            l2(view, this);
        }
    }

    public final void o2(boolean z) {
        int i;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        if (j2(i)) {
            return;
        }
        Comment comment = this.d;
        Intrinsics.checkNotNull(comment);
        User user = comment.getUser();
        if (user != null && !TextUtils.isEmpty(user.getUid())) {
            C1039670d3K.LIZIZ(this.c, user, this.d, z);
        }
    }

    public final void s2(boolean z) {
        BaseCommentAdapter<ICommentItem> baseCommentAdapter = this.T1;
        if ((baseCommentAdapter != null && !baseCommentAdapter.LLLZLL()) || !C1044620dBJ.LJJJI(this.d)) {
            return;
        }
        View view = this.g;
        ConstraintLayout constraintLayout = null;
        if (view instanceof ConstraintLayout) {
            if (view instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view;
            }
        } else {
            View view2 = this.f2834t;
            if (view2 instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) view2;
            }
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        if (z) {
            constraintSet.connect(R.id.lhd, 3, R.id.lif, 3);
            constraintSet.connect(R.id.lhd, 4, R.id.lif, 4);
        } else {
            constraintSet.connect(R.id.lhd, 3, R.id._4io_res_0x7f0ac607, 3);
            constraintSet.connect(R.id.lhd, 4, R.id._4io_res_0x7f0ac607, 4);
        }
        constraintSet.applyTo(constraintLayout);
    }

    public final void k2(boolean z) {
        View view;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter;
        View view2;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter2;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter3;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter4;
        if (z) {
            if (CommentPublishImageCmtExperiment.LIZIZ() && (baseCommentAdapter4 = this.T1) != null && baseCommentAdapter4.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                View view3 = this.u1;
                if (view3 != null) {
                    view3.setVisibility(0);
                    return;
                }
                return;
            }
            if (CommentPublishImageCmtExperiment.LIZJ() && (baseCommentAdapter3 = this.T1) != null && baseCommentAdapter3.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                TextView textView = this.H0;
                if (textView == null) {
                    return;
                }
                textView.setVisibility(0);
                return;
            }
            C1041510d6I c1041510d6I = this.Z;
            if (c1041510d6I != null && c1041510d6I.LIZJ() && (baseCommentAdapter2 = this.T1) != null && baseCommentAdapter2.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                View view4 = this.L0;
                if (view4 == null) {
                    return;
                }
                view4.setVisibility(0);
                return;
            }
            if (!CommentPublishImageCmtExperiment.LIZLLL() || (baseCommentAdapter = this.T1) == null || !baseCommentAdapter.LLLZLL() || !C1044620dBJ.LJJJI(this.d) || (view2 = this.b1) == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZIZ()) {
            View view5 = this.u1;
            if (view5 == null) {
                return;
            }
            view5.setVisibility(8);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZJ()) {
            TextView textView2 = this.H0;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        if (this.Z != null && C1041510d6I.LIZ()) {
            View view6 = this.L0;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZLLL() || (view = this.b1) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // X.InterfaceC1042800d8N
    public final void s1(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Context context = this.itemView.getContext();
        if (context != null && !C1041280d5v.LJ(mode)) {
            if (C1041280d5v.LJFF(mode)) {
                TextView textView = this.i;
                Intrinsics.checkNotNull(textView);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView2 = this.l;
                Intrinsics.checkNotNull(textView2);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView3 = this.R;
                Intrinsics.checkNotNull(textView3);
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView4 = this.u;
                Intrinsics.checkNotNull(textView4);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
                CommentTextView commentTextView = this.j;
                Intrinsics.checkNotNull(commentTextView);
                commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                CommentTextView commentTextView2 = this.f2833m;
                Intrinsics.checkNotNull(commentTextView2);
                commentTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                View view = this.n;
                Intrinsics.checkNotNull(view);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                RelationLabelTextView relationLabelTextView = this.P;
                if (relationLabelTextView != null) {
                    relationLabelTextView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080814));
                }
                RelationLabelTextView relationLabelTextView2 = this.Q;
                Intrinsics.checkNotNull(relationLabelTextView2);
                relationLabelTextView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080814));
                RelationLabelTextView relationLabelTextView3 = this.P;
                Intrinsics.checkNotNull(relationLabelTextView3);
                relationLabelTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                RelationLabelTextView relationLabelTextView4 = this.Q;
                Intrinsics.checkNotNull(relationLabelTextView4);
                relationLabelTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView5 = this.U;
                if (textView5 != null) {
                    Intrinsics.checkNotNull(textView5);
                    textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                }
                TextView textView6 = this.H0;
                if (textView6 != null) {
                    textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                }
                DmtTextView dmtTextView = this.x1;
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                }
                View view2 = this.N;
                if (view2 != null) {
                    Intrinsics.checkNotNull(view2);
                    view2.setBackgroundResource(R.drawable.__res_0x7f0807ea);
                }
                if (this.h != null) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
                    SmartCircleImageView smartCircleImageView = this.h;
                    Intrinsics.checkNotNull(smartCircleImageView);
                    smartCircleImageView.setPlaceholderImage(colorDrawable);
                }
            } else if (C1041280d5v.LIZLLL(mode)) {
                TextView textView7 = this.i;
                Intrinsics.checkNotNull(textView7);
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView8 = this.l;
                Intrinsics.checkNotNull(textView8);
                textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView9 = this.R;
                Intrinsics.checkNotNull(textView9);
                textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView10 = this.u;
                Intrinsics.checkNotNull(textView10);
                textView10.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060098));
                CommentTextView commentTextView3 = this.j;
                Intrinsics.checkNotNull(commentTextView3);
                commentTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
                CommentTextView commentTextView4 = this.f2833m;
                Intrinsics.checkNotNull(commentTextView4);
                commentTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                View view3 = this.n;
                Intrinsics.checkNotNull(view3);
                view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                RelationLabelTextView relationLabelTextView5 = this.P;
                if (relationLabelTextView5 != null) {
                    relationLabelTextView5.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080813));
                }
                RelationLabelTextView relationLabelTextView6 = this.Q;
                Intrinsics.checkNotNull(relationLabelTextView6);
                relationLabelTextView6.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080813));
                RelationLabelTextView relationLabelTextView7 = this.P;
                Intrinsics.checkNotNull(relationLabelTextView7);
                relationLabelTextView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                RelationLabelTextView relationLabelTextView8 = this.Q;
                Intrinsics.checkNotNull(relationLabelTextView8);
                relationLabelTextView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView11 = this.U;
                if (textView11 != null) {
                    Intrinsics.checkNotNull(textView11);
                    textView11.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                }
                TextView textView12 = this.H0;
                if (textView12 != null) {
                    textView12.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                }
                DmtTextView dmtTextView2 = this.x1;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
                }
                View view4 = this.N;
                if (view4 != null) {
                    Intrinsics.checkNotNull(view4);
                    view4.setBackgroundResource(R.drawable.__res_0x7f0807ea);
                }
                if (this.h != null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    colorDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060080));
                    SmartCircleImageView smartCircleImageView2 = this.h;
                    Intrinsics.checkNotNull(smartCircleImageView2);
                    smartCircleImageView2.setPlaceholderImage(colorDrawable2);
                }
            }
        }
        r2(mode, this.itemView.getContext(), this.d);
    }

    public static float i2(ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W, TextView textView) {
        CharSequence text;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        viewOnClickListenerC1040410d4W.getClass();
        if (text != null && textView != null) {
            return Layout.getDesiredWidth(text, textView.getPaint());
        }
        return 0.0f;
    }

    @Override // X.InterfaceC1038220d0z
    public final void LLLILZJ(boolean z, Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1039670d3K.LJFF(this.c, this.d, getAdapterPosition(), false, null);
    }

    @Override // X.InterfaceC1038220d0z
    public final void Y1(Comment comment, boolean z) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        C1039670d3K.LJ(this.c, this.d, getAdapterPosition());
    }

    public static void l2(View view, ViewOnClickListenerC1040410d4W viewOnClickListenerC1040410d4W) {
        Comment comment;
        Comment comment2;
        viewOnClickListenerC1040410d4W.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.v1g && viewOnClickListenerC1040410d4W.c != null && (comment = viewOnClickListenerC1040410d4W.d) != null && comment.getUser() != null && (comment2 = viewOnClickListenerC1040410d4W.d) != null && comment2.getCid() != null && !viewOnClickListenerC1040410d4W.j2(4)) {
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LIZ = "click_reply_button";
            C1039670d3K.LJIIL(viewOnClickListenerC1040410d4W.c, viewOnClickListenerC1040410d4W.d, new CommentMobParameters(c1053310dPK));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1040410d4W.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.CommentViewHolderOldStyle", "com_ss_android_ugc_aweme_comment_adapter_CommentViewHolderOldStyle_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void q2(Boolean bool, boolean z) {
        View view;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter;
        View viewLIZLLL;
        ImageView imageView;
        DmtTextView dmtTextView;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter2;
        View viewLIZLLL2;
        ImageView imageView2;
        DmtTextView dmtTextView2;
        View view2;
        boolean z2;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter3;
        String cid;
        String strLJIIJ;
        Integer numValueOf;
        Drawable drawableTintDrawable;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter4;
        String cid2;
        String strLJIIJ2;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter5;
        String cid3;
        String strLJIIJ3;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter6;
        View viewLIZLLL3;
        ImageView imageView3;
        DmtTextView dmtTextView3;
        BaseCommentAdapter<ICommentItem> baseCommentAdapter7;
        View viewLIZLLL4;
        ImageView imageView4;
        DmtTextView dmtTextView4;
        Comment comment;
        Aweme aliasAweme;
        Comment comment2;
        Comment comment3 = this.d;
        if (comment3 != null && C1044620dBJ.LJJIZ(comment3)) {
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZLLL()) {
            View view3 = this.b1;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else if (this.Z != null && C1041510d6I.LIZ() && (view = this.L0) != null) {
            view.setVisibility(8);
        }
        Drawable drawableLIZIZ = null;
        Integer numValueOf2 = null;
        Integer numValueOf3 = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE) || (bool == null && (comment2 = this.d) != null && comment2.getImageList() != null)) {
            s2(true);
            C1041510d6I c1041510d6I = this.Z;
            if (c1041510d6I != null && c1041510d6I.LIZJ() && (baseCommentAdapter2 = this.T1) != null && baseCommentAdapter2.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.A;
                if (viewStubDelegate != null) {
                    viewLIZLLL2 = viewStubDelegate.LIZLLL(R.id.lhe);
                } else {
                    viewLIZLLL2 = null;
                }
                this.L0 = viewLIZLLL2;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.A;
                if (viewStubDelegate2 != null) {
                    imageView2 = (ImageView) viewStubDelegate2.LIZLLL(R.id.u5_);
                } else {
                    imageView2 = null;
                }
                this.P0 = imageView2;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate3 = this.A;
                if (viewStubDelegate3 != null) {
                    dmtTextView2 = (DmtTextView) viewStubDelegate3.LIZLLL(R.id.u5__res_0x7f0a8a95);
                } else {
                    dmtTextView2 = null;
                }
                this.V0 = dmtTextView2;
            } else if (CommentPublishImageCmtExperiment.LIZLLL() && (baseCommentAdapter = this.T1) != null && baseCommentAdapter.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate4 = this.A;
                if (viewStubDelegate4 != null) {
                    viewLIZLLL = viewStubDelegate4.LIZLLL(R.id.lhg);
                } else {
                    viewLIZLLL = null;
                }
                this.b1 = viewLIZLLL;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate5 = this.A;
                if (viewStubDelegate5 != null) {
                    imageView = (ImageView) viewStubDelegate5.LIZLLL(R.id.u6q);
                } else {
                    imageView = null;
                }
                this.g1 = imageView;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate6 = this.A;
                if (viewStubDelegate6 != null) {
                    dmtTextView = (DmtTextView) viewStubDelegate6.LIZLLL(R.id.u6r);
                } else {
                    dmtTextView = null;
                }
                this.p1 = dmtTextView;
            }
        } else if (Intrinsics.areEqual(bool, Boolean.FALSE) || (bool == null && (comment = this.d) != null && (aliasAweme = comment.getAliasAweme()) != null && aliasAweme.getAwemeType() == 134)) {
            s2(false);
            C1041510d6I c1041510d6I2 = this.Z;
            if (c1041510d6I2 != null && c1041510d6I2.LIZJ() && (baseCommentAdapter7 = this.T1) != null && baseCommentAdapter7.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate7 = this.x;
                if (viewStubDelegate7 != null) {
                    viewLIZLLL4 = viewStubDelegate7.LIZLLL(R.id._4h6_res_0x7f0ac5f1);
                } else {
                    viewLIZLLL4 = null;
                }
                this.L0 = viewLIZLLL4;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate8 = this.x;
                if (viewStubDelegate8 != null) {
                    imageView4 = (ImageView) viewStubDelegate8.LIZLLL(R.id._4fa_res_0x7f0ac57f);
                } else {
                    imageView4 = null;
                }
                this.P0 = imageView4;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate9 = this.x;
                if (viewStubDelegate9 != null) {
                    dmtTextView4 = (DmtTextView) viewStubDelegate9.LIZLLL(R.id._4fb_res_0x7f0ac580);
                } else {
                    dmtTextView4 = null;
                }
                this.V0 = dmtTextView4;
            } else if (CommentPublishImageCmtExperiment.LIZLLL() && (baseCommentAdapter6 = this.T1) != null && baseCommentAdapter6.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate10 = this.x;
                if (viewStubDelegate10 != null) {
                    viewLIZLLL3 = viewStubDelegate10.LIZLLL(R.id._4h__res_0x7f0ac5f5);
                } else {
                    viewLIZLLL3 = null;
                }
                this.b1 = viewLIZLLL3;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate11 = this.x;
                if (viewStubDelegate11 != null) {
                    imageView3 = (ImageView) viewStubDelegate11.LIZLLL(R.id._4ij_res_0x7f0ac602);
                } else {
                    imageView3 = null;
                }
                this.g1 = imageView3;
                ViewStubDelegate<ConstraintLayout> viewStubDelegate12 = this.x;
                if (viewStubDelegate12 != null) {
                    dmtTextView3 = (DmtTextView) viewStubDelegate12.LIZLLL(R.id._4ik_res_0x7f0ac603);
                } else {
                    dmtTextView3 = null;
                }
                this.p1 = dmtTextView3;
            }
        }
        if (z) {
            C1041510d6I c1041510d6I3 = this.Z;
            if (c1041510d6I3 != null && c1041510d6I3.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2 && (baseCommentAdapter5 = this.T1) != null && baseCommentAdapter5.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                View view4 = this.L0;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                ImageView imageView5 = this.P0;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
                DmtTextView dmtTextView5 = this.V0;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(0);
                }
                View view5 = this.L0;
                if (view5 != null) {
                    C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view5);
                    c1317904z0LIZ.LIZ(R.color.__res_0x7f061793);
                    float f = Constants.LJ;
                    c1317904z0LIZ.LIZIZ(0.0f, 0.0f, f, f);
                    c1317904z0LIZ.LIZJ();
                }
                String str = this.s;
                String str2 = this.q;
                String str3 = this.r;
                Comment comment4 = this.d;
                if (comment4 != null) {
                    cid3 = comment4.getCid();
                } else {
                    cid3 = null;
                }
                Comment comment5 = this.d;
                if (comment5 != null) {
                    strLJIIJ3 = C1044620dBJ.LJIIJ(comment5);
                } else {
                    strLJIIJ3 = null;
                }
                Comment comment6 = this.d;
                if (comment6 != null) {
                    numValueOf2 = Integer.valueOf(C1044620dBJ.LJII(comment6));
                }
                C1054250dQq.LIZIZ(numValueOf2, str, str2, str3, cid3, strLJIIJ3);
                ImageView imageView6 = this.P0;
                if (imageView6 != null) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    imageView6.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082af1, R.color.ConstTextInverse, context));
                }
                View view6 = this.L0;
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS18S0200000_4(view6, this, 106));
                    return;
                }
                return;
            }
            if (CommentPublishImageCmtExperiment.LIZLLL() && (baseCommentAdapter4 = this.T1) != null && baseCommentAdapter4.LLLZLL() && C1044620dBJ.LJJJI(this.d)) {
                View view7 = this.b1;
                if (view7 != null) {
                    view7.setVisibility(0);
                }
                ImageView imageView7 = this.g1;
                if (imageView7 != null) {
                    imageView7.setVisibility(0);
                }
                DmtTextView dmtTextView6 = this.p1;
                if (dmtTextView6 != null) {
                    dmtTextView6.setVisibility(0);
                }
                String str4 = this.s;
                String str5 = this.q;
                String str6 = this.r;
                Comment comment7 = this.d;
                if (comment7 != null) {
                    cid2 = comment7.getCid();
                } else {
                    cid2 = null;
                }
                Comment comment8 = this.d;
                if (comment8 != null) {
                    strLJIIJ2 = C1044620dBJ.LJIIJ(comment8);
                } else {
                    strLJIIJ2 = null;
                }
                Comment comment9 = this.d;
                if (comment9 != null) {
                    numValueOf3 = Integer.valueOf(C1044620dBJ.LJII(comment9));
                }
                C1054250dQq.LIZIZ(numValueOf3, str4, str5, str6, cid2, strLJIIJ2);
                ImageView imageView8 = this.g1;
                if (imageView8 != null) {
                    Context context2 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    imageView8.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082bb0, R.color.__res_0x7f060095, context2));
                }
                View view8 = this.b1;
                if (view8 == null) {
                    return;
                }
                C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(view8);
                c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(16.0d));
                c1317904z0LIZ2.LIZ(R.color.__res_0x7f06103a);
                c1317904z0LIZ2.LIZJ();
                return;
            }
            if (!CommentPublishImageCmtExperiment.LIZIZ() || (baseCommentAdapter3 = this.T1) == null || !baseCommentAdapter3.LLLZLL() || !C1044620dBJ.LJJJI(this.d)) {
                return;
            }
            View view9 = this.u1;
            if (view9 != null) {
                view9.setVisibility(0);
            }
            ImageView imageView9 = this.v1;
            if (imageView9 != null) {
                imageView9.setVisibility(0);
            }
            DmtTextView dmtTextView7 = this.x1;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(0);
            }
            String str7 = this.s;
            String str8 = this.q;
            String str9 = this.r;
            Comment comment10 = this.d;
            if (comment10 != null) {
                cid = comment10.getCid();
            } else {
                cid = null;
            }
            Comment comment11 = this.d;
            if (comment11 != null) {
                strLJIIJ = C1044620dBJ.LJIIJ(comment11);
            } else {
                strLJIIJ = null;
            }
            Comment comment12 = this.d;
            if (comment12 != null) {
                numValueOf = Integer.valueOf(C1044620dBJ.LJII(comment12));
            } else {
                numValueOf = null;
            }
            C1054250dQq.LIZIZ(numValueOf, str7, str8, str9, cid, strLJIIJ);
            ImageView imageView10 = this.v1;
            if (imageView10 != null) {
                CommentColorMode commentColorModeM2 = m2();
                if (commentColorModeM2 != null) {
                    Context context3 = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    drawableTintDrawable = CommentColorUtil.tintDrawable(context3, R.drawable.__res_0x7f082bb1, R.color.TextPrimary, commentColorModeM2);
                } else {
                    drawableTintDrawable = null;
                }
                imageView10.setImageDrawable(drawableTintDrawable);
            }
            ImageView imageView11 = this.v1;
            if (imageView11 == null) {
                return;
            }
            CommentColorMode commentColorModeM22 = m2();
            if (commentColorModeM22 != null) {
                Context context4 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                drawableLIZIZ = CommentColorUtil.LIZIZ(context4, R.drawable.__res_0x7f0807f9, commentColorModeM22);
            }
            imageView11.setBackground(drawableLIZIZ);
            return;
        }
        if (this.Z != null && C1041510d6I.LIZ()) {
            View view10 = this.L0;
            if (view10 == null) {
                return;
            }
            view10.setVisibility(8);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZLLL()) {
            View view11 = this.b1;
            if (view11 == null) {
                return;
            }
            view11.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZIZ() || (view2 = this.u1) == null) {
            return;
        }
        view2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1040410d4W(View itemView, C644350P9a c644350P9a) {
        ViewParent parent;
        int i;
        int i2;
        DiggNewView diggNewView;
        BuryView buryView;
        ViewGroup.LayoutParams layoutParams;
        DiggNewView diggNewView2;
        super(itemView, CollectionsKt__CollectionsJVMKt.listOf(new C1063470dfi(0)));
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c644350P9a;
        this.y1 = new ArrayList();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.C1 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 100.0f);
        this.H1 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 180.0f);
        this.L1 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f);
        this.P1 = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f);
        AbstractC1033910cu2 abstractC1033910cu2 = new AbstractC1033910cu2() { // from class: X.0d3X
            /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
            @Override // X.AbstractC1033910cu2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(android.view.View r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    X.0d4W r1 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.d
                    if (r0 == 0) goto La8
                    X.0P9a r0 = r1.c
                    if (r0 == 0) goto La8
                    r0 = 2
                    boolean r0 = r1.j2(r0)
                    if (r0 == 0) goto L17
                    return
                L17:
                    int r1 = r5.getId()
                    r0 = 2131410178(0x7f0abd02, float:1.8441485E38)
                    r2 = 0
                    java.lang.String r3 = ""
                    if (r1 != r0) goto L62
                    X.0d4W r0 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r0.getRelationLabel()
                    if (r0 == 0) goto L41
                    X.0d4W r0 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r0.getRelationLabel()
                    if (r0 == 0) goto L60
                    java.lang.String r3 = r0.getUserId()
                L41:
                    X.0d4W r0 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
                    if (r0 == 0) goto L52
                    java.lang.String r2 = r0.getSecUid()
                L52:
                    boolean r0 = android.text.TextUtils.isEmpty(r3)
                    if (r0 != 0) goto La8
                    X.0d4W r0 = r4.a
                    X.0P9a r0 = r0.c
                    X.C1039670d3K.LJIIJ(r0, r3, r2)
                    return
                L60:
                    r3 = r2
                    goto L41
                L62:
                    X.0d4W r0 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.util.List r0 = r0.getReplyComments()
                    boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
                    if (r0 != 0) goto La6
                    X.0d4W r0 = r4.a
                    com.ss.android.ugc.aweme.comment.model.Comment r0 = r0.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.util.List r1 = r0.getReplyComments()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r0 = 0
                    java.lang.Object r1 = r1.get(r0)
                    com.ss.android.ugc.aweme.comment.model.Comment r1 = (com.ss.android.ugc.aweme.comment.model.Comment) r1
                    if (r1 == 0) goto La6
                    com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r1.getRelationLabel()
                    if (r0 == 0) goto L9b
                    com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel r0 = r1.getRelationLabel()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.String r3 = r0.getUserId()
                L9b:
                    com.ss.android.ugc.aweme.profile.model.User r0 = r1.getUser()
                    if (r0 == 0) goto L52
                    java.lang.String r2 = r0.getSecUid()
                    goto L52
                La6:
                    r2 = r3
                    goto L52
                La8:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1039800d3X.LIZLLL(android.view.View):void");
            }
        };
        AbstractC1033910cu2 abstractC1033910cu22 = new AbstractC1033910cu2() { // from class: X.0d4a
            @Override // X.AbstractC1033910cu2
            public final void LIZLLL(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.a.d == null || NoDoubleClickUtils.isDoubleClick(view)) {
                    return;
                }
                this.a.o2(true);
            }
        };
        AbstractC1033910cu2 abstractC1033910cu23 = new AbstractC1033910cu2() { // from class: X.0d4Z
            @Override // X.AbstractC1033910cu2
            public final void LIZLLL(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (this.a.d == null || NoDoubleClickUtils.isDoubleClick(view)) {
                    return;
                }
                this.a.o2(false);
            }
        };
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k46);
        this.h = (SmartCircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.avatar);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.j = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1q);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v2o);
        this.f2833m = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1r);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1y);
        this.f2834t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ey4);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cyf);
        this.o = itemView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0701e3);
        this.w = C1037840d0N.LIZ(R.id.jyg, itemView, false);
        this.x = C1037840d0N.LIZ(R.id._4io_res_0x7f0ac607, itemView, false);
        this.A = C1037840d0N.LIZ(R.id.lif, itemView, false);
        this.B = C1037840d0N.LIZ(R.id.liu, itemView, false);
        this.M = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.eda);
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lal);
        this.f2830O = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1p);
        this.P = (RelationLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._25h_res_0x7f0abd02);
        this.Q = (RelationLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._254_res_0x7f0abd19);
        this.R = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1o);
        this.S = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ud1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osm);
        this.T = (DynamicLabelTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ed6);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v1g);
        this.U = textView;
        if (textView != null) {
            Intrinsics.checkNotNull(textView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DiggBuryViewDelegate diggBuryViewDelegate = new DiggBuryViewDelegate(context);
        this.L = diggBuryViewDelegate;
        Intrinsics.checkNotNull(diggBuryViewDelegate);
        DiggOldView diggOldView = diggBuryViewDelegate.c;
        if (diggOldView != null) {
            parent = diggOldView.getParent();
        } else {
            parent = null;
        }
        if (parent == null && (((diggNewView = diggBuryViewDelegate.d) == null || diggNewView.getParent() == null) && ((buryView = diggBuryViewDelegate.e) == null || buryView.getParent() == null))) {
            DiggOldView diggOldView2 = (DiggOldView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f6v);
            diggBuryViewDelegate.c = diggOldView2;
            if (diggOldView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggOldView2, diggBuryViewDelegate);
            }
            CommentHelper.LJIIIIZZ(diggBuryViewDelegate.c);
            diggBuryViewDelegate.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osm);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f5__res_0x7f0a2bc6);
            diggBuryViewDelegate.b = viewGroup;
            if (viewGroup != null) {
                viewGroup.setPadding(viewGroup.getPaddingStart(), 0, viewGroup.getPaddingEnd(), viewGroup.getPaddingBottom());
            }
            ViewGroup viewGroup2 = diggBuryViewDelegate.b;
            if (viewGroup2 != null) {
                layoutParams = viewGroup2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewGroup viewGroup3 = diggBuryViewDelegate.b;
            if (viewGroup3 != null) {
                diggNewView2 = (DiggNewView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.f6t);
            } else {
                diggNewView2 = null;
            }
            diggBuryViewDelegate.d = diggNewView2;
            if (diggNewView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(diggNewView2, diggBuryViewDelegate);
            }
            DiggNewView diggNewView3 = diggBuryViewDelegate.d;
            if (diggNewView3 != null) {
                diggNewView3.H1(false);
            }
            CommentHelper.LJIIIIZZ(diggBuryViewDelegate.d);
            ViewGroup viewGroup4 = diggBuryViewDelegate.b;
            BuryView buryView2 = viewGroup4 != null ? (BuryView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.cs9) : null;
            diggBuryViewDelegate.e = buryView2;
            if (buryView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buryView2, diggBuryViewDelegate);
            }
            BuryView buryView3 = diggBuryViewDelegate.e;
            if (buryView3 != null) {
                buryView3.H1(false);
            }
            CommentHelper.LJIIIIZZ(diggBuryViewDelegate.e);
        }
        DiggBuryViewDelegate diggBuryViewDelegate2 = this.L;
        Intrinsics.checkNotNull(diggBuryViewDelegate2);
        diggBuryViewDelegate2.getClass();
        diggBuryViewDelegate2.j = this;
        DiggBuryViewDelegate diggBuryViewDelegate3 = this.L;
        Intrinsics.checkNotNull(diggBuryViewDelegate3);
        CommentColorMode colorMode = m2();
        Intrinsics.checkNotNull(colorMode);
        diggBuryViewDelegate3.getClass();
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        diggBuryViewDelegate3.k = colorMode;
        DiggOldView diggOldView3 = diggBuryViewDelegate3.c;
        if (diggOldView3 != null) {
            diggOldView3.setColorMode(colorMode);
        }
        DiggNewView diggNewView4 = diggBuryViewDelegate3.d;
        if (diggNewView4 != null) {
            diggNewView4.setColorMode(colorMode);
        }
        BuryView buryView4 = diggBuryViewDelegate3.e;
        if (buryView4 != null) {
            buryView4.setColorMode(colorMode);
        }
        if (CommentPublishImageCmtExperiment.LIZJ()) {
            this.H0 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5h);
        } else if (CommentPublishImageCmtExperiment.LIZIZ()) {
            this.u1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhd);
            this.v1 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5s);
            this.x1 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u5t);
        }
        CommentTextView commentTextView = this.j;
        this.v = commentTextView != null ? commentTextView.getLineHeight() : 0;
        CommentTextView commentTextView2 = this.j;
        if (commentTextView2 != null) {
            commentTextView2.setLineSpacing(0.0f, 1.3f);
        }
        if (itemView.getContext() instanceof FragmentActivity) {
            Context context2 = itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.f = C1041280d5v.LIZIZ((FragmentActivity) context2);
        }
        if (this.h != null) {
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.BGInputReverse));
            SmartCircleImageView smartCircleImageView = this.h;
            Intrinsics.checkNotNull(smartCircleImageView);
            smartCircleImageView.setPlaceholderImage(colorDrawable);
            SmartCircleImageView smartCircleImageView2 = this.h;
            Intrinsics.checkNotNull(smartCircleImageView2);
            if (smartCircleImageView2.getHierarchy().getRoundingParams() != null) {
                SmartCircleImageView smartCircleImageView3 = this.h;
                Intrinsics.checkNotNull(smartCircleImageView3);
                RoundingParams roundingParams = smartCircleImageView3.getHierarchy().getRoundingParams();
                Intrinsics.checkNotNull(roundingParams);
                roundingParams.setBorderWidth(UnitUtils.dp2px(0.5d));
                SmartCircleImageView smartCircleImageView4 = this.h;
                Intrinsics.checkNotNull(smartCircleImageView4);
                RoundingParams roundingParams2 = smartCircleImageView4.getHierarchy().getRoundingParams();
                Intrinsics.checkNotNull(roundingParams2);
                SmartCircleImageView smartCircleImageView5 = this.h;
                Intrinsics.checkNotNull(smartCircleImageView5);
                roundingParams2.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartCircleImageView5.getContext(), R.color.const_lSecondary));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0100000_4(this, 181));
        RtlHelperKt.adjustRtlInList(this.j);
        RtlHelperKt.adjustRtlInList(this.f2833m);
        SmartCircleImageView smartCircleImageView6 = this.h;
        Intrinsics.checkNotNull(smartCircleImageView6);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(smartCircleImageView6, abstractC1033910cu22);
        TextView textView2 = this.i;
        Intrinsics.checkNotNull(textView2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView2, abstractC1033910cu23);
        CommentTextView commentTextView3 = this.j;
        Intrinsics.checkNotNull(commentTextView3);
        commentTextView3.setBreakStrategy(2);
        CommentTextView commentTextView4 = this.f2833m;
        Intrinsics.checkNotNull(commentTextView4);
        commentTextView4.setBreakStrategy(2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(itemView, new ViewOnTouchListenerC1040420d4X(this));
        CommentColorMode commentColorModeM2 = m2();
        Intrinsics.checkNotNull(commentColorModeM2);
        s1(commentColorModeM2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(itemView, new ViewOnClickListenerC2167908Uo(this));
        RelationLabelTextView relationLabelTextView = this.P;
        Intrinsics.checkNotNull(relationLabelTextView);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relationLabelTextView, abstractC1033910cu2);
        RelationLabelTextView relationLabelTextView2 = this.Q;
        Intrinsics.checkNotNull(relationLabelTextView2);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relationLabelTextView2, abstractC1033910cu2);
        TextView textView3 = this.S;
        if (textView3 != null) {
            Intrinsics.checkNotNull(textView3);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(textView3, new ViewOnTouchListenerC1362880lSd());
            TextView textView4 = this.S;
            Intrinsics.checkNotNull(textView4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS42S0100000_4(this, 182));
        }
        TextView textView5 = this.u;
        Intrinsics.checkNotNull(textView5);
        TextView textView6 = this.u;
        Intrinsics.checkNotNull(textView6);
        Context context3 = textView6.getContext();
        if (p2()) {
            i = R.color.__res_0x7f060187;
        } else if (isDarkMode()) {
            i = R.color.__res_0x7f060098;
        } else {
            i = R.color.__res_0x7f060192;
        }
        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, i));
        TextView textView7 = this.u;
        Intrinsics.checkNotNull(textView7);
        ViewGroup.LayoutParams layoutParams2 = textView7.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 6.0f);
        TextView textView8 = this.u;
        Intrinsics.checkNotNull(textView8);
        textView8.requestLayout();
        TextView textView9 = this.i;
        Intrinsics.checkNotNull(textView9);
        TextView textView10 = this.i;
        Intrinsics.checkNotNull(textView10);
        Context context4 = textView10.getContext();
        if (p2()) {
            i2 = R.color.__res_0x7f060198;
        } else if (isDarkMode()) {
            i2 = R.color.__res_0x7f060097;
        } else {
            i2 = R.color.TextReverse3;
        }
        textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, i2));
        Context context5 = itemView.getContext();
        Intrinsics.checkNotNull(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f2832Y = C1041300d5x.LIZ((FragmentActivity) context5);
    }

    public final void r2(CommentColorMode commentColorMode, Context context, Comment comment) {
        boolean z;
        if (context == null || comment == null || C1041280d5v.LJ(commentColorMode)) {
            return;
        }
        boolean z2 = false;
        if (comment.getLabelType() != 1 && comment.getLabelType() != 10) {
            z = true;
        } else {
            z = false;
        }
        if (comment.getReplyComments() != null) {
            Intrinsics.checkNotNull(comment.getReplyComments());
            if (!r0.isEmpty()) {
                List<Comment> replyComments = comment.getReplyComments();
                Intrinsics.checkNotNull(replyComments);
                if (replyComments.get(0).getLabelType() != 1) {
                    List<Comment> replyComments2 = comment.getReplyComments();
                    Intrinsics.checkNotNull(replyComments2);
                    if (replyComments2.get(0).getLabelType() != 10) {
                        z2 = true;
                    }
                }
            }
        }
        if (C1041280d5v.LJFF(commentColorMode)) {
            if (z) {
                TextView textView = this.M;
                Intrinsics.checkNotNull(textView);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView2 = this.M;
                Intrinsics.checkNotNull(textView2);
                textView2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080814));
            }
            if (z2) {
                TextView textView3 = this.f2830O;
                Intrinsics.checkNotNull(textView3);
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                TextView textView4 = this.f2830O;
                Intrinsics.checkNotNull(textView4);
                textView4.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080814));
                return;
            }
            return;
        }
        if (C1041280d5v.LIZLLL(commentColorMode)) {
            if (z) {
                TextView textView5 = this.M;
                Intrinsics.checkNotNull(textView5);
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView6 = this.M;
                Intrinsics.checkNotNull(textView6);
                textView6.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080813));
            }
            if (z2) {
                TextView textView7 = this.f2830O;
                Intrinsics.checkNotNull(textView7);
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                TextView textView8 = this.f2830O;
                Intrinsics.checkNotNull(textView8);
                textView8.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080813));
            }
        }
    }
}
