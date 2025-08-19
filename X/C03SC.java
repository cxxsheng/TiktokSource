package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.03SC, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03SC {
    public static final Map<String, C03SB> LIZ;
    public static final Map<String, C03SB> LIZIZ;

    static {
        C03SI c03si = new C03SB() { // from class: X.03SI
            @Override // X.C03SB
            public final Object LIZIZ(Object value, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                List<String> operatorValue = operatorConfig.getOperatorValue();
                if (operatorValue != null) {
                    return CollectionsKt___CollectionsKt.firstOrNull((List) operatorValue);
                }
                return null;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                List<String> operatorValue = operatorConfig.getOperatorValue();
                if (operatorValue != null) {
                    return CollectionsKt___CollectionsKt.firstOrNull((List) operatorValue);
                }
                return null;
            }
        };
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("map", c03si), TuplesKt.to("or", new C03SB() { // from class: X.03SG
            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                int iIntValue;
                Integer num;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                if (obj != null && (num = NumberOperationKt.toInt(obj)) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = NumberOperationKt.toInt(newValue);
                if (num2 != null) {
                    return Integer.valueOf(iIntValue | num2.intValue());
                }
                return null;
            }
        }), TuplesKt.to("plus", new C03SB() { // from class: X.03SO
            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Number number;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                if (obj == null || (number = NumberOperationKt.LIZ(obj)) == null) {
                    number = 0;
                }
                Number numberLIZ = NumberOperationKt.LIZ(newValue);
                if (numberLIZ == null) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(number, "number");
                if (numberLIZ instanceof Double) {
                    return Double.valueOf(numberLIZ.doubleValue() + number.doubleValue());
                }
                if (numberLIZ instanceof Float) {
                    return Float.valueOf(numberLIZ.floatValue() + number.floatValue());
                }
                if (numberLIZ instanceof Integer) {
                    return Integer.valueOf(numberLIZ.intValue() + number.intValue());
                }
                if (numberLIZ instanceof Long) {
                    return Long.valueOf(numberLIZ.longValue() + number.longValue());
                }
                if (numberLIZ instanceof Short) {
                    return Integer.valueOf(numberLIZ.intValue() + number.shortValue());
                }
                if (!(numberLIZ instanceof Byte)) {
                    return 0;
                }
                return Integer.valueOf(numberLIZ.intValue() + number.byteValue());
            }
        }), TuplesKt.to("list_combine", new C03SB() { // from class: X.03SH
            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Collection collection;
                Collection collection2;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                if (obj instanceof Collection) {
                    collection = (Collection) obj;
                } else {
                    collection = null;
                }
                if (!TypeIntrinsics.isMutableCollection(newValue) || (collection2 = (Collection) newValue) == null) {
                    return null;
                }
                if (collection != null) {
                    collection2.addAll(collection);
                }
                return collection2;
            }
        }), TuplesKt.to("old", new C03SB() { // from class: X.03SJ
            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                return obj == null ? newValue : obj;
            }

            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }
        }), TuplesKt.to("map_if", new C03SB() { // from class: X.03SE
            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                List<String> operatorValue = operatorConfig.getOperatorValue();
                if (operatorValue != null) {
                    Iterator<T> it = operatorValue.iterator();
                    while (it.hasNext()) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() >= 2) {
                            Object obj2 = listSplit$default.get(0);
                            Object obj3 = listSplit$default.get(1);
                            if (Intrinsics.areEqual(obj2, newValue)) {
                                return obj3;
                            }
                        }
                    }
                    return null;
                }
                return null;
            }
        }), TuplesKt.to("long_or", new C03SB() { // from class: X.03SF
            @Override // X.C03SB
            public final Object LIZIZ(Object obj, OperatorConfig operatorConfig) {
                C03SK.LIZ(obj, operatorConfig);
                return obj;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                long jLongValue;
                Object objFirstOrNull;
                Number numberLIZ;
                Number numberLIZ2;
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                if (obj != null && (numberLIZ2 = NumberOperationKt.LIZ(obj)) != null) {
                    jLongValue = numberLIZ2.longValue();
                } else {
                    jLongValue = 0;
                }
                List<String> operatorValue = operatorConfig.getOperatorValue();
                if (operatorValue != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) operatorValue)) != null && (numberLIZ = NumberOperationKt.LIZ(objFirstOrNull)) != null) {
                    return Long.valueOf(jLongValue | numberLIZ.longValue());
                }
                return null;
            }
        }));
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("scope_collection", new C03SB() { // from class: X.03SD
            @Override // X.C03SB
            public final Object LIZIZ(Object value, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                List<String> operatorValue = operatorConfig.getOperatorValue();
                if (operatorValue != null && CollectionsKt___CollectionsKt.contains(operatorValue, value)) {
                    return value;
                }
                return null;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                return newValue;
            }
        }), TuplesKt.to("scope_less", new C03SP() { // from class: X.03SN
            @Override // X.C03SP
            public final boolean LIZJ(int i) {
                return i < 0;
            }
        }), TuplesKt.to("scope_larger", new C03SP() { // from class: X.03SM
            @Override // X.C03SP
            public final boolean LIZJ(int i) {
                return i > 0;
            }
        }), TuplesKt.to("assign", new C03SB() { // from class: X.03SL
            @Override // X.C03SB
            public final Object LIZIZ(Object value, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                return value;
            }

            @Override // X.C03SB
            public final Object LIZ(Object obj, Object newValue, OperatorConfig operatorConfig) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                Intrinsics.checkNotNullParameter(operatorConfig, "operatorConfig");
                return newValue;
            }
        }), TuplesKt.to("map", c03si));
    }

    public static Object LIZ(Object obj, Object newValue, List list) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (list == null) {
            return newValue;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            OperatorConfig operatorConfig = (OperatorConfig) it.next();
            C03SB c03sb = LIZ.get(operatorConfig.getType());
            if (c03sb == null || (newValue = c03sb.LIZ(obj, newValue, operatorConfig)) == null) {
                return null;
            }
        }
        return newValue;
    }
}
