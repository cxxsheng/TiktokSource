package X;

import Y.AObjectS162S0100000_24;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.DetailTailServiceImpl;
import com.ss.android.ugc.aweme.comment.IDetailTailService;
import com.ss.android.ugc.aweme.comment.adapter.CommentExposedViewHolder$getDetailTailSpanParams$1;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.ExposedVHAudioComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CmtContentLineSpaceInElderModeExperiment;
import com.ss.android.ugc.aweme.comment.model.AudioCommentPlayStateModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.view.CommentTextView;
import com.ss.android.ugc.aweme.views.RelationLabelTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0d7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class ViewOnClickListenerC1042180d7N extends RecyclerView.ViewHolder implements InterfaceC1042800d8N, View.OnClickListener, C0YVM, View.OnAttachStateChangeListener {
    public final ExposedVHAudioComponent A;
    public final C644350P9a a;
    public final Context b;
    public ICommentItem c;
    public Comment d;
    public final CommentColorViewModel e;
    public View f;
    public SmartCircleImageView g;
    public TextView h;
    public CommentTextView i;
    public int j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f2838m;
    public String n;
    public Aweme o;
    public int p;
    public boolean q;
    public View r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f2839t;
    public ImageView u;
    public TextView v;
    public View w;
    public RelationLabelTextView x;
    public TextView y;
    public TextView z;

    @Override // X.InterfaceC1041550d6M
    public final void LLLL() {
    }

    @Override // X.InterfaceC1041550d6M
    public final void V() {
    }

    public int i2() {
        return 5;
    }

    public int j2() {
        return 14;
    }

    @Override // X.InterfaceC1041550d6M
    public final void t1(C1040310d4M c1040310d4M) {
    }

    public void v2() {
    }

    @Override // X.InterfaceC1041550d6M
    public final ICommentItem LLJJ() {
        return this.c;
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

    public int l2() {
        return UnitUtils.dp2px(18.0d);
    }

    public boolean u2() {
        if (this.i == null) {
            return true;
        }
        return false;
    }

    public final CommentColorMode h2() {
        CommentColorViewModel commentColorViewModel = this.e;
        if (commentColorViewModel == null) {
            return CommentColorMode.MODE_LIGHT;
        }
        return commentColorViewModel.Yk1();
    }

    @Override // X.InterfaceC1041550d6M
    public final void LJJIIJ() {
        Comment comment = this.d;
        if (comment == null) {
            return;
        }
        Intrinsics.checkNotNull(comment);
        boolean zIsUserDigged = comment.isUserDigged();
        Comment comment2 = this.d;
        Intrinsics.checkNotNull(comment2);
        w2(comment2.getDiggCount(), zIsUserDigged, false, C1037100czB.LIZLLL(this.d));
    }

    public final void q2() {
        if (this.d == null) {
            return;
        }
        C1053310dPK c1053310dPK = new C1053310dPK();
        c1053310dPK.LIZ = "click_outer_comment";
        C1039670d3K.LJIIIIZZ(this.a, this.d, new CommentMobParameters(c1053310dPK), this.itemView);
    }

    public final boolean r2() {
        if (TextUtils.equals(this.l, "general_search") && C433901fi.LIZ() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1041550d6M
    public final void LLLI() {
        int i;
        int i2;
        View view;
        Comment comment = this.d;
        if (comment == null) {
            return;
        }
        int i3 = 4;
        if (C1047160dFP.LIZ.isDuringPosting(comment)) {
            TextView textView = this.f2839t;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(4);
            View view2 = this.w;
            Intrinsics.checkNotNull(view2);
            view2.setVisibility(4);
            ImageView imageView = this.u;
            Intrinsics.checkNotNull(imageView);
            imageView.setVisibility(4);
        } else {
            TextView textView2 = this.s;
            if (textView2 != null) {
                Intrinsics.checkNotNull(textView2);
                textView2.setVisibility(8);
            }
            Comment comment2 = this.d;
            Intrinsics.checkNotNull(comment2);
            if (comment2.getAliasAweme() == null) {
                TextView textView3 = this.f2839t;
                Intrinsics.checkNotNull(textView3);
                Comment comment3 = this.d;
                Intrinsics.checkNotNull(comment3);
                if (comment3.getDiggCount() != 0 && this.q) {
                    i = 0;
                } else {
                    i = 4;
                }
                textView3.setVisibility(i);
                View view3 = this.w;
                Intrinsics.checkNotNull(view3);
                if (this.q) {
                    i2 = 0;
                } else {
                    i2 = 4;
                }
                view3.setVisibility(i2);
                ImageView imageView2 = this.u;
                Intrinsics.checkNotNull(imageView2);
                if (this.q) {
                    i3 = 0;
                }
                imageView2.setVisibility(i3);
            } else {
                TextView textView4 = this.f2839t;
                Intrinsics.checkNotNull(textView4);
                textView4.setVisibility(4);
                View view4 = this.w;
                Intrinsics.checkNotNull(view4);
                view4.setVisibility(4);
                ImageView imageView3 = this.u;
                Intrinsics.checkNotNull(imageView3);
                imageView3.setVisibility(4);
            }
        }
        C1047160dFP.LJIIIZ(this.d, this.y);
        x2();
        if (r2() && (view = this.w) != null) {
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x2() {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1042180d7N.x2():void");
    }

    @Override // X.C0YVM
    public final void C1(boolean z) {
        this.q = z;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAuthorId(String str) {
        this.n = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAweme(Aweme aweme) {
        this.o = aweme;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setAwemeId(String str) {
        this.f2838m = str;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPageType(int i) {
        this.p = i;
    }

    @Override // X.InterfaceC1041550d6M
    public final void setPreviousPage(String str) {
        this.k = str;
    }

    @Override // X.C0YVM
    public final void A1(CommentRoot<?> commentRoot) {
        this.A.LJIIIIZZ = commentRoot;
    }

    @Override // X.C0YVM
    public final void E1(InterfaceC1052840dOZ interfaceC1052840dOZ) {
        this.A.LJIIIZ = interfaceC1052840dOZ;
    }

    public int o2(int i) {
        return i - UnitUtils.dp2px(116.0d);
    }

    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ExposedVHAudioComponent exposedVHAudioComponent = this.A;
        Comment comment = exposedVHAudioComponent.LJI;
        if (comment != null) {
            exposedVHAudioComponent.LIZ(comment);
        }
    }

    public void s2(View view) {
        CommentTextView commentTextView;
        if (view != null) {
            commentTextView = (CommentTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        } else {
            commentTextView = null;
        }
        this.i = commentTextView;
    }

    @Override // X.InterfaceC1041550d6M
    public final void d1(String str) {
        String str2;
        this.l = str;
        ExposedVHAudioComponent exposedVHAudioComponent = this.A;
        exposedVHAudioComponent.LJII = str;
        if (TextUtils.equals(str, "cmt_inflow_tagfeed")) {
            str2 = "exposed_comment_zero";
        } else {
            str2 = "";
        }
        exposedVHAudioComponent.LJIIJ = str2;
    }

    public final CharSequence m2(long j) {
        String displayCount = CommentDisplayHelper.getDisplayCount(Long.valueOf(j));
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() && StringsKt__StringsKt.contains$default((CharSequence) displayCount, (CharSequence) "w", false, 2, (Object) null)) {
            return StringsKt__StringsJVMKt.replace$default(displayCount, "w", "万", false, 4, (Object) null);
        }
        return displayCount;
    }

    public void z2(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 8.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // X.InterfaceC1041550d6M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D0(com.ss.android.ugc.aweme.comment.api.ICommentItem r5) throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            r3 = 0
            r4.LLILZIL(r5, r3)
            int r1 = r4.p
            r0 = 9
            r2 = 0
            if (r1 != r0) goto L1a
            X.0dLy r0 = com.ss.android.ugc.aweme.comment.services.CommentDependService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentDependService r0 = com.ss.android.ugc.aweme.services.CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(r2)
            boolean r0 = r0.isSearchMixViewHolder()
            if (r0 != 0) goto L2a
        L1a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentExposedVHLabelStyleFixSettings.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.experiment.CommentExposedVHLabelStyleFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2b
        L2a:
            r2 = 1
        L2b:
            com.ss.android.ugc.aweme.views.RelationLabelTextView r1 = r4.x
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 2131247599(0x7f0841ef, float:1.8111735E38)
            r1.setBackgroundResource(r0)
            r4.t2(r2)
            if (r2 == 0) goto L43
            android.widget.TextView r0 = r4.h
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.requestLayout()
        L43:
            boolean r0 = r5 instanceof X.InterfaceC1040120d43
            if (r0 == 0) goto L64
            X.0d43 r5 = (X.InterfaceC1040120d43) r5
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r5.getComment()
            if (r0 == 0) goto L53
            java.lang.String r3 = r0.getAwemeId()
        L53:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r5.getComment()
            if (r1 == 0) goto L64
            java.lang.String r0 = r4.f2838m
            r1.setAwemeId(r0)
        L64:
            android.view.View r1 = r4.itemView
            X.0YCL r0 = new X.0YCL
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1042180d7N.D0(com.ss.android.ugc.aweme.comment.api.ICommentItem):void");
    }

    public void onViewDetachedFromWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Context context = this.b;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLJJIJIL(fragmentActivity, new AudioCommentPlayStateModel(1, null, null));
        }
        ExposedVHAudioComponent exposedVHAudioComponent = this.A;
        Comment comment = exposedVHAudioComponent.LJI;
        if (comment != null && comment.getCommentAudio() != null) {
            CommentAudioView commentAudioView = exposedVHAudioComponent.LIZLLL;
            if (commentAudioView != null) {
                commentAudioView.LIZLLL();
            }
            exposedVHAudioComponent.LJ = "";
            exposedVHAudioComponent.LJFF = null;
            C14J8 c14j8LIZLLL = exposedVHAudioComponent.LIZLLL();
            c14j8LIZLLL.LIZIZ();
            c14j8LIZLLL.c.release();
            c14j8LIZLLL.e = null;
            Context context2 = exposedVHAudioComponent.LIZ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C1050390dKc c1050390dKcLIZ = C1063240dfL.LIZ((FragmentActivity) context2);
            AObjectS162S0100000_24 observer = exposedVHAudioComponent.LJIIZILJ;
            c1050390dKcLIZ.getClass();
            Intrinsics.checkNotNullParameter(observer, "observer");
            c1050390dKcLIZ.k.removeObserver(observer);
        }
    }

    public final void p2(boolean z) {
        LinkedHashMap linkedHashMap;
        List<InterfaceC1039680d3L> listLIZ;
        User user;
        DcmInfo dcmInfo;
        Comment comment = this.d;
        Intrinsics.checkNotNull(comment);
        User user2 = comment.getUser();
        if (user2 != null && !TextUtils.isEmpty(user2.getUid())) {
            if (TextUtils.equals(this.l, "general_search")) {
                linkedHashMap = new LinkedHashMap();
                EventTrackingUtils.mergeBtmReportParams(linkedHashMap, SearchBtmProvider.INSTANCE.getCardExposedCommentAvatarBtm(this.o), this.f);
                Aweme aweme = this.o;
                if (aweme != null) {
                    dcmInfo = aweme.getDcmInfo();
                } else {
                    dcmInfo = null;
                }
                EventTrackingUtils.mergeSearchParamsFromDcm(linkedHashMap, dcmInfo, Boolean.TRUE);
            } else {
                linkedHashMap = null;
            }
            C644350P9a c644350P9a = this.a;
            Comment comment2 = this.d;
            if (c644350P9a != null && (listLIZ = c644350P9a.LIZ(InterfaceC1039680d3L.class)) != null && !listLIZ.isEmpty()) {
                while (true) {
                    boolean z2 = false;
                    for (InterfaceC1039680d3L interfaceC1039680d3L : listLIZ) {
                        if (!z2) {
                            if (comment2 != null) {
                                user = comment2.getUser();
                            } else {
                                user = null;
                            }
                            if (interfaceC1039680d3L.LJIIJJI(user, comment2, linkedHashMap)) {
                            }
                        }
                        z2 = true;
                    }
                    return;
                }
            }
        }
    }

    public void t2(boolean z) {
        CommentTextView commentTextView;
        if (z) {
            CommentTextView commentTextView2 = this.i;
            if (commentTextView2 != null) {
                commentTextView2.setTextSize(j2());
            }
            CommentTextView commentTextView3 = this.i;
            if (commentTextView3 != null) {
                commentTextView3.setLineSpacing(UIUtils.dip2Px(this.itemView.getContext(), 1.2f), 1.0f);
            }
            z2(this.i);
        }
        Lazy lazy = CmtContentLineSpaceInElderModeExperiment.LIZ;
        if (((Number) lazy.getValue()).floatValue() != 0.0f && LargeFontModeService.LIZ().isElderModeEnable() && (commentTextView = this.i) != null) {
            commentTextView.setLineSpacing(0.0f, ((Number) lazy.getValue()).floatValue());
        }
    }

    @Override // X.InterfaceC1042800d8N
    public final void s1(CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Context context = this.itemView.getContext();
        if (context != null && !C1041280d5v.LJ(mode)) {
            if (C1041280d5v.LJFF(mode)) {
                TextView textView = this.h;
                Intrinsics.checkNotNull(textView);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                CommentTextView commentTextView = this.i;
                if (commentTextView != null) {
                    commentTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
                }
                RelationLabelTextView relationLabelTextView = this.x;
                if (relationLabelTextView != null) {
                    relationLabelTextView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080814));
                }
                RelationLabelTextView relationLabelTextView2 = this.x;
                Intrinsics.checkNotNull(relationLabelTextView2);
                relationLabelTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                if (this.g != null) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
                    SmartCircleImageView smartCircleImageView = this.g;
                    Intrinsics.checkNotNull(smartCircleImageView);
                    smartCircleImageView.setPlaceholderImage(colorDrawable);
                }
            } else if (C1041280d5v.LIZLLL(mode)) {
                TextView textView2 = this.h;
                Intrinsics.checkNotNull(textView2);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                CommentTextView commentTextView2 = this.i;
                if (commentTextView2 != null) {
                    commentTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060095));
                }
                RelationLabelTextView relationLabelTextView3 = this.x;
                if (relationLabelTextView3 != null) {
                    relationLabelTextView3.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f080813));
                }
                RelationLabelTextView relationLabelTextView4 = this.x;
                Intrinsics.checkNotNull(relationLabelTextView4);
                relationLabelTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                if (this.g != null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    colorDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060080));
                    SmartCircleImageView smartCircleImageView2 = this.g;
                    Intrinsics.checkNotNull(smartCircleImageView2);
                    smartCircleImageView2.setPlaceholderImage(colorDrawable2);
                }
            }
            A2(this.h, mode);
        }
        Context context2 = this.itemView.getContext();
        Comment comment = this.d;
        if (context2 != null && comment != null && comment.getLabelType() != 1 && comment.getLabelType() != 10) {
            C1037100czB.LJ(this.v, mode);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        String string;
        int i2;
        ViewEventTracker.onViewClick(view);
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getId() == R.id.oa8 && !C1047160dFP.LIZ.isDuringPosting(this.d)) {
            Comment comment = this.d;
            Intrinsics.checkNotNull(comment);
            if (comment.getCid() != null) {
                View view2 = this.w;
                Intrinsics.checkNotNull(view2);
                if (view2.getVisibility() == 0) {
                    if (DiggNotCheckLoginExperiment.LJ()) {
                        String string2 = view.getContext().getString(R.string.__res_0x7f115099);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                        String str = this.l;
                        Intrinsics.checkNotNull(str);
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string2);
                        c0vss.LIZ.putString("group_id", this.f2838m);
                        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(this.f2838m));
                        AccountProxyService.showLogin(currentActivity, str, "like_comment", c0vss.LIZ);
                        return;
                    }
                    Comment comment2 = this.d;
                    if (comment2 != null && this.a != null) {
                        if (C1038150d0s.LIZ(comment2)) {
                            Comment comment3 = this.d;
                            Intrinsics.checkNotNull(comment3);
                            boolean z = !comment3.isUserDigged();
                            Comment comment4 = this.d;
                            Intrinsics.checkNotNull(comment4);
                            int diggCount = comment4.getDiggCount();
                            if (z) {
                                i = 1;
                            } else {
                                i = -1;
                            }
                            int i3 = diggCount + i;
                            if (TextUtils.equals(this.n, AccountProxyService.userService().getCurUserId()) && !TextUtils.equals(this.n, C1044620dBJ.LJIIIIZZ(this.d))) {
                                if (z) {
                                    C1062810dee.LIZLLL(this.d, this.l, this.f2838m, this.n);
                                    string = this.itemView.getContext().getString(R.string.__res_0x7f110916, m2(i3));
                                }
                                string = this.itemView.getContext().getString(R.string.__res_0x7f110918, m2(i3));
                            } else if (z) {
                                string = this.itemView.getContext().getString(R.string.__res_0x7f110916, m2(i3));
                            } else {
                                string = this.itemView.getContext().getString(R.string.__res_0x7f110918, m2(i3));
                            }
                            Intrinsics.checkNotNull(string);
                            View view3 = this.w;
                            if (view3 != null) {
                                view3.setContentDescription(string);
                            }
                            ImageView imageView = this.u;
                            if (imageView != null) {
                                imageView.setContentDescription(string);
                            }
                            if (C1897240zMV.LIZ()) {
                                view.setImportantForAccessibility(1);
                                Context context = view.getContext();
                                if (z) {
                                    i2 = R.string.__res_0x7f110dc8;
                                } else {
                                    i2 = R.string.__res_0x7f110dca;
                                }
                                String string3 = context.getString(i2);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                                accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
                                accessibilityEventObtain.setClassName(view.getClass().getName());
                                accessibilityEventObtain.setSource(view);
                                accessibilityEventObtain.getText().add(string3);
                                view.getParent().requestSendAccessibilityEvent(view, accessibilityEventObtain);
                            }
                            w2(i3, z, true, C1037100czB.LIZLLL(this.d));
                        }
                        C1039670d3K.LJFF(this.a, this.d, getAdapterPosition(), false, null);
                    }
                }
            }
        }
    }

    public void A2(TextView textView, CommentColorMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        C1043930dAC.LJ(textView, mode);
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a2  */
    @Override // X.InterfaceC1041550d6M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLILZIL(com.ss.android.ugc.aweme.comment.api.ICommentItem r12, android.graphics.Rect r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1042180d7N.LLILZIL(com.ss.android.ugc.aweme.comment.api.ICommentItem, android.graphics.Rect):void");
    }

    public List k2(int i, int i2, Comment comment) {
        Emoji emoji;
        List<CommentImageStruct> imageList;
        IDetailTailService iDetailTailServiceLIZJ = DetailTailServiceImpl.LIZJ();
        Context context = this.b;
        C1071070dry c1071070dry = null;
        if (comment != null) {
            emoji = comment.getEmoji();
            imageList = comment.getImageList();
        } else {
            emoji = null;
            imageList = null;
        }
        boolean zLJJJJIZL = C1044620dBJ.LJJJJIZL(comment);
        String str = this.l;
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
        if (Intrinsics.areEqual(str, "general_search") && C860140Xhx.LIZ()) {
            c1071070dry = new C1071070dry();
            c1071070dry.LIZ = R.color.__res_0x7f0601f2;
            c1071070dry.LIZJ = R.drawable.__res_0x7f08085a;
        }
        return iDetailTailServiceLIZJ.LIZ(new C1071060drx(context, emoji, (List) imageList, zLJJJJIZL, false, i, i2, str, commentColorMode, c1071070dry, false, (Function0) new CommentExposedViewHolder$getDetailTailSpanParams$1(this), 5120));
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.Unit] */
    public final void w2(int i, boolean z, boolean z2, boolean z3) {
        View view;
        final ImageView imageView;
        int i2;
        int i3 = 0;
        if (this.z != null) {
            if (z3) {
                TextUtils.equals(this.n, C1044620dBJ.LJIIIIZZ(this.d));
            }
            TextView textView = this.z;
            Intrinsics.checkNotNull(textView);
            if (z3) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            String strLIZIZ = C1037100czB.LIZIZ(this.d);
            if (!TextUtils.isEmpty(strLIZIZ)) {
                TextView textView2 = this.z;
                Intrinsics.checkNotNull(textView2);
                textView2.setText(strLIZIZ);
            }
            C1037100czB.LJ(this.z, h2());
        }
        if (z2 && (imageView = this.u) != null) {
            imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                }
            }).start();
        }
        TextView textView3 = this.f2839t;
        Intrinsics.checkNotNull(textView3);
        textView3.setText(m2(i));
        TextView textView4 = this.f2839t;
        Intrinsics.checkNotNull(textView4);
        if (i == 0 || !this.q) {
            i3 = 4;
        }
        textView4.setVisibility(i3);
        if (z) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                TextView textView5 = this.f2839t;
                Intrinsics.checkNotNull(textView5);
                TextView textView6 = this.f2839t;
                Intrinsics.checkNotNull(textView6);
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView6.getContext(), R.color.__res_0x7f060156));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } else {
            TextView textView7 = this.f2839t;
            Intrinsics.checkNotNull(textView7);
            TextView textView8 = this.f2839t;
            Intrinsics.checkNotNull(textView8);
            textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView8.getContext(), R.color.__res_0x7f060198));
        }
        CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT_OR_DARK;
        ImageView imageView2 = this.u;
        Intrinsics.checkNotNull(imageView2);
        imageView2.setSelected(z);
        ImageView imageView3 = this.u;
        Intrinsics.checkNotNull(imageView3);
        ImageView imageView4 = this.u;
        Intrinsics.checkNotNull(imageView4);
        Context context = imageView4.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView3.setImageDrawable(C1037620d01.LIZIZ(z, commentColorMode, context));
        int iL2 = l2();
        ImageView imageView5 = this.u;
        if (imageView5 != null) {
            Intrinsics.checkNotNull(imageView5);
            if (imageView5.getLayoutParams() != null) {
                ImageView imageView6 = this.u;
                Intrinsics.checkNotNull(imageView6);
                imageView6.getLayoutParams().width = iL2;
                ImageView imageView7 = this.u;
                Intrinsics.checkNotNull(imageView7);
                imageView7.getLayoutParams().height = iL2;
                ImageView imageView8 = this.u;
                Intrinsics.checkNotNull(imageView8);
                imageView8.requestLayout();
            }
        }
        if (r2() && (view = this.w) != null) {
            Intrinsics.checkNotNull(view);
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:43:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ViewOnClickListenerC1042180d7N(android.view.ViewGroup r10, int r11, java.lang.String r12, X.C644350P9a r13) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1042180d7N.<init>(android.view.ViewGroup, int, java.lang.String, X.0P9a):void");
    }
}
