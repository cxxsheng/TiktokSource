package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B2H, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B2H extends C1BQV {
    public boolean c;
    public boolean d;
    public String e;

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        IPlayletCinemaService.LIZ.getClass();
        C1700620uFN.LIZ().LIZIZ();
        return "短剧";
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean LJ() {
        if (IPadCommonServiceDelegate.INSTANCE.LJII() && Intrinsics.areEqual(tabId(), "homepage_playlet_cinema")) {
            return false;
        }
        return true;
    }

    @Override // X.C1BQV
    public final boolean LJJJJIZL() {
        if (IPadCommonServiceDelegate.INSTANCE.LJII() && Intrinsics.areEqual(tabId(), "homepage_playlet_cinema")) {
            return true;
        }
        return super.LJJJJIZL();
    }

    @Override // X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        C1297240jkl.LIZ("homepage_playlet_cinema");
        IPlayletCinemaService.LIZ.getClass();
        PlayletCinemaFragment playletCinemaFragmentFragment = C1700620uFN.LIZ().fragment();
        C1700620uFN.LIZ().LJIIZILJ();
        return playletCinemaFragmentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B2H(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = true;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        PlayletCenterSourceHolder.INSTANCE.getClass();
        PlayletCenterSourceHolder.LIZJ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        if (!this.d) {
            this.d = true;
            IPlayletCinemaService.LIZ.getClass();
            C1700620uFN.LIZ().LJI();
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.1B2L
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        boolean z;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (Intrinsics.areEqual(this.a.a.LJ, "homepage_playlet_cinema") && !Intrinsics.areEqual(tabId, "homepage_playlet_cinema")) {
                            z = true;
                            IPlayletCinemaService.LIZ.getClass();
                            C1700620uFN.LIZ().LJIILIIL();
                        } else {
                            z = false;
                        }
                        InterfaceC2386531INs interfaceC2386531INs = C2386521INr.LIZ;
                        String strLJIIL = C2386521INr.LJIIL(tabId, otherTabChangeInfo.LIZLLL, otherTabChangeInfo.LJ);
                        this.a.e = strLJIIL;
                        IPlayletCinemaService.LIZ.getClass();
                        int iLJIJ = C1700620uFN.LIZ().LJIJ(true);
                        IPlayletCinemaService iPlayletCinemaServiceLIZ = C1700620uFN.LIZ();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("enter_way", strLJIIL);
                        linkedHashMap.put("rank_num", String.valueOf(iLJIJ));
                        String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
                        if (strLJIILLIIL.length() > 0) {
                            linkedHashMap.put("first_page_openway", strLJIILLIIL);
                        }
                        iPlayletCinemaServiceLIZ.LIZ(linkedHashMap);
                        PlayletCenterSourceHolder.INSTANCE.getClass();
                        PlayletCenterSourceHolder.LIZLLL(iLJIJ);
                        C1700620uFN.LIZ().LJFF(z);
                    }
                });
            }
            if (C1700620uFN.LIZ().LIZLLL()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayletCinemaTab_onTabCreated");
                transmitHandler.postDelayed(new Runnable() { // from class: X.1B2E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPlayletCinemaService.LIZ.getClass();
                        C1700620uFN.LIZ().LJIIZILJ();
                    }
                }, C1700620uFN.LIZ().LIZJ() * 1000);
            }
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        IPlayletCinemaService.LIZ.getClass();
        String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
        if (strLJIILLIIL.length() <= 0) {
            strLJIILLIIL = this.e;
        }
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_cinema");
        c1297660jlRLIZIZ.LIZLLL(System.currentTimeMillis(), false);
        if (c1297660jlRLIZIZ.LJIJJ == null) {
            c1297660jlRLIZIZ.LJIJJ = Boolean.TRUE;
        }
        c1297660jlRLIZIZ.LJ(strLJIILLIIL);
        C1700620uFN.LIZ().LJII(this.c);
        this.c = false;
        PlayletCenterSourceHolder playletCenterSourceHolder = PlayletCenterSourceHolder.INSTANCE;
        int iLJIJ = C1700620uFN.LIZ().LJIJ(false);
        playletCenterSourceHolder.getClass();
        PlayletCenterSourceHolder.LIZ(iLJIJ, "homepage_playlet_cinema");
        playletCenterSourceHolder.updateSubEnterMethod("feed");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        C1BKX.LIZLLL(params, refreshType);
        IPlayletCinemaService.LIZ.getClass();
        C1700620uFN.LIZ().LJIIIZ(refreshType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (Intrinsics.areEqual(this.a.LJ, "homepage_playlet_cinema")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            title();
            linkedHashMap.put("tab_name", "短剧");
            IPlayletCinemaService.LIZ.getClass();
            linkedHashMap.putAll(C1700620uFN.LIZ().LJIIJ());
            Map<String, String> commonLogParams = C1700620uFN.LIZ().getCommonLogParams();
            commonLogParams.remove("previous_page");
            linkedHashMap.putAll(commonLogParams);
            return linkedHashMap;
        }
        return C1BKX.LIZ(event, publicMobParams);
    }
}
