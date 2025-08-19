package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0DZG, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DZG {
    public static final Map<String, Object> LIZ(String str) {
        Object objCreateFailure;
        if (str != null) {
            Object objEmptyMap = null;
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, Map.class);
                if (objFromJson instanceof Map) {
                    objCreateFailure = (Map) objFromJson;
                } else {
                    objCreateFailure = null;
                }
                if (objCreateFailure == null) {
                    objCreateFailure = MapsKt__MapsKt.emptyMap();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.ShopSlcUtilKt", "buildSliceCardActionData", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                objEmptyMap = objCreateFailure;
            }
            if (objEmptyMap == null) {
                objEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Map<String, Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("slice_item_actions", objEmptyMap));
            if (mapMapOf != null) {
                return mapMapOf;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Map<String, Object> LIZIZ(String str) {
        Object objCreateFailure;
        if (str != null) {
            Object objEmptyMap = null;
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, Map.class);
                if (objFromJson instanceof Map) {
                    objCreateFailure = (Map) objFromJson;
                } else {
                    objCreateFailure = null;
                }
                if (objCreateFailure == null) {
                    objCreateFailure = MapsKt__MapsKt.emptyMap();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.ShopSlcUtilKt", "buildSliceCardExtra", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                objEmptyMap = objCreateFailure;
            }
            if (objEmptyMap == null) {
                objEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Map<String, Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("slice_item_extra", objEmptyMap));
            if (mapMapOf != null) {
                return mapMapOf;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static final Map<String, Object> LIZJ(String str) {
        Object objCreateFailure;
        if (str != null) {
            Object obj = null;
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, Map.class);
                if (objFromJson instanceof Map) {
                    objCreateFailure = (Map) objFromJson;
                } else {
                    objCreateFailure = null;
                }
                if (objCreateFailure == null) {
                    objCreateFailure = MapsKt__MapsKt.emptyMap();
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.ShopSlcUtilKt", "buildSliceCardStatesData", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Map mapEmptyMap = (Map) obj;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(mapEmptyMap);
            if (mutableMap != null) {
                return mutableMap;
            }
        }
        return new LinkedHashMap();
    }

    public static final ECUrlModel LIZLLL(Map<String, ? extends Object> map) {
        String string;
        Object obj;
        List<String> list;
        Object obj2;
        Number number;
        int iIntValue;
        Object obj3;
        String string2;
        Object obj4;
        long jLongValue;
        Object obj5;
        Number number2;
        Object obj6;
        Number number3;
        Object obj7;
        ECUrlModel eCUrlModel = new ECUrlModel();
        String string3 = null;
        if (map != null && (obj7 = map.get("uri")) != null) {
            string = obj7.toString();
        } else {
            string = null;
        }
        eCUrlModel.setUri(string);
        if (map != null) {
            obj = map.get("url_list");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        eCUrlModel.setUrlList(list);
        if (map != null) {
            obj2 = map.get("width");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Number) {
            number = (Number) obj2;
        } else {
            number = null;
        }
        int iIntValue2 = 0;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        eCUrlModel.setWidth(iIntValue);
        if (map != null) {
            obj3 = map.get("height");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof Number) && (number3 = (Number) obj3) != null) {
            iIntValue2 = number3.intValue();
        }
        eCUrlModel.setHeight(iIntValue2);
        if (map != null && (obj6 = map.get("url_key")) != null) {
            string2 = obj6.toString();
        } else {
            string2 = null;
        }
        eCUrlModel.setUrlKey(string2);
        if (map != null) {
            obj4 = map.get("data_size");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Number) && (number2 = (Number) obj4) != null) {
            jLongValue = number2.longValue();
        } else {
            jLongValue = 0;
        }
        eCUrlModel.setSize(jLongValue);
        if (map != null && (obj5 = map.get("file_hash")) != null) {
            string3 = obj5.toString();
        }
        eCUrlModel.setFileHash(string3);
        return eCUrlModel;
    }
}
