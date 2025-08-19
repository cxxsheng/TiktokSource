package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiCouponActivityStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.ui.publish.PoiStructInToolsLine;
import com.ss.ugc.aweme.poi.POIModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20832416Xf {
    public static final String LIZLLL(POIModel pOIModel) {
        if (pOIModel == null) {
            return null;
        }
        if (!TextUtils.isEmpty(pOIModel.getSourcePoiId())) {
            return pOIModel.getSourcePoiId();
        }
        return pOIModel.getSelectPoiId();
    }

    public static final String LJ(POIModel pOIModel) {
        if (pOIModel == null) {
            return null;
        }
        if (!TextUtils.isEmpty(pOIModel.getSourcePoiName())) {
            return pOIModel.getSourcePoiName();
        }
        return pOIModel.getSelectPoiName();
    }

    public static final Address LIZ(POIModel pOIModel) {
        String poiAddress;
        if (pOIModel != null && (poiAddress = pOIModel.getPoiAddress()) != null && poiAddress.length() != 0) {
            Intrinsics.checkNotNull(poiAddress);
            try {
                return (Address) new Gson().fromJson(pOIModel.getPoiAddress(), Address.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi34", "gpoiaddstr5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final PoiBackendType LIZIZ(POIModel pOIModel) {
        String poiBackendType;
        if (pOIModel != null && (poiBackendType = pOIModel.getPoiBackendType()) != null && poiBackendType.length() != 0) {
            Intrinsics.checkNotNull(poiBackendType);
            try {
                return (PoiBackendType) new Gson().fromJson(pOIModel.getPoiBackendType(), PoiBackendType.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi34", "gpoibac2tystr5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static final C1490100olp LIZJ(POIModel pOIModel) {
        Intrinsics.checkNotNullParameter(pOIModel, "<this>");
        String poiListInfo = pOIModel.getPoiListInfo();
        if (poiListInfo != null && poiListInfo.length() != 0) {
            Intrinsics.checkNotNull(poiListInfo);
            try {
                return (C1490100olp) C09E0.LIZ().fromJson(pOIModel.getPoiListInfo(), C1490100olp.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi34", "gpoiliistr5", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static final boolean LJFF(POIModel pOIModel) {
        if (pOIModel == null) {
            return true;
        }
        String selectPoiId = pOIModel.getSelectPoiId();
        if (selectPoiId == null || selectPoiId.length() == 0) {
            String sourcePoiId = pOIModel.getSourcePoiId();
            if (sourcePoiId == null || sourcePoiId.length() == 0) {
                String poiRatingId = pOIModel.getPoiRatingId();
                if (poiRatingId == null || poiRatingId.length() == 0) {
                    String poiListInfo = pOIModel.getPoiListInfo();
                    if (poiListInfo == null || poiListInfo.length() == 0) {
                        String poiId = pOIModel.getPoiId();
                        if (poiId == null || poiId.length() == 0) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final void LJI(POIModel pOIModel, String str) {
        Long lValueOf;
        Double dValueOf;
        String poiLongitude;
        String poiLatitude;
        String id;
        Intrinsics.checkNotNullParameter(pOIModel, "<this>");
        if (str != null && str.length() != 0) {
            try {
                PoiStructInToolsLine poiStructInToolsLineFromJson = PoiStructInToolsLine.fromJson(str);
                if (poiStructInToolsLineFromJson == null) {
                    C1349630l7G.LIZJ(pOIModel, str);
                    return;
                }
                if (poiStructInToolsLineFromJson.poi != null && !TextUtils.isEmpty(poiStructInToolsLineFromJson.getPoiId()) && !TextUtils.isEmpty(poiStructInToolsLineFromJson.getPoiName())) {
                    if (PoiStructInToolsLine.hasPoiActivity(poiStructInToolsLineFromJson)) {
                        PoiCouponActivityStruct poiCouponActivityStruct = poiStructInToolsLineFromJson.poiActivity;
                        Double dValueOf2 = null;
                        if (poiCouponActivityStruct != null && (id = poiCouponActivityStruct.getId()) != null) {
                            lValueOf = Long.valueOf(Long.parseLong(id));
                        } else {
                            lValueOf = null;
                        }
                        pOIModel.setActivityId(lValueOf);
                        pOIModel.setActivityTitle(poiStructInToolsLineFromJson.poiActivity.getTitle());
                        pOIModel.setSourcePoiId(poiStructInToolsLineFromJson.getPoiId());
                        pOIModel.setSourcePoiName(poiStructInToolsLineFromJson.getPoiName());
                        PoiStruct poiStruct = poiStructInToolsLineFromJson.poi;
                        if (poiStruct != null && (poiLatitude = poiStruct.getPoiLatitude()) != null) {
                            dValueOf = Double.valueOf(Double.parseDouble(poiLatitude));
                        } else {
                            dValueOf = null;
                        }
                        pOIModel.setPoiLatitude(dValueOf);
                        PoiStruct poiStruct2 = poiStructInToolsLineFromJson.poi;
                        if (poiStruct2 != null && (poiLongitude = poiStruct2.getPoiLongitude()) != null) {
                            dValueOf2 = Double.valueOf(Double.parseDouble(poiLongitude));
                        }
                        pOIModel.setPoiLongitude(dValueOf2);
                        return;
                    }
                    pOIModel.setSelectPoiId(poiStructInToolsLineFromJson.getPoiId());
                    pOIModel.setSelectPoiName(poiStructInToolsLineFromJson.getPoiName());
                    pOIModel.setPoiRatingId(poiStructInToolsLineFromJson.mPoiRateId);
                    pOIModel.setPoiRatingDesc(poiStructInToolsLineFromJson.mPoiRatePrompt);
                    return;
                }
                C1349630l7G.LIZJ(pOIModel, str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.pu.poi34", "ufpoiid", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
