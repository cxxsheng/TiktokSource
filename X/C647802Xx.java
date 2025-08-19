package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.safemode.SmartProtected.utils.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C647802Xx {
    public static final C647802Xx LIZ = new C647802Xx();

    static {
        C554701zC.LIZ(new Gson(), "{\n        \"exp_list\": [\n        {\n        \"key\": \"boot_finish\",\n        \"op\": \"eq\",\n        \"value\": true\n        },\n        {\n        \"key\": \"key2\",\n        \"op\": \"neq\",\n        \"value\": \"value2\"\n        },\n        {\n        \"key\": \"key3\",\n        \"op\": \"in\",\n        \"value\": [\"opt1\", \"opt2\", \"opt3\"]\n        }\n        ],\n        \"op_list\": \"and;and\"\n\n        }");
        C554701zC.LIZ(new Gson(), "{\n        \"exp_list\": [\n        {\n        \"key\": \"test_key\",\n        \"op\": \"neq\",\n        \"value\": \"test_value\"\n        }\n        ],\n        \"op_list\": \"\"\n\n        }");
        new JsonObject();
    }

    public static Predicate LIZ(JsonObject filterJson) {
        Object objFromJson;
        Intrinsics.checkNotNullParameter(filterJson, "filterJson");
        try {
            objFromJson = new Gson().fromJson((JsonElement) filterJson, (Class<Object>) C01N9.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sa.sm.ut.gs.gso", "saf1fj", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZ.getClass();
            LLog.LIZIZ("GsonExtension", "[safelyMap] error:", th);
            objFromJson = null;
        }
        final C01N9 c01n9 = (C01N9) objFromJson;
        if (c01n9 != null) {
            return new Predicate() { // from class: X.02Xt
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object func) {
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    List<C647602Xv> listFilterNotNull;
                    Intrinsics.checkNotNullParameter(func, "func");
                    List<C647602Xv> listLIZ = c01n9.LIZ();
                    Boolean boolValueOf = null;
                    if (listLIZ != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLIZ)) != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                        for (final C647602Xv c647602Xv : listFilterNotNull) {
                            c647602Xv.getClass();
                            arrayList.add(new Predicate() { // from class: X.02Xw
                                public final /* synthetic */ boolean b = true;

                                @Override // io.reactivex.functions.Predicate
                                public final boolean test(Object obj) {
                                    Function f = (Function) obj;
                                    Intrinsics.checkNotNullParameter(f, "f");
                                    String strLIZJ = c647602Xv.LIZJ();
                                    int iHashCode = strLIZJ.hashCode();
                                    if (iHashCode != 3244) {
                                        if (iHashCode != 3365) {
                                            if (iHashCode != 97893) {
                                                if (iHashCode != 108954) {
                                                    if (iHashCode == 109075 && strLIZJ.equals("nin")) {
                                                        Object objLIZLLL = c647602Xv.LIZLLL();
                                                        Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                                        if (!((List) objLIZLLL).contains(f.apply(c647602Xv.LIZ()))) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                } else if (strLIZJ.equals("neq")) {
                                                    if (!Intrinsics.areEqual(f.apply(c647602Xv.LIZ()), c647602Xv.LIZLLL())) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                            } else if (strLIZJ.equals("btw")) {
                                                Object objLIZLLL2 = c647602Xv.LIZLLL();
                                                Intrinsics.checkNotNull(objLIZLLL2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                                                float fM2316minOrThrow = CollectionsKt___CollectionsKt.m2316minOrThrow((Iterable<Float>) ((List) objLIZLLL2));
                                                Object objApply = f.apply(c647602Xv.LIZ());
                                                Intrinsics.checkNotNull(objApply, "null cannot be cast to non-null type kotlin.Float");
                                                if (fM2316minOrThrow < ((Float) objApply).floatValue()) {
                                                    float fM2308maxOrThrow = CollectionsKt___CollectionsKt.m2308maxOrThrow((Iterable<Float>) c647602Xv.LIZLLL());
                                                    Object objApply2 = f.apply(c647602Xv.LIZ());
                                                    Intrinsics.checkNotNull(objApply2, "null cannot be cast to non-null type kotlin.Float");
                                                    if (fM2308maxOrThrow > ((Float) objApply2).floatValue()) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                                return false;
                                            }
                                        } else if (strLIZJ.equals("in")) {
                                            Object objLIZLLL3 = c647602Xv.LIZLLL();
                                            Intrinsics.checkNotNull(objLIZLLL3, "null cannot be cast to non-null type kotlin.collections.List<*>");
                                            return ((List) objLIZLLL3).contains(f.apply(c647602Xv.LIZ()));
                                        }
                                    } else if (strLIZJ.equals("eq")) {
                                        return Intrinsics.areEqual(f.apply(c647602Xv.LIZ()), c647602Xv.LIZLLL());
                                    }
                                    return this.b;
                                }
                            });
                        }
                    } else {
                        arrayList = null;
                    }
                    if (c01n9.LIZIZ() != null) {
                        arrayList2 = new ArrayList(StringsKt__StringsKt.split$default((CharSequence) c01n9.LIZIZ(), new String[]{";"}, false, 0, 6, (Object) null));
                    } else {
                        arrayList2 = new ArrayList();
                    }
                    if (arrayList == null) {
                        return true;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        boolean zTest = ((Predicate) it.next()).test(func);
                        if (boolValueOf == null) {
                            boolValueOf = Boolean.valueOf(zTest);
                        } else if (!arrayList2.isEmpty()) {
                            boolean z = false;
                            String str = (String) arrayList2.remove(0);
                            if (str != null) {
                                int iHashCode = str.hashCode();
                                if (iHashCode != 3555) {
                                    if (iHashCode == 96727 && str.equals("and")) {
                                        if (boolValueOf.booleanValue() && zTest) {
                                            z = true;
                                        }
                                        boolValueOf = Boolean.valueOf(z);
                                    }
                                } else if (str.equals("or")) {
                                    if (boolValueOf.booleanValue() || zTest) {
                                        z = true;
                                    }
                                    boolValueOf = Boolean.valueOf(z);
                                }
                            }
                        }
                    }
                    if (boolValueOf == null) {
                        return true;
                    }
                    return boolValueOf.booleanValue();
                }
            };
        }
        return new Predicate() { // from class: X.02Xy
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return true;
            }
        };
    }
}
