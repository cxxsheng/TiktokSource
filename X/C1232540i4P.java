package X;

import Y.AObjectS35S0000000_27;
import Y.AObjectS495S0100000_13;
import Y.AObjectS506S0100000_27;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.FlavorUtils;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageDiffAbility;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.main.manager.NetChangedTrigger;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0i4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232540i4P {
    public static boolean LJ;
    public final Fragment LIZ;
    public boolean LIZIZ;
    public final C19820812a3 LIZJ = new IAccountService.ILoginOrLogoutListener() { // from class: X.12a3
        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final String getListenerTag() {
            return "DialogManagerHelper";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
        public final void onAccountResult(int i, boolean z, int i2, User user) {
            if (i == 3 || i == 2) {
                PopViewManagerDelegate.LJIIIZ.clear();
                Collection<Function1<Boolean, Unit>> collectionValues = C1017170cT2.LIZ.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(Boolean.FALSE);
                }
                C1017170cT2.LIZ.clear();
                PopViewManagerDelegate.LJJ.clear();
                PopViewManagerDelegate.LJJI.clear();
                Iterator<C19820912a4> it2 = PopViewManagerDelegate.LIZJ.iterator();
                while (it2.hasNext()) {
                    C19820912a4 next = it2.next();
                    if (next.LJII) {
                        next.LIZJ = next.LIZ.getPriority();
                        next.LIZLLL = next.LIZ.getTrigger();
                        next.LJ = next.LIZ.getCondition();
                        next.LJII = false;
                        next.LJIIIIZZ = "";
                        next.LJFF = 0L;
                    }
                }
                PopViewManagerDelegate.LJIL = false;
            }
        }
    };
    public final C1232560i4R LIZLLL = new C1232560i4R(this);

    public final FragmentActivity LIZ() {
        return this.LIZ.getActivity();
    }

    public final boolean LIZIZ() {
        return CommonAdDataBaseUtils.LJJJ(C2002107m4.al1(LIZ()));
    }

    public final void LIZJ() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isColdBoot", true);
        Fragment fragment = this.LIZ;
        EnterHomeTrigger enterHomeTrigger = EnterHomeTrigger.LIZ;
        enterHomeTrigger.getClass();
        PopViewManager.LJIIIIZZ(fragment, new String[]{C0LNW.LIZ(enterHomeTrigger)}, new AObjectS495S0100000_13(bundle, 4));
        PopViewManager.LJIIJJI(C112J.LIZIZ(LIZ(), this.LIZ), enterHomeTrigger);
        HomepageCommonService.LJII().LJJJIL(LIZ());
        HomepageCommonService.LJII().LJJIIJ(LIZ(), false);
        if (!C018L.LIZ) {
            FlavorUtils.onDyLite(new AObjectS35S0000000_27(29));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12a3] */
    public C1232540i4P(Fragment fragment) {
        this.LIZ = fragment;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNetworkChanged(C0H0Q c0h0q) {
        if (LIZ() != null && c0h0q.LIZ && this.LIZIZ && LIZ() != null && !LIZIZ()) {
            PopViewManager.LJIIJJI(C112J.LIZIZ(LIZ(), this.LIZ), NetChangedTrigger.LIZ);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onVideoPageChangeEvent(C1232430i4E c1232430i4E) {
        Aweme aweme;
        if (!C018L.LIZ && (aweme = c1232430i4E.LIZ) != null && aweme.getAuthor() != null && LIZ() != null && HomepageCommonService.LJII().LJIL(LIZ()) && HomepageCommonService.LJII().isHomeDialogTriggerEnable(LIZ())) {
            IHomePageDiffAbility iHomePageDiffAbilityLJJIJIIJIL = HomePageDiffAbilityDefaultImpl.LJJIJIIJIL();
            LIZ();
            iHomePageDiffAbilityLJJIJIIJIL.LJIIL(new AObjectS506S0100000_27(this, 11));
        }
    }
}
