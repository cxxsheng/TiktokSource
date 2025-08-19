package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.EffectTaskUtils;
import com.bytedance.creationkit.jni.NPGenericTemplateInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateFile;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0yty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879550yty {
    public static final String LIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        Object obj;
        boolean z;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
        String str = null;
        if (business_data == null) {
            obj = null;
        } else {
            obj = business_data.get("segment_info");
        }
        if (obj instanceof String) {
            str = (String) obj;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            return "";
        }
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("lv_extra", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(LV_EXTRA, \"\")");
        } catch (Throwable th) {
            th = th;
        }
        try {
            Result.m1866constructorimpl(jSONObject);
            return strOptString;
        } catch (Throwable th2) {
            th = th2;
            str2 = strOptString;
            CatcherTrace.reportThrowable(th, "c.b.cre8.ut.CKGenericTemplateModelExtKt", "getLvExtraStr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str2;
        }
    }

    public static final String LIZIZ(CKGenericTemplateModel cKGenericTemplateModel) {
        Object obj;
        boolean z;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
        String str = null;
        if (business_data == null) {
            obj = null;
        } else {
            obj = business_data.get("segment_info");
        }
        if (obj instanceof String) {
            str = (String) obj;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            return "";
        }
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("template_summary", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(TEMPLATE_SUMMARY, \"\")");
        } catch (Throwable th) {
            th = th;
        }
        try {
            Result.m1866constructorimpl(jSONObject);
            return strOptString;
        } catch (Throwable th2) {
            th = th2;
            str2 = strOptString;
            CatcherTrace.reportThrowable(th, "c.b.cre8.ut.CKGenericTemplateModelExtKt", "getNleSummaryStr", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str2;
        }
    }

    public static final String LIZJ(CKGenericTemplateModel cKGenericTemplateModel) {
        Object obj;
        boolean z;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
        String str = null;
        if (business_data == null) {
            obj = null;
        } else {
            obj = business_data.get("segment_info");
        }
        if (obj instanceof String) {
            str = (String) obj;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (z) {
            return "";
        }
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString("recommend", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(RECOMMEND, \"\")");
        } catch (Throwable th) {
            th = th;
        }
        try {
            Result.m1866constructorimpl(jSONObject);
            return strOptString;
        } catch (Throwable th2) {
            th = th2;
            str2 = strOptString;
            CatcherTrace.reportThrowable(th, "c.b.cre8.ut.CKGenericTemplateModelExtKt", "grec2str2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str2;
        }
    }

    public static final NPGenericTemplateInfo LIZLLL(CKGenericTemplateModel cKGenericTemplateModel) {
        NPGenericTemplateInfo.NPGenericTemplateType nPGenericTemplateType;
        String url;
        String md5;
        NPGenericTemplateInfo.NPGenericTemplateSubType nPGenericTemplateSubType;
        String str;
        CKGenericTemplateFile cKGenericTemplateFile;
        List<String> dependency;
        int i;
        ArrayList<String> arrayList;
        Object obj;
        String string;
        CKGenericTemplateFile cKGenericTemplateFile2;
        CKGenericTemplateFile cKGenericTemplateFile3;
        Intrinsics.checkNotNullParameter(cKGenericTemplateModel, "<this>");
        switch ((int) cKGenericTemplateModel.getType()) {
            case 1:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.LokiEffect;
                break;
            case 2:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.Xingtu;
                break;
            case 3:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.Vimo;
                break;
            case 4:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.XiangSu;
                break;
            case 5:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.XiangsuImage;
                break;
            case 6:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.Qingyan;
                break;
            default:
                nPGenericTemplateType = NPGenericTemplateInfo.NPGenericTemplateType.None;
                break;
        }
        String template_id = cKGenericTemplateModel.getTemplate_id();
        HashMap<String, CKGenericTemplateFile> file_map = cKGenericTemplateModel.getFile_map();
        Object obj2 = null;
        if (file_map != null && (cKGenericTemplateFile3 = file_map.get("file_info")) != null) {
            url = cKGenericTemplateFile3.getUrl();
        } else {
            url = null;
        }
        String str2 = "";
        if (url == null) {
            url = "";
        }
        HashMap<String, CKGenericTemplateFile> file_map2 = cKGenericTemplateModel.getFile_map();
        if (file_map2 == null || (cKGenericTemplateFile2 = file_map2.get("file_info")) == null || (md5 = cKGenericTemplateFile2.getMd5()) == null) {
            md5 = "";
        }
        NPGenericTemplateInfo nPGenericTemplateInfo = new NPGenericTemplateInfo(nPGenericTemplateType, template_id, url, md5);
        HashMap<String, CKGenericTemplateFile> file_map3 = cKGenericTemplateModel.getFile_map();
        if (file_map3 != null && (cKGenericTemplateFile = file_map3.get("file_info")) != null && (dependency = cKGenericTemplateFile.getDependency()) != null && (!dependency.isEmpty())) {
            if (C1874980ymb.LIZIZ) {
                NPGenericTemplateInfo.NPGenericTemplateType templateType = nPGenericTemplateInfo.getTemplateType();
                if (templateType == null) {
                    i = -1;
                } else {
                    i = C1879560ytz.LIZ[templateType.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        arrayList = new ArrayList<>(dependency);
                    } else {
                        arrayList = new ArrayList<>(dependency);
                        if (dependency.size() == 1) {
                            arrayList = EffectTaskUtils.convertToURSByDependencyStr((String) CollectionsKt___CollectionsKt.first((List) dependency));
                            Intrinsics.checkNotNullExpressionValue(arrayList, "convertToURSByDependencyStr(it.first())");
                        }
                    }
                } else {
                    Map<String, Object> business_data = cKGenericTemplateModel.getBusiness_data();
                    if (business_data != null && (obj = business_data.get("panel")) != null && (string = obj.toString()) != null && string.length() != 0) {
                        nPGenericTemplateInfo.getExtraMap().put("panel", string);
                    }
                    arrayList = new ArrayList<>(dependency);
                    if (dependency.size() == 1) {
                        arrayList = EffectTaskUtils.convertToURSByDependencyStr((String) CollectionsKt___CollectionsKt.first((List) dependency));
                        Intrinsics.checkNotNullExpressionValue(arrayList, "convertToURSByDependencyStr(it.first())");
                    }
                }
                nPGenericTemplateInfo.setUrsList(arrayList);
            } else {
                nPGenericTemplateInfo.setUrsList(new ArrayList<>(dependency));
            }
        }
        nPGenericTemplateInfo.setSummary(LIZIZ(cKGenericTemplateModel));
        nPGenericTemplateInfo.setLVExtra(LIZ(cKGenericTemplateModel));
        nPGenericTemplateInfo.setAIRecommendInfo(LIZJ(cKGenericTemplateModel));
        if (((int) cKGenericTemplateModel.getSub_type()) == 1) {
            nPGenericTemplateSubType = NPGenericTemplateInfo.NPGenericTemplateSubType.MusicBeats;
        } else {
            nPGenericTemplateSubType = NPGenericTemplateInfo.NPGenericTemplateSubType.None;
        }
        nPGenericTemplateInfo.setTemplateSubType(nPGenericTemplateSubType);
        Map<String, Object> business_data2 = cKGenericTemplateModel.getBusiness_data();
        if (business_data2 != null) {
            obj2 = business_data2.get("nle_template_json");
        }
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            str2 = str;
        }
        nPGenericTemplateInfo.setNLETemplateJson(str2);
        return nPGenericTemplateInfo;
    }
}
