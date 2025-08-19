package X;

import com.bytedance.imc.resource.model.AdjustType;
import com.bytedance.imc.resource.utils.DynamicUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.12q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19919712q0 {
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0eyH, X.12pz, X.12q1, java.lang.Object] */
    public static final List<C1113420eyH> LIZ(JSONObject resourceObject) throws Exception {
        Intrinsics.checkNotNullParameter(resourceObject, "resourceObject");
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = resourceObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            JSONObject jSONObjectOptJSONObject = resourceObject.optJSONObject(key);
            if (jSONObjectOptJSONObject != null) {
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_dynamic");
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("is_test");
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("asset_list");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("display_type");
                if (zOptBoolean && !zOptBoolean2) {
                    AdjustType adjustType = C19919912q2.LIZ(jSONObjectOptJSONObject.optInt("dynamic_type"));
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("dynamic_reset");
                    int iOptInt3 = jSONObjectOptJSONObject.optInt("dynamic_cnt");
                    if (iOptInt == 1) {
                        ?? r1 = new C19919812q1() { // from class: X.12pz
                            public final void LJ() {
                                ArrayList arrayList2 = new ArrayList();
                                int size = this.LJ.size();
                                for (int i = 0; i < size; i++) {
                                    arrayList2.add(this.LIZIZ.get(this.LJ.get(i).intValue()));
                                }
                                this.LIZIZ = arrayList2;
                            }

                            public final void LJFF(JSONArray assetArray) {
                                Intrinsics.checkNotNullParameter(assetArray, "assetArray");
                                LIZ(assetArray);
                                LIZJ();
                                if (this.LIZIZ.isEmpty()) {
                                    return;
                                }
                                AtomicBoolean atomicBoolean = DynamicUtils.LIZ;
                                C19919812q1 c19919812q1LIZJ = DynamicUtils.LIZJ(this.LIZ);
                                if (!LIZLLL(c19919812q1LIZJ)) {
                                    if (c19919812q1LIZJ != null) {
                                        List<Integer> list = c19919812q1LIZJ.LJ;
                                        Intrinsics.checkNotNullParameter(list, "<set-?>");
                                        this.LJ = list;
                                        List<String> list2 = c19919812q1LIZJ.LJI;
                                        Intrinsics.checkNotNullParameter(list2, "<set-?>");
                                        this.LJI = list2;
                                        this.LJIIIIZZ = c19919812q1LIZJ.LJIIIIZZ;
                                        DynamicUtils.LIZ(this);
                                    }
                                    LJ();
                                    return;
                                }
                                if (c19919812q1LIZJ != null && this.LIZJ == c19919812q1LIZJ.LIZJ && this.LIZLLL == c19919812q1LIZJ.LIZLLL) {
                                    LIZIZ(c19919812q1LIZJ);
                                    this.LJIIIIZZ = c19919812q1LIZJ.LJIIIIZZ;
                                    DynamicUtils.LIZ(this);
                                } else {
                                    this.LJI = new ArrayList();
                                    List<Integer> mutableList = CollectionsKt___CollectionsKt.toMutableList(CollectionsKt__CollectionsKt.getIndices(this.LJFF));
                                    Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
                                    this.LJ = mutableList;
                                    this.LJIIIIZZ = System.currentTimeMillis();
                                    DynamicUtils.LIZIZ(this);
                                }
                                DynamicUtils.LIZLLL(this, true);
                                LJ();
                            }
                        };
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        r1.LIZ = key;
                        Intrinsics.checkNotNullParameter(C0IQ7.LIZ(iOptInt), "<set-?>");
                        r1.LJII = iOptInt2;
                        Intrinsics.checkNotNullParameter(adjustType, "adjustType");
                        r1.LIZJ = adjustType;
                        r1.LIZLLL = iOptInt3;
                        r1.LJFF(jSONArrayOptJSONArray);
                        arrayList.add(r1);
                    } else {
                        C19919812q1 c19919812q1 = new C19919812q1();
                        Intrinsics.checkNotNullExpressionValue(key, "key");
                        c19919812q1.LIZ = key;
                        Intrinsics.checkNotNullParameter(C0IQ7.LIZ(iOptInt), "<set-?>");
                        c19919812q1.LJII = iOptInt2;
                        Intrinsics.checkNotNullParameter(adjustType, "adjustType");
                        c19919812q1.LIZJ = adjustType;
                        c19919812q1.LIZLLL = iOptInt3;
                        c19919812q1.LIZ(jSONArrayOptJSONArray);
                        c19919812q1.LIZJ();
                        if (!c19919812q1.LIZIZ.isEmpty()) {
                            AtomicBoolean atomicBoolean = DynamicUtils.LIZ;
                            C19919812q1 c19919812q1LIZJ = DynamicUtils.LIZJ(c19919812q1.LIZ);
                            if (c19919812q1.LIZLLL(c19919812q1LIZJ)) {
                                if (c19919812q1LIZJ != null && c19919812q1.LIZJ == c19919812q1LIZJ.LIZJ && c19919812q1.LIZLLL == c19919812q1LIZJ.LIZLLL) {
                                    c19919812q1.LIZIZ(c19919812q1LIZJ);
                                    c19919812q1.LJIIIIZZ = c19919812q1LIZJ.LJIIIIZZ;
                                    DynamicUtils.LIZ(c19919812q1);
                                } else {
                                    c19919812q1.LJI = new ArrayList();
                                    c19919812q1.LJ = CollectionsKt___CollectionsKt.toMutableList(CollectionsKt__CollectionsKt.getIndices(c19919812q1.LJFF));
                                    c19919812q1.LJIIIIZZ = System.currentTimeMillis();
                                    DynamicUtils.LIZIZ(c19919812q1);
                                }
                                List<C1113400eyF> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c19919812q1.LIZIZ.get(c19919812q1.LJ.get(0).intValue()));
                                Intrinsics.checkNotNullParameter(listListOf, "<set-?>");
                                c19919812q1.LIZIZ = listListOf;
                                DynamicUtils.LIZLLL(c19919812q1, true);
                            } else if (c19919812q1LIZJ != null) {
                                c19919812q1.LJIIIIZZ = c19919812q1LIZJ.LJIIIIZZ;
                                c19919812q1.LJ = c19919812q1LIZJ.LJ;
                                c19919812q1.LJI = c19919812q1LIZJ.LJI;
                                DynamicUtils.LIZ(c19919812q1);
                                if (!c19919812q1.LJ.isEmpty()) {
                                    List<C1113400eyF> listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(c19919812q1.LIZIZ.get(c19919812q1.LJ.get(0).intValue()));
                                    Intrinsics.checkNotNullParameter(listListOf2, "<set-?>");
                                    c19919812q1.LIZIZ = listListOf2;
                                } else {
                                    List<C1113400eyF> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    Intrinsics.checkNotNullParameter(listEmptyList, "<set-?>");
                                    c19919812q1.LIZIZ = listEmptyList;
                                }
                            }
                        }
                        arrayList.add(c19919812q1);
                    }
                } else {
                    C1113420eyH c1113420eyH = new C1113420eyH();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    c1113420eyH.LIZ = key;
                    Intrinsics.checkNotNullParameter(C0IQ7.LIZ(iOptInt), "<set-?>");
                    c1113420eyH.LIZ(jSONArrayOptJSONArray);
                    arrayList.add(c1113420eyH);
                }
            }
        }
        return arrayList;
    }
}
