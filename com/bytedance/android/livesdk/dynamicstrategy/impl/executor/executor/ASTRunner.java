package com.bytedance.android.livesdk.dynamicstrategy.impl.executor.executor;

import X.C1618210s6S;
import X.C1619280s8B;
import X.C1619360s8J;
import X.C1619510s8Y;
import X.C1619690s8q;
import X.C1619820s93;
import X.C1620030s9O;
import X.InterfaceC1618220s6T;
import X.InterfaceC1619130s7w;
import X.InterfaceC1619230s86;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.livesdk.dynamicstrategy.impl.executor.executor.ASTRunner;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class ASTRunner {
    public static final Map<String, InterfaceC1619130s7w> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("!", new InterfaceC1619130s7w() { // from class: X.0s7v
        @Override // X.InterfaceC1619130s7w
        public final Object LIZ(Object param, C1618210s6S dataContext) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            if (param instanceof Boolean) {
                return Boolean.valueOf(!((Boolean) param).booleanValue());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NegateOperation error, param is not Boolean, param is ");
            sb.append(param);
            throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
        }
    }), TuplesKt.to("++", new InterfaceC1619130s7w() { // from class: X.0s7t
        @Override // X.InterfaceC1619130s7w
        public final Object LIZ(Object param, C1618210s6S dataContext) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            if (param instanceof Double) {
                return Double.valueOf(((Number) param).doubleValue() + 1.0d);
            }
            if (param instanceof Long) {
                return Long.valueOf(((Number) param).longValue() + 1);
            }
            if (param instanceof Integer) {
                return Integer.valueOf(((Number) param).intValue() + 1);
            }
            if (param instanceof Float) {
                return Float.valueOf(((Number) param).floatValue() + 1.0f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IncOperation error, unknown param type[");
            sb.append(param.getClass());
            sb.append(']');
            throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
        }
    }), TuplesKt.to("--", new InterfaceC1619130s7w() { // from class: X.0s7s
        @Override // X.InterfaceC1619130s7w
        public final Object LIZ(Object param, C1618210s6S dataContext) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            if (param instanceof Double) {
                return Double.valueOf(((Number) param).doubleValue() - 1.0d);
            }
            if (param instanceof Long) {
                return Long.valueOf(((Number) param).longValue() - 1);
            }
            if (param instanceof Integer) {
                return Integer.valueOf(((Number) param).intValue() - 1);
            }
            if (param instanceof Float) {
                return Float.valueOf(((Number) param).floatValue() - 1.0f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DecOperation error, unknown param type[");
            sb.append(param.getClass());
            sb.append(']');
            throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
        }
    }), TuplesKt.to("+", new InterfaceC1619130s7w() { // from class: X.0s7x
        @Override // X.InterfaceC1619130s7w
        public final Object LIZ(Object param, C1618210s6S dataContext) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            return param;
        }
    }), TuplesKt.to(Constants.ACCEPT_TIME_SEPARATOR_SERVER, new InterfaceC1619130s7w() { // from class: X.0s7u
        @Override // X.InterfaceC1619130s7w
        public final Object LIZ(Object param, C1618210s6S dataContext) {
            Intrinsics.checkNotNullParameter(param, "param");
            Intrinsics.checkNotNullParameter(dataContext, "dataContext");
            if (param instanceof Number) {
                Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                Number number = (Number) param;
                int iLIZJ = ASTRunner.LIZJ(number);
                if (iLIZJ != 2) {
                    if (iLIZJ != 3) {
                        if (iLIZJ != 4) {
                            return Integer.valueOf(1 - number.intValue());
                        }
                        return Double.valueOf(1 - number.doubleValue());
                    }
                    return Float.valueOf(1 - number.floatValue());
                }
                return Long.valueOf(1 - number.longValue());
            }
            throw new ASTRunner.ASTExecuteException("NegativeSignOperation error, param can not calculate");
        }
    }));
    public static final Map<String, Object> LIZIZ;

    public static final class ASTExecuteException extends RuntimeException {
        public final String message;

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }

        public ASTExecuteException(String str) {
            this.message = str;
        }
    }

    static {
        final String str = "==";
        final String str2 = ">=";
        final String str3 = ">";
        final String str4 = "<=";
        final String str5 = "<";
        final String str6 = "!=";
        LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("&&", new InterfaceC1619230s86() { // from class: X.0s85
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                boolean z;
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Boolean) && (paramB instanceof Boolean)) {
                    if (((Boolean) paramA).booleanValue() && ((Boolean) paramB).booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                throw new ASTRunner.ASTExecuteException("AndOperation error, param is not Boolean");
            }
        }), TuplesKt.to("||", new InterfaceC1619230s86() { // from class: X.0s84
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                boolean z;
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Boolean) && (paramB instanceof Boolean)) {
                    if (!((Boolean) paramA).booleanValue() && !((Boolean) paramB).booleanValue()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OrOperation error, param is not Boolean, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("+", new InterfaceC1619230s86() { // from class: X.0s82
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Number) && (paramB instanceof Number)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) paramA;
                    Number number2 = (Number) paramB;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(number.intValue() + number2.intValue());
                            }
                            return Double.valueOf(number.doubleValue() + number2.doubleValue());
                        }
                        return Float.valueOf(number.floatValue() + number2.floatValue());
                    }
                    return Long.valueOf(number.longValue() + number2.longValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PlusOperation error, param can not calculate, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to(Constants.ACCEPT_TIME_SEPARATOR_SERVER, new InterfaceC1619230s86() { // from class: X.0s81
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Number) && (paramB instanceof Number)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) paramA;
                    Number number2 = (Number) paramB;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(number.intValue() - number2.intValue());
                            }
                            return Double.valueOf(number.doubleValue() - number2.doubleValue());
                        }
                        return Float.valueOf(number.floatValue() - number2.floatValue());
                    }
                    return Long.valueOf(number.longValue() - number2.longValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MinusOperation error, param can not calculate, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("*", new InterfaceC1619230s86() { // from class: X.0s83
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Number) && (paramB instanceof Number)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) paramA;
                    Number number2 = (Number) paramB;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(number.intValue() * number2.intValue());
                            }
                            return Double.valueOf(number.doubleValue() * number2.doubleValue());
                        }
                        return Float.valueOf(number.floatValue() * number2.floatValue());
                    }
                    return Long.valueOf(number.longValue() * number2.longValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TimesOperation error, param can not calculate, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("/", new InterfaceC1619230s86() { // from class: X.0s7z
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Number) && (paramB instanceof Number) && !Intrinsics.areEqual(paramB, (Object) 0)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) paramA;
                    Number number2 = (Number) paramB;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(number.intValue() / number2.intValue());
                            }
                            return Double.valueOf(number.doubleValue() / number2.doubleValue());
                        }
                        return Float.valueOf(number.floatValue() / number2.floatValue());
                    }
                    return Long.valueOf(number.longValue() / number2.longValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DivOperation error, param can not calculate or is zero, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("%", new InterfaceC1619230s86() { // from class: X.0s80
            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object paramA, Object paramB, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(paramA, "paramA");
                Intrinsics.checkNotNullParameter(paramB, "paramB");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                if ((paramA instanceof Number) && (paramB instanceof Number) && !Intrinsics.areEqual(paramB, (Object) 0)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) paramA;
                    Number number2 = (Number) paramB;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(number.intValue() % number2.intValue());
                            }
                            return Double.valueOf(number.doubleValue() % number2.doubleValue());
                        }
                        return Float.valueOf(number.floatValue() % number2.floatValue());
                    }
                    return Long.valueOf(number.longValue() % number2.longValue());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RemOperation error, param can not calculate or is zero, paramA is ");
                sb.append(paramA);
                sb.append(", paramB is ");
                sb.append(paramB);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("==", new InterfaceC1619230s86(str) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str, "operator");
                this.LIZ = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
            @Override // X.InterfaceC1619230s86
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.Object r6, java.lang.Object r7, X.C1618210s6S r8) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to(">=", new InterfaceC1619230s86(str2) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str2, "operator");
                this.LIZ = str2;
            }

            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object v, Object v2, C1618210s6S v3) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to(">", new InterfaceC1619230s86(str3) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str3, "operator");
                this.LIZ = str3;
            }

            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object v, Object v2, C1618210s6S v3) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to("<=", new InterfaceC1619230s86(str4) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str4, "operator");
                this.LIZ = str4;
            }

            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object v, Object v2, C1618210s6S v3) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to("<", new InterfaceC1619230s86(str5) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str5, "operator");
                this.LIZ = str5;
            }

            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object v, Object v2, C1618210s6S v3) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to("!=", new InterfaceC1619230s86(str6) { // from class: X.0s87
            public final String LIZ;

            {
                Intrinsics.checkNotNullParameter(str6, "operator");
                this.LIZ = str6;
            }

            @Override // X.InterfaceC1619230s86
            public final Object LIZ(Object v, Object v2, C1618210s6S v3) {
                /*
                    Method dump skipped, instructions count: 305
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1619240s87.LIZ(java.lang.Object, java.lang.Object, X.0s6S):java.lang.Object");
            }
        }), TuplesKt.to("min", new InterfaceC1618220s6T() { // from class: X.0s7o
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull instanceof Number) && (orNull2 instanceof Number)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) orNull;
                    Number number2 = (Number) orNull2;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(RangesKt___RangesKt.coerceAtMost(number.intValue(), number2.intValue()));
                            }
                            return Double.valueOf(RangesKt___RangesKt.coerceAtMost(number.doubleValue(), number2.doubleValue()));
                        }
                        return Float.valueOf(RangesKt___RangesKt.coerceAtMost(number.floatValue(), number2.floatValue()));
                    }
                    return Long.valueOf(RangesKt___RangesKt.coerceAtMost(number.longValue(), number2.longValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MinOperation error, param can not calculate, paramA is ");
                sb.append(orNull);
                sb.append(", paramB is ");
                sb.append(orNull2);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("max", new InterfaceC1618220s6T() { // from class: X.0s7p
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull instanceof Number) && (orNull2 instanceof Number)) {
                    Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                    Number number = (Number) orNull;
                    Number number2 = (Number) orNull2;
                    int iMax = Math.max(ASTRunner.LIZJ(number), ASTRunner.LIZJ(number2));
                    if (iMax != 2) {
                        if (iMax != 3) {
                            if (iMax != 4) {
                                return Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(number.intValue(), number2.intValue()));
                            }
                            return Double.valueOf(RangesKt___RangesKt.coerceAtLeast(number.doubleValue(), number2.doubleValue()));
                        }
                        return Float.valueOf(RangesKt___RangesKt.coerceAtLeast(number.floatValue(), number2.floatValue()));
                    }
                    return Long.valueOf(RangesKt___RangesKt.coerceAtLeast(number.longValue(), number2.longValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MaxOperation error, param can not calculate, paramA is ");
                sb.append(orNull);
                sb.append(", paramB is ");
                sb.append(orNull2);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("pow", new InterfaceC1618220s6T() { // from class: X.0s7n
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull instanceof Number) && (orNull2 instanceof Number)) {
                    return Double.valueOf(Math.pow(((Number) orNull).doubleValue(), ((Number) orNull2).doubleValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PowOperation error, param can not calculate, paramA is ");
                sb.append(orNull);
                sb.append(", paramB is ");
                sb.append(orNull2);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("log", new InterfaceC1618220s6T() { // from class: X.0s7q
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull instanceof Number) && (orNull2 instanceof Number)) {
                    return Double.valueOf(Math.log(((Number) orNull2).doubleValue()) / Math.log(((Number) orNull).doubleValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LogOperation error, param can not calculate, paramA is ");
                sb.append(orNull);
                sb.append(", paramB is ");
                sb.append(orNull2);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("log2", new InterfaceC1618220s6T() { // from class: X.0s7m
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                if (orNull instanceof Number) {
                    return Double.valueOf(MathKt__MathJVMKt.log2(((Number) orNull).doubleValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Log2Operation error, param can not calculate, param is ");
                sb.append(orNull);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("log10", new InterfaceC1618220s6T() { // from class: X.0s7r
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                if (orNull instanceof Number) {
                    return Double.valueOf(Math.log10(((Number) orNull).doubleValue()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Log10Operation error, param can not calculate, param is ");
                sb.append(orNull);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("listget", new InterfaceC1618220s6T() { // from class: X.0s7j
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                List list;
                Object obj;
                Number number;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Integer numValueOf = null;
                if (orNull instanceof List) {
                    list = (List) orNull;
                } else {
                    list = null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull2 instanceof Number) && (number = (Number) orNull2) != null) {
                    numValueOf = Integer.valueOf(number.intValue());
                }
                Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(params, 2);
                if (list != null && numValueOf != null && orNull3 != null) {
                    if (numValueOf.intValue() < list.size() && numValueOf.intValue() >= 0 && (obj = list.get(numValueOf.intValue())) != null) {
                        return obj;
                    }
                    return orNull3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListGetOperation error, param can not calculate, list is ");
                sb.append(list);
                sb.append(", index is ");
                sb.append(numValueOf);
                sb.append(", defaultValue is ");
                sb.append(orNull3);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("listcontain", new InterfaceC1618220s6T() { // from class: X.0s7l
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull instanceof List) && orNull2 != null) {
                    return Boolean.valueOf(((List) orNull).contains(orNull2));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ListContainOperation error, param can not calculate, list is ");
                sb.append(orNull);
                sb.append(", value is ");
                sb.append(orNull2);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("mapget", new InterfaceC1618220s6T() { // from class: X.0s7k
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(params, 2);
                if ((orNull instanceof Map) && orNull2 != null && orNull3 != null) {
                    Object obj = ((Map) orNull).get(orNull2);
                    if (obj != null) {
                        return obj;
                    }
                    return orNull3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MapGetOperation error, param can not calculate, map is ");
                sb.append(orNull);
                sb.append(", key is ");
                sb.append(orNull2);
                sb.append(", defaultValue is ");
                sb.append(orNull3);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("strtolower", new InterfaceC1618220s6T() { // from class: X.0s7y
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                if (orNull instanceof String) {
                    Locale ENGLISH = Locale.ENGLISH;
                    Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                    String lowerCase = ((String) orNull).toLowerCase(ENGLISH);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    return lowerCase;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("StrToLowerOperation error, param can not calculate, param is ");
                sb.append(orNull);
                throw new ASTRunner.ASTExecuteException(StringBuilderCache.release(sb));
            }
        }), TuplesKt.to("triggerfrequency", new InterfaceC1618220s6T() { // from class: X.0s6R
            @Override // X.InterfaceC1618220s6T
            public final Object LIZ(List<? extends Object> params, C1618210s6S dataContext) {
                String str7;
                Integer numValueOf;
                Long lValueOf;
                Integer numValueOf2;
                String string;
                Number number;
                Number number2;
                Number number3;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(dataContext, "dataContext");
                Map<String, InterfaceC1619130s7w> map = ASTRunner.LIZ;
                Object obj = ((LinkedHashMap) dataContext.LIZIZ).get("context_strategy_name");
                if (obj == null) {
                    Map<String, Object> map2 = dataContext.LIZ;
                    if (map2 != null) {
                        obj = map2.get("context_strategy_name");
                    } else {
                        obj = null;
                    }
                }
                if (obj instanceof String) {
                    str7 = (String) obj;
                } else {
                    str7 = null;
                }
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(params, 0);
                if ((orNull instanceof Number) && (number3 = (Number) orNull) != null) {
                    numValueOf = Integer.valueOf(number3.intValue());
                } else {
                    numValueOf = null;
                }
                Object orNull2 = CollectionsKt___CollectionsKt.getOrNull(params, 1);
                if ((orNull2 instanceof Number) && (number2 = (Number) orNull2) != null) {
                    lValueOf = Long.valueOf(number2.longValue());
                } else {
                    lValueOf = null;
                }
                Object orNull3 = CollectionsKt___CollectionsKt.getOrNull(params, 2);
                if ((orNull3 instanceof Number) && (number = (Number) orNull3) != null) {
                    numValueOf2 = Integer.valueOf(number.intValue());
                } else {
                    numValueOf2 = null;
                }
                Object orNull4 = CollectionsKt___CollectionsKt.getOrNull(params, 3);
                if (orNull4 != null) {
                    string = orNull4.toString();
                } else {
                    string = null;
                }
                if (str7 != null && numValueOf != null && lValueOf != null && numValueOf2 != null && string != null) {
                    PluginProperty<C387401Vt> pluginProperty = LivePluginProperties.LJIJI;
                    C387401Vt c387401VtLIZ = pluginProperty.LIZ();
                    if (c387401VtLIZ == null) {
                        c387401VtLIZ = new C387401Vt(new LinkedHashMap());
                    }
                    Map<String, List<Long>> mapLIZ = c387401VtLIZ.LIZ();
                    if (mapLIZ == null) {
                        mapLIZ = new LinkedHashMap<>();
                        c387401VtLIZ.LIZIZ(mapLIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str7);
                    sb.append('@');
                    sb.append(string);
                    String strRelease = StringBuilderCache.release(sb);
                    List<Long> arrayList = mapLIZ.get(strRelease);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        mapLIZ.put(strRelease, arrayList);
                    }
                    if (arrayList.size() >= numValueOf2.intValue()) {
                        return Boolean.FALSE;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    if (arrayList.size() >= numValueOf.intValue() && jCurrentTimeMillis - arrayList.get(arrayList.size() - numValueOf.intValue()).longValue() <= lValueOf.longValue()) {
                        return Boolean.FALSE;
                    }
                    arrayList.add(Long.valueOf(jCurrentTimeMillis));
                    C289910BHu.LJ(pluginProperty, c387401VtLIZ);
                    return Boolean.TRUE;
                }
                C1620030s9O.LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "strategy_frequency_error"), TuplesKt.to("strategy", String.valueOf(str7)), TuplesKt.to("consecutive_times", String.valueOf(numValueOf)), TuplesKt.to("interval_in_sec", String.valueOf(lValueOf)), TuplesKt.to("total_times", String.valueOf(numValueOf2)), TuplesKt.to("tag", String.valueOf(string))), null);
                return Boolean.TRUE;
            }
        }));
    }

    public static int LIZJ(Number number) {
        if (number instanceof Long) {
            return 2;
        }
        if (number instanceof Float) {
            return 3;
        }
        if (number instanceof Double) {
            return 4;
        }
        return 1;
    }

    public static Object LIZIZ(C1619820s93 astStrategy, Map stateMap) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(astStrategy, "astStrategy");
        Intrinsics.checkNotNullParameter(stateMap, "stateMap");
        C1618210s6S c1618210s6S = new C1618210s6S(stateMap);
        String value = astStrategy.LIZIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        c1618210s6S.LIZIZ.put("context_strategy_name", value);
        List<C1619690s8q> list = astStrategy.LIZ.LJI;
        Object value2 = null;
        if (list != null) {
            for (C1619690s8q c1619690s8q : list) {
                C1619510s8Y c1619510s8Y = c1619690s8q.LIZ;
                if (c1619510s8Y == null || (str = c1619510s8Y.LIZIZ) == null) {
                    str = "unknown_rule";
                    if (c1619510s8Y != null) {
                    }
                }
                C1619360s8J c1619360s8J = c1619510s8Y.LIZJ;
                if (c1619360s8J != null) {
                    value2 = LIZ(c1619360s8J, c1618210s6S);
                    Intrinsics.checkNotNullParameter(value2, "value");
                    c1618210s6S.LIZIZ.put(str, value2);
                    C1619510s8Y c1619510s8Y2 = c1619690s8q.LIZ;
                    if (c1619510s8Y2 == null || (str2 = c1619510s8Y2.LIZ) == null) {
                        str2 = "";
                    }
                    if (C1619280s8B.LIZ.getValue().LJ()) {
                        String strValueOf = String.valueOf(value2);
                        String simpleName = Reflection.getOrCreateKotlinClass(value2.getClass()).getSimpleName();
                        if (simpleName == null) {
                            simpleName = "null";
                        }
                        C1620030s9O.LJI("DynamicStrategy_strategy_execute", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("name", astStrategy.LIZIZ), TuplesKt.to("rule_name", str), TuplesKt.to("rule_value", str2), TuplesKt.to("rule_result", strValueOf), TuplesKt.to("rule_result_type", simpleName)));
                    }
                }
            }
            if (value2 != null) {
                return value2;
            }
        }
        throw new ASTExecuteException("ASTRuleStrategy error, result is null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x02be, code lost:
    
        if (r5 != 0) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01ba, code lost:
    
        if (r5 == 0) goto L89;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(X.C1619360s8J r9, X.C1618210s6S r10) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dynamicstrategy.impl.executor.executor.ASTRunner.LIZ(X.0s8J, X.0s6S):java.lang.Object");
    }
}
