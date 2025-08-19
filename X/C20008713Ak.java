package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ml.Utils;
import com.ss.android.ml.process.MultiTaskOneTask;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: X.13Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20008713Ak {
    public static final C20008713Ak LIZIZ = new C20008713Ak();
    public final HashMap<String, InterfaceC20007913Ac> LIZ;

    public C20008713Ak() {
        HashMap<String, InterfaceC20007913Ac> map = new HashMap<>();
        this.LIZ = map;
        map.put("log", new InterfaceC20007913Ac() { // from class: X.13Ar
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                Iterator<String> it = interfaceC20010213Az.getArgs().iterator();
                while (it.hasNext()) {
                    if (C19945212u7.LIZIZ(it.next(), map2) != null) {
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf((float) Math.log(r0.floatValue())));
                    }
                }
            }
        });
        map.put("log1p", new InterfaceC20007913Ac() { // from class: X.13Ax
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                Iterator<String> it = interfaceC20010213Az.getArgs().iterator();
                while (it.hasNext()) {
                    if (C19945212u7.LIZIZ(it.next(), map2) != null) {
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf((float) Math.log1p(r0.floatValue() + 1.0f)));
                    }
                }
            }
        });
        map.put("sigmoid", new InterfaceC20007913Ac() { // from class: X.13Av
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                Iterator<String> it = interfaceC20010213Az.getArgs().iterator();
                while (it.hasNext()) {
                    if (C19945212u7.LIZIZ(it.next(), map2) != null) {
                        map2.put(interfaceC20010213Az.getFeature(), Double.valueOf(1.0d / (Math.exp(-r0.floatValue()) + 1.0d)));
                    }
                }
            }
        });
        map.put("div", new InterfaceC20007913Ac() { // from class: X.13Ay
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                float fFloatValue;
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> args = interfaceC20010213Az.getArgs();
                Number numberLIZIZ = C19945212u7.LIZIZ(args.get(0), map2);
                Number numberLIZLLL = C19945212u7.LIZLLL(C19945212u7.LIZ(args.get(1), map2));
                float fFloatValue2 = 0.0f;
                if (numberLIZIZ != null) {
                    fFloatValue = numberLIZIZ.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                if (numberLIZLLL != null) {
                    fFloatValue2 = numberLIZLLL.floatValue();
                }
                map2.put(interfaceC20010213Az.getFeature(), Float.valueOf(fFloatValue / fFloatValue2));
            }
        });
        map.put("max", new InterfaceC20007913Ac() { // from class: X.13Am
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                Iterator<String> it = args.iterator();
                while (it.hasNext()) {
                    Number numberLIZIZ = C19945212u7.LIZIZ(it.next(), map2);
                    if (numberLIZIZ != null) {
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf(Math.max(numberLIZIZ.floatValue(), oPTs.get(0).floatValue())));
                    }
                }
            }
        });
        map.put("min", new InterfaceC20007913Ac() { // from class: X.13An
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                Iterator<String> it = args.iterator();
                while (it.hasNext()) {
                    Number numberLIZIZ = C19945212u7.LIZIZ(it.next(), map2);
                    if (numberLIZIZ != null) {
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf(Math.min(numberLIZIZ.floatValue(), oPTs.get(0).floatValue())));
                    }
                }
            }
        });
        map.put("normalize", new InterfaceC20007913Ac() { // from class: X.13As
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                Iterator<String> it = args.iterator();
                while (it.hasNext()) {
                    Number numberLIZIZ = C19945212u7.LIZIZ(it.next(), map2);
                    if (numberLIZIZ != null) {
                        float fFloatValue = numberLIZIZ.floatValue();
                        float fFloatValue2 = oPTs.get(0).floatValue();
                        float fFloatValue3 = oPTs.get(1).floatValue();
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf((fFloatValue - fFloatValue3) / (fFloatValue2 - fFloatValue3)));
                    }
                }
            }
        });
        map.put("standardize", new InterfaceC20007913Ac() { // from class: X.13Aw
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                Iterator<String> it = args.iterator();
                while (it.hasNext()) {
                    Number numberLIZIZ = C19945212u7.LIZIZ(it.next(), map2);
                    if (numberLIZIZ != null) {
                        float fFloatValue = numberLIZIZ.floatValue();
                        float fFloatValue2 = oPTs.get(0).floatValue();
                        map2.put(interfaceC20010213Az.getFeature(), Float.valueOf((fFloatValue - fFloatValue2) / oPTs.get(1).floatValue()));
                    }
                }
            }
        });
        map.put("predict_regression", new InterfaceC20007913Ac() { // from class: X.13Ai
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                float[] fArr = c20008213Af.LIZIZ;
                List<Float> oPTs = c20008213Af.LJ.getOPTs();
                if (oPTs != null && oPTs.size() >= 2) {
                    float fFloatValue = oPTs.get(0).floatValue();
                    fArr[0] = (fArr[0] * fFloatValue) + oPTs.get(1).floatValue();
                }
            }
        });
        map.put("predict_bin", new InterfaceC20007913Ac() { // from class: X.13Ah
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                float[] fArr = c20008213Af.LIZIZ;
                InterfaceC20008013Ad interfaceC20008013Ad = c20008213Af.LJ;
                List<String> list = c20008213Af.LIZJ;
                List<Float> oPTs = interfaceC20008013Ad.getOPTs();
                List<String> labels = interfaceC20008013Ad.getLabels();
                if (labels != null && labels.size() == 2) {
                    if (oPTs != null && oPTs.size() > 0 && fArr[0] > oPTs.get(0).floatValue()) {
                        list.add(labels.get(1));
                    } else {
                        list.add(labels.get(0));
                    }
                }
            }
        });
        map.put("onehotEncode", new InterfaceC20007913Ac() { // from class: X.13Ap
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                String feature;
                String upperCase;
                float fFloatValue;
                int iIndexOf;
                float f;
                String upperCase2;
                String[] strArrSplit;
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> labels = interfaceC20010213Az.getLabels();
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                if (args != null) {
                    feature = args.get(0);
                } else {
                    feature = interfaceC20010213Az.getFeature();
                }
                Object objLIZ = C19945212u7.LIZ(feature, map2);
                if (objLIZ == null) {
                    upperCase = "";
                } else {
                    upperCase = objLIZ.toString().toUpperCase(Locale.getDefault());
                }
                if (oPTs != null) {
                    fFloatValue = oPTs.get(0).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                int i = (int) fFloatValue;
                int i2 = 0;
                loop0: while (true) {
                    if (i2 >= labels.size()) {
                        break;
                    }
                    if (labels.get(i2) == null) {
                        upperCase2 = "";
                    } else {
                        upperCase2 = labels.get(i2).toUpperCase(Locale.getDefault());
                    }
                    if (TextUtils.equals(upperCase2, upperCase)) {
                        i = i2;
                        break;
                    }
                    if (upperCase2.contains("|") && (strArrSplit = upperCase2.split("\\|")) != null) {
                        for (String str : strArrSplit) {
                            if (TextUtils.equals(str, upperCase)) {
                                i = i2;
                                break loop0;
                            }
                        }
                    }
                    i2++;
                }
                List<String> list = c20008213Af.LJFF;
                if (list != null && (iIndexOf = list.indexOf(feature)) >= 0) {
                    list.remove(feature);
                } else {
                    iIndexOf = -1;
                }
                for (int i3 = 0; i3 < labels.size(); i3++) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(feature);
                    sb.append("#");
                    sb.append(i3);
                    String strRelease = StringBuilderCache.release(sb);
                    if (i == i3) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    map2.put(strRelease, Float.valueOf(f));
                    if (list != null && !list.contains(strRelease)) {
                        if (iIndexOf >= 0) {
                            list.add(iIndexOf, strRelease);
                            iIndexOf++;
                        } else {
                            list.add(strRelease);
                        }
                    }
                }
            }
        });
        map.put("indexEncode", new InterfaceC20007913Ac() { // from class: X.13Ao
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                String feature;
                String upperCase;
                float fFloatValue;
                int iIndexOf;
                String upperCase2;
                String[] strArrSplit;
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<String> labels = interfaceC20010213Az.getLabels();
                List<String> args = interfaceC20010213Az.getArgs();
                List<Float> oPTs = interfaceC20010213Az.getOPTs();
                if (args != null) {
                    feature = args.get(0);
                } else {
                    feature = interfaceC20010213Az.getFeature();
                }
                Object objLIZ = C19945212u7.LIZ(feature, map2);
                if (objLIZ == null) {
                    upperCase = "";
                } else {
                    upperCase = objLIZ.toString().toUpperCase(Locale.getDefault());
                }
                if (oPTs != null) {
                    fFloatValue = oPTs.get(0).floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                int i = (int) fFloatValue;
                int i2 = 0;
                loop0: while (true) {
                    if (i2 >= labels.size()) {
                        break;
                    }
                    if (labels.get(i2) == null) {
                        upperCase2 = "";
                    } else {
                        upperCase2 = labels.get(i2).toUpperCase(Locale.getDefault());
                    }
                    if (TextUtils.equals(upperCase2, upperCase)) {
                        i = i2;
                        break;
                    }
                    if (upperCase2.contains("|") && (strArrSplit = upperCase2.split("\\|")) != null) {
                        for (String str : strArrSplit) {
                            if (TextUtils.equals(str, upperCase)) {
                                i = i2;
                                break loop0;
                            }
                        }
                    }
                    i2++;
                }
                List<String> list = c20008213Af.LJFF;
                if (list != null && (iIndexOf = list.indexOf(feature)) >= 0) {
                    list.remove(feature);
                } else {
                    iIndexOf = -1;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(feature);
                sb.append("#index");
                String strRelease = StringBuilderCache.release(sb);
                map2.put(strRelease, Float.valueOf(i));
                if (list != null && !list.contains(strRelease)) {
                    if (iIndexOf >= 0) {
                        list.add(iIndexOf, strRelease);
                    } else {
                        list.add(strRelease);
                    }
                }
            }
        });
        map.put("bucketOnehot", new InterfaceC20007913Ac() { // from class: X.13Aj
            /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
            @Override // X.InterfaceC20007913Ac
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C20008213Af r19) {
                /*
                    Method dump skipped, instructions count: 353
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20008613Aj.LIZ(X.13Af):void");
            }
        });
        map.put("bucketIndex", new InterfaceC20007913Ac() { // from class: X.13Al
            /* JADX WARN: Removed duplicated region for block: B:44:0x0149  */
            @Override // X.InterfaceC20007913Ac
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C20008213Af r18) {
                /*
                    Method dump skipped, instructions count: 334
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20008813Al.LIZ(X.13Af):void");
            }
        });
        map.put("predict_multi", new InterfaceC20007913Ac() { // from class: X.13Ag
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                float[] fArr = c20008213Af.LIZIZ;
                InterfaceC20008013Ad interfaceC20008013Ad = c20008213Af.LJ;
                List<String> list = c20008213Af.LIZJ;
                List<String> labels = interfaceC20008013Ad.getLabels();
                if (labels != null && labels.size() > 0) {
                    float f = 0.0f;
                    int i = 0;
                    for (int i2 = 0; i2 < labels.size(); i2++) {
                        if (i2 < fArr.length) {
                            float f2 = fArr[i2];
                            if (f <= f2) {
                                i = i2;
                                f = f2;
                            }
                        }
                    }
                    list.add(labels.get(i));
                }
            }
        });
        map.put("multi_task", new InterfaceC20007913Ac() { // from class: X.13Ae
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                float f;
                Object obj;
                float[][] fArr = c20008213Af.LJI;
                JSONObject jSONObject = c20008213Af.LJII;
                List<MultiTaskOneTask> tasks = c20008213Af.LJ.getTasks();
                if (tasks != null && fArr != null && jSONObject != null && tasks.size() == fArr.length) {
                    try {
                        HashMap<String, Object> map2 = c20008213Af.LIZ;
                        int i = 0;
                        int i2 = 0;
                        while (i2 < tasks.size()) {
                            MultiTaskOneTask multiTaskOneTask = tasks.get(i2);
                            float[] fArr2 = fArr[i2];
                            String str = multiTaskOneTask.op;
                            String str2 = "unknown";
                            if (str == null) {
                                str = "unknown";
                            }
                            String str3 = multiTaskOneTask.group;
                            if (str3 == null) {
                                str3 = "none";
                            }
                            String str4 = multiTaskOneTask.name;
                            if (str4 == null) {
                                str4 = "task-" + i2;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("name", str4);
                            jSONObject2.put("group", str3);
                            String str5 = multiTaskOneTask.target;
                            if (str5 != null && map2 != null && (obj = map2.get(str5)) != null) {
                                jSONObject2.put("target", obj);
                            }
                            jSONObject.put(str4, jSONObject2);
                            if (!"predict_regression".equals(str)) {
                                if ("predict_bin".equals(str)) {
                                    List<Float> list = multiTaskOneTask.opts;
                                    List<String> list2 = multiTaskOneTask.labels;
                                    float f2 = fArr2[i];
                                    double d = f2;
                                    jSONObject2.put("binaryValue", d);
                                    if (list2 != null && list2.size() == 2) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        double d2 = 1.0f - f2;
                                        jSONObject3.put(list2.get(0), d2);
                                        jSONObject3.put(list2.get(1), d);
                                        if (list != null && list.size() > 0 && f2 > list.get(0).floatValue()) {
                                            jSONObject2.put("value", d);
                                            jSONObject2.put("label", list2.get(1));
                                        } else {
                                            jSONObject2.put("value", d2);
                                            jSONObject2.put("label", list2.get(0));
                                        }
                                        jSONObject2.put("score_map", jSONObject3);
                                    }
                                } else if ("predict_multi".equals(str)) {
                                    List<String> list3 = multiTaskOneTask.labels;
                                    if (list3 != null && list3.size() > 0) {
                                        JSONObject jSONObject4 = new JSONObject();
                                        float f3 = 0.0f;
                                        int i3 = 0;
                                        for (int i4 = 0; i4 < list3.size(); i4++) {
                                            if (i4 < fArr2.length) {
                                                f = fArr2[i4];
                                                if (f3 <= f) {
                                                    i3 = i4;
                                                    f3 = f;
                                                }
                                            } else {
                                                f = 0.0f;
                                            }
                                            jSONObject4.put(list3.get(i4), f);
                                        }
                                        jSONObject2.put("value", f3);
                                        jSONObject2.put("label", list3.get(i3));
                                        jSONObject2.put("score_map", jSONObject4);
                                    }
                                }
                                str2 = "classify";
                            } else {
                                str2 = "regression";
                                List<Float> list4 = multiTaskOneTask.opts;
                                float fFloatValue = fArr2[i];
                                if (list4 != null && list4.size() >= 2) {
                                    fFloatValue = (fFloatValue * list4.get(i).floatValue()) + list4.get(1).floatValue();
                                }
                                jSONObject2.put("value", fFloatValue);
                            }
                            jSONObject2.put("type", str2);
                            i2++;
                            i = 0;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.ml.pro3.ope12.MultiTaskOP", "evaluate", "java/lang/Throwable", ProfileManager.VERSION);
                        C200073139w.LIZ("ml#evaluator", "MultiTaskOP evaluate error!", th);
                    }
                }
            }
        });
        map.put("embedding", new InterfaceC20007913Ac() { // from class: X.13Au
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                String feature = interfaceC20010213Az.getFeature();
                int length = interfaceC20010213Az.getLength();
                String type = interfaceC20010213Az.getType();
                Float[] fArr = new Float[length];
                for (int i = 0; i < length; i++) {
                    fArr[i] = Float.valueOf(0.0f);
                }
                try {
                    String str = (String) C19945212u7.LIZ("server_feature_embedding_map", map2);
                    if (!TextUtils.isEmpty(str)) {
                        String strOptString = new JSONObject(str).optString(feature);
                        if (!TextUtils.isEmpty(strOptString) && type != null && TextUtils.equals(type.toLowerCase(), "float16_hex")) {
                            C1292910jdm.LIZ(strOptString, fArr, length);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ml.pro3.ope12.EmbeddingOP", "evaluate", "java/lang/Throwable", ProfileManager.VERSION);
                    C200073139w.LIZ("ml#evaluator", "embedding evaluate error: ", th);
                }
                map2.put(feature, fArr);
            }
        });
        map.put("embedding_vector", new InterfaceC20007913Ac() { // from class: X.13At
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                String feature = interfaceC20010213Az.getFeature();
                int length = interfaceC20010213Az.getLength();
                String type = interfaceC20010213Az.getType();
                Float[] fArr = new Float[length];
                for (int i = 0; i < length; i++) {
                    fArr[i] = Float.valueOf(0.0f);
                }
                try {
                    ArrayList arrayList = (ArrayList) C19945212u7.LIZ("server_feature_embedding_vector", map2);
                    if (arrayList != null && !arrayList.isEmpty()) {
                        int vectorLength = interfaceC20010213Az.getVectorLength();
                        int vectorNum = interfaceC20010213Az.getVectorNum();
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < vectorNum && i2 < size; i2++) {
                            String str = (String) arrayList.get(i2);
                            if (!TextUtils.isEmpty(str)) {
                                String strOptString = new JSONObject(str).optString(feature);
                                if (!TextUtils.isEmpty(strOptString) && type != null && TextUtils.equals(type.toLowerCase(), "float16_hex")) {
                                    Float[] fArr2 = new Float[vectorLength];
                                    for (int i3 = 0; i3 < vectorLength; i3++) {
                                        fArr2[i3] = Float.valueOf(0.0f);
                                    }
                                    C1292910jdm.LIZ(strOptString, fArr2, vectorLength);
                                    for (int i4 = 0; i4 < vectorLength; i4++) {
                                        fArr[(i2 * vectorLength) + i4] = fArr2[i4];
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ml.pro3.ope12.EmbeddingVectorOP", "evaluate", "java/lang/Throwable", ProfileManager.VERSION);
                    C200073139w.LIZ("ml#evaluator", "embedding vector evaluate error: ", th);
                }
                if (Utils.LIZ) {
                    Arrays.toString(fArr);
                }
                map2.put(feature, fArr);
            }
        });
        map.put("subSearch", new InterfaceC20007913Ac() { // from class: X.13Aq
            @Override // X.InterfaceC20007913Ac
            public final void LIZ(C20008213Af c20008213Af) {
                String feature;
                String upperCase;
                int i;
                int iIndexOf;
                int i2;
                HashMap<String, Object> map2 = c20008213Af.LIZ;
                InterfaceC20010213Az interfaceC20010213Az = c20008213Af.LIZLLL;
                List<List<String>> targets = interfaceC20010213Az.getTargets();
                List<String> args = interfaceC20010213Az.getArgs();
                if (args != null) {
                    feature = args.get(0);
                } else {
                    feature = interfaceC20010213Az.getFeature();
                }
                Object objLIZ = C19945212u7.LIZ(feature, map2);
                if (objLIZ == null) {
                    upperCase = "";
                } else {
                    upperCase = objLIZ.toString().toUpperCase(Locale.getDefault());
                }
                int size = targets.size();
                int[] iArr = new int[size];
                int i3 = 0;
                while (true) {
                    i = -1;
                    if (i3 >= size) {
                        break;
                    }
                    List<String> list = targets.get(i3);
                    String[] strArr = (String[]) list.toArray(new String[list.size()]);
                    int length = strArr.length;
                    int i4 = 0;
                    int length2 = 0;
                    while (true) {
                        if (i4 < length) {
                            String str = strArr[i4];
                            int iIndexOf2 = upperCase.indexOf(str, length2);
                            if (iIndexOf2 == -1) {
                                i2 = 0;
                                break;
                            } else {
                                length2 = iIndexOf2 + str.length();
                                i4++;
                            }
                        } else {
                            i2 = 1;
                            break;
                        }
                    }
                    iArr[i3] = i2;
                    i3++;
                }
                List<String> list2 = c20008213Af.LJFF;
                if (list2 != null && (iIndexOf = list2.indexOf(feature)) >= 0) {
                    list2.remove(feature);
                    i = iIndexOf;
                }
                for (int i5 = 0; i5 < size; i5++) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(feature);
                    sb.append("#tgt");
                    sb.append(i5);
                    String strRelease = StringBuilderCache.release(sb);
                    map2.put(strRelease, Integer.valueOf(iArr[i5]));
                    if (list2 != null && !list2.contains(strRelease)) {
                        if (i >= 0) {
                            list2.add(i, strRelease);
                            i++;
                        } else {
                            list2.add(strRelease);
                        }
                    }
                }
            }
        });
    }
}
