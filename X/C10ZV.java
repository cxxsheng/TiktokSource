package X;

import Y.ACListenerS110S0300000_38;
import Y.ACListenerS259S0200000_38;
import Y.ACListenerS51S0110000_38;
import Y.ACListenerS560S0100000_38;
import Y.ACListenerS75S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.AObjectS201S0200000_38;
import Y.AObjectS327S0100000_38;
import Y.AObjectS516S0100000_38;
import Y.ARunnableS374S0100000_38;
import Y.ARunnableS89S0300000_38;
import Y.AUListenerS192S0100000_4;
import Y.AUListenerS222S0100000_38;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.apibean.DiversionMusicianDetailResponse;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.music.model.LunaDiversionStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageMoreBtnShow;
import com.ss.android.ugc.aweme.profile.experiment.ProfileRelationManageOptimizeEnable;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.avatar.PandaHeaderAvatarUser;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.CancelFollowPrivateAccountDialog;
import com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.header.VisitorModeButtonHandler;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.service.flavor.DefaultProfileFlavorService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp;
import com.ss.android.ugc.aweme.social.experiment.ProfileMenuContentStrategyExp;
import com.ss.android.ugc.aweme.social.relation.utils.AddMateUtils;
import com.ss.android.ugc.aweme.socialrelation.relation.mate.operate.AddMateExtraParams;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.10ZV, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZV implements InterfaceC19308610Zd {
    public static final int L1;
    public static final int P1;
    public static final boolean T1;
    public final FrameLayout A;
    public final WeakReference<Activity> B;
    public User C;
    public final C19348710g6 D;
    public final C19290610Sf E;
    public boolean F;
    public int G;
    public int H;
    public boolean H0;
    public C10XR I;

    /* renamed from: J, reason: collision with root package name */
    public View f3932J;
    public int K;
    public boolean L;
    public boolean L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public ProfileCancelFollowDialogFragment f3933O;
    public final ProfileMoreItemViewModel P;
    public InterfaceC19374710kI<C19360110hw, C19345910fe, InterfaceC19367210j5> P0;
    public final AbsFragment Q;
    public C10XR R;
    public boolean S;
    public boolean T;
    public boolean U;
    public C10ZU V;
    public final ViewOnLayoutChangeListenerC19309010Zh V0;
    public final C19293610Tj W;

    /* renamed from: X, reason: collision with root package name */
    public final IGoldFamiliarFollowService f3934X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS175S0100000_38 f3935Y;
    public DiversionMusicianDetailResponse Z;
    public final C10WL a;
    public final LinearLayout b;
    public final IAVCameraService b1;
    public final C10ZP c;
    public final JSONObject d;
    public ValueAnimator e;
    public ValueAnimator f;
    public ValueAnimator g;
    public final C10ZW g1;
    public boolean h = true;
    public ArrayList<C19309610Zn> i;
    public final ViewGroup j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3936m;
    public final MateButton n;
    public final MateButton o;
    public final TextView p;
    public final C19308310Za p1;
    public final FrameLayout q;
    public final ImageView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DuxTextView f3937t;
    public final DuxTextView u;
    public IMUser u1;
    public final VisitorModeButtonHandler v;
    public long v1;
    public final List<View> w;
    public final List<TextView> x;
    public final FrameLayout y;
    public final ImageView z;
    public static final int x1 = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070973);
    public static final int y1 = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f07096f);
    public static final int C1 = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070966);
    public static final int H1 = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070965);

    @Override // X.InterfaceC19308610Zd
    public final ViewGroup LIZIZ() {
        return this.j;
    }

    @Override // X.InterfaceC19308610Zd
    public final View LIZLLL() {
        return this.q;
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJI() {
        return this.s;
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJIIIIZZ() {
        return this.y;
    }

    @Override // X.InterfaceC19308610Zd
    public final TextView LJIIJ() {
        return this.p;
    }

    @Override // X.InterfaceC19308610Zd
    public final View LJIILJJIL() {
        return this.A;
    }

    @Override // X.InterfaceC19308610Zd
    public final View getRootView() {
        return this.b;
    }

    @Override // X.InterfaceC19308610Zd
    public final User getUser() {
        return this.C;
    }

    @Override // X.InterfaceC19308610Zd
    public final Pair<MateButton, MateButton> LJIIZILJ() {
        return new Pair<>(this.n, this.o);
    }

    @Override // X.InterfaceC19308610Zd
    public final String getEnterFrom() {
        C19348710g6 c19348710g6 = this.D;
        if (c19348710g6 != null) {
            return c19348710g6.LJIJ;
        }
        return "";
    }

    public final Activity LJIILIIL() {
        Activity activity = this.B.get();
        if (activity != null && !activity.isDestroyed()) {
            return activity;
        }
        return null;
    }

    public final boolean LJJIFFI() {
        User user = this.D.LJJLL;
        if (user != null && !TextUtils.isEmpty(user.ecomImSchema)) {
            return true;
        }
        return false;
    }

    public final boolean LJJII() {
        IExternalExperimentService experimentService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService();
        if (!experimentService.LJJZZIII() && !experimentService.LJLJLLL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIJ() {
        C19348710g6 c19348710g6 = this.D;
        if (c19348710g6 != null && C2264041Dcl.LIZIZ.LJIIIZ(AwemeRawAdExtensions.LIZIZ(c19348710g6.LIZIZ), this.D.LJFF)) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        this.h = true;
        this.N = false;
        this.c.clearData();
        this.Z = null;
        this.H0 = false;
        this.L0 = false;
        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW);
        C19293610Tj c19293610Tj = this.W;
        c19293610Tj.getClass();
        RelationLog.i("relation_interaction", "clearData");
        c19293610Tj.LIZIZ = false;
        if (this.u1 != null) {
            IMProxy.get().getConversationService().LJIL(this.u1);
            this.u1 = null;
        }
    }

    public final String LJIILLIIL() {
        Aweme aweme = this.D.LIZIZ;
        if (C19311010a1.LIZ(aweme)) {
            return "publish_push";
        }
        if (aweme != null && aweme.getAwemeType() == 4020) {
            return "big_card";
        }
        if (C19362310iI.LIZIZ.LJIJJ(aweme, this.D.LJFF, "tryToMobFriendFromCard")) {
            return "item";
        }
        String str = this.D.LJJJJLI;
        if (TextUtils.isEmpty(str) || !C10YH.LIZ(str)) {
            return "";
        }
        return str;
    }

    public final String LJIJI() {
        Context applicationContext;
        User user;
        C19348710g6 c19348710g6 = this.D;
        if (c19348710g6 != null && (user = c19348710g6.LJJLL) != null && !TextUtils.isEmpty(user.getImButtonText())) {
            return this.D.LJJLL.getImButtonText();
        }
        LinearLayout linearLayout = this.b;
        if (linearLayout != null) {
            applicationContext = linearLayout.getContext();
        } else {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (C10YQ.LIZ()) {
            return applicationContext.getString(R.string.__res_0x7f114953);
        }
        return applicationContext.getString(R.string.__res_0x7f113c5c);
    }

    public final void LJIL() {
        C10XR c10xr = this.R;
        if (c10xr != null && c10xr.isShowing()) {
            this.R.LIZLLL();
            this.R = null;
        }
        if (LJJIIJ()) {
            EventBus.getDefault().unregister(this);
        }
        this.S = false;
        this.T = false;
        this.U = false;
        this.H0 = false;
        C19293610Tj c19293610Tj = this.W;
        if (c19293610Tj.LIZIZ) {
            c19293610Tj.LIZIZ(this.p, LJIJI());
        }
    }

    public final boolean LJJIIZ() {
        Aweme aweme;
        if (this.M) {
            return false;
        }
        C19293610Tj c19293610Tj = this.W;
        User user = this.C;
        C19348710g6 c19348710g6 = this.D;
        if (c19348710g6 == null) {
            aweme = null;
        } else {
            aweme = c19348710g6.LIZIZ;
        }
        c19293610Tj.getClass();
        if (user == null || C19293610Tj.LIZ(aweme, user) != 0 || LJIJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIJIIJI() {
        if (AccountProxyService.userService().isLogin() && !C10SC.LIZ(this.C, this.M) && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        return true;
    }

    public final void LJJJJI() {
        if (T1) {
            LJJJJL(this.p);
            FrameLayout frameLayout = this.q;
            Context context = C19308710Ze.LIZ;
            frameLayout.setBackgroundResource(R.drawable.__res_0x7f084edc);
            return;
        }
        this.p.setBackgroundResource(C19308710Ze.LIZLLL());
        this.q.setBackgroundResource(C19308710Ze.LIZLLL());
    }

    public final void LJJJLIIL() {
        if (this.e.isRunning()) {
            this.e.end();
        }
        if (this.g.isRunning()) {
            this.g.end();
        }
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f.end();
        }
    }

    public final void LJJJLL() {
        User user;
        if (this.p.getVisibility() == 0 && (user = this.C) != null) {
            IMUser iMUserFromUser = IMUser.fromUser(user);
            this.u1 = iMUserFromUser;
            if (iMUserFromUser != null) {
                IMProxy.get().getConversationService().LJI(this.u1, ProfileManager.VERSION);
            }
        }
    }

    static {
        int dimension = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070961);
        L1 = dimension;
        P1 = dimension * 2;
        T1 = !TiktokSkinHelper.isNightMode();
    }

    @Override // X.InterfaceC19308610Zd
    public final String LJJ() {
        Aweme aweme = this.D.LIZIZ;
        if (aweme != null) {
            User author = aweme.getAuthor();
            if (aweme.getAwemeType() != 4020) {
                if (author != null && author.getButtonType() == AddButtonType.ADD_FRIEND.getType()) {
                    return "big_card";
                }
                if (aweme == null || aweme.getAwemeType() != 4000) {
                    if (author != null && author.getButtonType() == AddButtonType.ADD_FOLLOW.getType()) {
                        return "follow_card";
                    }
                    return "";
                }
                return "follow_card";
            }
            return "big_card";
        }
        return "";
    }

    public final void LJJIJ() {
        User user;
        if (this.h && ViewUtils.LJI(this.y) && (user = this.C) != null && user.getCommerceUserLevel() <= 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            eventMapBuilderNewBuilder.appendParam("author_id", this.D.LJJIIZI);
            eventMapBuilderNewBuilder.appendParam("relation_tag", this.D.LJJIIJZLJL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_triangle_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "mobTriangleButtonShowEvent", "()V", "0");
            this.h = false;
        }
    }

    public final void LJJJJZ() {
        ValueAnimator valueAnimator;
        if (LJJIJIIJI()) {
            FrameLayout frameLayout = this.y;
            Lazy lazy = PandaViewUtils.LIZ;
            ViewUtils.LJ(frameLayout);
        } else {
            if (!ViewUtils.LJI(this.y) && this.N && (valueAnimator = this.f) != null) {
                valueAnimator.setDuration(100L).start();
            }
            FrameLayout frameLayout2 = this.y;
            Lazy lazy2 = PandaViewUtils.LIZ;
            ViewUtils.LJIILLIIL(frameLayout2);
        }
        if (this.A != null) {
            Lazy lazy3 = ProfileRelationManageMoreBtnShow.LIZ;
            if (ProfileRelationManageMoreBtnShow.LIZ() && !ProfileRelationManageOptimizeEnable.LIZ()) {
                ViewUtils.LJIILLIIL(this.A);
            } else {
                ViewUtils.LJ(this.A);
            }
        }
    }

    public final void LJJL() {
        if (this.K == 2) {
            if (T1) {
                LJJJJL(this.y);
            } else {
                this.y.setBackgroundResource(C19308710Ze.LIZLLL());
            }
            this.z.setImageResource(R.drawable.__res_0x7f084fc9);
            this.z.animate().rotation(-180.0f).start();
            return;
        }
        if (T1) {
            LJJJJL(this.y);
        } else {
            this.y.setBackgroundResource(C19308710Ze.LIZLLL());
        }
    }

    public final void LJJIII() {
        Context applicationContext;
        boolean z;
        String str;
        LifecycleOwner lifecycleOwner;
        if (C19362310iI.LIZIZ.LJIIIIZZ() && this.g1.LIZIZ() != null) {
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                applicationContext = linearLayout.getContext();
            } else {
                applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            }
            int i = AddMateUtils.LIZ;
            ComponentCallbacks2 componentCallbacks2LJIILIIL = LJIILIIL();
            C19368510jI c19368510jI = null;
            if (applicationContext != null && (componentCallbacks2LJIILIIL instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2LJIILIIL) != null) {
                c19368510jI = new C19368510jI(applicationContext, lifecycleOwner);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("context is null: ");
                if (applicationContext == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                sb.append("UserComponentContext is null: ");
                sb.append(true);
                RelationLog.i("UserFollowBtnPresenter", StringBuilderCache.release(sb));
            }
            AddMateExtraParams addMateExtraParams = new AddMateExtraParams();
            addMateExtraParams.LJIILLIIL = this.D.LIZIZ;
            C19290610Sf c19290610Sf = this.E;
            if (c19290610Sf == null) {
                str = "";
            } else {
                str = c19290610Sf.LJIJI;
            }
            addMateExtraParams.LJIJ = str;
            addMateExtraParams.LIZ = DefaultProfileFlavorService.LIZ().getFollowFrom();
            addMateExtraParams.LIZIZ = C19358210hd.LIZ(this.D);
            addMateExtraParams.LIZLLL = 19001;
            addMateExtraParams.LJIIIIZZ = "others_homepage";
            addMateExtraParams.LJIIIZ = "click_button";
            C19348710g6 c19348710g6 = this.D;
            addMateExtraParams.LJIIJ = c19348710g6.LJFF;
            addMateExtraParams.LJIIL = c19348710g6.LJJLIIIJLJLI;
            addMateExtraParams.LJIILIIL = c19348710g6.LJII;
            addMateExtraParams.LJIILJJIL = new AObjectS516S0100000_38(this, 10);
            addMateExtraParams.LJII = this.E.LIZLLL(ProfileSchemaKey.CONVERSATION_ID);
            this.P0 = AddMateUtils.LIZIZ(c19368510jI, this.g1.LIZIZ(), addMateExtraParams, new AObjectS516S0100000_38(this, 11), new AObjectS516S0100000_38(this, 12));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0057 A[PHI: r1 r3
      0x0057: PHI (r1v9 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct) = 
      (r1v8 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct)
      (r1v11 com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct)
     binds: [B:11:0x0047, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v8 java.lang.String) binds: [B:11:0x0047, B:13:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            boolean r0 = r6.LJIJ()
            if (r0 == 0) goto Lc9
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            com.ss.android.ugc.aweme.music.OriginalMusician r0 = r0.getOriginalMusician()
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            com.ss.android.ugc.aweme.music.OriginalMusician r0 = r0.getOriginalMusician()
            com.ss.android.ugc.aweme.music.model.LunaDiversionStruct r0 = r0.getLunaDiversion()
            if (r0 == 0) goto Lc8
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            com.ss.android.ugc.aweme.music.OriginalMusician r0 = r0.getOriginalMusician()
            com.ss.android.ugc.aweme.music.model.LunaDiversionStruct r5 = r0.getLunaDiversion()
            android.widget.TextView r0 = r6.s
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131834922(0x7f11382a, float:1.9302968E38)
            java.lang.String r4 = r1.getString(r0)
            java.util.HashMap r0 = r5.getLunaDiversionBtnMap()
            java.lang.String r2 = "luna_digital_album_sell"
            java.lang.String r3 = "去听歌"
            if (r0 == 0) goto L65
            java.util.HashMap r1 = r5.getLunaDiversionBtnMap()
            java.lang.String r0 = "luna_musician_diversion"
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct r1 = (com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct) r1
            if (r1 != 0) goto L57
            java.util.HashMap r0 = r5.getLunaDiversionBtnMap()
            java.lang.Object r1 = r0.get(r2)
            com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct r1 = (com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct) r1
            java.lang.String r3 = "去买专辑"
            if (r1 == 0) goto L65
        L57:
            java.lang.String r0 = r1.getBtnValue()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L65
            java.lang.String r4 = r1.getBtnValue()
        L65:
            android.widget.TextView r1 = r6.s
            int r0 = X.C19308710Ze.LIZJ()
            X.C10RI.LJJIII(r0, r1, r4, r3)
            android.widget.TextView r1 = r6.s
            r0 = 0
            r1.setVisibility(r0)
            boolean r0 = r6.H0
            if (r0 != 0) goto Lae
            r0 = 1
            r6.H0 = r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            com.ss.android.ugc.aweme.music.OriginalMusician r0 = r0.getOriginalMusician()
            com.ss.android.ugc.aweme.music.model.LunaDiversionStruct r0 = r0.getLunaDiversion()
            java.util.HashMap r0 = r0.getLunaDiversionBtnMap()
            java.lang.Object r3 = r0.get(r2)
            com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct r3 = (com.ss.android.ugc.aweme.music.model.LunaDiversionBtnStruct) r3
            if (r3 == 0) goto Laf
            com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService r2 = com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl.LJI()
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            com.ss.android.ugc.aweme.music.OriginalMusician r0 = r0.getOriginalMusician()
            com.ss.android.ugc.aweme.music.model.LunaDiversionStruct r0 = r0.getLunaDiversion()
            java.lang.String r1 = r0.getArtistId()
            java.lang.String r0 = r3.getBtnKey()
            java.util.HashMap r0 = r6.LJIILL(r1, r0)
            r2.LIZJ(r0)
        Lae:
            return
        Laf:
            X.10g6 r0 = r6.D
            if (r0 == 0) goto Lc3
            java.lang.String r4 = r0.LJFF
            java.lang.String r3 = r0.LJIL
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.LIZIZ
        Lb9:
            com.ss.android.ugc.aweme.dsp.profile.IMusicProfileService r1 = com.ss.android.ugc.aweme.dsp.profile.MusicProfileServiceImpl.LJI()
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.C
            r1.LIZIZ(r4, r3, r0, r2)
            return
        Lc3:
            java.lang.String r4 = ""
            r2 = 0
            r3 = r4
            goto Lb9
        Lc8:
            return
        Lc9:
            android.widget.TextView r1 = r6.s
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZV.LJJJ():void");
    }

    public final void LJJJJIZL() throws Resources.NotFoundException {
        int i;
        C1115390f1S c1115390f1S;
        User user = this.C;
        if (user != null && user.getSpecialFollowStatus() == 1 && C1115400f1T.LIZIZ() && ((c1115390f1S = C1115400f1T.LIZ) == null || c1115390f1S.LJ() == 0)) {
            i = R.string.__res_0x7f1170a2;
        } else {
            i = R.string.__res_0x7f116edb;
        }
        Context context = this.p.getContext();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        Drawable drawableLIZ = C831790WdK.LIZ(context, R.drawable.__res_0x7f082f97, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        Drawable drawableLIZ2 = C831790WdK.LIZ(context, R.drawable.__res_0x7f082acb, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        if (MateAndFollowCoexistExp.LIZ()) {
            Drawable drawableLIZ3 = C831790WdK.LIZ(context, R.drawable.__res_0x7f085026, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            TextView textView = this.l;
            float fDp2px = DuxUnitExtensionKt.dp2px(4);
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJJIFFI(true, textView, drawableLIZ3, i, fDp2px, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
            return;
        }
        if (C10YQ.LIZ()) {
            TextView textView2 = this.l;
            int iDp2px = UnitUtils.dp2px(4.0d);
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJIL(textView2, new C10RJ(drawableLIZ, 0, iDp2px, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16)), new C10RJ(drawableLIZ2, UnitUtils.dp2px(4.0d), 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12)), textView2.getResources().getString(i), String.valueOf(i));
            return;
        }
        TextView textView3 = this.l;
        int i2 = -UnitUtils.dp2px(1.0d);
        ProfileLargeFontModeUtil.LIZ.getClass();
        C10RI.LJJ(textView3, R.drawable.__res_0x7f084fc9, i, false, 0.0f, i2, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
    }

    public final void LJJJJJ() throws Resources.NotFoundException {
        Context context = this.f3936m.getContext();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
        if (MateAndFollowCoexistExp.LIZ()) {
            Drawable drawableLIZ = C831790WdK.LIZ(context, R.drawable.__res_0x7f085026, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            TextView textView = this.f3936m;
            float fDp2px = DuxUnitExtensionKt.dp2px(4);
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJJIFFI(true, textView, drawableLIZ, R.string.__res_0x7f113154, fDp2px, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
            return;
        }
        if (!C10YQ.LIZ()) {
            return;
        }
        Drawable drawableLIZ2 = C831790WdK.LIZ(context, R.drawable.__res_0x7f082f8a, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        TextView textView2 = this.f3936m;
        float fDp2px2 = UnitUtils.dp2px(4.0d);
        int i = -UnitUtils.dp2px(1.0d);
        ProfileLargeFontModeUtil.LIZ.getClass();
        C10RI.LJJIFFI(true, textView2, drawableLIZ2, R.string.__res_0x7f113154, fDp2px2, i, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
    }

    @Override // X.InterfaceC19308610Zd
    public final boolean LJIJ() {
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicianGuideUseLunaArtistAbTestValue() == 4) {
            User user = this.C;
            if (user != null && user.getOriginalMusician() != null && this.C.getOriginalMusician().getLunaDiversion() != null && !TextUtils.isEmpty(this.C.getOriginalMusician().getLunaDiversion().getArtistId())) {
                LunaDiversionStruct lunaDiversion = this.C.getOriginalMusician().getLunaDiversion();
                if (C19295010Tx.LJJIJ(this.C)) {
                    if (!this.L0 && lunaDiversion.getLunaDiversionBtnMap() != null && lunaDiversion.getLunaDiversionBtnMap().get("luna_musician_diversion") != null) {
                        MusicProfileServiceImpl.LJI().LJ(this.C.getOriginalMusician().getLunaDiversion().getArtistId(), this.C.getUid(), "button");
                        this.L0 = true;
                    }
                } else if (lunaDiversion.getLunaDiversionBtnMap() != null && lunaDiversion.getLunaDiversionBtnMap().get("luna_musician_diversion") != null) {
                    return true;
                }
            }
            User user2 = this.C;
            if (user2 != null && user2.getOriginalMusician() != null && this.C.getOriginalMusician().getLunaDiversion() != null && !TextUtils.isEmpty(this.C.getOriginalMusician().getLunaDiversion().getArtistId())) {
                LunaDiversionStruct lunaDiversion2 = this.C.getOriginalMusician().getLunaDiversion();
                if (C19295010Tx.LJJIJ(this.C)) {
                    if (!this.L0 && lunaDiversion2.getLunaDiversionBtnMap() != null && lunaDiversion2.getLunaDiversionBtnMap().get("luna_digital_album_sell") != null) {
                        MusicProfileServiceImpl.LJI().LJ(this.C.getOriginalMusician().getLunaDiversion().getArtistId(), this.C.getUid(), "album_selling_button");
                        this.L0 = true;
                    }
                } else if (lunaDiversion2.getLunaDiversionBtnMap() != null && lunaDiversion2.getLunaDiversionBtnMap().get("luna_digital_album_sell") != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJJJJL(View view) {
        if (view != null) {
            Context context = C19308710Ze.LIZ;
            view.setBackgroundResource(R.drawable.__res_0x7f084edc);
        }
    }

    public final void LIZ(Aweme aweme) {
        if (aweme != null && this.C != null) {
            IMProxy.get().getMiscService().setLastGroupId(aweme.getAid(), this.C.getUid(), "profile");
        }
    }

    public final int LJIJJLI(float f) {
        if (!(this.e.getInterpolator() instanceof InterpolatorC699100RNp)) {
            return -1;
        }
        InterpolatorC699100RNp interpolatorC699100RNp = (InterpolatorC699100RNp) this.e.getInterpolator();
        float f2 = ((f * 250.0f) - 150.0f) / 100.0f;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        return (int) (interpolatorC699100RNp.getInterpolation(f2) * 255.0f);
    }

    public final void LJJJIL(boolean z) {
        int i;
        int width = this.b.getWidth();
        int i2 = P1;
        int i3 = width - i2;
        this.H = i3;
        int i4 = i3 - (PandaViewUtils.LJII * 2);
        this.H = i4;
        int i5 = 0;
        if (ViewUtils.LJI(this.y)) {
            i = y1 + i2;
        } else {
            i = 0;
        }
        int i6 = i4 - i;
        this.H = i6;
        if (ViewUtils.LJI(this.q) && z) {
            i5 = y1 + i2;
        }
        int i7 = i6 - i5;
        this.H = i7;
        this.H = i7 / 2;
    }

    public final void LJJJJLI(User user) {
        VisitorModeButtonHandler visitorModeButtonHandler;
        String str;
        String str2;
        if (C1328330kYu.LIZIZ.LJ() && (visitorModeButtonHandler = this.v) != null) {
            C19348710g6 c19348710g6 = this.D;
            visitorModeButtonHandler.LJFF = user;
            visitorModeButtonHandler.LJI = c19348710g6;
            String str3 = "";
            if (c19348710g6 == null || (str = c19348710g6.LJFF) == null) {
                str = "";
            }
            visitorModeButtonHandler.LIZLLL = str;
            if (c19348710g6 != null && (str2 = c19348710g6.LIZJ) != null) {
                str3 = str2;
            }
            visitorModeButtonHandler.LJ = str3;
        }
    }

    public final void LJJJJZI(float f) {
        this.q.setVisibility(0);
        this.s.setVisibility(0);
        LJJJIL(true);
        LJJLI(f);
        int iLJIJJLI = LJIJJLI(f);
        if (iLJIJJLI != -1) {
            this.r.setImageAlpha(iLJIJJLI);
        }
        this.s.getLayoutParams().width = (int) (this.H + ((C1 * (1.0f - f)) / 2.0f));
        this.s.requestLayout();
        this.q.requestLayout();
    }

    public final void LJJJLZIJ(User user) {
        if (!LJJIJIIJI() && this.K != 2 && C19315810an.LIZIZ(user)) {
            String str = C10ZT.LIZ;
            if (C10ZT.LIZ(this.D, user, false)) {
                C10ZT.LJ();
                LJJIJLIJ(2, user, true);
            }
        }
    }

    public final void LJJLI(float f) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams.width = (int) (C1 * f);
        int i = L1;
        layoutParams.setMargins((int) (i * f), 0, (int) (i * f), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.q, layoutParams);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onImEvent(ChatRoomEvent chatRoomEvent) {
        C19348710g6 c19348710g6 = this.D;
        if (c19348710g6 != null && chatRoomEvent != null && c19348710g6.LIZIZ != null) {
            if ("event_closed".equals(chatRoomEvent.getEvent())) {
                TimonTransmit.android_view_View_postDelayed(this.p, new ARunnableS374S0100000_38(this, 9), 300L);
            }
            C2264041Dcl.LIZIZ.LJIILJJIL(chatRoomEvent, AwemeRawAdExtensions.LIZIZ(this.D.LIZIZ), this.D.LIZIZ.getAid(), LJIILIIL());
        }
    }

    public final void LJII(float f) {
        this.k.setVisibility(8);
        this.l.setVisibility(0);
        this.f3936m.setVisibility(8);
        if (LJJIIJZLJL(false, true)) {
            if (LJIJ()) {
                LJJJJZI(f);
                return;
            }
            this.p.setVisibility(0);
            if (!LJJII()) {
                this.p.getLayoutParams().width = (int) (this.G * f);
                this.p.requestLayout();
            }
            LJJJLL();
        }
    }

    public final void LJJI(boolean z) {
        Activity activityLJIILIIL;
        C19348710g6 c19348710g6;
        View view;
        if ((this.S && !z) || !this.U || !this.T || (activityLJIILIIL = LJIILIIL()) == null) {
            return;
        }
        if ((this.p.getVisibility() == 0 || this.q.getVisibility() == 0) && (c19348710g6 = this.D) != null && c19348710g6.LIZIZ != null) {
            if (!z && !AdShowUtilsServiceImpl.LJI().LIZLLL(AwemeRawAdExtensions.LIZIZ(this.D.LIZIZ), this.D.LJFF)) {
                return;
            }
            this.S = true;
            if (ViewUtils.LJI(this.q)) {
                view = this.q;
            } else {
                view = this.p;
            }
            TimonTransmit.android_view_View_post(view, new ARunnableS89S0300000_38(this, activityLJIILIIL, view, 1));
        }
    }

    public final void LJJIJIL(User user) {
        String curUserId;
        Keva keva = C19309710Zo.LIZ;
        String str = this.D.LJJIIZI;
        if (str != null) {
            Keva keva2 = C19309710Zo.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
                curUserId = "";
            }
            sb.append(curUserId);
            sb.append(str);
            keva2.erase(StringBuilderCache.release(sb));
        }
        if (user != null) {
            this.g1.LJIIIZ(user.getFollowStatus(), user.getFollowerStatus());
            int followStatus = user.getFollowStatus();
            int followerStatus = user.getFollowerStatus();
            C19348710g6 c19348710g6 = this.D;
            c19348710g6.LJJIIJ = followStatus;
            c19348710g6.LJJIIZ = followerStatus;
            c19348710g6.LJJIIJZLJL = followStatus;
            LJJIZ(user.getFollowStatus(), user.getFollowerStatus());
            LJJIJ();
            int followStatus2 = user.getFollowStatus();
            if (this.C != null && !C10W6.LJIILJJIL(followStatus2)) {
                this.C.newFriendType = 0;
            }
        }
    }

    public final void LJJJZ(int i) throws Resources.NotFoundException {
        IGoldFamiliarFollowService iGoldFamiliarFollowService = this.f3934X;
        if (iGoldFamiliarFollowService != null) {
            iGoldFamiliarFollowService.LJIILLIIL();
        }
        if (MateAndFollowCoexistExp.LIZ()) {
            TextView textView = this.k;
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJJ(textView, R.drawable.__res_0x7f08504e, i, true, 10.0f, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
        } else {
            TextView textView2 = this.k;
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJJ(textView2, R.drawable.__res_0x7f085019, i, true, 10.0f, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
        }
    }

    public final void LJFF(float f) {
        this.l.setVisibility(8);
        this.g1.LIZIZ().setVisibility(8);
        this.k.setVisibility(0);
        if (LJJIIJZLJL(false, true)) {
            if (LJIJ()) {
                this.q.setVisibility(0);
                this.s.setVisibility(0);
                LJJJIL(false);
                float f2 = 1.0f - f;
                LJJLI(f2);
                int iLJIJJLI = LJIJJLI(f2);
                if (iLJIJJLI != -1) {
                    this.r.setImageAlpha(iLJIJJLI);
                }
                this.s.getLayoutParams().width = (int) (this.H - ((C1 * f2) / 2.0f));
                this.s.requestLayout();
                this.q.requestLayout();
            } else {
                this.p.setVisibility(0);
                if (!LJJII()) {
                    this.p.getLayoutParams().width = (int) (this.G * (1.0f - f));
                    this.p.requestLayout();
                }
            }
        }
        if (!LJJII() && f == 1.0f) {
            this.q.setVisibility(8);
            this.p.setVisibility(8);
        }
        LJJJLL();
    }

    public final void LJIIIZ(boolean z) {
        User user;
        if (LJIILIIL() == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(LJIILIIL())) {
            DmtToast.makeNegativeToast(LJIILIIL(), R.string.network_unavailable).show();
            return;
        }
        if (z) {
            if (this.D.LJJIIJ == 2 && this.C != null) {
                InterfaceC19302810Wx interfaceC19302810WxLJIILIIL = C19391710n2.LIZIZ.LJIILIIL();
                Activity activityLJIILIIL = LJIILIIL();
                User user2 = this.C;
                interfaceC19302810WxLJIILIIL.wrapWithAlterDialog(activityLJIILIIL, user2, new C19302610Wv("others_homepage", this.D.LJI, user2.getUid()), new AObjectS516S0100000_38(this, 14));
                return;
            }
            if (this.D.LJJIIJ == 1 && (user = this.C) != null && user.isSecret()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CancelFollowPrivateAccountDialog(LJIILIIL(), new AObjectS327S0100000_38(this, 17)));
                return;
            }
        }
        this.f3934X.LJII();
        this.f3934X.setEnterFrom("others_homepage");
        this.f3934X.setScene("others_homepage");
        if (Boolean.FALSE.equals(this.a.LIZ(this.C))) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116d89).show();
        }
    }

    public final void LJIIL(final boolean z) {
        if (this.C != null && this.D != null && LJIILIIL() != null) {
            Activity activityLJIILIIL = LJIILIIL();
            if (!NetworkUtils.isNetworkAvailable(activityLJIILIIL)) {
                DmtToast.makeNegativeToast(LJIILIIL(), R.string.network_unavailable).show();
                return;
            }
            if (!AccountProxyService.userService().isLogin()) {
                String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113151);
                C19348710g6 c19348710g6 = this.D;
                String str = c19348710g6.LIZJ;
                String str2 = c19348710g6.LJFF;
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("login_title", strLJFF);
                c0vss.LIZ.putString("group_id", str);
                c0vss.LIZ.putString("previous_page", this.D.LJI);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str));
                AccountProxyService.showLogin(activityLJIILIIL, str2, "click_follow", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.10Zl
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        this.a.LJIIL(z);
                    }
                });
                return;
            }
            if (this.D.LJJIIJ == 0 && this.C.getGeneralPermission() != null) {
                int followToast = this.C.getGeneralPermission().getFollowToast();
                if (followToast == 1) {
                    DmtToast.makeNeutralToast(LJIILIIL(), R.string.__res_0x7f1166c5).show();
                    return;
                } else if (followToast == 2) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(LJIILIIL());
                    builder.setTitle(R.string.__res_0x7f1166b0);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                    builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS51S0110000_38(this, z, 2));
                    builder.create().showDmtDialog();
                    return;
                }
            }
            LJIIIZ(z);
        }
    }

    public final void LJJIJIIJIL(View view) {
        AlertDialogHelper alertDialogHelper;
        C19308310Za c19308310Za = this.p1;
        User user = this.C;
        boolean zLIZLLL = this.g1.LIZLLL();
        c19308310Za.getClass();
        C19308310Za.LIZ(user, "follow_entrance_click", zLIZLLL);
        if (TextUtils.isEmpty(this.D.LJIJJLI)) {
            alertDialogHelper = new AlertDialogHelper(LJIILIIL());
            alertDialogHelper.setItems(new String[]{LJIILIIL().getResources().getString(R.string.__res_0x7f110fb3), LJIILIIL().getResources().getString(R.string.__res_0x7f110cca)}, new ACListenerS259S0200000_38(this, view, 8));
        } else {
            alertDialogHelper = new AlertDialogHelper(LJIILIIL());
            ArrayList arrayList = new ArrayList();
            this.D.LJIJJLI = C817760Vvn.LJFF(R.string.__res_0x7f11b4df);
            arrayList.add(this.D.LJIJJLI);
            arrayList.add(C817760Vvn.LJFF(R.string.__res_0x7f110cca));
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            alertDialogHelper.setItems(strArr, new ACListenerS110S0300000_38(this, view, strArr, 5));
        }
        try {
            alertDialogHelper.show();
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.use6", "oclreq11", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LJJJI(int i) {
        int i2;
        boolean z;
        if (UIUtils.isInUIThread() && this.b != null) {
            this.g1.LJIIL();
            this.f3932J = null;
            if (this.b.getWidth() > 0) {
                if (this.g1.LIZJ()) {
                    this.g1.LJIIJJI();
                } else {
                    int width = this.b.getWidth();
                    int i3 = P1;
                    int i4 = width - i3;
                    this.G = i4;
                    int i5 = i4 - (PandaViewUtils.LJII * 2);
                    this.G = i5;
                    if (!ViewUtils.LJI(this.y) && !ViewUtils.LJI(this.A)) {
                        i2 = 0;
                    } else {
                        i2 = i3 + y1;
                    }
                    int i6 = i5 - i2;
                    this.G = i6;
                    this.G = i6 / 2;
                    if (i != 1 && i != 2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LJJJIL(z);
                }
            }
            if (this.g1.LIZJ()) {
                this.H = this.s.getLayoutParams().width;
                this.G = this.p.getLayoutParams().width;
            } else {
                this.s.getLayoutParams().width = this.H;
                this.p.getLayoutParams().width = this.G;
            }
            for (int i7 = 0; i7 < this.b.getChildCount(); i7++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.b, i7);
                if (ViewUtils.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.requestLayout();
                }
            }
            this.U = true;
            LJJI(false);
        }
    }

    public final void LJJJJJL(int i) {
        if (LJIILIIL() == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecommendListBtnStatus: status=");
        sb.append(i);
        C192315105m.LIZIZ(1, StringBuilderCache.release(sb));
        this.K = i;
        this.z.clearAnimation();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C10W6.LJJII(this.z, true);
                    if (T1) {
                        LJJJJL(this.y);
                    } else {
                        this.y.setBackgroundResource(C19308710Ze.LIZLLL());
                    }
                    this.z.setImageResource(R.drawable.__res_0x7f084fc9);
                    this.z.animate().rotation(-180.0f).start();
                    this.y.setContentDescription("更多，已展开");
                }
            } else {
                this.z.setImageResource(R.drawable.__res_0x7f08009c);
                RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                rotateAnimation.setRepeatCount(-1);
                rotateAnimation.setRepeatMode(1);
                rotateAnimation.setDuration(600L);
                this.z.startAnimation(rotateAnimation);
            }
        } else {
            C10W6.LJJII(this.z, false);
            if (T1) {
                LJJJJL(this.y);
            } else {
                this.y.setBackgroundResource(C19308710Ze.LIZLLL());
            }
            this.z.setImageResource(R.drawable.__res_0x7f084fc9);
            this.z.setRotation(-180.0f);
            this.z.animate().rotation(0.0f).start();
            this.y.setContentDescription("更多，已收起");
        }
        LJJL();
    }

    public final void LJIIJJI(View view) {
        int userNotShow;
        Activity activityLJIILIIL;
        if (!this.e.isRunning() && !this.g.isRunning()) {
            this.f3932J = view;
            C19348710g6 c19348710g6 = this.D;
            if (c19348710g6 != null) {
                c19348710g6.LJJIJLIJ = "follow_button";
            }
            C19308310Za c19308310Za = this.p1;
            User user = this.C;
            boolean zLIZLLL = this.g1.LIZLLL();
            c19308310Za.getClass();
            C19308310Za.LIZ(user, "follow_entrance_click", zLIZLLL);
            boolean z = false;
            if (this.k.equals(view)) {
                User user2 = this.C;
                if (user2 != null && user2.isBlock && this.D.LJJIIJ == 0 && (activityLJIILIIL = LJIILIIL()) != null) {
                    DmtDialog.Builder builder = new DmtDialog.Builder(activityLJIILIIL);
                    builder.setTitle(R.string.__res_0x7f11b4d0);
                    builder.setMessage(R.string.__res_0x7f11b4cf);
                    builder.setPositiveButton(R.string.__res_0x7f11314f, new ACListenerS560S0100000_38(this, 12));
                    builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                    builder.create().showDefaultDialog();
                    return;
                }
                LJIIL(true);
                Activity activityLJIILIIL2 = LJIILIIL();
                if ((activityLJIILIIL2 instanceof FragmentActivity) && this.D.LJIJI == 1 && this.b1.canAddCameraWidgetPop(activityLJIILIIL2, "others_homepage", "effect", "follow")) {
                    this.b1.openAddCameraWidgetPop(activityLJIILIIL2, "others_homepage", "effect", "follow");
                    return;
                }
                return;
            }
            if (this.l.equals(view)) {
                User user3 = this.C;
                int userNotSee = -1;
                if (user3 != null) {
                    userNotShow = user3.getUserNotShow();
                } else {
                    userNotShow = -1;
                }
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                privacyPermissionService.LJJIIJ(userNotShow, "个人页已关注", "点击按钮:已关注");
                User user4 = this.C;
                if (user4 != null) {
                    userNotSee = user4.getUserNotSee();
                }
                privacyPermissionService.LJIJ(userNotSee, "个人页已关注", "点击按钮:已关注");
                LJJJJLL(this.l);
                return;
            }
            if (this.i == null) {
                this.i = new ArrayList<>(1);
            }
            this.i.add(new C19309610Zn());
            C10ZF xPlanService = IMProxy.get().getXPlanService();
            Activity activityLJIILIIL3 = LJIILIIL();
            if (this.D.LJJIIJ == 2) {
                z = true;
            }
            ARunnableS374S0100000_38 aRunnableS374S0100000_38 = new ARunnableS374S0100000_38(this, 5);
            ArrayList<C19309610Zn> arrayList = this.i;
            xPlanService.LIZLLL(activityLJIILIIL3, z, aRunnableS374S0100000_38, arrayList.get(arrayList.size() - 1));
        }
    }

    public final void LJJJJLL(View view) {
        String str;
        boolean z;
        if (LJIILIIL() == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(LJIILIIL())) {
            DmtToast.makeNegativeToast(LJIILIIL(), R.string.network_unavailable).show();
            return;
        }
        this.P.setPreviousPage(this.D.LJI);
        this.P.Rl1(this.d);
        this.P.setEnterFrom("others_homepage");
        this.P.Cl1(this.D.LIZJ);
        this.P.Vl1("follow_button_more");
        this.P.Nl1(false);
        this.P.Kl1(Integer.valueOf(C19358210hd.LIZ(this.D)));
        this.P.Hl1(this.D.LJJIJIL);
        if (this.f3933O == null) {
            this.f3933O = new ProfileCancelFollowDialogFragment();
        }
        this.P.setUser(this.C);
        if (view.equals(this.l)) {
            str = "click_status_button";
        } else if (view.equals(this.g1.LIZIZ())) {
            str = "click_friend_tab";
        } else if (view.equals(this.A)) {
            str = "click_relation_management";
        } else {
            str = "";
        }
        this.P.setEnterMethod(str);
        try {
            if (ProfileMenuContentStrategyExp.LIZ() == 1 || ProfileMenuContentStrategyExp.LIZ() == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z && view.equals(this.A)) {
                new ProfileMoreFragmentV3().show(this.Q.getChildFragmentManager(), "UserFollowBtnPresenter");
            } else if (ProfileMenuContentStrategyExp.LIZ() == 1 && (view.equals(this.l) || view.equals(this.g1.LIZIZ()))) {
                new ProfileMoreFragmentV3().show(this.Q.getChildFragmentManager(), "UserFollowBtnPresenter");
            } else {
                this.f3933O.show(this.Q.getChildFragmentManager(), "ProfileCancelFollowDialogFragment", this.C);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.he.use6", "snecan1foldi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    public final boolean LIZJ(int i, Boolean bool) {
        boolean zLJJIIJZLJL = LJJIIJZLJL(true, true);
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJZZIII()) {
            return zLJJIIJZLJL;
        }
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLJLLL()) {
            if (zLJJIIJZLJL) {
                if (bool.booleanValue() || i == 1 || i == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (zLJJIIJZLJL && bool.booleanValue()) {
            return true;
        }
        return false;
    }

    public final HashMap<String, String> LJIILL(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        map.put("type", "album_sell");
        map.put("from_group_id", str);
        map.put("from_group_type", "artist");
        map.put("button_key", str2);
        map.put("page", "musician_personal_homepage");
        return map;
    }

    public final void LJJIJL(FollowStatus followStatus, User user) {
        if (this.F && this.K != 2 && C19315810an.LIZIZ(user)) {
            if (followStatus.getFollowFrom() != 18 && followStatus.getFollowFrom() != 19) {
                return;
            }
            String str = C10ZT.LIZ;
            if (!C10ZT.LIZ(this.D, user, true)) {
                return;
            }
            C10ZT.LJ();
            LJJIJLIJ(2, user, true);
        }
    }

    public final boolean LJJIIJZLJL(boolean z, boolean z2) {
        boolean z3;
        User user;
        if ((!z || IMProxy.get().canIm()) && (!z2 || !IMProxy.get().isImReduction())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (LJJII()) {
            return z3;
        }
        if (!z3 || (SettingsManager.getInstance().getBooleanValue("blocked_by_biz_account_opt", true) && C10IQ.LIZ(this.C) && (user = this.C) != null && user.isBlocked())) {
            return false;
        }
        return true;
    }

    public static void LJJIIZI(C10ZV c10zv, View view) {
        View viewLJJJJZ;
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ;
        if (c10zv.C != null && c10zv.LJIILIIL() != null) {
            if (c10zv.V != null && view == c10zv.p && c10zv.LJJIIZ() && c10zv.W.LIZIZ) {
                User user = c10zv.D.LJJLL;
                TextView textView = c10zv.p;
                C10TV c10tvLJJIJ = ((C10ZR) c10zv.V).LIZ.LJJIJ(PandaHeaderAvatarUser.class);
                if (c10tvLJJIJ == null) {
                    viewLJJJJZ = null;
                } else {
                    viewLJJJJZ = c10tvLJJIJ.LJJJJZ();
                }
                if (user != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendMsg, ");
                    sb.append(user.getUid());
                    RelationLog.i("relation_interaction", StringBuilderCache.release(sb));
                    ILightInteractionService interactionService = IMProxy.get().getInteractionService();
                    String uid = user.getUid();
                    String str = "";
                    if (uid == null) {
                        uid = "";
                    }
                    interactionService.LJ("other_homepage", uid, true);
                    if (textView != null && viewLJJJJZ != null && (entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ(RelationService.INSTANCE.abService().LIZIZ(), user.getSecUid())) != null) {
                        C1737590vD0 c1737590vD0 = new C1737590vD0(textView, viewLJJJJZ);
                        c1737590vD0.LIZJ = true;
                        ILightInteractionService interactionService2 = IMProxy.get().getInteractionService();
                        C1735060v8v c1735060v8v = new C1735060v8v();
                        c1735060v8v.LJFF(entryLightInteractionConfLJIIIIZZ);
                        String uid2 = user.getUid();
                        if (uid2 != null) {
                            str = uid2;
                        }
                        c1735060v8v.LJIILIIL(str);
                        c1735060v8v.LIZIZ(c1737590vD0);
                        c1735060v8v.LJI(new C1734970v8m("send_message_button", "others_homepage", 4));
                        c1735060v8v.LJII(new C1382170lxk(true, 2));
                        interactionService2.LIZJ(c1735060v8v.LIZ());
                    }
                }
                c10zv.W.LIZIZ(c10zv.p, c10zv.LJIJI());
                return;
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c4876.d15898", Boolean.TRUE);
            btmItemBuilder.withView(view);
            btmSDK.createBtmId(btmItemBuilder.build());
            AwemePaasTargetUtilsKt.call(new AObjectS201S0200000_38(c10zv, view, 5));
            User user2 = c10zv.D.LJJLL;
            if (user2 == null) {
                return;
            }
            C10T0.LIZLLL(user2, "homepage_chatBtn_click", user2.getImButtonText());
        }
    }

    public final void LJJIL(int i, int i2) throws Resources.NotFoundException {
        boolean z;
        Drawable drawableLIZ;
        int i3;
        if (i == 1) {
            LJJJJIZL();
        } else if (i == 2) {
            Context context = this.l.getContext();
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            if (MateAndFollowCoexistExp.LIZ()) {
                Drawable drawableLIZ2 = C831790WdK.LIZ(context, R.drawable.__res_0x7f085005, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                TextView textView = this.l;
                float fDp2px = DuxUnitExtensionKt.dp2px(4);
                ProfileLargeFontModeUtil.LIZ.getClass();
                C10RI.LJJIFFI(false, textView, drawableLIZ2, R.string.__res_0x7f1160f7, fDp2px, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
            } else if (C10YQ.LIZ()) {
                Drawable drawableLIZ3 = C831790WdK.LIZ(context, R.drawable.__res_0x7f082f97, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                Drawable drawableLIZ4 = C831790WdK.LIZ(context, R.drawable.__res_0x7f082acb, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                TextView textView2 = this.l;
                int iDp2px = UnitUtils.dp2px(4.0d);
                ProfileLargeFontModeUtil.LIZ.getClass();
                C10RI.LJIL(textView2, new C10RJ(drawableLIZ3, 0, iDp2px, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16)), new C10RJ(drawableLIZ4, UnitUtils.dp2px(4.0d), 0, ProfileLargeFontModeUtil.LJIILIIL(12), ProfileLargeFontModeUtil.LJIILIIL(12)), textView2.getResources().getString(R.string.__res_0x7f1125b7), String.valueOf(R.string.__res_0x7f1125b7));
            } else {
                TextView textView3 = this.l;
                int i4 = -UnitUtils.dp2px(1.0d);
                ProfileLargeFontModeUtil.LIZ.getClass();
                C10RI.LJJ(textView3, R.drawable.__res_0x7f084fc9, R.string.__res_0x7f1125b7, false, 0.0f, i4, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
            }
        } else if (i == 4) {
            LJJJJJ();
        }
        if (T1) {
            LJJJJL(this.l);
        } else {
            this.l.setBackgroundResource(C19308710Ze.LIZLLL());
        }
        User user = this.C;
        boolean z2 = false;
        if (user != null && i == 2 && LJJIIZ()) {
            this.W.LIZJ(this.p, user, LJIJI());
            z = true;
        } else {
            this.W.LIZIZ = false;
            z = false;
        }
        this.r.setImageResource(R.drawable.__res_0x7f084fb2);
        if (this.D.LJJLL != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("to_role_ids", this.D.LJJLL.getRoleIds());
            eventMapBuilderNewBuilder.appendParam("to_user_id", this.D.LJJIIZI);
            eventMapBuilderNewBuilder.appendParam("relation_tag", this.D.LJJIIJZLJL);
            eventMapBuilderNewBuilder.appendParam("to_user_type", this.D.LJJLL.getImPigeonUserType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_profile_chat", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "mobImToPigeonShowEvent", "()V", "0");
        }
        User user2 = this.D.LJJLL;
        if (user2 != null && !TextUtils.isEmpty(user2.getImPigeonText())) {
            z2 = true;
        }
        if (!C10YQ.LIZ() && !z2) {
            if (!z) {
                if (z2) {
                    this.p.setText(this.D.LJJLL.getImPigeonText());
                } else {
                    this.p.setText(LJIJI());
                }
                AwemePaasTargetUtilsKt.call(new AObjectS327S0100000_38(this, 15));
            }
        } else {
            Context context2 = this.p.getContext();
            String string = this.p.getResources().getString(R.string.__res_0x7f114953);
            if (z2) {
                string = this.D.LJJLL.getImPigeonText();
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary);
            if (z2) {
                drawableLIZ = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08505e);
            } else {
                drawableLIZ = C831790WdK.LIZ(context2, R.drawable.__res_0x7f082aac, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
            }
            this.r.setImageDrawable(drawableLIZ);
            if (this.g1.LJFF() && this.g1.LIZLLL() && !ProfileRelationManageOptimizeEnable.LIZ()) {
                this.g1.LJIILJJIL();
            } else {
                TextView textView4 = this.p;
                String strValueOf = String.valueOf(R.string.__res_0x7f113c5c);
                ProfileLargeFontModeUtil.LIZ.getClass();
                C10RI.LJJII(false, textView4, drawableLIZ, string, strValueOf, 10.0f, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
            }
        }
        boolean z3 = this.M;
        int i5 = R.string.__res_0x7f11314f;
        if (z3) {
            LJJJZ(R.string.__res_0x7f11314f);
            return;
        }
        if (C10W6.LJJI(this.C)) {
            i3 = R.string.__res_0x7f113153;
        } else {
            i3 = R.string.__res_0x7f11314f;
        }
        if (i2 == 1) {
            if (!C19362310iI.LIZIZ.LJIILJJIL() || RelationService.INSTANCE.abService().LJIJI()) {
                i5 = R.string.__res_0x7f113150;
            }
            i3 = i5;
        }
        LJJJZ(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(final int r9, final int r10) {
        /*
            Method dump skipped, instructions count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZV.LJJIZ(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0174 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019d A[Catch: JSONException -> 0x0272, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0272, blocks: (B:55:0x0174, B:58:0x019d), top: B:110:0x0174 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0243 A[Catch: JSONException -> 0x026a, TryCatch #6 {JSONException -> 0x026a, blocks: (B:69:0x0231, B:71:0x0243, B:72:0x0247, B:74:0x0251, B:75:0x0255, B:76:0x0260, B:77:0x0265), top: B:120:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0251 A[Catch: JSONException -> 0x026a, TryCatch #6 {JSONException -> 0x026a, blocks: (B:69:0x0231, B:71:0x0243, B:72:0x0247, B:74:0x0251, B:75:0x0255, B:76:0x0260, B:77:0x0265), top: B:120:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0260 A[Catch: JSONException -> 0x026a, TryCatch #6 {JSONException -> 0x026a, blocks: (B:69:0x0231, B:71:0x0243, B:72:0x0247, B:74:0x0251, B:75:0x0255, B:76:0x0260, B:77:0x0265), top: B:120:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0265 A[Catch: JSONException -> 0x026a, TRY_LEAVE, TryCatch #6 {JSONException -> 0x026a, blocks: (B:69:0x0231, B:71:0x0243, B:72:0x0247, B:74:0x0251, B:75:0x0255, B:76:0x0260, B:77:0x0265), top: B:120:0x0231 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0301  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(com.ss.android.ugc.aweme.im.service.IIMService r30, java.lang.Boolean r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10ZV.LJJJJ(com.ss.android.ugc.aweme.im.service.IIMService, java.lang.Boolean):void");
    }

    public final void LJJIJLIJ(int i, User user, boolean z) {
        boolean z2;
        C10ZP c10zp = this.c;
        if (c10zp != null) {
            if (i == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            c10zp.LJFF(i);
            this.c.LIZIZ(user, z, z2, true);
        }
    }

    public final int LJIJJ(int i, int i2, boolean z) {
        if (LJJII()) {
            if (!LIZJ(i2, Boolean.valueOf(z))) {
                return 8;
            }
            return 0;
        }
        if (this.l.getVisibility() != 0 && ((i != 1 && i != 2) || !ViewUtils.LJI(this.g1.LIZIZ()))) {
            return 8;
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.10Zh, android.view.View$OnLayoutChangeListener] */
    public C10ZV(Activity activity, C19348710g6 c19348710g6, View view, JSONObject jSONObject, C10WI c10wi, C10ZP c10zp, BasePandaFragment basePandaFragment, C19290610Sf c19290610Sf) throws Resources.NotFoundException {
        int i;
        int iLJIILIIL;
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.x = arrayList2;
        this.F = false;
        this.G = x1;
        this.H = H1;
        this.S = false;
        this.T = false;
        this.U = false;
        this.W = new C19293610Tj();
        this.f3934X = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
        this.f3935Y = new AObjectS175S0100000_38(this, 175);
        this.H0 = false;
        this.L0 = false;
        ?? r3 = new View.OnLayoutChangeListener() { // from class: X.10Zh
            public int a;

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                int followStatus;
                if (this.a == this.b.b.getWidth()) {
                    return;
                }
                this.a = this.b.b.getWidth();
                this.b.LJJJLIIL();
                C10ZV c10zv = this.b;
                User user = c10zv.C;
                if (user == null) {
                    followStatus = -1;
                } else {
                    followStatus = user.getFollowStatus();
                }
                c10zv.LJJJI(followStatus);
            }
        };
        this.V0 = r3;
        this.b1 = IExternalService.Companion.getOrDefault().abilityService().cameraService();
        C10ZW c10zw = new C10ZW(this);
        this.g1 = c10zw;
        this.p1 = new C19308310Za();
        this.u1 = null;
        this.v1 = 0L;
        if (view == null || !(view instanceof LinearLayout)) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("请用 profile_viewstub_profile_button_layout_user.xml\n不要删除id:profile_head_button_layout"));
        }
        LinearLayout linearLayout = (LinearLayout) view;
        this.b = linearLayout;
        this.B = new WeakReference<>(activity);
        this.D = c19348710g6;
        this.E = c19290610Sf;
        this.d = jSONObject;
        this.Q = basePandaFragment;
        this.a = c10wi;
        this.c = c10zp;
        c10zp.LIZLLL(new C10QD() { // from class: X.10ZI
            @Override // X.C10QD
            public final void LIZIZ() {
                String str = C10ZT.LIZ;
            }

            @Override // X.C10QD
            public final void markFamiliarRecommendInterest() {
                C10ZT.LJFF();
            }

            @Override // X.C10QD
            public final void LIZ() {
                int i2 = C10ZJ.LIZ;
                C10ZJ.LIZIZ = false;
            }

            @Override // X.C10QD
            public final void LIZJ() {
                this.LIZ.LJJJJJL(1);
            }

            @Override // X.C10QD
            public final void LJI() {
                this.LIZ.LJJJJJL(2);
            }

            @Override // X.C10QD
            public final void LJII() {
                this.LIZ.LJJJJJL(0);
            }

            @Override // X.C10QD
            public final boolean LIZLLL() {
                if (this.LIZ.K == 2) {
                    return true;
                }
                return false;
            }

            @Override // X.C10QD
            public final boolean LJFF(User user) {
                return C10SC.LIZ(user, false);
            }

            @Override // X.C10QD
            public final void LJ(boolean z, boolean z2) {
                String str;
                String str2;
                C10ZV c10zv = this.LIZ;
                c10zv.getClass();
                if (!z && !z2) {
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("action_type", "switch");
                if (z) {
                    str = "on";
                } else {
                    str = "off";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                if (z2) {
                    str2 = "manual";
                } else {
                    str2 = "auto";
                }
                eventMapBuilderNewBuilder.appendParam("switch_method", str2);
                eventMapBuilderNewBuilder.appendParam("author_id", c10zv.D.LJJIIZI);
                eventMapBuilderNewBuilder.appendParam("relation_tag", c10zv.D.LJJIIJZLJL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_triangle_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "com.ss.android.ugc.aweme.profile.ui.header.UserFollowBtnPresenter", "mobTriangleButtonSwitchEvent", "(ZZ)V", "0");
            }
        });
        if (linearLayout != 0) {
            linearLayout.addOnLayoutChangeListener(r3);
        }
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jbs);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvv);
        this.k = textView;
        C564520LyJ.LIZ(textView);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvw);
        this.l = textView2;
        C564520LyJ.LIZ(textView2);
        this.n = (MateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5j_res_0x7f0a0542);
        this.o = (MateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._5k_res_0x7f0a0543);
        LJJIII();
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvx);
        this.f3936m = textView3;
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs_);
        this.p = textView4;
        C564520LyJ.LIZ(textView4);
        this.r = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs__res_0x7f0a9b7f);
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs__res_0x7f0a9b80);
        this.q = frameLayout;
        C564520LyJ.LIZ(frameLayout);
        TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.keo);
        this.s = textView5;
        C564520LyJ.LIZ(textView5);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4vz_res_0x7f0ac81e);
        this.f3937t = duxTextView;
        C564520LyJ.LIZ(duxTextView);
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4v0_res_0x7f0ac81f);
        this.u = duxTextView2;
        C564520LyJ.LIZ(duxTextView2);
        this.v = new VisitorModeButtonHandler(duxTextView, duxTextView2, basePandaFragment, new AObjectS516S0100000_38(this, 13));
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uv0);
        this.y = frameLayout2;
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uv1);
        FrameLayout frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vw4);
        this.A = frameLayout3;
        arrayList.add(textView);
        arrayList.add(textView2);
        arrayList.add(textView3);
        arrayList.add(c10zw.LIZIZ());
        arrayList.add(textView4);
        arrayList.add(frameLayout);
        arrayList.add(textView5);
        arrayList.add(frameLayout2);
        arrayList.add(frameLayout3);
        arrayList.add(duxTextView2);
        arrayList2.add(textView3);
        arrayList2.add(textView2);
        arrayList2.add(textView);
        arrayList2.add(c10zw.LIZIZ().getTextView());
        arrayList2.add(textView4);
        arrayList2.add(textView5);
        arrayList2.add(duxTextView);
        arrayList2.add(duxTextView2);
        ProfileMoreItemViewModel.Companion.getClass();
        this.P = ProfileMoreItemViewModel.Companion.LIZ(basePandaFragment);
        if (C0IJF.LJIIL().LIZIZ(LJIILIIL(), "follow_in_profile", true) && LJIILIIL() != null && KevaSpAopHook.getSharedPreferences(LJIILIIL(), "applog_stats", 0).getString("app_track", "").contains("need_follow")) {
            LJIIIZ(true);
            C0IJF.LJIIL().LJII(LJIILIIL(), "follow_in_profile", false);
        }
        LJJJJIZL();
        LJJJJJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS75S0100000_38(this, 33));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS75S0100000_38(this, 33));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, new ACListenerS75S0100000_38(this, 34));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS75S0100000_38(this, 35));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS75S0100000_38(this, 36));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS75S0100000_38(this, 36));
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS75S0100000_38(this, 37));
            C564520LyJ.LIZ(frameLayout2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS75S0100000_38(this, 38));
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.10Zi
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                User user;
                C10ZV c10zv = this.a;
                if (c10zv.L && (user = c10zv.C) != null) {
                    c10zv.L = false;
                    c10zv.LJJIZ(user.getFollowStatus(), this.a.C.getFollowerStatus());
                }
            }
        };
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
        this.e = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
            TimonTransmit.android_animation_Animator_addListener(this.e, animatorListener);
            TimonTransmit.android_animation_Animator_addListener(this.e, new Animator.AnimatorListener() { // from class: X.0vm1
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }
            });
            this.e.addUpdateListener(new AUListenerS222S0100000_38(this, 3));
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(0, 1);
        this.g = valueAnimatorOfInt2;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, animatorListener);
        ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(0, 1);
        this.f = valueAnimatorOfInt3;
        valueAnimatorOfInt3.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(this.f, animatorListener);
        this.f.addUpdateListener(new AUListenerS192S0100000_4(this, 154));
        if (T1) {
            Context context = C19308710Ze.LIZ;
            textView2.setBackgroundResource(R.drawable.__res_0x7f084edc);
            duxTextView2.setBackgroundResource(R.drawable.__res_0x7f084edc);
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
            frameLayout3.setBackgroundResource(R.drawable.__res_0x7f084edc);
            textView3.setBackgroundResource(R.drawable.__res_0x7f084edc);
            textView4.setBackgroundResource(R.drawable.__res_0x7f084edc);
            frameLayout.setBackgroundResource(R.drawable.__res_0x7f084edc);
        } else {
            textView2.setBackgroundResource(C19308710Ze.LIZLLL());
            duxTextView2.setBackgroundResource(C19308710Ze.LIZLLL());
            textView3.setBackgroundResource(C19308710Ze.LIZLLL());
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(C19308710Ze.LIZLLL());
            }
            frameLayout3.setBackgroundResource(C19308710Ze.LIZLLL());
            textView4.setBackgroundResource(C19308710Ze.LIZLLL());
            frameLayout.setBackgroundResource(C19308710Ze.LIZLLL());
        }
        textView5.setBackgroundResource(C19308710Ze.LIZ());
        textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(AppContextManager.INSTANCE.getApplicationContext().getResources(), C19308710Ze.LIZIZ()));
        textView.setBackgroundResource(R.drawable.__res_0x7f084f31);
        duxTextView.setBackgroundResource(R.drawable.__res_0x7f084f31);
        for (int i2 = 0; i2 < ((ArrayList) this.w).size(); i2++) {
            LayoutParamExtensionsKt.LIZLLL((View) ((ArrayList) this.w).get(i2), DuxUnitExtensionKt.dp2px(48));
        }
        this.q.setPadding(0, 0, 0, 0);
        LayoutParamExtensionsKt.LJ(this.j, DuxUnitExtensionKt.dp2px(3));
        LayoutParamExtensionsKt.LJ(this.p, DuxUnitExtensionKt.dp2px(3));
        LayoutParamExtensionsKt.LJI(DuxUnitExtensionKt.dp2px(3), this.p);
        LayoutParamExtensionsKt.LJ(this.q, DuxUnitExtensionKt.dp2px(3));
        LayoutParamExtensionsKt.LJI(DuxUnitExtensionKt.dp2px(3), this.q);
        LayoutParamExtensionsKt.LJI(DuxUnitExtensionKt.dp2px(3), this.y);
        LayoutParamExtensionsKt.LJI(DuxUnitExtensionKt.dp2px(3), this.A);
        LayoutParamExtensionsKt.LJ(this.s, DuxUnitExtensionKt.dp2px(3));
        LayoutParamExtensionsKt.LJI(DuxUnitExtensionKt.dp2px(3), this.s);
        LayoutParamExtensionsKt.LJ(this.f3937t, DuxUnitExtensionKt.dp2px(3));
        LayoutParamExtensionsKt.LJ(this.u, DuxUnitExtensionKt.dp2px(3));
        for (int i3 = 0; i3 < ((ArrayList) this.x).size(); i3++) {
            TextView textView6 = (TextView) ((ArrayList) this.x).get(i3);
            if (textView6 != null) {
                if (ProfileLargeFontRefineExp.LIZ()) {
                    iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(15, 2, 4);
                } else {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(15);
                }
                textView6.setTextSize(0, iLJIILIIL);
                if (ProfileRelationManageOptimizeEnable.LIZ()) {
                    textView6.setTypeface(textView6.getTypeface(), 1);
                }
            }
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            i = 16;
        } else {
            i = 20;
        }
        ImageView imageView = this.r;
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        LayoutParamExtensionsKt.setLayoutWidth(imageView, ProfileLargeFontModeUtil.LJIILIIL(i));
        LayoutParamExtensionsKt.LIZLLL(this.r, ProfileLargeFontModeUtil.LJIILIIL(i));
        this.z.setImageResource(R.drawable.__res_0x7f084fc9);
        if (ProfileLargeFontRefineExp.LIZ()) {
            LayoutParamExtensionsKt.setLayoutWidth(this.z, profileLargeFontModeUtil.LIZIZ(16, 2, 5));
            LayoutParamExtensionsKt.LIZLLL(this.z, profileLargeFontModeUtil.LIZIZ(16, 2, 5));
        } else {
            LayoutParamExtensionsKt.setLayoutWidth(this.z, ProfileLargeFontModeUtil.LJIILIIL(16));
            LayoutParamExtensionsKt.LIZLLL(this.z, ProfileLargeFontModeUtil.LJIILIIL(16));
        }
        this.z.setScaleType(ImageView.ScaleType.FIT_XY);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.A, R.id.vw3);
        if (ProfileLargeFontRefineExp.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            int iLIZIZ = profileLargeFontModeUtil.LIZIZ(16, 2, 5);
            layoutParams.width = iLIZIZ;
            layoutParams.height = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10Zm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJJJJL(0);
            }
        });
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new AObjectS327S0100000_38(basePandaFragment, 16)), new AObjectS175S0100000_38(this, 176));
        AwemePaasTargetUtilsKt.call(new AObjectS201S0200000_38(iPushApiCreateIPushApibyMonsterPlugin, basePandaFragment, 6));
    }
}
