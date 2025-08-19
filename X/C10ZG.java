package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorFixAnimationExperiment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecUserTriangleBtnDelegate;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10ZG extends C10ZK implements C18NZ, ByteXGenericLifecycleObserver {
    public static final int o = (int) C817760Vvn.LJ().getDimension(R.dimen.__res_0x7f07096f);
    public FrameLayout h;
    public ImageView i;
    public C10ZP j;
    public boolean k;
    public boolean l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3929m;
    public int n;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionRecommendListOther";
    }

    @Override // X.C10ZK
    public final void LJLIIIL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.h;
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this);
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        C10ZP c10zp = this.j;
        if (c10zp != null) {
            c10zp.clearData();
        }
        this.l = true;
        this.f3929m = false;
    }

    @Override // X.C10ZK
    public final void LJJZ() {
        C10ZP c10zp = this.j;
        Intrinsics.checkNotNull(c10zp);
        if (c10zp.LIZ()) {
            C10ZJ.LIZIZ();
            C10ZP c10zp2 = this.j;
            Intrinsics.checkNotNull(c10zp2);
            c10zp2.LJ(false);
        }
        this.k = true;
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        if (this.d) {
            return false;
        }
        if (((Boolean) ProfileFunctionAreaRefactorFixAnimationExperiment.LIZ.getValue()).booleanValue() && !this.f3929m) {
            return false;
        }
        return !LJLJI();
    }

    public final boolean LJLJI() {
        if (AccountProxyService.userService().isLogin() && !C10SC.LIZ(this.e, this.d) && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return false;
        }
        return true;
    }

    @Override // X.C10ZK
    public final void LJJLJLI() {
        User user = this.e;
        if (user == null) {
            return;
        }
        int i = C10ZJ.LIZ;
        if (C10ZJ.LIZ(user, LJJJJLL())) {
            C10ZP c10zp = this.j;
            Intrinsics.checkNotNull(c10zp);
            c10zp.LJ(true);
        }
        if (!this.d && !LJLJI() && this.n != 2 && C19315810an.LIZIZ(user)) {
            String str = C10ZT.LIZ;
            if (C10ZT.LIZ(LJJJJLL(), user, false)) {
                C10ZT.LJ();
                LJLJL(2, user, true);
            }
        }
        this.k = false;
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        FrameLayout frameLayout = this.h;
        if (frameLayout != null) {
            PandaViewUtils.LJIILL(frameLayout, (int) (o * f));
        }
    }

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        if (!z) {
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            C10ZP c10zp = this.j;
            if (c10zp != null) {
                c10zp.LIZIZ(null, false, false, false);
            }
        }
    }

    @Override // X.C10ZK, X.C10TV
    public final void LJJJZ(User user) {
        C19291410Sn c19291410SnLIZLLL;
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJJZ(user);
        String str = C10ZT.LIZ;
        String uid = user.getUid();
        if (!Intrinsics.areEqual(C10ZT.LIZ, uid)) {
            C10ZT.LJ = false;
        }
        C10ZT.LIZ = uid;
        if (((Boolean) ProfileFunctionAreaRefactorFixAnimationExperiment.LIZ.getValue()).booleanValue() && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(LJJJIL())) != null) {
            c19291410SnLIZLLL.LIZLLL(new Runnable() { // from class: X.10ZN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C10ZG c10zg = this.a;
                    c10zg.f3929m = true;
                    C10ZO c10zo = (C10ZO) c10zg.LJJIJ(C10ZO.class);
                    if (c10zo != null) {
                        c10zo.LJJLJLI(c10zg.e, false, true, 100L);
                    }
                }
            });
        }
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        User user;
        String str;
        if (z) {
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        this.g = z;
        if (this.l && z && (user = this.e) != null) {
            Intrinsics.checkNotNull(user);
            if (user.getCommerceUserLevel() <= 0) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("action_type", "show");
                C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
                Integer numValueOf = null;
                if (c19348710g6LJJJJLL != null) {
                    str = c19348710g6LJJJJLL.LJJIIZI;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str);
                C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                if (c19348710g6LJJJJLL2 != null) {
                    numValueOf = Integer.valueOf(c19348710g6LJJJJLL2.LJJIIJZLJL);
                }
                eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_triangle_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionRecommendListOther", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionRecommendListOther", "mobTriangleButtonShowEvent", "()V", "0");
                this.l = false;
            }
        }
    }

    public final void LJLL(int i) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorRotation;
        if (LJJIJIIJI() == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecommendListBtnStatus: status=");
        sb.append(i);
        C192315105m.LIZIZ(1, StringBuilderCache.release(sb));
        this.n = i;
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    C10W6.LJJII(this.i, true);
                    if (this.f) {
                        FrameLayout frameLayout = this.h;
                        if (frameLayout != null) {
                            Context context = C19308710Ze.LIZ;
                            frameLayout.setBackgroundResource(R.drawable.__res_0x7f084edc);
                        }
                    } else {
                        FrameLayout frameLayout2 = this.h;
                        Intrinsics.checkNotNull(frameLayout2);
                        frameLayout2.setBackgroundResource(C19308710Ze.LIZLLL());
                    }
                    ImageView imageView2 = this.i;
                    Intrinsics.checkNotNull(imageView2);
                    imageView2.setImageResource(R.drawable.__res_0x7f084fc9);
                    ImageView imageView3 = this.i;
                    Intrinsics.checkNotNull(imageView3);
                    imageView3.animate().rotation(-180.0f).start();
                    FrameLayout frameLayout3 = this.h;
                    Intrinsics.checkNotNull(frameLayout3);
                    frameLayout3.setContentDescription("更多，已展开");
                    return;
                }
                return;
            }
            ImageView imageView4 = this.i;
            Intrinsics.checkNotNull(imageView4);
            imageView4.setImageResource(R.drawable.__res_0x7f08009c);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setRepeatMode(1);
            rotateAnimation.setDuration(600L);
            ImageView imageView5 = this.i;
            Intrinsics.checkNotNull(imageView5);
            imageView5.startAnimation(rotateAnimation);
            return;
        }
        C10W6.LJJII(this.i, false);
        if (this.f) {
            FrameLayout frameLayout4 = this.h;
            if (frameLayout4 != null) {
                Context context2 = C19308710Ze.LIZ;
                frameLayout4.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
        } else {
            FrameLayout frameLayout5 = this.h;
            if (frameLayout5 != null) {
                frameLayout5.setBackgroundResource(C19308710Ze.LIZLLL());
            }
        }
        ImageView imageView6 = this.i;
        if (imageView6 != null) {
            imageView6.setImageResource(R.drawable.__res_0x7f084fc9);
        }
        ImageView imageView7 = this.i;
        if (imageView7 != null) {
            imageView7.setRotation(-180.0f);
        }
        ImageView imageView8 = this.i;
        if (imageView8 != null && (viewPropertyAnimatorAnimate = imageView8.animate()) != null && (viewPropertyAnimatorRotation = viewPropertyAnimatorAnimate.rotation(0.0f)) != null) {
            viewPropertyAnimatorRotation.start();
        }
        FrameLayout frameLayout6 = this.h;
        if (frameLayout6 == null) {
            return;
        }
        frameLayout6.setContentDescription("更多，已收起");
    }

    public final void LJLJJLL(FollowStatus followStatus, User user) {
        if (this.k && this.n != 2 && C19315810an.LIZIZ(user) && followStatus != null) {
            if (followStatus.getFollowFrom() == 18 || followStatus.getFollowFrom() == 19) {
                String str = C10ZT.LIZ;
                if (C10ZT.LIZ(LJJJJLL(), user, true)) {
                    C10ZT.LJ();
                    LJLJL(2, user, true);
                }
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ImageView imageView = null;
        if (viewGroup != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uv0);
        } else {
            frameLayout = null;
        }
        this.h = frameLayout;
        if (viewGroup != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uv1);
        }
        this.i = imageView;
        if (this.f) {
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 != null) {
                Context context = C19308710Ze.LIZ;
                frameLayout2.setBackgroundResource(R.drawable.__res_0x7f084edc);
            }
        } else {
            FrameLayout frameLayout3 = this.h;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundResource(C19308710Ze.LIZLLL());
            }
        }
        FrameLayout frameLayout4 = this.h;
        if (frameLayout4 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, frameLayout4, new ALambdaS922S0100000_38(this, 699));
        }
        C564520LyJ.LIZ(this.h);
        InterfaceC192309105g interfaceC192309105gRecUserService = RelationService.INSTANCE.recUserService();
        C10PX c10pxLJJJJL = LJJJJL();
        Intrinsics.checkNotNull(viewGroup);
        OtherProfileRecUserTriangleBtnDelegate otherProfileRecUserTriangleBtnDelegateLJII = interfaceC192309105gRecUserService.LJII(activity, c10pxLJJJJL, viewGroup);
        this.j = otherProfileRecUserTriangleBtnDelegateLJII;
        if (otherProfileRecUserTriangleBtnDelegateLJII != null) {
            otherProfileRecUserTriangleBtnDelegateLJII.LJII = new C10QD() { // from class: X.10ZH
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
                    int i = C10ZJ.LIZ;
                    C10ZJ.LIZIZ = false;
                }

                @Override // X.C10QD
                public final void LIZJ() {
                    this.LIZ.LJLL(1);
                }

                @Override // X.C10QD
                public final void LJI() {
                    this.LIZ.LJLL(2);
                }

                @Override // X.C10QD
                public final void LJII() {
                    this.LIZ.LJLL(0);
                }

                @Override // X.C10QD
                public final boolean LIZLLL() {
                    if (this.LIZ.n == 2) {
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
                    C10ZG c10zg = this.LIZ;
                    c10zg.getClass();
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
                    C19348710g6 c19348710g6LJJJJLL = c10zg.LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL);
                    eventMapBuilderNewBuilder.appendParam("author_id", c19348710g6LJJJJLL.LJJIIZI);
                    C19348710g6 c19348710g6LJJJJLL2 = c10zg.LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                    eventMapBuilderNewBuilder.appendParam("relation_tag", c19348710g6LJJJJLL2.LJJIIJZLJL);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("others_homepage_triangle_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionRecommendListOther", "com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionRecommendListOther", "mobTriangleButtonSwitchEvent", "(ZZ)V", "0");
                }
            };
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f084fc9);
        }
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.setLayoutWidth(imageView3, ProfileLargeFontModeUtil.LJIILIIL(16));
        }
        ImageView imageView4 = this.i;
        if (imageView4 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(imageView4, ProfileLargeFontModeUtil.LJIILIIL(16));
        }
        ImageView imageView5 = this.i;
        if (imageView5 != null) {
            imageView5.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        LJJLIIIJILLIZJL(this);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this);
        return this.h;
    }

    public final void LJLJL(int i, User user, boolean z) {
        boolean z2;
        C10ZP c10zp = this.j;
        if (c10zp != null) {
            if (i == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            c10zp.LJFF(i);
            C10ZP c10zp2 = this.j;
            if (c10zp2 != null) {
                c10zp2.LIZIZ(user, z, z2, true);
            }
        }
    }

    @Override // X.C10ZK
    public final void LJJZZIII(User user, FollowStatus followStatus, boolean z) {
        if (z && !C10SC.LIZ(user, false)) {
            Intrinsics.checkNotNull(followStatus);
            if (followStatus.getFollowStatus() == 0) {
                Intrinsics.checkNotNullParameter(user, "user");
                String str = C10ZT.LIZ;
                C10ZT.LIZJ(user.getUid());
                return;
            }
            LJLJJLL(followStatus, user);
        }
    }
}
