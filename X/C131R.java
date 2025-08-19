package X;

import com.ss.android.ugc.aweme.ml.ab.OnePlaytimePredictRealConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.131R, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C131R implements InterfaceC19961812wn {
    public final OnePlaytimePredictRealConfig a;

    public C131R(OnePlaytimePredictRealConfig config, SmartSceneConfig sceneConfig) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.a = config;
        sceneConfig.setRealTriggerType(config.getTrackType());
        sceneConfig.nextRealCnt = config.getOffset() + config.getCount();
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        int iIntValue;
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        ArrayList<String> arrayListLIZJ = C19935812sb.LJIIL.LJIIIIZZ.LIZJ(this.a.getCount(), null, false);
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = arrayListLIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            int iLJ = C19948712ug.LJ(C19939612tD.LJ(it.next()), "playtime", 0);
            if (iLJ > 0) {
                arrayList.add(0, Integer.valueOf(iLJ));
            }
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        int type = this.a.getType();
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            if (type != 5) {
                                iIntValue = 0;
                            } else {
                                CollectionsKt__MutableCollectionsJVMKt.sort(arrayList);
                                Object obj = arrayList.get(arrayList.size() / 2);
                                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                iIntValue = ((Number) obj).intValue();
                            }
                        } else {
                            Iterator it2 = arrayList.iterator();
                            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                            iIntValue = 1000000000;
                            while (it2.hasNext()) {
                                Object next = it2.next();
                                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                int iIntValue2 = ((Number) next).intValue();
                                if (iIntValue2 < iIntValue) {
                                    iIntValue = iIntValue2;
                                }
                            }
                        }
                    } else {
                        Iterator it3 = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        iIntValue = 0;
                        while (it3.hasNext()) {
                            Object next2 = it3.next();
                            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                            int iIntValue3 = ((Number) next2).intValue();
                            if (iIntValue3 > iIntValue) {
                                iIntValue = iIntValue3;
                            }
                        }
                    }
                } else {
                    Iterator it4 = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                    int iIntValue4 = 0;
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                        iIntValue4 += ((Number) next3).intValue();
                    }
                    iIntValue = iIntValue4 / arrayList.size();
                }
            } else {
                Iterator it5 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                iIntValue = 0;
                while (it5.hasNext()) {
                    Object next4 = it5.next();
                    Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                    iIntValue += ((Number) next4).intValue();
                }
            }
            if (iIntValue >= this.a.getDuration()) {
                str = "gt";
            } else {
                str = "lt";
            }
            jSONObject.put("ss_result", str);
            jSONObject.put("ff_result", Float.valueOf(iIntValue));
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it6 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
        while (it6.hasNext()) {
            Object next5 = it6.next();
            Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
            jSONArray.put(((Number) next5).intValue());
        }
        jSONObject.put("ss_result", jSONArray.toString());
        return false;
    }
}
