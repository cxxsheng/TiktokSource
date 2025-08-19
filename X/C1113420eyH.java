package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0eyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1113420eyH {
    public String LIZ = "";
    public List<C1113400eyF> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LIZ(JSONArray assetArray) {
        Intrinsics.checkNotNullParameter(assetArray, "assetArray");
        ArrayList arrayList = new ArrayList();
        int length = assetArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = assetArray.optJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "assetArray.optJSONObject(i)");
            C1113400eyF c1113400eyF = new C1113400eyF();
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            HashMap<String, Object> map = new HashMap<>();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                if (key != null) {
                    switch (key.hashCode()) {
                        case -899465762:
                            if (key.equals("slogan")) {
                                jSONObjectOptJSONObject.optString(key);
                                break;
                            } else {
                                break;
                            }
                        case 3355:
                            if (key.equals("id")) {
                                c1113400eyF.LIZIZ = jSONObjectOptJSONObject.optString(key);
                                break;
                            } else {
                                break;
                            }
                        case 116079:
                            if (key.equals("url")) {
                                jSONObjectOptJSONObject.optString(key);
                                break;
                            } else {
                                break;
                            }
                        case 3373707:
                            if (key.equals("name")) {
                                jSONObjectOptJSONObject.optString(key);
                                break;
                            } else {
                                break;
                            }
                        case 100313435:
                            if (key.equals("image")) {
                                jSONObjectOptJSONObject.optString(key);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                Object objOpt = jSONObjectOptJSONObject.opt(key);
                if (objOpt != null) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, objOpt);
                }
            }
            c1113400eyF.LIZJ = map;
            c1113400eyF.LIZ = this.LIZ;
            arrayList.add(c1113400eyF);
        }
        this.LIZIZ = arrayList;
    }
}
