package X;

import Y.AUListenerS205S0100000_20;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.profile.dot.DotEvent;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleBackBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSearchBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSetCover;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSwitchAccount;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleTeenMode;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleVisitorEntrance;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0XYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854920XYx extends PandaMoles {
    public static final Keva D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("side_bar_notice_keva", 1);
    public final List<Class<? extends C0XZ1>> B;
    public boolean C;

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, X.C10TV
    public final String LJJIJIL() {
        return "PandaMyMoles";
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final List<Class<? extends C0XZ1>> LJJZ() {
        return this.B;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void onResume() {
        super.onResume();
        LJZI();
        C854940XYz.LIZ = false;
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLLL() {
        BasePandaFragment basePandaFragmentLJJJIL;
        MultiAccountNoticeViewModel multiAccountNoticeViewModel;
        ProfileDotManager.a.getClass();
        ProfileDotManager.LLIIIL(DotEvent.ON_MY_PROFILE_PAGE_VISIBLE);
        if (LJJJLZIJ() && C0VVM.LIZ() && (basePandaFragmentLJJJIL = LJJJIL()) != null && (multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) ViewModelProviders.of(basePandaFragmentLJJJIL).get(MultiAccountNoticeViewModel.class)) != null) {
            multiAccountNoticeViewModel.al1();
        }
        LJZI();
    }

    public C854920XYx() {
        Class cls;
        Class[] clsArr = new Class[10];
        clsArr[0] = C0XW9.class;
        clsArr[1] = C0XWA.class;
        clsArr[2] = MoleTeenMode.class;
        clsArr[3] = MoleSetCover.class;
        clsArr[4] = MoleSwitchAccount.class;
        clsArr[5] = C0XVA.class;
        clsArr[6] = C0XZ8.class;
        clsArr[7] = MoleVisitorEntrance.class;
        clsArr[8] = MoleSearchBtn.class;
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen()) {
            cls = MoleMoreMyBtnNew.class;
        } else {
            cls = MoleMoreBtn.class;
        }
        clsArr[9] = cls;
        this.B = CollectionsKt__CollectionsKt.mutableListOf(clsArr);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLIL() {
        if (!LJJJLL()) {
            this.B.add(MoleBackBtn.class);
        }
        this.w.setDuration(200L);
        this.w.addUpdateListener(new AUListenerS205S0100000_20(this, 75));
        Lazy lazy = ProfileDarkBgExp.LIZ;
        ProfileDarkBgExp.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{LJLIIL(), LJJZZIII()}));
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            LJJLIIIIJ(C0XYZ.class, fragmentActivityLJJIJIIJI, null);
        }
    }

    public final void LJZI() {
        Float fValueOf;
        if (!LJJJLZIJ()) {
            return;
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        boolean z = false;
        if (fragmentActivityLJJIJIIJI != null && TiktokSkinHelper.isNightMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setStatusBarColorInDarkMode isDarkFont = ");
            sb.append(false);
            ALog.d("PandaProfileStatusBarUtils", StringBuilderCache.release(sb));
            StatusBarUtil.LJ(fragmentActivityLJJIJIIJI, false);
        }
        View viewLJLIIL = LJLIIL();
        if (viewLJLIIL != null && viewLJLIIL.getVisibility() == 0) {
            View viewLJLIIL2 = LJLIIL();
            if (viewLJLIIL2 != null) {
                fValueOf = Float.valueOf(viewLJLIIL2.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                z = true;
            }
        }
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        C0XZ3.LIZ(LJJIJIIJI(), curUser, z);
    }

    @Subscribe
    public final void onTeenModeQuickSwitchChangeEvent(C1315900kEr event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJLJI(MoleTeenMode.class);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.x = user;
        LJZ(user);
        LJLJI(MoleSetCover.class);
        LJLJI(MoleVisitorEntrance.class);
        LJLJI(MoleSwitchAccount.class);
        LJLJI(C0XZ8.class);
        LJLLILLLL(TitleBarEvent.EVENT_LOAD_FULL_USER, user);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLLI(float f, int i, int i2) {
        super.LJLLI(f, i, i2);
        if (i >= 0) {
            if (1 - f < 0.75d) {
                if (!this.C) {
                    this.w.start();
                    this.C = !this.C;
                    User curUser = AccountProxyService.userService().getCurUser();
                    Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
                    C0XZ3.LIZ(LJJIJIIJI(), curUser, true);
                    return;
                }
                return;
            }
            if (this.C) {
                this.w.reverse();
                this.C = !this.C;
            }
            if (TiktokSkinHelper.isNightMode()) {
                return;
            }
            StatusBarUtil.setStatusBarColor(LJJIJIIJI(), 0);
            if (C195100iI.LIZ) {
                if (!LJJJLZIJ()) {
                    return;
                }
                C0XZ3.LIZIZ(LJJIJIIJI(), false);
                return;
            }
            C0XZ3.LIZIZ(LJJIJIIJI(), false);
        }
    }
}
