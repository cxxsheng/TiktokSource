package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS162S0100000_24;
import Y.AObjectS175S0100000_38;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ImLightInteractionButtonEnhanceExperiment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.interaction.interact.FollowAndMessageBlock;
import com.ss.android.ugc.aweme.interaction.profilevisitor.api.bean.ProfileVisitorStruct;
import com.ss.android.ugc.aweme.interaction.profilevisitor.experiment.VisitorLightInteractionIconEnableSettings;
import com.ss.android.ugc.aweme.interaction.profilevisitor.widget.ProfileVisitorFollowButton;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.relation.view.RelationUserNameBlock;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19436010uB extends RecyclerView.ViewHolder {
    public final LifecycleOwner a;
    public final View b;
    public final String c;
    public final AvatarImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ProfileVisitorFollowButton h;
    public final FrameLayout i;
    public final View j;
    public final View k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f3961m;
    public final DmtTextView n;
    public final C19442610vF o;
    public final RelationUserNameBlock p;
    public ProfileVisitorStruct q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1861020yQ5 f3962t;
    public String u;
    public final InterfaceC1082820eAv v;
    public Set<String> w;
    public final boolean x;

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    public static void l2() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    public final void k2() {
        User user;
        ProfileVisitorStruct profileVisitorStruct = this.q;
        if (profileVisitorStruct != null && (user = profileVisitorStruct.getUser()) != null) {
            AnonymousClass1164.LIZIZ.LJIJI().LJIJ(new C10X0(user, j2(user), "profile_visitor_list"));
        }
    }

    public final void p2(boolean z) {
        if (!z) {
            if (this.r) {
                this.j.setVisibility(8);
                View mRoot = this.k;
                Intrinsics.checkNotNullExpressionValue(mRoot, "mRoot");
                mRoot.setBackground(ContextCompat.getDrawable(mRoot.getContext(), R.drawable.__res_0x7f085180));
                this.r = false;
                return;
            }
            return;
        }
        this.j.setVisibility(0);
        View mRoot2 = this.k;
        Intrinsics.checkNotNullExpressionValue(mRoot2, "mRoot");
        mRoot2.setBackground(ContextCompat.getDrawable(mRoot2.getContext(), R.drawable.__res_0x7f085182));
    }

    public final void i2(User user) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String strJ2 = j2(user);
        if (strJ2.length() == 0) {
            this.f.setVisibility(8);
            return;
        }
        TextView textView = this.f;
        textView.setVisibility(0);
        textView.setText(strJ2);
        AnonymousClass1164 anonymousClass1164 = AnonymousClass1164.LIZIZ;
        String strLIZIZ = anonymousClass1164.LJIIIZ().LIZIZ(user, "profile_visitor");
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = anonymousClass1164.LJIJI().LJII();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.f.getContext(), R.color.__res_0x7f060198);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String j2(com.ss.android.ugc.aweme.profile.model.User r6) {
        /*
            r5 = this;
            X.10n2 r0 = X.C19391710n2.LIZIZ
            java.lang.String r2 = r0.LJJIIJ(r6)
            com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct r0 = r6.getFollowingListSecondaryInfoStruct()
            if (r0 == 0) goto L76
            int r3 = r0.getInformationPriority()
        L10:
            com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct r0 = r6.getFollowingListSecondaryInfoStruct()
            if (r0 == 0) goto L1c
            java.lang.String r4 = r0.getSecondaryText()
            if (r4 != 0) goto L1e
        L1c:
            java.lang.String r4 = ""
        L1e:
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0i3n r1 = r0.LJIIIZ()
            java.lang.String r0 = "profile_visitor"
            java.lang.String r1 = r1.LIZIZ(r6, r0)
            if (r1 == 0) goto L49
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L49
            r2 = r1
        L33:
            java.lang.String r0 = r6.getNewAwemeHtsGreetInfo()
            if (r0 == 0) goto L48
            int r0 = r0.length()
            if (r0 == 0) goto L48
            java.lang.String r2 = r6.getNewAwemeHtsGreetInfo()
            java.lang.String r0 = "getNewAwemeHtsGreetInfo(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L48:
            return r2
        L49:
            android.widget.ImageView r1 = r5.l
            java.lang.String r0 = "mActiveStatusDot"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L59
            java.lang.String r2 = r5.u
            goto L33
        L59:
            boolean r0 = X.C19315810an.LIZJ(r6)
            r1 = 6
            if (r0 == 0) goto L6c
            r0 = 2
            if (r3 == r0) goto L69
            r0 = 3
            if (r3 == r0) goto L69
            if (r3 == r1) goto L74
            goto L33
        L69:
            java.lang.String r2 = r5.u
            goto L33
        L6c:
            boolean r0 = X.C19315810an.LIZLLL(r6)
            if (r0 == 0) goto L33
            if (r3 != r1) goto L33
        L74:
            r2 = r4
            goto L33
        L76:
            r3 = -1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19436010uB.j2(com.ss.android.ugc.aweme.profile.model.User):java.lang.String");
    }

    public final void m2(String str, C845903Cc c845903Cc) {
        ProfileVisitorStruct profileVisitorStruct;
        User user;
        if (c845903Cc == null || (profileVisitorStruct = this.q) == null || (user = profileVisitorStruct.getUser()) == null || !Intrinsics.areEqual(user.getUid(), c845903Cc.LIZ)) {
            return;
        }
        if (Intrinsics.areEqual(str, "not_see_daily")) {
            C192188100p.LIZIZ(user, 2, c845903Cc.LIZIZ);
        } else if (Intrinsics.areEqual(str, "not_show_daily")) {
            C192188100p.LIZIZ(user, 1, c845903Cc.LIZIZ);
        } else {
            return;
        }
        if (!Intrinsics.areEqual(this.f.getText(), j2(user))) {
            k2();
        }
        ProfileVisitorStruct profileVisitorStruct2 = this.q;
        if (profileVisitorStruct2 != null) {
            h2(profileVisitorStruct2, this.s);
        }
    }

    public final void o2(User user, String str) {
        ProfileVisitorStruct profileVisitorStruct;
        User user2;
        if (user == null || (profileVisitorStruct = this.q) == null || (user2 = profileVisitorStruct.getUser()) == null || !Intrinsics.areEqual(user2.getUid(), user.getUid())) {
            return;
        }
        if (Intrinsics.areEqual(str, "user_not_see")) {
            user2.userNotSee = user.userNotSee;
        } else if (Intrinsics.areEqual(str, "user_not_show")) {
            user2.userNotShow = user.userNotShow;
        } else {
            return;
        }
        if (!Intrinsics.areEqual(this.f.getText(), j2(user2))) {
            k2();
        }
        ProfileVisitorStruct profileVisitorStruct2 = this.q;
        if (profileVisitorStruct2 != null) {
            h2(profileVisitorStruct2, this.s);
        }
    }

    public final void q2(int i, User user) {
        boolean z;
        if (user == null) {
            return;
        }
        if (i < 0) {
            i = user.getFollowStatus();
        }
        if (this.x || (i == 2 && !RelationService.INSTANCE.lightInteractionService().LIZIZ(user.getSecUid()))) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.i.setVisibility(8);
            this.n.setVisibility(8);
            return;
        }
        String newAwemeHtsGreetInfo = user.getNewAwemeHtsGreetInfo();
        if (newAwemeHtsGreetInfo != null && newAwemeHtsGreetInfo.length() != 0) {
            this.i.setVisibility(4);
            this.n.setVisibility(0);
        } else {
            this.i.setVisibility(0);
            this.n.setVisibility(8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    public final void h2(ProfileVisitorStruct visitor, int i) {
        boolean zIsNewVisitor;
        String uid;
        Integer numValueOf;
        CharSequence text;
        User user;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        User user2;
        InterfaceC1082820eAv interfaceC1082820eAv;
        FollowAndMessageBlock followAndMessageBlock;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        this.q = visitor;
        this.s = i;
        this.r = true;
        this.e.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.f3962t;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        User user3 = visitor.getUser();
        String string = null;
        if (user3 != null) {
            FrescoHelper.LJIIJJI(user3.getAvatarLarger(), this.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS37S0200000_24(user3, this, 57));
            this.p.LIZ(user3);
            i2(user3);
            if (IMProxy.get().getExperimentService().LJJIJIIJI()) {
                C19442610vF c19442610vF = this.o;
                if ((c19442610vF instanceof FollowAndMessageBlock) && (followAndMessageBlock = (FollowAndMessageBlock) c19442610vF) != null) {
                    followAndMessageBlock.LIZIZ(null, this.c, true, "profile_visitor");
                }
            }
            C19442610vF c19442610vF2 = this.o;
            if (c19442610vF2 != null) {
                c19442610vF2.LJ(user3);
            }
            String strLIZJ = C1754620veT.LIZJ(user3.getUid());
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.y_m);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (this.f3962t == null) {
                    this.f3962t = C20553215Nv.LIZIZ.LJIILLIIL();
                }
                StreakUIConfigParams.Companion.getClass();
                C1849310y7C c1849310y7C = new C1849310y7C();
                c1849310y7C.LIZ.setIconWidth(14);
                c1849310y7C.LIZ.setIconHeight(18);
                c1849310y7C.LIZ.setIcon2TextMargin(2);
                c1849310y7C.LIZ.setTextSizeDp(14);
                C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, strLIZJ, "profile_visit", false, c1849310y7C.LIZ, 32);
                TextView textView = this.e;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.f3962t;
                if (interfaceC1861020yQ52 != null) {
                    interfaceC1861020yQ52.setViewVisibility(0);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                InterfaceC1861020yQ5 interfaceC1861020yQ53 = this.f3962t;
                if (interfaceC1861020yQ53 != null) {
                    interfaceC1861020yQ53.LIZ(c15ny);
                }
            }
            q2(-1, user3);
        }
        this.j.setBackground(SkinResourceManager.INSTANCE.getDotBackground(this.b.getContext(), R.drawable.__res_0x7f085181));
        ProfileVisitorStruct profileVisitorStruct = this.q;
        if (profileVisitorStruct != null) {
            zIsNewVisitor = profileVisitorStruct.isNewVisitor();
        } else {
            zIsNewVisitor = false;
        }
        p2(zIsNewVisitor);
        if (ImLightInteractionButtonEnhanceExperiment.LIZ() && (user2 = visitor.getUser()) != null && (interfaceC1082820eAv = this.v) != null) {
            interfaceC1082820eAv.LIZIZ(user2.getSecUid(), 0, new InterfaceC781030Ude() { // from class: X.10uC
                @Override // X.InterfaceC781030Ude
                public final void LIZ(Pair<Boolean, String> pair) throws Resources.NotFoundException {
                    FollowAndMessageBlock followAndMessageBlock2;
                    User user4;
                    C19436010uB c19436010uB = this.LIZ;
                    String second = pair.getSecond();
                    if (second == null) {
                        second = "";
                    }
                    c19436010uB.u = second;
                    ProfileVisitorStruct profileVisitorStruct2 = this.LIZ.q;
                    if (profileVisitorStruct2 != null && (user4 = profileVisitorStruct2.getUser()) != null) {
                        this.LIZ.i2(user4);
                    }
                    C19442610vF c19442610vF3 = this.LIZ.o;
                    if ((c19442610vF3 instanceof FollowAndMessageBlock) && (followAndMessageBlock2 = (FollowAndMessageBlock) c19442610vF3) != null) {
                        followAndMessageBlock2.LIZ(pair.getFirst().booleanValue());
                    }
                }
            });
        }
        ImageView imageView = this.l;
        if (imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
            layoutParams2.width = UnitUtils.dp2px(22.0d);
        }
        ImageView imageView2 = this.l;
        if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
            layoutParams.height = UnitUtils.dp2px(22.0d);
        }
        User user4 = visitor.getUser();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ProfileVisitorStruct profileVisitorStruct2 = this.q;
        if (profileVisitorStruct2 != null && (user = profileVisitorStruct2.getUser()) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (user4 != null) {
            numValueOf = Integer.valueOf(user4.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        TextView textView2 = this.g;
        if (textView2 != null && (text = textView2.getText()) != null) {
            string = text.toString();
        }
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, string);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_visitor_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.interaction.profilevisitor.adapter.ProfileVisitorItemHolder", "com.ss.android.ugc.aweme.interaction.profilevisitor.adapter.ProfileVisitorItemHolder", "mobVisitorCellShow", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19436010uB(View view, LifecycleOwner owner, String mPreviousPage) {
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ;
        C19442610vF c19442610vF;
        IImUserActiveService userActiveStatusService;
        super(view);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        this.a = owner;
        this.b = view;
        this.c = mPreviousPage;
        AvatarImageView mAvatar = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_avatar);
        this.d = mAvatar;
        TextView mUserName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3i7_res_0x7f0abfc9);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dfx);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_description);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yep);
        ProfileVisitorFollowButton profileVisitorFollowButton = (ProfileVisitorFollowButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbq);
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.abService().LJJIII()) {
            Intrinsics.checkNotNull(profileVisitorFollowButton);
            ViewExKt.updateLayout(profileVisitorFollowButton, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -100);
        }
        profileVisitorFollowButton.setShowFollowBackState(relationService.abService().LJIIIZ());
        this.h = profileVisitorFollowButton;
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0xq_res_0x7f0aaf34);
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_layout);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vl);
        this.l = imageView;
        FrameLayout avatarContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar_container);
        this.f3961m = avatarContainer;
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j8f);
        if (relationService.abService().LJJIII()) {
            Intrinsics.checkNotNull(dmtTextView);
            ViewExKt.updateLayout(dmtTextView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), -100);
        }
        this.n = dmtTextView;
        this.r = true;
        this.s = -1;
        this.u = "";
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (userActiveStatusService = iIMServiceCreateIIMServicebyMonsterPlugin.getUserActiveStatusService()) != null) {
            activeStatusViewHolderHolderLJ = userActiveStatusService.LJ(imageView, UserActiveFetchScene.VISITOR_LIST, this.itemView.getContext());
        } else {
            activeStatusViewHolderHolderLJ = null;
        }
        this.v = activeStatusViewHolderHolderLJ;
        InterfaceC19443410vN interfaceC19443410vN = new InterfaceC19443410vN() { // from class: X.10u9
            @Override // X.InterfaceC19443410vN
            public final void onFollowFail(Exception exc) {
            }

            @Override // X.InterfaceC19443410vN
            public final void onFollowSuccess(FollowStatus followStatus) {
                C19436010uB c19436010uB = this.LIZ;
                c19436010uB.getClass();
                String accessibilityHintWhenFollow = RelationService.INSTANCE.getAccessibilityHintWhenFollow(followStatus);
                ProfileVisitorFollowButton mFollowBtn = c19436010uB.h;
                Intrinsics.checkNotNullExpressionValue(mFollowBtn, "mFollowBtn");
                C394900FTp.LIZ(mFollowBtn, accessibilityHintWhenFollow);
            }
        };
        boolean zLJJIII = relationService.abService().LJJIII();
        this.x = zLJJIII;
        C19321610bj c19321610bj = new C19321610bj() { // from class: X.10uA
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 33;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                if (Intrinsics.areEqual(this.LIZ.c, "personal_homepage")) {
                    return 31;
                }
                return 23;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) {
                String str;
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(user, "user");
                if (i == 0) {
                    if (user.getFollowStatus() == 2) {
                        str = "be_followed";
                    } else {
                        str = "unfollow";
                    }
                    str2 = "follow_cancel";
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str = "mutual";
                    } else {
                        str = "single";
                    }
                    str2 = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str2);
                followUserEvent.LIZJ = "profile_visitor_list";
                followUserEvent.LJJJJZI = this.LIZ.c;
                followUserEvent.LJJZ = str;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJJLI = "follow_button";
                if (Intrinsics.areEqual(this.LIZ.c, "message")) {
                    str3 = "profile_visitor";
                } else {
                    str3 = "";
                }
                followUserEvent.LJZI = str3;
                followUserEvent.post();
            }
        };
        if (!zLJJIII && relationService.lightInteractionService().LIZIZ("")) {
            c19442610vF = null;
        } else if (IMProxy.get().getExperimentService().LJJIJIIJI()) {
            FollowAndMessageBlock followAndMessageBlock = new FollowAndMessageBlock(profileVisitorFollowButton, c19321610bj);
            followAndMessageBlock.y = mAvatar;
            followAndMessageBlock.D = "profile_visitor_list";
            followAndMessageBlock.LJIJJ("profile_visitor");
            followAndMessageBlock.f10948J = ((Boolean) VisitorLightInteractionIconEnableSettings.LIZ.getValue()).booleanValue();
            c19442610vF = followAndMessageBlock;
        } else {
            c19442610vF = new C19442610vF((InterfaceC1382030lxW) profileVisitorFollowButton, (InterfaceC19442910vI) c19321610bj, false);
        }
        this.o = c19442610vF;
        if (c19442610vF != null) {
            c19442610vF.e = new InterfaceC19443510vO() { // from class: X.10uD
                @Override // X.InterfaceC19443510vO
                public final void LIZ(FollowStatus followStatus) {
                    User user;
                    ProfileVisitorStruct profileVisitorStruct = this.LIZ.q;
                    if (profileVisitorStruct != null && (user = profileVisitorStruct.getUser()) != null) {
                        this.LIZ.i2(user);
                    }
                }
            };
            c19442610vF.h = new C0BEF() { // from class: X.0BEG
                @Override // X.C0BEF
                public final void onClick(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    ProfileVisitorStruct profileVisitorStruct = this.LIZ.q;
                    if (profileVisitorStruct != null) {
                        profileVisitorStruct.getUser();
                    }
                    C19436010uB.l2();
                }
            };
            c19442610vF.r = interfaceC19443410vN;
        }
        Intrinsics.checkNotNullExpressionValue(mUserName, "mUserName");
        C19439810un c19439810un = new C19439810un();
        c19439810un.LJ = owner;
        c19439810un.LIZ = false;
        this.p = new RelationUserNameBlock(mUserName, null, new C19439710um(c19439810un));
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.width = UnitUtils.dp2px(8.0d);
        layoutParams.height = UnitUtils.dp2px(8.0d);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationX(0.0f);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = UnitUtils.dp2px(4.0d);
            marginLayoutParams.setMarginStart(UnitUtils.dp2px(4.0d));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS19S0200000_6(dmtTextView, this, 99));
        }
        Intrinsics.checkNotNullExpressionValue(mAvatar, "mAvatar");
        IndicatorExternalsKt.LIZ(mAvatar, UnitUtils.dp2px(56.0d));
        C1044620dBJ.LJJJLL(mAvatar, UnitUtils.dp2px(56.0d));
        Intrinsics.checkNotNullExpressionValue(avatarContainer, "avatarContainer");
        IndicatorExternalsKt.LIZ(avatarContainer, UnitUtils.dp2px(64.0d));
        C1044620dBJ.LJJJLL(avatarContainer, UnitUtils.dp2px(64.0d));
        C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS922S0100000_38(this, 558));
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIZ(c08cqLIZ, new AObjectS175S0100000_38(this, 111));
        iUserService.LJ(c08cqLIZ, new AObjectS175S0100000_38(this, 112));
        iUserService.LJJIL(c08cqLIZ, new AObjectS175S0100000_38(this, 113));
        iUserService.LJIIJ(c08cqLIZ, new AObjectS175S0100000_38(this, 114));
        iUserService.LJJJ(c08cqLIZ, new AObjectS162S0100000_24(this, 85));
        if (!relationService.abService().LJJIII()) {
            profileVisitorFollowButton.setOnlyShowWhenDoubleFollow(true);
        }
        profileVisitorFollowButton.setTextSize(13.0f);
    }
}
