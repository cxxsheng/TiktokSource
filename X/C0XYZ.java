package X;

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ProfileGeneralLargeFontModeOpt;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDotFixSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.view.ProfileCommonTitleBarButton;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0XYZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYZ extends C10TV implements C18NZ, ByteXGenericLifecycleObserver {
    public ProfileCommonTitleBarButton d;
    public TextView e;
    public boolean g;
    public DuxBadgeView h;
    public DuxBadgeView i;
    public InterfaceC535510Ksc j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f2443m;
    public TextView n;
    public final int f = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    public final C853770XUm k = new InterfaceC854850XYq() { // from class: X.0XUm
        @Override // X.InterfaceC854850XYq
        public final boolean LJ() {
            C0XYZ c0xyz = this.LIZ;
            c0xyz.getClass();
            DuxBadgeView duxBadgeView = c0xyz.i;
            if (duxBadgeView != null && duxBadgeView.getVisibility() == 0) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC854850XYq
        public final void LIZJ(C0XTT result) {
            String str;
            Intrinsics.checkNotNullParameter(result, "result");
            int i = C0XTW.LIZ[result.LIZ.ordinal()];
            int i2 = 0;
            if (i != 1) {
                if (i == 2) {
                    C853780XUn c853780XUn = result.LIZIZ;
                    if (c853780XUn != null) {
                        if (Intrinsics.areEqual("number", c853780XUn.LIZ)) {
                            C0XYZ c0xyz = this.LIZ;
                            C853780XUn c853780XUn2 = result.LIZIZ;
                            if (c853780XUn2 != null) {
                                i2 = c853780XUn2.LIZIZ;
                            }
                            c0xyz.LJLIIIL(i2);
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error dot data type: ");
                        C853780XUn c853780XUn3 = result.LIZIZ;
                        if (c853780XUn3 != null) {
                            str = c853780XUn3.LIZ;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        C853800XUp.LIZIZ("addFriendBtn", StringBuilderCache.release(sb));
                        return;
                    }
                    C853800XUp.LIZIZ("addFriendBtn", "dot data is null. Don't show dot");
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.LIZ.LJLIIIL(0);
        }
    };

    @Override // X.C10TV
    public final void LJJIIZI() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaAddFriendsBtn";
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
    }

    public final void LJJLJLI() {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        DuxBadgeView duxBadgeView = this.i;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(LJJLJ(fragmentActivityLJJIJIIJI));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (ProfileDotFixSetting.LIZIZ) {
            ProfileDotManager.a.LJJII("addFriend", ProfileDotBusiness.PROFILE_ADD_FRIEND, this.k);
        }
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        UserProfileTaskManager userProfileTaskManager = UserProfileTaskManager.LIZ;
        if (userProfileTaskManager.LIZ()) {
            if (userProfileTaskManager.LJ()) {
                LJL(2);
            } else {
                LJL(-1);
            }
        }
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        ProfileCommonTitleBarButton profileCommonTitleBarButton;
        if (isViewValid() && (profileCommonTitleBarButton = this.d) != null) {
            TimonTransmit.android_view_View_post(profileCommonTitleBarButton, new Runnable() { // from class: X.0XYa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XYZ c0xyz = this.a;
                    c0xyz.LJLIIIL(c0xyz.l);
                }
            });
        }
    }

    public final void LJJZZIII(int i) {
        this.l = i;
        if (this.j == null) {
            ProfileDotManager profileDotManager = ProfileDotManager.a;
            ProfileDotBusiness profileDotBusiness = ProfileDotBusiness.PROFILE_ADD_FRIEND;
            profileDotManager.getClass();
            this.j = ProfileDotManager.LLII(profileDotBusiness, "addFriend");
        }
        if (this.j != null) {
            C853780XUn c853780XUn = new C853780XUn("number", this.l, null, null, null, 60);
            InterfaceC535510Ksc interfaceC535510Ksc = this.j;
            if (interfaceC535510Ksc != null) {
                interfaceC535510Ksc.LIZLLL(c853780XUn, "", true);
                return;
            }
            return;
        }
        LJLIIIL(i);
    }

    public final void LJL(int i) {
        int i2;
        if (this.n == null) {
            return;
        }
        int iLJIIIZ = UserProfileTaskManager.LJIIIZ(i);
        int i3 = 0;
        if (i == 2 && iLJIIIZ != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        TextView textView = this.n;
        if (textView != null) {
            if (i2 == 0) {
                i3 = 8;
            }
            textView.setVisibility(i3);
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setText(String.valueOf(iLJIIIZ));
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_gold_coin_show", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_add_friends_button_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.PandaAddFriendsBtn", "com.ss.android.ugc.aweme.social.relation.PandaAddFriendsBtn", "mobProfileAddFriendsShow", "(Z)V", "0");
    }

    public final String LJJLJ(FragmentActivity fragmentActivity) {
        String string = fragmentActivity.getString(R.string.__res_0x7f1102cb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (this.g) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIL()) {
                if (this.f >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 414, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                    String string2 = fragmentActivity.getString(R.string.__res_0x7f1102cc);
                    Intrinsics.checkNotNull(string2);
                    return string2;
                }
                return "";
            }
            if (this.f >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 375, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                String string3 = fragmentActivity.getString(R.string.__res_0x7f1102cb);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            if (this.f > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 320, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                String string4 = fragmentActivity.getString(R.string.__res_0x7f1102cc);
                Intrinsics.checkNotNull(string4);
                return string4;
            }
            return "";
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        if (!ProfileLargeFontModeUtil.LJIL() && this.f >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 360, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return string;
        }
        String string5 = fragmentActivity.getString(R.string.__res_0x7f1102cc);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }

    public final void LJLIIIL(int i) {
        ConstraintLayout.LayoutParams layoutParams;
        if (i > 0) {
            RelationService relationService = RelationService.INSTANCE;
            if (relationService.abService().LJIJJ() && ComplianceServiceProvider.businessService().isPersonalRecommendOn() && relationService.recommendService().LIZJ()) {
                FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                if (fragmentActivityLJJIJIIJI != null) {
                    DuxBadgeView duxBadgeView = this.h;
                    if (duxBadgeView != null) {
                        duxBadgeView.hide();
                    }
                    DuxBadgeView duxBadgeView2 = this.i;
                    if (duxBadgeView2 != null) {
                        duxBadgeView2.setVisibility(0);
                    }
                    DuxBadgeView duxBadgeView3 = this.i;
                    if (duxBadgeView3 != null) {
                        duxBadgeView3.LJJIFFI(i);
                    }
                    DuxBadgeView duxBadgeView4 = this.i;
                    if (duxBadgeView4 != null) {
                        duxBadgeView4.LJJ(12.0f, 18);
                    }
                    TextView textView = this.e;
                    if (textView != null) {
                        textView.setText(LJJLJ(fragmentActivityLJJIJIIJI));
                    }
                    LJJZ(i, "number_dot");
                    return;
                }
                return;
            }
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                DuxBadgeView duxBadgeView5 = this.h;
                if (duxBadgeView5 != null) {
                    duxBadgeView5.setVisibility(0);
                }
                DuxBadgeView duxBadgeView6 = this.h;
                ViewGroup.LayoutParams layoutParams2 = null;
                if (duxBadgeView6 != null) {
                    layoutParams2 = duxBadgeView6.getLayoutParams();
                }
                if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = PandaViewUtils.LJIIL(6.0f);
                    layoutParams.topToTop = 0;
                    layoutParams.verticalBias = 0.5f;
                }
                LJJLJLI();
                LJJZ(i, "normal_dot");
                return;
            }
        }
        DuxBadgeView duxBadgeView7 = this.h;
        if (duxBadgeView7 != null) {
            duxBadgeView7.hide();
        }
        LJJLJLI();
    }

    public static void LJJZ(int i, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("dot_type", str);
        eventMapBuilderNewBuilder.appendParam("dot_num", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_friends_dot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.PandaAddFriendsBtn", "com.ss.android.ugc.aweme.social.relation.PandaAddFriendsBtn", "mobAddFriendsShowYellowDot", "(Ljava/lang/String;I)V", "0");
    }

    public final void LJLI(FragmentActivity fragmentActivity, ProfileCommonTitleBarButton profileCommonTitleBarButton) {
        int i;
        if (ProfileGeneralLargeFontModeOpt.LIZ()) {
            i = R.drawable.__res_0x7f0850a5;
        } else {
            i = R.drawable.__res_0x7f0850a4;
        }
        profileCommonTitleBarButton.E1(i);
        if (fragmentActivity == null) {
            return;
        }
        String strLJJLJ = LJJLJ(fragmentActivity);
        if ((!TextUtils.isEmpty(strLJJLJ)) && strLJJLJ != null) {
            ProfileCommonTitleBarButton.H1(profileCommonTitleBarButton, strLJJLJ);
        } else {
            profileCommonTitleBarButton.D1();
        }
        if (!LJJJLL()) {
            profileCommonTitleBarButton.D1();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        DuxBadgeView duxBadgeView;
        DuxBadgeView duxBadgeView2;
        TextView textView;
        TextPaint paint;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ProfileCommonTitleBarButton profileCommonTitleBarButton = new ProfileCommonTitleBarButton(activity, null);
        LJLI(activity, profileCommonTitleBarButton);
        this.d = profileCommonTitleBarButton;
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(profileCommonTitleBarButton, R.id.tv_desc);
        if (viewGroup != null) {
            viewGroup.addView(this.d, -2, -1);
        }
        ProfileCommonTitleBarButton profileCommonTitleBarButton2 = this.d;
        if (profileCommonTitleBarButton2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(profileCommonTitleBarButton2, new ViewOnTouchListenerC1362880lSd());
        }
        ProfileCommonTitleBarButton profileCommonTitleBarButton3 = this.d;
        if (profileCommonTitleBarButton3 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, profileCommonTitleBarButton3, new ALambdaS904S0100000_20(this, 334));
        }
        ProfileCommonTitleBarButton profileCommonTitleBarButton4 = this.d;
        if (profileCommonTitleBarButton4 != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(profileCommonTitleBarButton4, R.id.vtk);
        } else {
            duxBadgeView = null;
        }
        this.i = duxBadgeView;
        ProfileCommonTitleBarButton profileCommonTitleBarButton5 = this.d;
        if (profileCommonTitleBarButton5 != null) {
            duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(profileCommonTitleBarButton5, R.id.vll);
        } else {
            duxBadgeView2 = null;
        }
        this.h = duxBadgeView2;
        DuxBadgeView duxBadgeView3 = this.i;
        if (duxBadgeView3 != null) {
            duxBadgeView3.setUseDefaultDraw(false);
        }
        LJLIIIL(this.l);
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            ProfileCommonTitleBarButton profileCommonTitleBarButton6 = this.d;
            if (profileCommonTitleBarButton6 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(profileCommonTitleBarButton6, R.id._1l__res_0x7f0ab3af);
            } else {
                textView = null;
            }
            this.n = textView;
            if (textView != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(15));
            }
            TextView textView2 = this.n;
            if (textView2 != null && (paint = textView2.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            Drawable drawable = ContextCompat.getDrawable(fragmentActivityLJJIJIIJI, R.drawable.__res_0x7f085075);
            if (drawable != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIILIIL(16), ProfileLargeFontModeUtil.LJIILIIL(16));
            }
            TextView textView3 = this.n;
            if (textView3 != null) {
                textView3.setCompoundDrawables(drawable, null, null, null);
            }
        }
        LJJLIIIJILLIZJL(this);
        this.j = ProfileDotManager.a.LJJIJIIJIL("addFriend", ProfileDotBusiness.PROFILE_ADD_FRIEND, this.k);
        ProfileCommonTitleBarButton profileCommonTitleBarButton7 = this.d;
        if (profileCommonTitleBarButton7 != null) {
            ViewCompat.setAccessibilityDelegate(profileCommonTitleBarButton7, new AccessibilityDelegateCompat() { // from class: X.0XYY
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    String string = host.getContext().getString(R.string.__res_0x7f1102cb);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    C0XYZ c0xyz = this.a;
                    c0xyz.getClass();
                    DuxBadgeView duxBadgeView4 = c0xyz.h;
                    boolean z = true;
                    if (duxBadgeView4 == null || duxBadgeView4.getVisibility() != 0) {
                        C0XYZ c0xyz2 = this.a;
                        c0xyz2.getClass();
                        DuxBadgeView duxBadgeView5 = c0xyz2.i;
                        if (duxBadgeView5 == null || duxBadgeView5.getVisibility() != 0) {
                            z = false;
                        }
                    }
                    this.a.getClass();
                    if (z) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append("，有新消息");
                        string = StringBuilderCache.release(sb);
                    }
                    info.setContentDescription(string);
                    info.setHintText(host.getContext().getString(R.string.__res_0x7f11016c));
                }
            });
        }
        return viewGroup;
    }
}
