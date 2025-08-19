package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.baseecom.models.ExprException;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1ExX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302401ExX {
    public final Map<String, AbstractC2302281ExL> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("+", new AbstractC2302281ExL() { // from class: X.1Exb
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue + ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue + ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            ArrayList arrayList3 = (ArrayList) list;
            if ((arrayList3.get(0) instanceof Collection) && (arrayList3.get(1) instanceof Collection)) {
                Object obj5 = arrayList3.get(0);
                if (obj5 != null) {
                    Collection collection = (Collection) obj5;
                    Object obj6 = arrayList3.get(1);
                    if (obj6 != null) {
                        return CollectionsKt___CollectionsKt.plus(collection, (Iterable) obj6);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(String.valueOf(arrayList3.get(0)));
            sb.append(String.valueOf(arrayList3.get(1)));
            return StringBuilderCache.release(sb);
        }
    }), TuplesKt.to(Constants.ACCEPT_TIME_SEPARATOR_SERVER, new AbstractC2302281ExL() { // from class: X.1Exa
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue - ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue - ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            ArrayList arrayList3 = (ArrayList) list;
            if ((arrayList3.get(0) instanceof Collection) && (arrayList3.get(1) instanceof Collection)) {
                Object obj5 = arrayList3.get(0);
                if (obj5 != null) {
                    Collection collection = (Collection) obj5;
                    Object obj6 = arrayList3.get(1);
                    if (obj6 != null) {
                        return CollectionsKt___CollectionsKt.minus((Iterable) collection, (Iterable) obj6);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<*>");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("==", new AbstractC2302281ExL() { // from class: X.1Exi
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = false;
            LIZJ(list, false);
            if (Intrinsics.areEqual(LIZIZ(list), "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            ArrayList arrayList2 = (ArrayList) list;
            return Boolean.valueOf(Intrinsics.areEqual(String.valueOf(arrayList2.get(0)), String.valueOf(arrayList2.get(1))));
        }
    }), TuplesKt.to("!=", new AbstractC2302281ExL() { // from class: X.1Exj
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = false;
            LIZJ(list, false);
            if (Intrinsics.areEqual(LIZIZ(list), "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            ArrayList arrayList2 = (ArrayList) list;
            return Boolean.valueOf(!Intrinsics.areEqual(String.valueOf(arrayList2.get(0)), String.valueOf(arrayList2.get(1))));
        }
    }), TuplesKt.to("&&", new AbstractC2302281ExL() { // from class: X.1ExS
        /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
        @Override // X.AbstractC2302281ExL
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.util.List<? extends java.lang.Object> r4) throws com.bytedance.ruler.baseecom.models.ExprException {
            /*
                r3 = this;
                r2 = 1
                r3.LIZJ(r4, r2)
                java.util.ArrayList r4 = (java.util.ArrayList) r4
                r1 = 0
                java.lang.Object r0 = r4.get(r1)
                boolean r0 = r0 instanceof java.lang.Boolean
                if (r0 == 0) goto L48
                java.lang.Object r0 = r4.get(r2)
                boolean r0 = r0 instanceof java.lang.Boolean
                if (r0 == 0) goto L48
                java.lang.Object r0 = r4.get(r1)
                java.lang.String r1 = "null cannot be cast to non-null type kotlin.Boolean"
                if (r0 == 0) goto L42
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L3a
                java.lang.Object r0 = r4.get(r2)
                if (r0 == 0) goto L3c
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L3a
            L35:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                return r0
            L3a:
                r2 = 0
                goto L35
            L3c:
                kotlin.TypeCastException r0 = new kotlin.TypeCastException
                r0.<init>(r1)
                throw r0
            L42:
                kotlin.TypeCastException r0 = new kotlin.TypeCastException
                r0.<init>(r1)
                throw r0
            L48:
                com.bytedance.ruler.baseecom.models.ExprException r2 = new com.bytedance.ruler.baseecom.models.ExprException
                r1 = 101(0x65, float:1.42E-43)
                java.lang.String r0 = "params invalid"
                r2.<init>(r1, r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2302351ExS.LIZ(java.util.List):java.lang.Object");
        }
    }), TuplesKt.to("||", new AbstractC2302281ExL() { // from class: X.1ExT
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = true;
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            if ((arrayList.get(0) instanceof Boolean) && (arrayList.get(1) instanceof Boolean)) {
                Object obj = arrayList.get(0);
                if (obj != null) {
                    if (!((Boolean) obj).booleanValue()) {
                        Object obj2 = arrayList.get(1);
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
    }), TuplesKt.to("<=", new AbstractC2302281ExL() { // from class: X.1Exg
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = true;
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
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
            ArrayList arrayList3 = (ArrayList) list;
            if (String.valueOf(arrayList3.get(0)).compareTo(String.valueOf(arrayList3.get(1))) > 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to("<", new AbstractC2302281ExL() { // from class: X.1Exh
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = true;
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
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
            ArrayList arrayList3 = (ArrayList) list;
            if (String.valueOf(arrayList3.get(0)).compareTo(String.valueOf(arrayList3.get(1))) >= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to(">=", new AbstractC2302281ExL() { // from class: X.1Exe
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = true;
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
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
            ArrayList arrayList3 = (ArrayList) list;
            if (String.valueOf(arrayList3.get(0)).compareTo(String.valueOf(arrayList3.get(1))) < 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to(">", new AbstractC2302281ExL() { // from class: X.1Exf
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            boolean z = true;
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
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
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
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
            ArrayList arrayList3 = (ArrayList) list;
            if (String.valueOf(arrayList3.get(0)).compareTo(String.valueOf(arrayList3.get(1))) <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }), TuplesKt.to("!", new AbstractC2302281ExL() { // from class: X.1ExQ
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            if (((ArrayList) list).get(0) instanceof Boolean) {
                return Boolean.valueOf(!((Boolean) r1).booleanValue());
            }
            throw new ExprException(101, "params invalid");
        }
    }), TuplesKt.to("*", new AbstractC2302281ExL() { // from class: X.1Exd
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue * ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue * ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("/", new AbstractC2302281ExL() { // from class: X.1Exc
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            String strLIZIZ = LIZIZ(list);
            if (Intrinsics.areEqual(strLIZIZ, "param_type_double")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    double dDoubleValue = ((Number) obj).doubleValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Double.valueOf(dDoubleValue / ((Number) obj2).doubleValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            if (Intrinsics.areEqual(strLIZIZ, "param_type_number")) {
                ArrayList arrayList2 = (ArrayList) list;
                Object obj3 = arrayList2.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Number) obj3).longValue();
                    Object obj4 = arrayList2.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(jLongValue / ((Number) obj4).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("%", new AbstractC2302281ExL() { // from class: X.1ExZ
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            if (Intrinsics.areEqual(LIZIZ(list), "param_type_number")) {
                ArrayList arrayList = (ArrayList) list;
                Object obj = arrayList.get(0);
                if (obj != null) {
                    long jLongValue = ((Number) obj).longValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Long.valueOf(jLongValue % ((Number) obj2).longValue());
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Number");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("out", new AbstractC2302281ExL() { // from class: X.1Exl
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            if (((ArrayList) list).get(1) instanceof Collection) {
                return Boolean.valueOf(!((Collection) r1).contains(r4.get(0)));
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("in", new AbstractC2302281ExL() { // from class: X.1Exk
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(1);
            if (obj instanceof Collection) {
                return Boolean.valueOf(((Collection) obj).contains(arrayList.get(0)));
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("&", new AbstractC2302281ExL() { // from class: X.1ExW
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            if ((arrayList.get(0) instanceof Integer) && (arrayList.get(1) instanceof Integer)) {
                Object obj = arrayList.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() & iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((arrayList.get(0) instanceof Long) && (arrayList.get(1) instanceof Long)) {
                Object obj3 = arrayList.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = arrayList.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() & jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((arrayList.get(0) instanceof Boolean) && (arrayList.get(1) instanceof Boolean)) {
                Object obj5 = arrayList.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = arrayList.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() & zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("|", new AbstractC2302281ExL() { // from class: X.1ExY
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            if ((arrayList.get(0) instanceof Integer) && (arrayList.get(1) instanceof Integer)) {
                Object obj = arrayList.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() | iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((arrayList.get(0) instanceof Long) && (arrayList.get(1) instanceof Long)) {
                Object obj3 = arrayList.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = arrayList.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() | jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((arrayList.get(0) instanceof Boolean) && (arrayList.get(1) instanceof Boolean)) {
                Object obj5 = arrayList.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = arrayList.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() | zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("^", new AbstractC2302281ExL() { // from class: X.1ExV
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            if ((arrayList.get(0) instanceof Integer) && (arrayList.get(1) instanceof Integer)) {
                Object obj = arrayList.get(0);
                if (obj != null) {
                    int iIntValue = ((Integer) obj).intValue();
                    Object obj2 = arrayList.get(1);
                    if (obj2 != null) {
                        return Integer.valueOf(((Integer) obj2).intValue() ^ iIntValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            }
            if ((arrayList.get(0) instanceof Long) && (arrayList.get(1) instanceof Long)) {
                Object obj3 = arrayList.get(0);
                if (obj3 != null) {
                    long jLongValue = ((Long) obj3).longValue();
                    Object obj4 = arrayList.get(1);
                    if (obj4 != null) {
                        return Long.valueOf(((Long) obj4).longValue() ^ jLongValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
            }
            if ((arrayList.get(0) instanceof Boolean) && (arrayList.get(1) instanceof Boolean)) {
                Object obj5 = arrayList.get(0);
                if (obj5 != null) {
                    boolean zBooleanValue = ((Boolean) obj5).booleanValue();
                    Object obj6 = arrayList.get(1);
                    if (obj6 != null) {
                        return Boolean.valueOf(((Boolean) obj6).booleanValue() ^ zBooleanValue);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("isIntersect", new AbstractC2302281ExL() { // from class: X.1ExU
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
            if ((obj instanceof Collection) && (obj2 instanceof Collection)) {
                return Boolean.valueOf(!CollectionsKt___CollectionsKt.intersect((Iterable) obj, (Iterable) obj2).isEmpty());
            }
            throw new ExprException(101, "not support");
        }
    }), TuplesKt.to("startwith", new AbstractC2302281ExL() { // from class: X.1ExP
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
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
    }), TuplesKt.to("endwith", new AbstractC2302281ExL() { // from class: X.1ExN
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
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
    }), TuplesKt.to("contains", new AbstractC2302281ExL() { // from class: X.1ExM
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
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
    }), TuplesKt.to("matches", new AbstractC2302281ExL() { // from class: X.1ExR
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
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
    }), TuplesKt.to("hasKey", new AbstractC2302281ExL() { // from class: X.1ExO
        @Override // X.AbstractC2302281ExL
        public final Object LIZ(List<? extends Object> list) throws ExprException {
            LIZJ(list, true);
            ArrayList arrayList = (ArrayList) list;
            Object obj = arrayList.get(0);
            Object obj2 = arrayList.get(1);
            if (obj instanceof Map) {
                return Boolean.valueOf(((Map) obj).containsKey(obj2));
            }
            throw new ExprException(101, "params invalid");
        }
    }));
}
