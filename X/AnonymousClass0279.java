package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0279, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0279 {
    public static final AnonymousClass0279 LIZIZ = new AnonymousClass0279();
    public final Map<String, Operator> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("+", new Operator() { // from class: X.027G
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue + ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue + ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Collection) && (list.get(1) instanceof Collection)) {
                Object obj5 = list.get(0);
                if (obj5 != null) {
                    Collection collection = (Collection) obj5;
                    Object obj6 = list.get(1);
                    if (obj6 != null) {
                        return CollectionsKt___CollectionsKt.plus(collection, (Iterable) obj6);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(list.get(0)));
            sb.append(String.valueOf(list.get(1)));
            return StringBuilderCache.release(sb);
        }
    }), TuplesKt.to(Constants.ACCEPT_TIME_SEPARATOR_SERVER, new Operator() { // from class: X.027H
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue - ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue - ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Collection) && (list.get(1) instanceof Collection)) {
                Object obj5 = list.get(0);
                if (obj5 != null) {
                    Collection collection = (Collection) obj5;
                    Object obj6 = list.get(1);
                    if (obj6 != null) {
                        return CollectionsKt___CollectionsKt.minus((Iterable) collection, (Iterable) obj6);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("==", new Operator() { // from class: X.027N
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = false;
            validateParams(list, false);
            if (Intrinsics.areEqual(getParamsType(list), "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue == ((Number) obj2).doubleValue()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            return Boolean.valueOf(Intrinsics.areEqual(String.valueOf(list.get(0)), String.valueOf(list.get(1))));
        }
    }), TuplesKt.to("!=", new Operator() { // from class: X.027O
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = false;
            validateParams(list, false);
            if (Intrinsics.areEqual(getParamsType(list), "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue != ((Number) obj2).doubleValue()) {
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            return Boolean.valueOf(!Intrinsics.areEqual(String.valueOf(list.get(0)), String.valueOf(list.get(1))));
        }
    }), TuplesKt.to("&&", new Operator() { // from class: X.026l
        /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
        @Override // com.bytedance.ruler.base.interfaces.Operator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object execute(java.util.List<? extends java.lang.Object> r4) throws com.bytedance.ruler.base.models.ExprException {
            /*
                r3 = this;
                r2 = 1
                r3.validateParams(r4, r2)
                if (r4 != 0) goto L9
                kotlin.jvm.internal.Intrinsics.throwNpe()
            L9:
                r1 = 0
                java.lang.Object r0 = r4.get(r1)
                boolean r0 = r0 instanceof java.lang.Boolean
                if (r0 == 0) goto L4c
                java.lang.Object r0 = r4.get(r2)
                boolean r0 = r0 instanceof java.lang.Boolean
                if (r0 == 0) goto L4c
                java.lang.Object r0 = r4.get(r1)
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.Boolean"
                if (r0 == 0) goto L46
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L3e
                java.lang.Object r0 = r4.get(r2)
                if (r0 == 0) goto L40
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L3e
            L39:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                return r0
            L3e:
                r2 = 0
                goto L39
            L40:
                kotlin.TypeCastException r0 = new kotlin.TypeCastException
                r0.<init>(r1)
                throw r0
            L46:
                kotlin.TypeCastException r0 = new kotlin.TypeCastException
                r0.<init>(r1)
                throw r0
            L4c:
                com.bytedance.ruler.base.models.ExprException r2 = new com.bytedance.ruler.base.models.ExprException
                r1 = 101(0x65, float:1.42E-43)
                java.lang.String r0 = "params invalid"
                r2.<init>(r1, r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C5764026l.execute(java.util.List):java.lang.Object");
        }
    }), TuplesKt.to("||", new Operator() { // from class: X.026m
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = true;
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Boolean) && (list.get(1) instanceof Boolean)) {
                Object obj = list.get(0);
                if (obj != null) {
                    if (!((Boolean) obj).booleanValue()) {
                        Object obj2 = list.get(1);
                        if (obj2 != null) {
                            if (!((Boolean) obj2).booleanValue()) {
                                z = false;
                            }
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    }
                    return Boolean.valueOf(z);
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("<=", new Operator() { // from class: X.027L
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = true;
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue > ((Number) obj2).doubleValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        if (jLongValue > ((Number) obj4).longValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (String.valueOf(list.get(0)).compareTo(String.valueOf(list.get(1))) > 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to("<", new Operator() { // from class: X.027M
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = true;
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue >= ((Number) obj2).doubleValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        if (jLongValue >= ((Number) obj4).longValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (String.valueOf(list.get(0)).compareTo(String.valueOf(list.get(1))) >= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to(">=", new Operator() { // from class: X.027J
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = true;
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue < ((Number) obj2).doubleValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        if (jLongValue < ((Number) obj4).longValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (String.valueOf(list.get(0)).compareTo(String.valueOf(list.get(1))) < 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to(">", new Operator() { // from class: X.027K
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            boolean z = true;
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        if (dDoubleValue <= ((Number) obj2).doubleValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        if (jLongValue <= ((Number) obj4).longValue()) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (String.valueOf(list.get(0)).compareTo(String.valueOf(list.get(1))) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to("!", new Operator() { // from class: X.0278
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (list.get(0) instanceof Boolean) {
                return Boolean.valueOf(!((Boolean) r1).booleanValue());
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("*", new Operator() { // from class: X.027I
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue * ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue * ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("/", new Operator() { // from class: X.027F
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            String paramsType = getParamsType(list);
            if (Intrinsics.areEqual(paramsType, "param_type_double")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue / ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(paramsType, "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue / ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("%", new Operator() { // from class: X.027E
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (Intrinsics.areEqual(getParamsType(list), "param_type_number")) {
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                Object obj = list.get(0);
                if (obj != null) {
                    long jLongValue = ((Number) obj).longValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Long.valueOf(jLongValue % ((Number) obj2).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("out", new Operator() { // from class: X.027C
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if (list.get(1) instanceof Collection) {
                return Boolean.valueOf(!((Collection) r1).contains(list.get(0)));
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("in", new Operator() { // from class: X.027B
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(1);
            if (obj instanceof Collection) {
                return Boolean.valueOf(((Collection) obj).contains(list.get(0)));
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("&", new Operator() { // from class: X.026g
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Integer) && (list.get(1) instanceof Integer)) {
                Object obj = list.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() & iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((list.get(0) instanceof Long) && (list.get(1) instanceof Long)) {
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() & jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((list.get(0) instanceof Boolean) && (list.get(1) instanceof Boolean)) {
                Object obj5 = list.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = list.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() & zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("|", new Operator() { // from class: X.026h
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Integer) && (list.get(1) instanceof Integer)) {
                Object obj = list.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() | iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((list.get(0) instanceof Long) && (list.get(1) instanceof Long)) {
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() | jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((list.get(0) instanceof Boolean) && (list.get(1) instanceof Boolean)) {
                Object obj5 = list.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = list.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() | zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("^", new Operator() { // from class: X.026i
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            if ((list.get(0) instanceof Integer) && (list.get(1) instanceof Integer)) {
                Object obj = list.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = list.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() ^ iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((list.get(0) instanceof Long) && (list.get(1) instanceof Long)) {
                Object obj3 = list.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = list.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() ^ jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((list.get(0) instanceof Boolean) && (list.get(1) instanceof Boolean)) {
                Object obj5 = list.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = list.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() ^ zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("isIntersect", new Operator() { // from class: X.027A
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            Iterable iterableArrayListOf;
            Iterable iterableArrayListOf2;
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof Collection) {
                iterableArrayListOf = (Collection) obj;
            } else {
                iterableArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(obj);
            }
            if (obj2 instanceof Collection) {
                iterableArrayListOf2 = (Collection) obj2;
            } else {
                iterableArrayListOf2 = CollectionsKt__CollectionsKt.arrayListOf(obj2);
            }
            return Boolean.valueOf(!CollectionsKt___CollectionsKt.intersect(iterableArrayListOf, iterableArrayListOf2).isEmpty());
        }
    }), TuplesKt.to("startwith", new Operator() { // from class: X.026j
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof String) {
                if (obj2 instanceof Collection) {
                    for (Object obj3 : (Iterable) obj2) {
                        if (obj3 != null && StringsKt__StringsJVMKt.startsWith$default((String) obj, obj3.toString(), false, 2, null)) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
                if (obj2 instanceof String) {
                    return Boolean.valueOf(StringsKt__StringsJVMKt.startsWith$default((String) obj, (String) obj2, false, 2, null));
                }
                throw new ExprException(101, "params invalid");
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("endwith", new Operator() { // from class: X.026q
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof String) {
                if (obj2 instanceof Collection) {
                    for (Object obj3 : (Iterable) obj2) {
                        if (obj3 != null && StringsKt__StringsJVMKt.endsWith$default((String) obj, obj3.toString(), false, 2, null)) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
                if (obj2 instanceof String) {
                    return Boolean.valueOf(StringsKt__StringsJVMKt.endsWith$default((String) obj, (String) obj2, false, 2, null));
                }
                throw new ExprException(101, "params invalid");
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("contains", new Operator() { // from class: X.026f
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof String) {
                if (obj2 instanceof Collection) {
                    for (Object obj3 : (Iterable) obj2) {
                        if (obj3 != null && StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) obj3.toString(), false, 2, (Object) null)) {
                            return Boolean.TRUE;
                        }
                    }
                    return Boolean.FALSE;
                }
                if (obj2 instanceof String) {
                    return Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) obj, (CharSequence) obj2, false, 2, (Object) null));
                }
                throw new ExprException(101, "params invalid");
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("matches", new Operator() { // from class: X.026k
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof String) {
                if (obj2 instanceof Collection) {
                    for (Object obj3 : (Iterable) obj2) {
                        if (obj3 != null) {
                            if (new Regex(obj3.toString()).matches((CharSequence) obj)) {
                                return Boolean.TRUE;
                            }
                        }
                    }
                    return Boolean.FALSE;
                }
                if (obj2 instanceof String) {
                    return Boolean.valueOf(new Regex((String) obj2).matches((CharSequence) obj));
                }
                throw new ExprException(101, "params invalid");
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("hasKey", new Operator() { // from class: X.0270
        @Override // com.bytedance.ruler.base.interfaces.Operator
        public final Object execute(List<? extends Object> list) throws ExprException {
            validateParams(list, true);
            if (list == null) {
                Intrinsics.throwNpe();
            }
            Object obj = list.get(0);
            Object obj2 = list.get(1);
            if (obj instanceof Map) {
                return Boolean.valueOf(((Map) obj).containsKey(obj2));
            }
            throw new ExprException(101, "params invalid");
        }
    }));

    public final Operator LIZ(String str) {
        Operator operator = this.LIZ.get(str);
        if (operator == null) {
            return null;
        }
        return operator;
    }
}
