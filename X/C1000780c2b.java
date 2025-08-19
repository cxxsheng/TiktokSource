package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0c2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000780c2b {
    public static final C1000780c2b LIZ = new C1000780c2b();
    public static C1000800c2d LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static NearbyCities.CityBean LJFF;
    public static NearbyCities.CityBean LJI;
    public static boolean LJII;
    public static NearbyCities.CityBean LJIIIIZZ;
    public static NearbyCities.CityBean LJIIIZ;
    public static NearbyCities.CityBean LJIIJ;
    public static NearbyCities.CityBean LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static final List<NearbyPageType> LJIILJJIL;
    public static volatile boolean LJIILL;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "NearbyCityRefreshManager_<clinit>_handler");
        LJII = true;
        LJIILIIL = true;
        LJIILJJIL = new ArrayList();
    }

    public static boolean LJFF() {
        String strName;
        NearbyPageType nearbyPageType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPostCityChangeEventIfNearbyVisible notifyNearByChange ... ");
        List<NearbyPageType> list = LJIILJJIL;
        NearbyPageType nearbyPageType2 = (NearbyPageType) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (nearbyPageType2 != null) {
            strName = nearbyPageType2.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(" , showDialogEvenIfNearbyAlreadyVisible = ");
        boolean z = C149300au.LIZ;
        sb.append(z);
        Logger.d("NearbyCityRefreshManage", StringBuilderCache.release(sb));
        if (!z || (nearbyPageType = (NearbyPageType) CollectionsKt___CollectionsKt.lastOrNull((List) list)) == null) {
            return false;
        }
        LIZIZ(nearbyPageType);
        return true;
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onInitCompleteEvent(C1A0R event) {
        Intrinsics.checkNotNullParameter(event, "event");
        CrashlyticsWrapper.log("NearbyCityRefreshManage", "onInitCompleteEvent");
        if (!LIZLLL) {
            LIZLLL = true;
            CrashlyticsWrapper.log("NearbyCityRefreshManage", "init manager");
            C999790c10.LIZ(C1000400c1z.LIZ, AFLambdaS321S0000000_23.get$arr$(47));
            TokenCert tokenCertWith = TokenCert.Companion.with("bpea-monitor_location_upload_for_opt_nearby_fmp");
            tokenCertWith.auth("nclf");
            C999790c10.LIZ(tokenCertWith, AFLambdaS321S0000000_23.get$arr$(48));
            if (LJIILL) {
                String str = C1001400c3b.LIZ;
                NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
                if (cityBeanLIZ != null) {
                    InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
                    C1021840caZ.LIZ.qj(cityBeanLIZ.nearbyLabelName);
                }
                C2401111IsM.LIZIZ.LLLLLJIL(1, cityBeanLIZ.nearbyLabelName, str);
                LJIILL = false;
            }
        }
    }

    public static void LIZIZ(NearbyPageType nearbyPageType) {
        String code;
        String code2;
        String code3;
        int i = C0GAG.LIZ[nearbyPageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    NearbyCities.CityBean cityBean = LJIIJ;
                    if (cityBean != null) {
                        String code4 = cityBean.getCode();
                        NearbyCities.CityBean cityBean2 = LJIIJJI;
                        if (cityBean2 != null) {
                            code3 = cityBean2.getCode();
                        } else {
                            code3 = null;
                        }
                        if (!TextUtils.equals(code4, code3)) {
                            C1006140cBF.LJIJI(LJIIJJI);
                            EventBusWrapper.post(new C990090blM(cityBean, 1, nearbyPageType, true));
                        }
                    }
                    LJIIJ = null;
                    LJIIJJI = null;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            NearbyCities.CityBean cityBean3 = LJIIIIZZ;
            if (cityBean3 != null) {
                String code5 = cityBean3.getCode();
                NearbyCities.CityBean cityBean4 = LJIIIZ;
                if (cityBean4 != null) {
                    code2 = cityBean4.getCode();
                } else {
                    code2 = null;
                }
                if (!TextUtils.equals(code5, code2)) {
                    C1006140cBF.LJIJI(LJIIIZ);
                    EventBusWrapper.post(new C990090blM(cityBean3, 1, nearbyPageType, true));
                } else {
                    EventBusWrapper.post(new C994460bsP(false, null, nearbyPageType, 47));
                }
            }
            LJIIIIZZ = null;
            LJIIIZ = null;
            return;
        }
        NearbyCities.CityBean cityBean5 = LJFF;
        if (cityBean5 != null) {
            String code6 = cityBean5.getCode();
            NearbyCities.CityBean cityBean6 = LJI;
            if (cityBean6 != null) {
                code = cityBean6.getCode();
            } else {
                code = null;
            }
            if (!TextUtils.equals(code6, code)) {
                C1006140cBF.LJIJI(LJI);
                EventBusWrapper.post(new C990090blM(cityBean5, 1, nearbyPageType, true));
            } else {
                EventBusWrapper.post(new C994460bsP(false, null, nearbyPageType, 47));
            }
        }
        LJFF = null;
        LJI = null;
    }

    public static boolean LIZ(NearbyCities.CityBean cityBean, NearbyCities.CityBean cityBean2) {
        String str = cityBean.currentPositionName;
        if ((str == null || TextUtils.equals(cityBean2.currentPositionName, str)) && TextUtils.equals(cityBean.getCode(), cityBean2.getCode())) {
            return false;
        }
        return true;
    }

    public static void LJ(C978470bSc c978470bSc, C993780brJ c993780brJ) {
        C978470bSc c978470bSc2 = (C978470bSc) c978470bSc.LIZIZ("result", "0", NearbyMonitorParameterType.METRIC);
        String str = c993780brJ.LIZ;
        if (str != null && str.length() != 0) {
            c978470bSc2.LIZIZ("error_msg", c993780brJ.LIZ, NearbyMonitorParameterType.METRIC);
        }
        String str2 = c993780brJ.LIZIZ;
        if (str2 != null && str2.length() != 0) {
            c978470bSc2.LIZIZ("error_code", c993780brJ.LIZIZ, NearbyMonitorParameterType.METRIC);
        }
        c978470bSc2.LJ();
    }

    public static void LIZJ(NearbyCities.CityBean city, NearbyPageType pageType) {
        MutableLiveData<NearbyCities.CityBean> mutableLiveData;
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (pageType == NearbyPageType.TAB_NEARBY) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCancelChangeCity: ");
            sb.append(city.nearbyTabName);
            CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb));
            C1000800c2d c1000800c2d = LIZIZ;
            if (c1000800c2d != null && (mutableLiveData = c1000800c2d.b) != null) {
                mutableLiveData.setValue(city);
            }
            LJII = false;
            return;
        }
        if (pageType != NearbyPageType.TAB_GROUP_BUY) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCancelChangeCity tab: ");
        sb2.append(city.grouponCityName);
        CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb2));
        LJIILIIL = false;
    }

    public static void LIZLLL(NearbyPageType pageType, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (z) {
            ArrayList arrayList = (ArrayList) LJIILJJIL;
            if (!arrayList.contains(pageType)) {
                arrayList.add(pageType);
            }
        } else {
            ArrayList arrayList2 = (ArrayList) LJIILJJIL;
            if (arrayList2.contains(pageType)) {
                arrayList2.remove(pageType);
            }
        }
        if (pageType == NearbyPageType.TAB_NEARBY) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNearbyUserVisible: ");
            sb.append(z);
            sb.append(", needRefresh: ");
            sb.append(LJ);
            CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb));
            if (z && LJ) {
                LJ = false;
                LIZIZ(pageType);
                return;
            }
            return;
        }
        if (pageType != NearbyPageType.TAB_GROUP_BUY) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onNearbyUserVisible tab: ");
        sb2.append(z);
        sb2.append(", needRefresh: ");
        sb2.append(LJIIL);
        CrashlyticsWrapper.log("NearbyCityRefreshManage", StringBuilderCache.release(sb2));
        if (!z || !LJIIL) {
            return;
        }
        LJIIL = false;
        LIZIZ(pageType);
    }
}
