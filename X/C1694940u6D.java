package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.payment.MixNewPaymentStatusType;
import com.ss.android.ugc.aweme.payment.SeriesNewPaymentStatusType;
import com.ss.ugc.aweme.EntVIPConfig;
import com.ss.ugc.aweme.EntVIPDataStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesRightsInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694940u6D {
    public static final boolean LIZIZ(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 == null || seriesStructV2.contentSubType <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIIZZ(SeriesStructV2 seriesStructV2) {
        MixChargeStruct mixChargeStruct;
        if (seriesStructV2 == null || (mixChargeStruct = seriesStructV2.chargeInfo) == null || mixChargeStruct.chargeType <= 0) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 == null) {
            return false;
        }
        if (seriesStructV2.enableUseNewEntData) {
            SeriesRightsInfo seriesRightsInfo = seriesStructV2.rightsInfo;
            if (seriesRightsInfo == null) {
                return false;
            }
            return seriesRightsInfo.hasPaid;
        }
        MixChargeStruct mixChargeStruct = seriesStructV2.chargeInfo;
        if (mixChargeStruct == null) {
            return false;
        }
        return mixChargeStruct.hasPaid;
    }

    public static final boolean LJFF(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 != null) {
            if (seriesStructV2.enableUseNewEntData) {
                List<Integer> list = seriesStructV2.seriesPaidTypeList;
                if (list != null && list.contains(2)) {
                    return true;
                }
                return false;
            }
            if (seriesStructV2.isIaa == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJII(SeriesStructV2 seriesStructV2) {
        List<Integer> list;
        if (seriesStructV2 == null || (list = seriesStructV2.seriesPaidTypeList) == null || !list.contains(7)) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIIZ(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 != null) {
            if (seriesStructV2.enableUseNewEntData) {
                List<Integer> list = seriesStructV2.seriesPaidTypeList;
                if (list != null && list.contains(4)) {
                    return true;
                }
                return false;
            }
            if (seriesStructV2.preAccessData != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(MixStruct mixStruct) {
        if (mixStruct != null) {
            MixChargeStruct mixChargeStruct = mixStruct.chargeInfo;
            if (mixChargeStruct != null && mixChargeStruct.chargeType == MixNewPaymentStatusType.PAYMENT_MIX.getValue()) {
                return true;
            }
            MixChargeStruct mixChargeStruct2 = mixStruct.chargeInfo;
            if (mixChargeStruct2 != null && mixChargeStruct2.chargeType == MixNewPaymentStatusType.PAYMENT_MIX_WITHOUT_PAY.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZLLL(SeriesStructV2 seriesStructV2) {
        if (seriesStructV2 != null) {
            MixChargeStruct mixChargeStruct = seriesStructV2.chargeInfo;
            if (mixChargeStruct != null && mixChargeStruct.chargeType == SeriesNewPaymentStatusType.PAYMENT_SERIES.getValue()) {
                return true;
            }
            MixChargeStruct mixChargeStruct2 = seriesStructV2.chargeInfo;
            if (mixChargeStruct2 != null && mixChargeStruct2.chargeType == SeriesNewPaymentStatusType.PAYMENT_SERIES_WITHOUT_PAY.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final Boolean LJI(SeriesStructV2 seriesStructV2) {
        boolean z = false;
        if (seriesStructV2 != null) {
            if (seriesStructV2.enableUseNewEntData) {
                List<Integer> list = seriesStructV2.seriesPaidTypeList;
                if (list != null) {
                    return Boolean.valueOf(list.contains(1));
                }
                return null;
            }
            Integer num = seriesStructV2.isChargeSeries;
            if (num != null && num.intValue() == 1) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final boolean LJIIJ(SeriesStructV2 seriesStructV2) {
        List<EntVIPConfig> list;
        if (seriesStructV2 != null) {
            if (seriesStructV2.enableUseNewEntData) {
                List<Integer> list2 = seriesStructV2.seriesPaidTypeList;
                if (list2 != null && list2.contains(3)) {
                    return true;
                }
                return false;
            }
            EntVIPDataStruct entVIPDataStruct = seriesStructV2.entVipData;
            if (entVIPDataStruct != null && (list = entVIPDataStruct.entVipConfigs) != null) {
                return true ^ list.isEmpty();
            }
            return false;
        }
        return false;
    }

    public static final boolean LJIIJJI(SeriesStructV2 seriesStructV2) {
        EntVIPDataStruct entVIPDataStruct;
        List<EntVIPConfig> list;
        if (seriesStructV2 != null && (entVIPDataStruct = seriesStructV2.entVipData) != null && (list = entVIPDataStruct.entVipConfigs) != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((EntVIPConfig) it.next()).hasPaid) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final Integer LIZ(MixStruct mixStruct) {
        String str;
        boolean z;
        Object objCreateFailure;
        Object obj = null;
        if (mixStruct == null || (str = mixStruct.extra) == null) {
            return null;
        }
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            String strOptString = new JSONObject(str).optString("content_sub_type");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() <= 0) {
                z2 = false;
            }
            if (!z2) {
                strOptString = null;
            }
            if (strOptString == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = C099H.LIZ(strOptString);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pay.uti.SeriesBasicExtKt", "contentSubType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }
}
