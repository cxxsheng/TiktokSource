package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdShowUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.AdShowUtilsServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.event.ChatRoomEvent;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.10ZC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZC extends C10ZK {
    public TextView h;
    public FrameLayout i;
    public ImageView j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3928m;
    public C10XR n;
    public ViewGroup o;
    public boolean q;
    public IMUser s;
    public final int p = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f070966);
    public final C19293610Tj r = new C19293610Tj();

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionMessageOther";
    }

    @Override // X.C10ZK
    public final void LJJZZIII(User user, FollowStatus followStatus, boolean z) {
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsJVMKt.listOf(this.h);
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        if (this.k) {
            return this.i;
        }
        return this.h;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        C19293610Tj c19293610Tj = this.r;
        c19293610Tj.getClass();
        RelationLog.i("relation_interaction", "clearData");
        c19293610Tj.LIZIZ = false;
        IMUser iMUser = this.s;
        if (iMUser != null) {
            IMProxy.get().getConversationService().LJIL(iMUser);
            this.s = null;
        }
    }

    @Override // X.C10ZK
    public final void LJJZ() {
        C10XR c10xr = this.n;
        if (c10xr != null && c10xr.isShowing()) {
            C10XR c10xr2 = this.n;
            if (c10xr2 != null) {
                c10xr2.LIZLLL();
            }
            this.n = null;
        }
        if (LJLJL()) {
            EventBus.getDefault().unregister(this);
        }
        this.l = false;
        this.f3928m = false;
        this.q = false;
        C19293610Tj c19293610Tj = this.r;
        if (c19293610Tj.LIZIZ) {
            c19293610Tj.LIZIZ(this.h, LJLJI());
        }
    }

    public final boolean LJLJL() {
        if (LJJJJLL() != null) {
            C2264041Dcl c2264041Dcl = C2264041Dcl.LIZIZ;
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c19348710g6LJJJJLL.LIZIZ);
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
            if (c2264041Dcl.LJIIIZ(awemeRawAdLIZIZ, c19348710g6LJJJJLL2.LJFF)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJLLI() {
        Aweme aweme;
        if (this.d) {
            return false;
        }
        C19293610Tj c19293610Tj = this.r;
        User user = this.e;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        if (c19348710g6LJJJJLL != null) {
            aweme = c19348710g6LJJJJLL.LIZIZ;
        } else {
            aweme = null;
        }
        c19293610Tj.getClass();
        if (user == null || C19293610Tj.LIZ(aweme, user) != 0 || this.k) {
            return false;
        }
        return true;
    }

    public final String LJLJI() {
        Context applicationContext;
        if (LJJJJLL() != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            if (c19348710g6LJJJJLL.LJJLL != null) {
                C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                User user = c19348710g6LJJJJLL2.LJJLL;
                Intrinsics.checkNotNull(user);
                if (!TextUtils.isEmpty(user.getImButtonText())) {
                    C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
                    User user2 = c19348710g6LJJJJLL3.LJJLL;
                    Intrinsics.checkNotNull(user2);
                    String imButtonText = user2.getImButtonText();
                    Intrinsics.checkNotNullExpressionValue(imButtonText, "getImButtonText(...)");
                    return imButtonText;
                }
            }
        }
        TextView textView = this.h;
        if (textView == null || (applicationContext = textView.getContext()) == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (C10YQ.LIZ()) {
            String string = applicationContext.getString(R.string.__res_0x7f114953);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = applicationContext.getString(R.string.__res_0x7f113c5c);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        boolean z;
        boolean z2;
        int followerStatus;
        User user;
        User user2 = this.e;
        if (user2 != null && user2.getFollowStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z || ((user = this.e) != null && user.getFollowStatus() == 2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C10IQ.LIZ(this.e)) {
            return LJLL(true, true);
        }
        User user3 = this.e;
        if (user3 != null) {
            followerStatus = user3.getFollowerStatus();
        } else {
            followerStatus = 0;
        }
        boolean zLJLL = LJLL(true, true);
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJJZZIII()) {
            return zLJLL;
        }
        if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJLJLLL()) {
            if (zLJLL) {
                if (z2 || followerStatus == 1 || followerStatus == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (zLJLL && z2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    @Override // X.C10ZK
    public final void LJJLJLI() {
        String imPigeonText;
        User user;
        User user2;
        this.f3928m = true;
        LJLJJLL(false);
        if (LJLJL() && !EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (!LJLLI()) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            String imPigeonText2 = null;
            if (c19348710g6LJJJJLL != null && (user2 = c19348710g6LJJJJLL.LJJLL) != null) {
                imPigeonText = user2.getImPigeonText();
            } else {
                imPigeonText = null;
            }
            if (true ^ TextUtils.isEmpty(imPigeonText)) {
                TextView textView = this.h;
                if (textView != null) {
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    if (c19348710g6LJJJJLL2 != null && (user = c19348710g6LJJJJLL2.LJJLL) != null) {
                        imPigeonText2 = user.getImPigeonText();
                    }
                    textView.setText(imPigeonText2);
                }
            } else if (C10YQ.LIZ()) {
                TextView textView2 = this.h;
                if (textView2 != null) {
                    textView2.setText(R.string.__res_0x7f114953);
                }
            } else {
                TextView textView3 = this.h;
                if (textView3 != null) {
                    textView3.setText(R.string.__res_0x7f113c5c);
                }
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 3501));
        }
        if (this.f) {
            TextView textView5 = this.h;
            if (textView5 != null) {
                Context context = C19308710Ze.LIZ;
                textView5.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                Context context2 = C19308710Ze.LIZ;
                frameLayout.setBackgroundResource(R.drawable.__res_0x7f084edc);
                return;
            }
            return;
        }
        TextView textView6 = this.h;
        if (textView6 != null) {
            textView6.setBackgroundResource(C19308710Ze.LIZLLL());
        }
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setBackgroundResource(C19308710Ze.LIZLLL());
    }

    /* JADX WARN: Type inference failed for: r2v22, types: [T, kotlin.Unit] */
    @Override // X.C10ZK
    public final void LJLIIIL() throws Resources.NotFoundException {
        int followStatus;
        Drawable drawableLIZ;
        User user;
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        String imPigeonText = null;
        if (c19348710g6LJJJJLL != null && c19348710g6LJJJJLL.LJJLL != null) {
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
            User user2 = c19348710g6LJJJJLL2.LJJLL;
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
            User user3 = c19348710g6LJJJJLL3.LJJLL;
            Intrinsics.checkNotNull(user3);
            C10T0.LIZLLL(user2, "homepage_chatBtn_show", user3.getImButtonText());
        }
        User user4 = this.e;
        boolean z = false;
        if (user4 != null) {
            followStatus = user4.getFollowStatus();
        } else {
            followStatus = 0;
        }
        User user5 = this.e;
        if (user5 != null && followStatus == 2 && LJLLI()) {
            this.r.LIZJ(this.h, user5, LJLJI());
            z = true;
        } else {
            this.r.LIZIZ = false;
        }
        ImageView imageView = this.j;
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(R.drawable.__res_0x7f084fb2);
        C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
        if (c19348710g6LJJJJLL4 != null && c19348710g6LJJJJLL4.LJJLL != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C19348710g6 c19348710g6LJJJJLL5 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL5);
            User user6 = c19348710g6LJJJJLL5.LJJLL;
            Intrinsics.checkNotNull(user6);
            eventMapBuilderNewBuilder.appendParam("to_role_ids", user6.getRoleIds());
            C19348710g6 c19348710g6LJJJJLL6 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL6);
            eventMapBuilderNewBuilder.appendParam("to_user_id", c19348710g6LJJJJLL6.LJJIIZI);
            C19348710g6 c19348710g6LJJJJLL7 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL7);
            eventMapBuilderNewBuilder.appendParam("relation_tag", c19348710g6LJJJJLL7.LJJIIJZLJL);
            C19348710g6 c19348710g6LJJJJLL8 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL8);
            User user7 = c19348710g6LJJJJLL8.LJJLL;
            Intrinsics.checkNotNull(user7);
            eventMapBuilderNewBuilder.appendParam("to_user_type", user7.getImPigeonUserType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_profile_chat", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionMessageOther", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionMessageOther", "mobImToPigeonShowEvent", "()V", "0");
        }
        C19348710g6 c19348710g6LJJJJLL9 = LJJJJLL();
        if (c19348710g6LJJJJLL9 != null && (user = c19348710g6LJJJJLL9.LJJLL) != null) {
            imPigeonText = user.getImPigeonText();
        }
        boolean z2 = !TextUtils.isEmpty(imPigeonText);
        if (!C10YQ.LIZ() && !z2) {
            if (!z) {
                if (z2) {
                    TextView textView = this.h;
                    Intrinsics.checkNotNull(textView);
                    C19348710g6 c19348710g6LJJJJLL10 = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL10);
                    User user8 = c19348710g6LJJJJLL10.LJJLL;
                    Intrinsics.checkNotNull(user8);
                    textView.setText(user8.getImPigeonText());
                } else {
                    TextView textView2 = this.h;
                    Intrinsics.checkNotNull(textView2);
                    textView2.setText(LJLJI());
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }
        } else {
            TextView textView3 = this.h;
            Intrinsics.checkNotNull(textView3);
            Context context = textView3.getContext();
            TextView textView4 = this.h;
            Intrinsics.checkNotNull(textView4);
            String string = textView4.getResources().getString(R.string.__res_0x7f114953);
            if (z2) {
                C19348710g6 c19348710g6LJJJJLL11 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL11);
                User user9 = c19348710g6LJJJJLL11.LJJLL;
                Intrinsics.checkNotNull(user9);
                string = user9.getImPigeonText();
            }
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary);
            if (z2) {
                drawableLIZ = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08505e);
            } else {
                drawableLIZ = C831790WdK.LIZ(context, R.drawable.__res_0x7f082aac, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            ImageView imageView2 = this.j;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setImageDrawable(drawableLIZ);
            TextView textView5 = this.h;
            Intrinsics.checkNotNull(string);
            String strValueOf = String.valueOf(R.string.__res_0x7f113c5c);
            ProfileLargeFontModeUtil.LIZ.getClass();
            C10RI.LJJII(false, textView5, drawableLIZ, string, strValueOf, 10.0f, 0, new Pair(Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16)), Integer.valueOf(ProfileLargeFontModeUtil.LJIILIIL(16))));
        }
        this.q = true;
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        if (this.k) {
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                PandaViewUtils.LJIILL(frameLayout, (int) (f * this.p));
                return;
            }
            return;
        }
        TextView textView = this.h;
        if (textView == null) {
            return;
        }
        IMExtKt.LJIILLIIL(f, textView);
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        User user;
        if (z) {
            if (this.k) {
                FrameLayout frameLayout = this.i;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                TextView textView = this.h;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                TextView textView2 = this.h;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                FrameLayout frameLayout2 = this.i;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
            }
        } else {
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 != null) {
                frameLayout3.setVisibility(8);
            }
            TextView textView3 = this.h;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        this.g = z;
        if (z && (user = this.e) != null) {
            IMUser iMUserFromUser = IMUser.Companion.fromUser(user);
            this.s = iMUserFromUser;
            if (iMUserFromUser != null) {
                IMProxy.get().getConversationService().LJI(iMUserFromUser, ProfileManager.VERSION);
            }
        }
    }

    public final void LJLJJLL(boolean z) {
        final FragmentActivity fragmentActivityLJJIJIIJI;
        final View view;
        if ((this.l && !z) || !this.q || !this.f3928m || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        TextView textView = this.h;
        Intrinsics.checkNotNull(textView);
        if (textView.getVisibility() != 0) {
            FrameLayout frameLayout = this.i;
            Intrinsics.checkNotNull(frameLayout);
            if (frameLayout.getVisibility() != 0) {
                return;
            }
        }
        if (LJJJJLL() != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            if (c19348710g6LJJJJLL.LIZIZ != null) {
                if (!z) {
                    IAdShowUtilsService iAdShowUtilsServiceLJI = AdShowUtilsServiceImpl.LJI();
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c19348710g6LJJJJLL2.LIZIZ);
                    C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
                    if (!iAdShowUtilsServiceLJI.LIZLLL(awemeRawAdLIZIZ, c19348710g6LJJJJLL3.LJFF)) {
                        return;
                    }
                }
                this.l = true;
                if (ViewUtils.LJI(this.i)) {
                    view = this.i;
                    Intrinsics.checkNotNull(view);
                } else {
                    view = this.h;
                    Intrinsics.checkNotNull(view);
                }
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.10UR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivityLJJIJIIJI);
                        c1668590tPi.LJIIJJI = R.string.__res_0x7f111e9e;
                        c1668590tPi.LJIJI = true;
                        c1668590tPi.LJ = false;
                        c1668590tPi.LJIL = false;
                        C10XR c10xr = new C10XR(c1668590tPi);
                        c10xr.LJIIIZ();
                        int iLJ = c10xr.LJ();
                        int width = view.getWidth();
                        if (C1069280dp5.LIZ(fragmentActivityLJJIJIIJI)) {
                            c10xr.LJIIL(view, 48, iLJ - (width / 2.0f), -(iLJ - width));
                        } else if (iLJ > width) {
                            c10xr.LJIIL(view, 48, (iLJ - (width / 2.0f)) - UnitUtils.dp2px(24.0d), -(iLJ - width));
                        } else {
                            c10xr.LJIILIIL(view, 48, true);
                        }
                        this.n = c10xr;
                    }
                });
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onImEvent(ChatRoomEvent chatRoomEvent) {
        if (LJJJJLL() != null && chatRoomEvent != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            if (c19348710g6LJJJJLL.LIZIZ != null) {
                if (Intrinsics.areEqual("event_closed", chatRoomEvent.getEvent())) {
                    TextView textView = this.h;
                    Intrinsics.checkNotNull(textView);
                    TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: X.10ZD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJLJJLL(true);
                        }
                    }, 300L);
                }
                C2264041Dcl c2264041Dcl = C2264041Dcl.LIZIZ;
                C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c19348710g6LJJJJLL2.LIZIZ);
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
                Aweme aweme = c19348710g6LJJJJLL3.LIZIZ;
                Intrinsics.checkNotNull(aweme);
                c2264041Dcl.LJIILJJIL(chatRoomEvent, awemeRawAdLIZIZ, aweme.getAid(), LJJIJIIJI());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    public final void LJLLILLLL(View view) {
        User user;
        User user2;
        String imPigeonSchema;
        User user3;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.e != null && LJJIJIIJI() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c4876.d15898", Boolean.TRUE);
            btmItemBuilder.withView(view);
            btmSDK.createBtmId(btmItemBuilder.build());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            String imButtonText = null;
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                IIMService iIMService = IMProxy.get();
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                if (c19348710g6LJJJJLL != null && (user3 = c19348710g6LJJJJLL.LJJLL) != null) {
                    imPigeonSchema = user3.getImPigeonSchema();
                } else {
                    imPigeonSchema = null;
                }
                if (!TextUtils.isEmpty(imPigeonSchema)) {
                    LJLLJ(iIMService, true);
                } else {
                    LJLLJ(iIMService, false);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 != null && c19348710g6LJJJJLL2.LJJLL != null) {
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                if (c19348710g6LJJJJLL3 != null) {
                    user = c19348710g6LJJJJLL3.LJJLL;
                } else {
                    user = null;
                }
                C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
                if (c19348710g6LJJJJLL4 != null && (user2 = c19348710g6LJJJJLL4.LJJLL) != null) {
                    imButtonText = user2.getImButtonText();
                }
                C10T0.LIZLLL(user, "homepage_chatBtn_click", imButtonText);
            }
        }
    }

    public final boolean LJLL(boolean z, boolean z2) {
        boolean z3;
        User user;
        if (IMProxy.get().canIm() && (!z2 || !IMProxy.get().isImReduction())) {
            z3 = true;
        } else {
            z3 = false;
        }
        IExternalExperimentService experimentService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService();
        Intrinsics.checkNotNullExpressionValue(experimentService, "<get-experimentService>(...)");
        if (!experimentService.LJJZZIII() && !experimentService.LJLJLLL()) {
            if (!z3 || (SettingsManager.getInstance().getBooleanValue("blocked_by_biz_account_opt", true) && C10IQ.LIZ(this.e) && (user = this.e) != null && user.isBlocked())) {
                return false;
            }
            return true;
        }
        return z3;
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        TextView textView;
        ImageView imageView;
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.o = viewGroup;
        FrameLayout frameLayout = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xs_);
        } else {
            textView = null;
        }
        this.h = textView;
        C564520LyJ.LIZ(textView);
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xs__res_0x7f0a9b7f);
        } else {
            imageView = null;
        }
        this.j = imageView;
        if (viewGroup != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xs__res_0x7f0a9b80);
        }
        this.i = frameLayout;
        C564520LyJ.LIZ(frameLayout);
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS40S0100000_2(this, 3499));
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 3500));
        }
        if (this.f) {
            TextView textView3 = this.h;
            if (textView3 != null) {
                Context context = C19308710Ze.LIZ;
                textView3.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 != null) {
                Context context2 = C19308710Ze.LIZ;
                frameLayout3.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
        } else {
            TextView textView4 = this.h;
            if (textView4 != null) {
                textView4.setBackgroundResource(C19308710Ze.LIZLLL());
            }
            FrameLayout frameLayout4 = this.i;
            if (frameLayout4 != null) {
                frameLayout4.setBackgroundResource(C19308710Ze.LIZLLL());
            }
        }
        FrameLayout frameLayout5 = this.i;
        if (frameLayout5 != null) {
            frameLayout5.setPadding(0, 0, 0, 0);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(16, 2, 5);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(20);
        }
        ImageView imageView2 = this.j;
        if (imageView2 != null) {
            PandaViewUtils.LJIILL(imageView2, iLJIILIIL);
        }
        ImageView imageView3 = this.j;
        if (imageView3 != null) {
            PandaViewUtils.LJIILIIL(imageView3, iLJIILIIL);
        }
        return this.h;
    }

    public final void LJLLJ(IIMService iIMService, boolean z) {
        if ((LJLL(true, false) && iIMService != null) || z) {
            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
            User user = this.e;
            Intrinsics.checkNotNull(user);
            String uid = user.getUid();
            mobService.getClass();
            C1866710yZG.onEvent("chat", "others_homepage", uid, 0L);
            EnterChatParamsV2 enterChatParamsV2LIZ = C19310810Zz.LIZ(new C19308510Zc(LJJIL(), LJJJJLL(), this.e, LJJIJLIJ(), C945810abw.LIZ(LJJJIL()), "click_message"));
            if (z) {
                if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                    FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                    C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL);
                    User user2 = c19348710g6LJJJJLL.LJJLL;
                    Intrinsics.checkNotNull(user2);
                    SmartRouter.buildRoute(fragmentActivityLJJIJIIJI, user2.getImPigeonSchema()).open();
                }
            } else {
                Intrinsics.checkNotNull(iIMService);
                iIMService.getXPlanService().LIZ(LJJIJIIJI(), IMProxy.get().getContactService().convert(this.e), 2, enterChatParamsV2LIZ);
            }
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
            Aweme aweme = c19348710g6LJJJJLL2.LIZIZ;
            if (aweme != null && this.e != null) {
                IExternalMiscService miscService = IMProxy.get().getMiscService();
                String aid = aweme.getAid();
                User user3 = this.e;
                Intrinsics.checkNotNull(user3);
                miscService.setLastGroupId(aid, user3.getUid(), "profile");
            }
            if (C1975207hj.LIZ(aweme)) {
                FeedRawAdLogServiceImpl.LJLLI().LJLJLLL(LJJIJIIJI(), aweme);
            }
        }
    }
}
