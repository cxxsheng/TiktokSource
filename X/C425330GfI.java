package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0GfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425330GfI {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(List list) {
        boolean z;
        Map<String, String> mapLJIILJJIL;
        boolean z2;
        String strValueOf;
        boolean z3;
        Unit unit;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject((String) it.next()).optJSONObject("trans_metrics");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator it2 = ((LinkedHashMap) CreativeMonitorExperiment.LJIILJJIL(jSONObjectOptJSONObject)).keySet().iterator();
                        while (it2.hasNext()) {
                            linkedHashMap.put((String) it2.next(), "");
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.rec2.CreativeEffectRecommendMobHelper", "bizExtraListToMobParams", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (list != null) {
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                try {
                    if (str.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        Iterator it4 = linkedHashMap.keySet().iterator();
                        while (it4.hasNext()) {
                            linkedHashMap.put((String) it4.next(), "0");
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("trans_metrics");
                        if (jSONObjectOptJSONObject2 != null) {
                            mapLJIILJJIL = CreativeMonitorExperiment.LJIILJJIL(jSONObjectOptJSONObject2);
                        } else {
                            mapLJIILJJIL = null;
                        }
                        if (mapLJIILJJIL != null && !mapLJIILJJIL.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            Iterator it5 = linkedHashMap.keySet().iterator();
                            while (it5.hasNext()) {
                                linkedHashMap.put((String) it5.next(), "0");
                            }
                        } else {
                            for (String str2 : linkedHashMap.keySet()) {
                                for (String str3 : mapLJIILJJIL.keySet()) {
                                    if (!linkedHashMap.containsKey(str3)) {
                                        strValueOf = "0";
                                    } else {
                                        strValueOf = String.valueOf(mapLJIILJJIL.get(str3));
                                    }
                                    CharSequence charSequence = (CharSequence) linkedHashMap.get(str3);
                                    if (charSequence != null && charSequence.length() != 0) {
                                        z3 = false;
                                    } else {
                                        z3 = true;
                                    }
                                    if (z3) {
                                        linkedHashMap.put(str3, strValueOf);
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append((String) linkedHashMap.get(str3));
                                        sb.append(',');
                                        sb.append(strValueOf);
                                        linkedHashMap.put(str3, StringBuilderCache.release(sb));
                                    }
                                }
                            }
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.mon.rec2.CreativeEffectRecommendMobHelper", "bizExtraListToMobParams", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        return linkedHashMap;
    }

    public static void LIZIZ(String str, String str2, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        if (creativeRecommendEffectMobModel != null) {
            List<String> editStickerBizList = creativeRecommendEffectMobModel.getEditStickerBizList();
            if (editStickerBizList != null) {
                editStickerBizList.clear();
            }
            List<String> editTemplateBizList = creativeRecommendEffectMobModel.getEditTemplateBizList();
            if (editTemplateBizList != null) {
                editTemplateBizList.clear();
            }
        }
        if (str != null && str.length() != 0 && creativeRecommendEffectMobModel != null) {
            if (creativeRecommendEffectMobModel.getEditStickerBizList() == null) {
                if (creativeRecommendEffectMobModel != null) {
                    creativeRecommendEffectMobModel.setEditStickerBizList(new ArrayList());
                } else {
                    return;
                }
            } else if (creativeRecommendEffectMobModel == null) {
                return;
            }
            List<String> editStickerBizList2 = creativeRecommendEffectMobModel.getEditStickerBizList();
            if (editStickerBizList2 != null && str.length() > 0) {
                if (str2 == null) {
                    str2 = "";
                }
                editStickerBizList2.add(str2);
            }
        }
    }

    public static void LIZJ(String str, String str2, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel) {
        if (creativeRecommendEffectMobModel != null) {
            List<String> editTemplateBizList = creativeRecommendEffectMobModel.getEditTemplateBizList();
            if (editTemplateBizList != null) {
                editTemplateBizList.clear();
            }
            List<String> editStickerBizList = creativeRecommendEffectMobModel.getEditStickerBizList();
            if (editStickerBizList != null) {
                editStickerBizList.clear();
            }
        }
        if (str != null && str.length() != 0 && creativeRecommendEffectMobModel != null) {
            if (creativeRecommendEffectMobModel.getEditTemplateBizList() == null) {
                if (creativeRecommendEffectMobModel != null) {
                    creativeRecommendEffectMobModel.setEditTemplateBizList(new ArrayList());
                } else {
                    return;
                }
            } else if (creativeRecommendEffectMobModel == null) {
                return;
            }
            List<String> editTemplateBizList2 = creativeRecommendEffectMobModel.getEditTemplateBizList();
            if (editTemplateBizList2 != null && str.length() > 0) {
                if (str2 == null) {
                    str2 = "";
                }
                editTemplateBizList2.add(str2);
            }
        }
    }

    public static void LIZLLL(CreativeRecommendEffectMobModel creativeRecommendEffectMobModel, String str, String str2, boolean z) {
        List<String> recordStickerBizList;
        if (z && creativeRecommendEffectMobModel != null && (recordStickerBizList = creativeRecommendEffectMobModel.getRecordStickerBizList()) != null) {
            recordStickerBizList.clear();
        }
        if (str != null && str.length() != 0 && creativeRecommendEffectMobModel != null) {
            if (creativeRecommendEffectMobModel.getRecordStickerBizList() == null) {
                if (creativeRecommendEffectMobModel != null) {
                    creativeRecommendEffectMobModel.setRecordStickerBizList(new ArrayList());
                } else {
                    return;
                }
            } else if (creativeRecommendEffectMobModel == null) {
                return;
            }
            List<String> recordStickerBizList2 = creativeRecommendEffectMobModel.getRecordStickerBizList();
            if (recordStickerBizList2 != null && str.length() > 0) {
                if (str2 == null) {
                    str2 = "";
                }
                recordStickerBizList2.add(str2);
            }
        }
    }
}
