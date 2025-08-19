package X;

import Y.ARunnableS147S0000000_10;
import Y.ARunnableS42S1200000_38;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.UserService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.userservice.bean.FollowDetailInfo;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class CallableC19358610hh implements Callable {
    public final /* synthetic */ C19358710hi a;
    public final /* synthetic */ FollowDetailInfo b;
    public final /* synthetic */ C19359710hs c;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C19358710hi c19358710hi = this.a;
        Aweme aweme = c19358710hi.LJIIIIZZ;
        String str = c19358710hi.LJIIIZ;
        C19359210hn c19359210hn = this.c.b;
        c19359210hn.b = c19358710hi.LIZJ;
        c19359210hn.d = -1;
        c19359210hn.e = c19358710hi.LJIIJJI;
        C556160Lkp.LIZ.LJJJJJ();
        C19342310f4 c19342310f4LIZ = BasicUserService.LIZ.LIZ(this.a.LIZ);
        if (c19342310f4LIZ != null) {
            C19342210f3<Integer> c19342210f3 = c19342310f4LIZ.LJIIIIZZ;
            if (c19342210f3.LIZIZ) {
                this.c.b.d = c19342210f3.LIZ.intValue();
            }
            C19342210f3<Integer> c19342210f32 = c19342310f4LIZ.LJIIIZ;
            if (c19342210f32.LIZIZ) {
                C19358710hi c19358710hi2 = this.a;
                if (c19358710hi2.LJIIJJI == -1) {
                    c19358710hi2.LJIIJJI = c19342210f32.LIZ.intValue();
                }
            }
        }
        C19358710hi c19358710hi3 = this.a;
        final String str2 = c19358710hi3.LJJ;
        try {
            int iLIZ = c19358710hi3.LJIJ;
            if (iLIZ <= 0) {
                iLIZ = C16EP.LIZ(c19358710hi3.LJI);
            }
            ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJ();
            ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJFF();
            IUserService iUserServiceLJJLIIIJ = UserService.LJJLIIIJ();
            C19358710hi c19358710hi4 = this.a;
            String str3 = c19358710hi4.LIZ;
            String str4 = c19358710hi4.LIZIZ;
            int i = c19358710hi4.LIZJ;
            int i2 = c19358710hi4.LIZLLL;
            String str5 = c19358710hi4.LJII;
            int i3 = c19358710hi4.LJ;
            String strLJI = C1006140cBF.LJI();
            C19358710hi c19358710hi5 = this.a;
            try {
                try {
                    try {
                        FollowStatus followStatusLJJIJL = iUserServiceLJJLIIIJ.LJJIJL(str3, str4, i, i2, iLIZ, str5, i3, strLJI, c19358710hi5.LJIIL, c19358710hi5.LJIILIIL, c19358710hi5.LJIILJJIL, this.b, c19358710hi5.LJFF, c19358710hi5.LJIJI, c19358710hi5.LJJI, c19358710hi5.LJJIFFI);
                        if (followStatusLJJIJL != null) {
                            followStatusLJJIJL.setFollowerStatus(this.a.LJIIJJI);
                            followStatusLJJIJL.setFollowFrom(this.a.LIZLLL);
                            followStatusLJJIJL.setEnterMethod(this.a.LJIIZILJ);
                            followStatusLJJIJL.setFollowFromPreviousPage(this.a.LJ);
                            followStatusLJJIJL.setFollowFromAid(this.a.LJII);
                        }
                        final C19358710hi c19358710hi6 = this.a;
                        AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.10hk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                CallableC19358610hh callableC19358610hh = this.a;
                                C19358710hi c19358710hi7 = c19358710hi6;
                                String str6 = str2;
                                CallScope callScope = (CallScope) obj;
                                callableC19358610hh.getClass();
                                callScope.on(3, new ARunnableS42S1200000_38(callableC19358610hh, c19358710hi7, str6, 0));
                                callScope.on(4, new ARunnableS42S1200000_38(callableC19358610hh, c19358710hi7, str6, 1));
                                return callScope.onDefault(new ARunnableS147S0000000_10(11));
                            }
                        });
                        C19359710hs c19359710hs = this.c;
                        C19358710hi c19358710hi7 = this.a;
                        int i4 = c19358710hi7.LIZJ;
                        String str6 = c19358710hi7.LJIIJ;
                        c19359710hs.getClass();
                        C19359710hs.LJIIJJI(i4, aweme, str, str6, followStatusLJJIJL);
                        return followStatusLJJIJL;
                    } catch (ApiServerException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pre.FollowPresenter$1$1", "cal", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                        if (e.getErrorCode() == 2149 && CommonAdDataBaseUtils.LJJJLL(aweme)) {
                            C19359710hs c19359710hs2 = this.c;
                            C19358710hi c19358710hi8 = this.a;
                            int i5 = c19358710hi8.LIZJ;
                            String str7 = c19358710hi8.LJIIJ;
                            FollowStatus followStatus = new FollowStatus(this.a.LIZ, 0, e.getErrorCode());
                            c19359710hs2.getClass();
                            C19359710hs.LJIIJJI(i5, aweme, str, str7, followStatus);
                        }
                        throw e;
                    }
                } catch (ApiServerException e2) {
                    e = e2;
                }
            } catch (ApiServerException e3) {
                e = e3;
            }
        } catch (ApiServerException e4) {
            e = e4;
        }
    }

    public CallableC19358610hh(C19359710hs c19359710hs, C19358710hi c19358710hi, FollowDetailInfo followDetailInfo) {
        this.c = c19359710hs;
        this.a = c19358710hi;
        this.b = followDetailInfo;
    }
}
