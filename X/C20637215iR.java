package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.BaseFamiliarTitleBarForm;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarMultiTab;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarOld;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarStoryTab;
import com.ss.android.ugc.aweme.familiar.innerview.titlebar.FamiliarTitleBarType;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalUtilService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import java.lang.ref.WeakReference;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.15iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20637215iR {
    public static final C20637215iR LIZ = new C20637215iR();
    public static WeakReference<InterfaceC20637815iX> LIZIZ;
    public static WeakReference<C20612315eQ> LIZJ;

    public final InterfaceC20637815iX LIZ() {
        WeakReference<InterfaceC20637815iX> weakReference = LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public static FamiliarTitleBarType LIZIZ() {
        C20612315eQ c20612315eQ;
        IIMService iIMService;
        IExternalUtilService utilService;
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            return FamiliarTitleBarType.MULTI_TAB;
        }
        FriendsDailyUtils.INSTANCE.getClass();
        if (!FriendsDailyUtils.LIZ()) {
            return FamiliarTitleBarType.STORY;
        }
        C20637415iT.LIZ.getClass();
        if (C20637415iT.LIZJ() && !C1025630cgg.LIZ() && ((iIMService = IMProxy.get()) == null || (utilService = iIMService.getUtilService()) == null || !utilService.LJII())) {
            return FamiliarTitleBarType.IM;
        }
        if (!C1025630cgg.LIZ()) {
            WeakReference<C20612315eQ> weakReference = LIZJ;
            Fragment fragment = null;
            if (weakReference != null && (c20612315eQ = weakReference.get()) != null) {
                fragment = c20612315eQ.LIZ;
            }
            if (!(fragment instanceof FamiliarFragment) || fragment == null) {
                return FamiliarTitleBarType.DEFAULT;
            }
        }
        return FamiliarTitleBarType.MULTI_TAB;
    }

    public static BaseFamiliarTitleBarForm LIZJ(C20612315eQ c20612315eQ) {
        BaseFamiliarTitleBarForm familiarTitleBarStoryTab;
        int i = C20637315iS.LIZ[LIZIZ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        familiarTitleBarStoryTab = new FamiliarTitleBarOld(c20612315eQ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    familiarTitleBarStoryTab = new FamiliarTitleBarMultiTab(c20612315eQ);
                }
            } else {
                familiarTitleBarStoryTab = new C20636415iJ(c20612315eQ);
            }
        } else {
            familiarTitleBarStoryTab = new FamiliarTitleBarStoryTab(c20612315eQ);
        }
        EventBusWrapper.register(familiarTitleBarStoryTab);
        familiarTitleBarStoryTab.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(familiarTitleBarStoryTab.a.LIZIZ, familiarTitleBarStoryTab.LJFF());
        familiarTitleBarStoryTab.LJIIIIZZ();
        familiarTitleBarStoryTab.LJII();
        return familiarTitleBarStoryTab;
    }
}
