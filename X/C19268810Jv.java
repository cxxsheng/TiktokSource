package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileHeaderSpaceUIOptExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.settings.ProfileSocialTagDisplayOptSettings;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19268810Jv extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public View e;
    public C1284004tX f;
    public C19268010Jn g;
    public User h;
    public final String d = "PandaTags";
    public final C19269010Jx i = new IAccountUserService.IAccountUserChangeListener() { // from class: X.10Jx
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "PandaTags";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            C19268810Jv c19268810Jv = this.a;
            c19268810Jv.h = newUser;
            c19268810Jv.LJJLJ(newUser);
        }
    };

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        Lazy lazy = ProfileSocialTagDisplayOptSettings.LIZ;
        if (!((Boolean) ProfileSocialTagDisplayOptSettings.LIZ.getValue()).booleanValue()) {
            LJJLJ(this.h);
        }
    }

    public final void LJJLJLI() {
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("enter_from", "personal_homepage");
        c0vss.LIZ.putString("enter_method", "click_button");
        c0vss.LIZ.putString("profile_edit_enter_method", "profile_edit_tag");
        c0vss.LIZ.putString("show_edit_flow", ProfileManager.VERSION);
        c0vss.LIZ.putBoolean("need_right_to_left_enter_anim", true);
        ProfileEditActivity.X3(fragmentActivityLJJIJIIJI, c0vss.LIZ);
        SharePrefCache.inst().getIsProfileBubbleShown().LIZLLL(Boolean.FALSE, false);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.h = user;
        LJJLJ(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.h = user;
        LJJLJ(user);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C19268010Jn c19268010Jn;
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        boolean z = true;
        if (pageVisibleChangedEvent != null && !pageVisibleChangedEvent.isVisible() && (c19268010Jn = this.g) != null) {
            ((HashSet) c19268010Jn.LJIIIIZZ).clear();
            ((HashSet) c19268010Jn.LJIIIZ).clear();
        }
        C19268010Jn c19268010Jn2 = this.g;
        if (c19268010Jn2 != null) {
            if (pageVisibleChangedEvent == null || !pageVisibleChangedEvent.isVisible()) {
                z = false;
            }
            c19268010Jn2.LJIIJ = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(com.ss.android.ugc.aweme.profile.model.User r14) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19268810Jv.LJJLJ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            this.e = viewGroup;
            ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1284004tX c1284004tX = new C1284004tX(context);
            c1284004tX.setId(R.id.u7x);
            SceneContextHookUtil.setViewInvokePoint(c1284004tX, "com.ss.android.ugc.aweme.profile.panda.PandaTags.initView()");
            viewGroup.addView(c1284004tX, marginLayoutParams);
            ViewUtils.LJ(c1284004tX);
            this.f = c1284004tX;
            C1284004tX c1284004tX2 = this.f;
            if (c1284004tX2 != null) {
                this.g = new C19268010Jn(c1284004tX2);
            }
            if (LJJJLIIL()) {
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3513);
                ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(activity, this, 897);
                C19268010Jn c19268010Jn = this.g;
                if (c19268010Jn != null) {
                    c19268010Jn.LJFF = aCListenerS16S0200000_2;
                    c19268010Jn.LJI = aCListenerS40S0100000_2;
                }
                LJJLIIIJILLIZJL(new ByteXGenericLifecycleObserver() { // from class: X.10Jw
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_CREATE) {
                            onCreate();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                    public final void onCreate() {
                        AccountProxyService.userService().addUserChangeListener(this.a.i);
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        AccountProxyService.userService().removeUserChangeListener(this.a.i);
                    }
                });
            }
            LJJLIIJ(this);
            C1284004tX c1284004tX3 = this.f;
            if (c1284004tX3 != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(c1284004tX3, PandaViewUtils.LJIIL(16.0f));
            }
            C1284004tX c1284004tX4 = this.f;
            if (c1284004tX4 != null) {
                LayoutParamExtensionsKt.LJFF(c1284004tX4, PandaViewUtils.LJIIL(16.0f));
            }
            C1284004tX c1284004tX5 = this.f;
            if (c1284004tX5 != null) {
                LayoutParamExtensionsKt.LJII(PandaViewUtils.LJIIL(6.0f), c1284004tX5);
            }
            if (ProfileHeaderSpaceUIOptExp.LIZ()) {
                C1284004tX c1284004tX6 = this.f;
                if (c1284004tX6 != null) {
                    LayoutParamExtensionsKt.setLayoutMarginBottom(c1284004tX6, 0);
                }
            } else {
                C1284004tX c1284004tX7 = this.f;
                if (c1284004tX7 != null) {
                    LayoutParamExtensionsKt.setLayoutMarginBottom(c1284004tX7, PandaViewUtils.LJIIL(10.0f));
                    return viewGroup;
                }
            }
            return viewGroup;
        }
        "root view must not null".toString();
        throw new IllegalArgumentException("root view must not null");
    }
}
