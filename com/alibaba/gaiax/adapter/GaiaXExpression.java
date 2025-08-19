package com.alibaba.gaiax.adapter;

import com.GlobalProxyLancet;
import com.alibaba.gaiax.template.GXIExpression;
import com.alibaba.gaiax.utils.GXExtJsonKt;
import com.alibaba.gaiax.utils.JsonExt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public abstract class GaiaXExpression implements GXIExpression {
    public static final Companion Companion = new Companion();
    public static final Pattern valueFullRegex = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^\\$\\{(.*?)\\}$");
    public static final Pattern valueRegex = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\{(.*?)\\}");

    public static final class Undefined extends GaiaXExpression {
        public static final Undefined INSTANCE = new Undefined();

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return null;
        }

        public String toString() {
            return "Undefined()";
        }
    }

    public abstract Object desireData(Object obj);

    @Override // com.alibaba.gaiax.template.GXIExpression
    public Object expression() {
        return "";
    }

    public static final class Companion {
        public static /* synthetic */ void getValueFullRegex$annotations() {
        }

        public static /* synthetic */ void getValueRegex$annotations() {
        }

        public final Pattern getValueFullRegex() {
            return GaiaXExpression.valueFullRegex;
        }

        public final Pattern getValueRegex() {
            return GaiaXExpression.valueRegex;
        }

        public final boolean isFitContentCondition(String condition) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            if (!Intrinsics.areEqual(condition, "true") && !Intrinsics.areEqual(condition, ProfileManager.VERSION) && !Intrinsics.areEqual(condition, "1.0")) {
                if (!Intrinsics.areEqual(condition, "false") && !Intrinsics.areEqual(condition, "0")) {
                    Intrinsics.areEqual(condition, "0.0");
                }
                return false;
            }
            return true;
        }

        public final boolean isCondition(Object obj) {
            if (((obj instanceof Boolean) && Intrinsics.areEqual(obj, Boolean.TRUE)) || ((obj instanceof Number) && ((Number) obj).floatValue() != 0.0f)) {
                return true;
            }
            if (!Intrinsics.areEqual(obj, "0") && !Intrinsics.areEqual(obj, "false") && !Intrinsics.areEqual(obj, Boolean.FALSE) && !Intrinsics.areEqual(obj, (Object) 0) && !Intrinsics.areEqual(obj, Float.valueOf(0.0f))) {
                if (!Intrinsics.areEqual(obj, ProfileManager.VERSION) && !Intrinsics.areEqual(obj, "true")) {
                    if (obj instanceof String) {
                        if (!(!StringsKt__StringsKt.isBlank((CharSequence) obj))) {
                            if (StringsKt__StringsKt.isBlank((CharSequence) obj)) {
                                return false;
                            }
                        }
                    }
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }

        public final GaiaXExpression create(Object expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            if (expression instanceof JSONObject) {
                GJsonObj.Companion companion = GJsonObj.Companion;
                if (companion.isExpression(expression)) {
                    return companion.create((JSONObject) expression);
                }
                return Undefined.INSTANCE;
            }
            if (expression instanceof JSONArray) {
                GJsonArrayObj.Companion companion2 = GJsonArrayObj.Companion;
                if (companion2.isExpression(expression)) {
                    return companion2.create((JSONArray) expression);
                }
                return Undefined.INSTANCE;
            }
            if (expression instanceof String) {
                String string = StringsKt__StringsKt.trim((CharSequence) expression).toString();
                Self self = Self.INSTANCE;
                if (self.isExpression(string)) {
                    return self;
                }
                GNull.Companion companion3 = GNull.Companion;
                if (companion3.isExpression(string)) {
                    return companion3.create();
                }
                GBool.Companion companion4 = GBool.Companion;
                if (companion4.isExpression(string)) {
                    return companion4.create(string);
                }
                GInt.Companion companion5 = GInt.Companion;
                if (companion5.isExpression(string)) {
                    return companion5.create(string);
                }
                GFloat.Companion companion6 = GFloat.Companion;
                if (companion6.isExpression(string)) {
                    return companion6.create(string);
                }
                GString.Companion companion7 = GString.Companion;
                if (companion7.isExpression(string)) {
                    return companion7.create(string);
                }
                GEval.Companion companion8 = GEval.Companion;
                if (companion8.isExpression(string)) {
                    return companion8.create(string);
                }
                GEnv.Companion companion9 = GEnv.Companion;
                if (companion9.isExpression(string)) {
                    return companion9.create(string);
                }
                GScroll.Companion companion10 = GScroll.Companion;
                if (companion10.isExpression(string)) {
                    return companion10.create(string);
                }
                GSize.Companion companion11 = GSize.Companion;
                if (companion11.isExpression(string)) {
                    return companion11.create(string);
                }
                GTextValue.Companion companion12 = GTextValue.Companion;
                if (companion12.isExpression(string)) {
                    return companion12.create(string);
                }
                GValue.Companion companion13 = GValue.Companion;
                if (companion13.isExpression(string)) {
                    return companion13.create(string);
                }
                GTernaryValue3.Companion companion14 = GTernaryValue3.Companion;
                if (companion14.isExpression(string)) {
                    return companion14.create(string);
                }
                GTernaryValue1.Companion companion15 = GTernaryValue1.Companion;
                if (companion15.isExpression(string)) {
                    return companion15.create(string);
                }
                GTernaryValue2.Companion companion16 = GTernaryValue2.Companion;
                if (companion16.isExpression(string)) {
                    return companion16.create(string);
                }
                GText.Companion companion17 = GText.Companion;
                if (companion17.isExpression(string)) {
                    return companion17.create(string);
                }
                if (Intrinsics.areEqual(expression, "\n")) {
                    return companion17.create("\n");
                }
                return Undefined.INSTANCE;
            }
            if (expression instanceof Boolean) {
                return new GBool(((Boolean) expression).booleanValue());
            }
            if (expression instanceof Integer) {
                return new GInt(((Number) expression).intValue());
            }
            if (expression instanceof Float) {
                return new GFloat(((Number) expression).floatValue());
            }
            return Undefined.INSTANCE;
        }
    }

    public static final class GBool extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final boolean value;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.value)};
        }

        public final GBool copy(boolean z) {
            return new GBool(z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GBool) {
                return CheckNpe.checkEqual(((GBool) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GBool:%s", getObjects());
        }

        public final boolean getValue() {
            return this.value;
        }

        public GBool(boolean z) {
            this.value = z;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return Boolean.valueOf(this.value);
        }

        public static final class Companion {
            public final GBool create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new GBool(Boolean.parseBoolean(value));
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (!Intrinsics.areEqual(expression, "true") && !Intrinsics.areEqual(expression, "false")) {
                    return false;
                }
                return true;
            }
        }
    }

    public static final class GEnv extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final String value;

        public final GEnv copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GEnv(value);
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return null;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GEnv) && Intrinsics.areEqual(this.value, ((GEnv) obj).value);
            }
            return true;
        }

        public int hashCode() {
            String str = this.value;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GEnv(value='");
            sb.append(this.value);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public GEnv(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static final class Companion {
            public final GEnv create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String strSubstring = value.substring(4, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return new GEnv(strSubstring);
            }

            public final boolean isExpression(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!StringsKt__StringsJVMKt.startsWith$default(value, "env(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(value, ")", false, 2, null)) {
                    return false;
                }
                return true;
            }
        }
    }

    public static final class GEval extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final GaiaXExpression leftValue;
        public final String operate;
        public final GaiaXExpression rightValue;

        public final GEval copy(String operate, GaiaXExpression leftValue, GaiaXExpression rightValue) {
            Intrinsics.checkNotNullParameter(operate, "operate");
            Intrinsics.checkNotNullParameter(leftValue, "leftValue");
            Intrinsics.checkNotNullParameter(rightValue, "rightValue");
            return new GEval(operate, leftValue, rightValue);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GEval)) {
                return false;
            }
            GEval gEval = (GEval) obj;
            return Intrinsics.areEqual(this.operate, gEval.operate) && Intrinsics.areEqual(this.leftValue, gEval.leftValue) && Intrinsics.areEqual(this.rightValue, gEval.rightValue);
        }

        public int hashCode() {
            String str = this.operate;
            int iHashCode = (str != null ? str.hashCode() : 0) * 31;
            GaiaXExpression gaiaXExpression = this.leftValue;
            int iHashCode2 = (iHashCode + (gaiaXExpression != null ? gaiaXExpression.hashCode() : 0)) * 31;
            GaiaXExpression gaiaXExpression2 = this.rightValue;
            return iHashCode2 + (gaiaXExpression2 != null ? gaiaXExpression2.hashCode() : 0);
        }

        public final GaiaXExpression getLeftValue() {
            return this.leftValue;
        }

        public final String getOperate() {
            return this.operate;
        }

        public final GaiaXExpression getRightValue() {
            return this.rightValue;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GEval(operate='");
            sb.append(this.operate);
            sb.append("', leftValue=");
            sb.append(this.leftValue);
            sb.append(", rightValue=");
            sb.append(this.rightValue);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class Companion {
            public final boolean isExpression(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!StringsKt__StringsJVMKt.startsWith$default(value, "eval(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(value, ")", false, 2, null)) {
                    return false;
                }
                return true;
            }

            public final GEval create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String strSubstring = value.substring(5, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                GEval gEvalCreateEval = createEval("==", strSubstring);
                if (gEvalCreateEval != null) {
                    return gEvalCreateEval;
                }
                GEval gEvalCreateEval2 = createEval(">=", strSubstring);
                if (gEvalCreateEval2 != null) {
                    return gEvalCreateEval2;
                }
                GEval gEvalCreateEval3 = createEval(">", strSubstring);
                if (gEvalCreateEval3 != null) {
                    return gEvalCreateEval3;
                }
                GEval gEvalCreateEval4 = createEval("<=", strSubstring);
                if (gEvalCreateEval4 != null) {
                    return gEvalCreateEval4;
                }
                GEval gEvalCreateEval5 = createEval("<", strSubstring);
                if (gEvalCreateEval5 != null) {
                    return gEvalCreateEval5;
                }
                GEval gEvalCreateEval6 = createEval("!=", strSubstring);
                if (gEvalCreateEval6 != null) {
                    return gEvalCreateEval6;
                }
                GEval gEvalCreateEval7 = createEval("||", strSubstring);
                if (gEvalCreateEval7 != null) {
                    return gEvalCreateEval7;
                }
                GEval gEvalCreateEval8 = createEval("&&", strSubstring);
                if (gEvalCreateEval8 != null) {
                    return gEvalCreateEval8;
                }
                GEval gEvalCreateEval9 = createEval("%", strSubstring);
                if (gEvalCreateEval9 != null) {
                    return gEvalCreateEval9;
                }
                Undefined undefined = Undefined.INSTANCE;
                return new GEval("", undefined, undefined);
            }

            private final GEval createEval(String str, String str2) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{str}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 2) {
                    return null;
                }
                Object obj = listSplit$default.get(0);
                Object obj2 = listSplit$default.get(1);
                Companion companion = GaiaXExpression.Companion;
                return new GEval(str, companion.create(obj), companion.create(obj2));
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            Object objDesireData = this.leftValue.desireData(obj);
            Object objDesireData2 = this.rightValue.desireData(obj);
            String str = this.operate;
            int iHashCode = str.hashCode();
            if (iHashCode != 37) {
                if (iHashCode != 60) {
                    if (iHashCode != 62) {
                        if (iHashCode != 1084) {
                            if (iHashCode != 1216) {
                                if (iHashCode != 1921) {
                                    if (iHashCode != 1952) {
                                        if (iHashCode != 1983) {
                                            if (iHashCode == 3968 && str.equals("||")) {
                                                return doubleOr(objDesireData, objDesireData2);
                                            }
                                        } else if (str.equals(">=")) {
                                            return greaterThanOrEqual(objDesireData, objDesireData2);
                                        }
                                    } else if (str.equals("==")) {
                                        return equal(objDesireData, objDesireData2);
                                    }
                                } else if (str.equals("<=")) {
                                    return lessThanOrEqual(objDesireData, objDesireData2);
                                }
                            } else if (str.equals("&&")) {
                                return doubleAnd(objDesireData, objDesireData2);
                            }
                        } else if (str.equals("!=")) {
                            return notEqual(objDesireData, objDesireData2);
                        }
                    } else if (str.equals(">")) {
                        return greaterThan(objDesireData, objDesireData2);
                    }
                } else if (str.equals("<")) {
                    return lessThan(objDesireData, objDesireData2);
                }
            } else if (str.equals("%")) {
                return mod(objDesireData, objDesireData2);
            }
            return Boolean.FALSE;
        }

        private final Object greaterThan(Object obj, Object obj2) {
            boolean z = false;
            if ((obj instanceof Number) && (obj2 instanceof Number) && ((Number) obj).floatValue() > ((Number) obj2).floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private final Object greaterThanOrEqual(Object obj, Object obj2) {
            boolean z = false;
            if ((obj instanceof Number) && (obj2 instanceof Number) && ((Number) obj).floatValue() >= ((Number) obj2).floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private final Object lessThan(Object obj, Object obj2) {
            boolean z = false;
            if ((obj instanceof Number) && (obj2 instanceof Number) && ((Number) obj).floatValue() < ((Number) obj2).floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private final Object lessThanOrEqual(Object obj, Object obj2) {
            boolean z = false;
            if ((obj instanceof Number) && (obj2 instanceof Number) && ((Number) obj).floatValue() <= ((Number) obj2).floatValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }

        private final Object mod(Object obj, Object obj2) {
            float fFloatValue;
            float fFloatValue2;
            if ((obj instanceof Number) && (obj2 instanceof Number)) {
                if ((obj instanceof Integer) && (obj2 instanceof Integer)) {
                    return Integer.valueOf(((Number) obj).intValue() % ((Number) obj2).intValue());
                }
                if (!(obj instanceof Float) || (obj2 instanceof Float)) {
                    fFloatValue = ((Number) obj).floatValue();
                    fFloatValue2 = ((Number) obj2).floatValue();
                } else {
                    fFloatValue = ((Number) obj).floatValue();
                    fFloatValue2 = ((Number) obj2).floatValue();
                }
                return Float.valueOf(fFloatValue % fFloatValue2);
            }
            return Boolean.FALSE;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00a7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.Object doubleAnd(java.lang.Object r4, java.lang.Object r5) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.lang.Number
                r2 = 0
                r1 = 1
                if (r0 == 0) goto L49
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto L23
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
            L1e:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            L23:
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L3a
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r0 = r5.booleanValue()
                if (r0 == 0) goto La7
                goto L1e
            L3a:
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L49
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
                goto L1e
            L49:
                boolean r0 = r4 instanceof java.lang.Boolean
                if (r0 == 0) goto L84
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L62
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r0 = r4.booleanValue()
                if (r0 == 0) goto La7
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r0 = r5.booleanValue()
                if (r0 == 0) goto La7
                goto L1e
            L62:
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto L79
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r0 = r4.booleanValue()
                if (r0 == 0) goto La7
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
                goto L1e
            L79:
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L84
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r1 = r4.booleanValue()
                goto L1e
            L84:
                boolean r0 = r4 instanceof java.lang.String
                if (r0 == 0) goto La7
                boolean r0 = r5 instanceof java.lang.String
                if (r0 != 0) goto L1e
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L97
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r1 = r5.booleanValue()
                goto L1e
            L97:
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto La7
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto La7
                goto L1e
            La7:
                r1 = 0
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.adapter.GaiaXExpression.GEval.doubleAnd(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.Object doubleOr(java.lang.Object r4, java.lang.Object r5) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof java.lang.Number
                r2 = 0
                r1 = 0
                if (r0 == 0) goto L40
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto L24
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L1e
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1f
            L1e:
                r1 = 1
            L1f:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                return r0
            L24:
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L3b
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L1e
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r0 = r5.booleanValue()
                if (r0 == 0) goto L1f
                goto L1e
            L3b:
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L40
                goto L1e
            L40:
                boolean r0 = r4 instanceof java.lang.Boolean
                if (r0 == 0) goto L75
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L59
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r0 = r4.booleanValue()
                if (r0 != 0) goto L1e
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r0 = r5.booleanValue()
                if (r0 == 0) goto L1f
                goto L1e
            L59:
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto L70
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r0 = r4.booleanValue()
                if (r0 != 0) goto L1e
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1f
                goto L1e
            L70:
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L75
                goto L1e
            L75:
                boolean r0 = r4 instanceof java.lang.String
                if (r0 == 0) goto L86
                boolean r0 = r5 instanceof java.lang.String
                if (r0 != 0) goto L1e
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 != 0) goto L1e
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto L86
                goto L1e
            L86:
                if (r4 != 0) goto La9
                boolean r0 = r5 instanceof java.lang.Boolean
                if (r0 == 0) goto L93
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r1 = r5.booleanValue()
                goto L1f
            L93:
                boolean r0 = r5 instanceof java.lang.Number
                if (r0 == 0) goto La3
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1f
                goto L1e
            La3:
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L1f
                goto L1e
            La9:
                if (r5 != 0) goto L1f
                boolean r0 = r4 instanceof java.lang.Boolean
                if (r0 == 0) goto Lb7
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r1 = r4.booleanValue()
                goto L1f
            Lb7:
                boolean r0 = r4 instanceof java.lang.Number
                if (r0 == 0) goto Lc7
                java.lang.Number r4 = (java.lang.Number) r4
                float r0 = r4.floatValue()
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1f
                goto L1e
            Lc7:
                boolean r0 = r4 instanceof java.lang.String
                if (r0 == 0) goto L1f
                goto L1e
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.adapter.GaiaXExpression.GEval.doubleOr(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.Object equal(java.lang.Object r5, java.lang.Object r6) {
            /*
                r4 = this;
                boolean r0 = r5 instanceof java.lang.String
                if (r0 == 0) goto L11
                boolean r0 = r6 instanceof java.lang.String
                if (r0 == 0) goto L11
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            Lc:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            L11:
                boolean r3 = r5 instanceof java.lang.Number
                if (r3 == 0) goto L2b
                boolean r0 = r6 instanceof java.lang.Number
                if (r0 == 0) goto L2b
                java.lang.Number r5 = (java.lang.Number) r5
                float r1 = r5.floatValue()
                java.lang.Number r6 = (java.lang.Number) r6
                float r0 = r6.floatValue()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 != 0) goto L96
            L29:
                r0 = 1
                goto Lc
            L2b:
                boolean r2 = r5 instanceof java.lang.Boolean
                if (r2 == 0) goto L38
                boolean r0 = r6 instanceof java.lang.Boolean
                if (r0 == 0) goto L38
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                goto Lc
            L38:
                r1 = 0
                if (r3 == 0) goto L65
                boolean r0 = r6 instanceof java.lang.Boolean
                if (r0 == 0) goto L65
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r0 == 0) goto L52
                r0 = r5
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L29
            L52:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r0 == 0) goto L96
                java.lang.Number r5 = (java.lang.Number) r5
                float r0 = r5.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L96
                goto L29
            L65:
                if (r2 == 0) goto L91
                boolean r0 = r6 instanceof java.lang.Number
                if (r0 == 0) goto L91
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r0 == 0) goto L7e
                r0 = r6
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L29
            L7e:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                if (r0 == 0) goto L96
                java.lang.Number r6 = (java.lang.Number) r6
                float r0 = r6.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L96
                goto L29
            L91:
                if (r5 != 0) goto L96
                if (r6 != 0) goto L96
                goto L29
            L96:
                r0 = 0
                goto Lc
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.adapter.GaiaXExpression.GEval.equal(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x0093  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final java.lang.Object notEqual(java.lang.Object r6, java.lang.Object r7) {
            /*
                r5 = this;
                boolean r0 = r6 instanceof java.lang.String
                r4 = 1
                if (r0 == 0) goto L13
                boolean r0 = r7 instanceof java.lang.String
                if (r0 == 0) goto L13
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            Ld:
                r4 = r4 ^ r0
            Le:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                return r0
            L13:
                boolean r3 = r6 instanceof java.lang.Number
                if (r3 == 0) goto L2c
                boolean r0 = r7 instanceof java.lang.Number
                if (r0 == 0) goto L2c
                java.lang.Number r6 = (java.lang.Number) r6
                float r1 = r6.floatValue()
                java.lang.Number r7 = (java.lang.Number) r7
                float r0 = r7.floatValue()
                int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                if (r0 == 0) goto L93
                goto Le
            L2c:
                boolean r2 = r6 instanceof java.lang.Boolean
                if (r2 == 0) goto L39
                boolean r0 = r7 instanceof java.lang.Boolean
                if (r0 == 0) goto L39
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
                goto Ld
            L39:
                r1 = 0
                if (r3 == 0) goto L66
                boolean r0 = r7 instanceof java.lang.Boolean
                if (r0 == 0) goto L66
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                if (r0 == 0) goto L53
                r0 = r6
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Le
            L53:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
                if (r0 == 0) goto L93
                java.lang.Number r6 = (java.lang.Number) r6
                float r0 = r6.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto L93
                goto Le
            L66:
                if (r2 == 0) goto L93
                boolean r0 = r7 instanceof java.lang.Number
                if (r0 == 0) goto L93
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r0 == 0) goto L7f
                r0 = r7
                java.lang.Number r0 = (java.lang.Number) r0
                float r0 = r0.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto Le
            L7f:
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                if (r0 == 0) goto L93
                java.lang.Number r7 = (java.lang.Number) r7
                float r0 = r7.floatValue()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 == 0) goto L93
                goto Le
            L93:
                r4 = 0
                goto Le
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.adapter.GaiaXExpression.GEval.notEqual(java.lang.Object, java.lang.Object):java.lang.Object");
        }

        public GEval(String operate, GaiaXExpression leftValue, GaiaXExpression rightValue) {
            Intrinsics.checkNotNullParameter(operate, "operate");
            Intrinsics.checkNotNullParameter(leftValue, "leftValue");
            Intrinsics.checkNotNullParameter(rightValue, "rightValue");
            this.operate = operate;
            this.leftValue = leftValue;
            this.rightValue = rightValue;
        }
    }

    public static final class GFloat extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final float value;

        private Object[] getObjects() {
            return new Object[]{Float.valueOf(this.value)};
        }

        public final GFloat copy(float f) {
            return new GFloat(f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GFloat) {
                return CheckNpe.checkEqual(((GFloat) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GFloat:%s", getObjects());
        }

        public final float getValue() {
            return this.value;
        }

        public GFloat(float f) {
            this.value = f;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return Float.valueOf(this.value);
        }

        public static final class Companion {
            public final GFloat create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new GFloat(Float.parseFloat(value));
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                try {
                    return Intrinsics.areEqual(String.valueOf(Float.parseFloat(expression)), expression);
                } catch (Exception unused) {
                    return false;
                }
            }
        }
    }

    public static final class GInt extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final int value;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.value)};
        }

        public final GInt copy(int i) {
            return new GInt(i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GInt) {
                return CheckNpe.checkEqual(((GInt) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GInt:%s", getObjects());
        }

        public final int getValue() {
            return this.value;
        }

        public GInt(int i) {
            this.value = i;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return Integer.valueOf(this.value);
        }

        public static final class Companion {
            public final GInt create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new GInt(Integer.parseInt(value));
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                try {
                    return Intrinsics.areEqual(String.valueOf(Integer.parseInt(expression)), expression);
                } catch (Exception unused) {
                    return false;
                }
            }
        }
    }

    public static final class GJsonArrayObj extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final JSONArray value;

        private Object[] getObjects() {
            return new Object[]{this.value};
        }

        public final GJsonArrayObj copy(JSONArray value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GJsonArrayObj(value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GJsonArrayObj) {
                return CheckNpe.checkEqual(((GJsonArrayObj) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GJsonArrayObj:%s", getObjects());
        }

        public final JSONArray getValue() {
            return this.value;
        }

        public static final class Companion {
            public final boolean isExpression(Object expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                return expression instanceof JSONArray;
            }

            public final GJsonArrayObj create(JSONArray value) {
                Intrinsics.checkNotNullParameter(value, "value");
                JSONArray jSONArray = new JSONArray();
                GXExtJsonKt.forEach(value, new ALambdaS925S0100000_41(jSONArray, 0));
                return new GJsonArrayObj(jSONArray);
            }
        }

        public GJsonArrayObj(JSONArray value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            JSONArray jSONArray = new JSONArray();
            if (this.value.length() > 0) {
                GXExtJsonKt.forEach(this.value, new ALambdaS514S0200000_41(jSONArray, obj, 0));
            }
            return jSONArray;
        }
    }

    public static final class GJsonObj extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final JSONObject value;

        private Object[] getObjects() {
            return new Object[]{this.value};
        }

        public final GJsonObj copy(JSONObject value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GJsonObj(value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GJsonObj) {
                return CheckNpe.checkEqual(((GJsonObj) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GJsonObj:%s", getObjects());
        }

        public final JSONObject getValue() {
            return this.value;
        }

        public static final class Companion {
            public final boolean isExpression(Object expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                return expression instanceof JSONObject;
            }

            public final GJsonObj create(JSONObject value) throws JSONException {
                Intrinsics.checkNotNullParameter(value, "value");
                JSONObject jSONObject = new JSONObject();
                Iterator<String> itKeys = value.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "value.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && value.opt(next) != null) {
                        if (!(value.opt(next) instanceof Integer) && !(value.opt(next) instanceof Boolean)) {
                            Companion companion = GaiaXExpression.Companion;
                            Object objOpt = value.opt(next);
                            if (objOpt == null) {
                                objOpt = new Object();
                            }
                            jSONObject.put(next, companion.create(objOpt));
                        } else {
                            jSONObject.put(next, value.opt(next));
                        }
                    }
                }
                return new GJsonObj(jSONObject);
            }
        }

        public GJsonObj(JSONObject value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (this.value.length() > 0) {
                Iterator<String> itKeys = this.value.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "value.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next != null && this.value.opt(next) != null) {
                        if (this.value.opt(next) instanceof GaiaXExpression) {
                            Object objOpt = this.value.opt(next);
                            if (objOpt != null) {
                                jSONObject.put(next, ((GaiaXExpression) objOpt).desireData(obj));
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type com.alibaba.gaiax.adapter.GaiaXExpression");
                            }
                        } else {
                            jSONObject.put(next, this.value.opt(next));
                        }
                    }
                }
            }
            return jSONObject;
        }
    }

    public static final class GScroll extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final String value;

        public final GScroll copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GScroll(value);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GScroll) && Intrinsics.areEqual(this.value, ((GScroll) obj).value);
            }
            return true;
        }

        public int hashCode() {
            String str = this.value;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GScroll(value='");
            sb.append(this.value);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return -1;
        }

        public GScroll(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static final class Companion {
            public final GScroll create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String strSubstring = value.substring(7, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return new GScroll(strSubstring);
            }

            public final boolean isExpression(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!StringsKt__StringsJVMKt.startsWith$default(value, "scroll(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(value, ")", false, 2, null)) {
                    return false;
                }
                return true;
            }
        }
    }

    public static final class GSize extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final GaiaXExpression value;

        private Object[] getObjects() {
            return new Object[]{this.value};
        }

        public final GSize copy(GaiaXExpression value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GSize(value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GSize) {
                return CheckNpe.checkEqual(((GSize) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GSize:%s", getObjects());
        }

        public final GaiaXExpression getValue() {
            return this.value;
        }

        public GSize(GaiaXExpression value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static final class Companion {
            public final boolean isExpression(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (!StringsKt__StringsJVMKt.startsWith$default(value, "size(", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(value, ")", false, 2, null)) {
                    return false;
                }
                return true;
            }

            public final GSize create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String strSubstring = value.substring(5, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return new GSize(GaiaXExpression.Companion.create(strSubstring));
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            Object objDesireData = this.value.desireData(obj);
            if (objDesireData instanceof String) {
                return Integer.valueOf(((String) objDesireData).length());
            }
            if (objDesireData instanceof JSONArray) {
                return Integer.valueOf(((JSONArray) objDesireData).length());
            }
            if (objDesireData instanceof JSONObject) {
                return Integer.valueOf(((JSONObject) objDesireData).length());
            }
            return null;
        }
    }

    public static final class GString extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final String value;

        public final GString copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GString(value);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GString) && Intrinsics.areEqual(this.value, ((GString) obj).value);
            }
            return true;
        }

        public int hashCode() {
            String str = this.value;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GString(value='");
            sb.append(this.value);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return this.value;
        }

        public GString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static final class Companion {
            public final GString create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                String strSubstring = value.substring(1, value.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return new GString(strSubstring);
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (!StringsKt__StringsJVMKt.startsWith$default(expression, "'", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(expression, "'", false, 2, null)) {
                    return false;
                }
                return true;
            }
        }
    }

    public static final class GTernaryValue1 extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final GaiaXExpression condition;
        public final GaiaXExpression falseBranch;
        public final GaiaXExpression trueBranch;

        private Object[] getObjects() {
            return new Object[]{this.condition, this.trueBranch, this.falseBranch};
        }

        public final GTernaryValue1 copy(GaiaXExpression condition, GaiaXExpression trueBranch, GaiaXExpression falseBranch) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(trueBranch, "trueBranch");
            Intrinsics.checkNotNullParameter(falseBranch, "falseBranch");
            return new GTernaryValue1(condition, trueBranch, falseBranch);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GTernaryValue1) {
                return CheckNpe.checkEqual(((GTernaryValue1) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GTernaryValue1:%s,%s,%s", getObjects());
        }

        public final GaiaXExpression getCondition() {
            return this.condition;
        }

        public final GaiaXExpression getFalseBranch() {
            return this.falseBranch;
        }

        public final GaiaXExpression getTrueBranch() {
            return this.trueBranch;
        }

        public static final class Companion {
            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (!isExp(expression) && !isExp2(expression)) {
                    return false;
                }
                return true;
            }

            private final String conditionValue(String str) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" ? "}, false, 0, 6, (Object) null);
                if (!listSplit$default.isEmpty()) {
                    return (String) listSplit$default.get(0);
                }
                return "";
            }

            private final String getExpressionValue(String str) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "{", 0, false, 6, (Object) null);
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "}", 0, false, 6, (Object) null);
                int i = iIndexOf$default + 1;
                if (str != null) {
                    String strSubstring = str.substring(i, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }

            private final boolean isExp(String str) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "${", false, 2, (Object) null) || !StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ? ", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " : ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            private final boolean isExp2(String str) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ? ", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " : ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            public final GTernaryValue1 create(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                String expressionValue = getExpressionValue(expression);
                Companion companion = GaiaXExpression.Companion;
                return new GTernaryValue1(companion.create(conditionValue(expressionValue)), companion.create(trueValue(expressionValue)), companion.create(falseValue(expressionValue)));
            }

            private final String falseValue(String str) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" ? "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 2) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{" : "}, false, 0, 6, (Object) null);
                    if (listSplit$default2.size() == 2) {
                        return (String) listSplit$default2.get(1);
                    }
                    if (listSplit$default2.size() > 2) {
                        List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{" : "}, false, 0, 6, (Object) null);
                        if (listSplit$default3.size() == 2) {
                            return (String) listSplit$default3.get(1);
                        }
                        return "";
                    }
                    return "";
                }
                return "";
            }

            private final String trueValue(String str) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" ? "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{" : "}, false, 0, 6, (Object) null);
                    if (listSplit$default2.size() == 2) {
                        return (String) listSplit$default2.get(0);
                    }
                    if (listSplit$default2.size() > 2) {
                        List listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{" : "}, false, 0, 6, (Object) null);
                        if (listSplit$default3.size() == 2) {
                            return (String) listSplit$default3.get(0);
                        }
                        return "";
                    }
                    return "";
                }
                return "";
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            if (GaiaXExpression.Companion.isCondition(this.condition.desireData(obj))) {
                return this.trueBranch.desireData(obj);
            }
            return this.falseBranch.desireData(obj);
        }

        public GTernaryValue1(GaiaXExpression condition, GaiaXExpression trueBranch, GaiaXExpression falseBranch) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            Intrinsics.checkNotNullParameter(trueBranch, "trueBranch");
            Intrinsics.checkNotNullParameter(falseBranch, "falseBranch");
            this.condition = condition;
            this.trueBranch = trueBranch;
            this.falseBranch = falseBranch;
        }
    }

    public static final class GTernaryValue2 extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final GaiaXExpression conditionAndTrueBranch;
        public final GaiaXExpression falseBranch;

        private Object[] getObjects() {
            return new Object[]{this.conditionAndTrueBranch, this.falseBranch};
        }

        public final GTernaryValue2 copy(GaiaXExpression conditionAndTrueBranch, GaiaXExpression falseBranch) {
            Intrinsics.checkNotNullParameter(conditionAndTrueBranch, "conditionAndTrueBranch");
            Intrinsics.checkNotNullParameter(falseBranch, "falseBranch");
            return new GTernaryValue2(conditionAndTrueBranch, falseBranch);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GTernaryValue2) {
                return CheckNpe.checkEqual(((GTernaryValue2) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GTernaryValue2:%s,%s", getObjects());
        }

        public final GaiaXExpression getConditionAndTrueBranch() {
            return this.conditionAndTrueBranch;
        }

        public final GaiaXExpression getFalseBranch() {
            return this.falseBranch;
        }

        public static final class Companion {
            private final boolean isExp2(String str) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            private final String trueValue(String str) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" ?: "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    return (String) listSplit$default.get(0);
                }
                return "";
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (!isExp(expression) && !isExp2(expression)) {
                    return false;
                }
                return true;
            }

            private final String falseValue(String str) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" ?: "}, false, 0, 6, (Object) null);
                if (listSplit$default.size() == 2) {
                    return (String) listSplit$default.get(1);
                }
                return "";
            }

            private final String getExpressionValue(String str) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "{", 0, false, 6, (Object) null);
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "}", 0, false, 6, (Object) null);
                int i = iIndexOf$default + 1;
                if (str != null) {
                    String strSubstring = str.substring(i, iLastIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    return strSubstring;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }

            private final boolean isExp(String str) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "${", false, 2, (Object) null) || !StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            public final GTernaryValue2 create(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                String expressionValue = getExpressionValue(expression);
                Companion companion = GaiaXExpression.Companion;
                return new GTernaryValue2(companion.create(trueValue(expressionValue)), companion.create(falseValue(expressionValue)));
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            Object objDesireData = this.conditionAndTrueBranch.desireData(obj);
            if (!GaiaXExpression.Companion.isCondition(objDesireData)) {
                return this.falseBranch.desireData(obj);
            }
            return objDesireData;
        }

        public GTernaryValue2(GaiaXExpression conditionAndTrueBranch, GaiaXExpression falseBranch) {
            Intrinsics.checkNotNullParameter(conditionAndTrueBranch, "conditionAndTrueBranch");
            Intrinsics.checkNotNullParameter(falseBranch, "falseBranch");
            this.conditionAndTrueBranch = conditionAndTrueBranch;
            this.falseBranch = falseBranch;
        }
    }

    public static final class GTernaryValue3 extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public static final Regex regex = new Regex("@\\{(.*)\\}");
        public final GaiaXExpression falseBranch;
        public final GaiaXExpression trueBranch;
        public final GaiaXExpression value;

        private Object[] getObjects() {
            return new Object[]{this.value, this.trueBranch, this.falseBranch};
        }

        public final GTernaryValue3 copy(GaiaXExpression value, GaiaXExpression gaiaXExpression, GaiaXExpression gaiaXExpression2) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GTernaryValue3(value, gaiaXExpression, gaiaXExpression2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GTernaryValue3) {
                return CheckNpe.checkEqual(((GTernaryValue3) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GTernaryValue3:%s,%s,%s", getObjects());
        }

        public final GaiaXExpression getFalseBranch() {
            return this.falseBranch;
        }

        public final GaiaXExpression getTrueBranch() {
            return this.trueBranch;
        }

        public final GaiaXExpression getValue() {
            return this.value;
        }

        public static final class Companion {
            public static /* synthetic */ void getRegex$annotations() {
            }

            private final boolean isExp3(String str) {
                if (StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"@{"}, false, 0, 6, (Object) null).size() <= 2) {
                    return false;
                }
                return true;
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if ((isExp(expression) || isExp2(expression)) && isExp3(expression)) {
                    return true;
                }
                return false;
            }

            private final boolean isExp(String str) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "${", false, 2, (Object) null) || !StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ? ", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " : ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            private final boolean isExp2(String str) {
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "@{", false, 2, null) || !StringsKt__StringsJVMKt.endsWith$default(str, "}", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ? ", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " : ", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) " ?: ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            private final Pair<String, String> splitBranch(String str) {
                int i;
                boolean z;
                int length = str.length() - 1;
                int i2 = 0;
                boolean z2 = false;
                while (i2 <= length) {
                    if (!z2) {
                        i = i2;
                    } else {
                        i = length;
                    }
                    if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z2) {
                        if (!z) {
                            z2 = true;
                        } else {
                            i2++;
                        }
                    } else {
                        if (!z) {
                            break;
                        }
                        length--;
                    }
                }
                String string = str.subSequence(i2, length + 1).toString();
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "@{", 0, false, 6, (Object) null);
                if (iIndexOf$default == -1) {
                    Object[] array = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{" : "}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (array != null) {
                        String[] strArr = (String[]) array;
                        return new Pair<>(strArr[0], strArr[1]);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) string, " : ", 0, false, 6, (Object) null);
                if (iIndexOf$default2 < iIndexOf$default) {
                    if (string != null) {
                        String strSubstring = string.substring(0, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        String strSubstring2 = string.substring(iIndexOf$default2 + 2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                        return new Pair<>(strSubstring, strSubstring2);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                if (string != null) {
                    String strSubstring3 = string.substring(iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "(this as java.lang.String).substring(startIndex)");
                    int i3 = 0;
                    int i4 = 0;
                    while (i3 < strSubstring3.length()) {
                        if ('@' == strSubstring3.charAt(i3) || '$' == strSubstring3.charAt(i3)) {
                            i4++;
                            i3++;
                        }
                        if ('}' == strSubstring3.charAt(i3)) {
                            i4--;
                        }
                        if (i4 == 0) {
                            if (i3 != -1) {
                                int i5 = i3 + 1;
                                int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring3, " : ", i5, false, 4, (Object) null);
                                if (iIndexOf$default3 != -1) {
                                    String strSubstring4 = strSubstring3.substring(0, i5);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    String strSubstring5 = strSubstring3.substring(iIndexOf$default3 + 2, strSubstring3.length());
                                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    return new Pair<>(strSubstring4, strSubstring5);
                                }
                                return null;
                            }
                            return null;
                        }
                        i3++;
                    }
                    return null;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }

            public final GaiaXExpression create(String expression) {
                String first;
                String second;
                Intrinsics.checkNotNullParameter(expression, "expression");
                Sequence sequenceFindAll$default = Regex.findAll$default(GTernaryValue3.regex, expression, 0, 2, null);
                if (SequencesKt___SequencesKt.count(sequenceFindAll$default) > 0 && ((MatchResult) SequencesKt___SequencesKt.first(sequenceFindAll$default)).getGroupValues().size() > 1) {
                    String str = ((MatchResult) SequencesKt___SequencesKt.first(sequenceFindAll$default)).getGroupValues().get(1);
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, " ? ", 0, false, 6, (Object) null);
                    if (iIndexOf$default != -1) {
                        if (str != null) {
                            String strSubstring = str.substring(0, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            Companion companion = GaiaXExpression.Companion;
                            GaiaXExpression gaiaXExpressionCreate = companion.create(strSubstring);
                            if (StringsKt__StringsKt.indexOf$default((CharSequence) str, " : ", 0, false, 6, (Object) null) != -1) {
                                String strSubstring2 = str.substring(iIndexOf$default + 3);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                                Pair<String, String> pairSplitBranch = splitBranch(strSubstring2);
                                String str2 = "";
                                if (pairSplitBranch == null || (first = pairSplitBranch.getFirst()) == null) {
                                    first = "";
                                }
                                GaiaXExpression gaiaXExpressionCreate2 = companion.create(first);
                                if (pairSplitBranch != null && (second = pairSplitBranch.getSecond()) != null) {
                                    str2 = second;
                                }
                                return new GTernaryValue3(gaiaXExpressionCreate, gaiaXExpressionCreate2, companion.create(str2));
                            }
                            return companion.create(gaiaXExpressionCreate);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    return GaiaXExpression.Companion.create(str);
                }
                return GaiaXExpression.Companion.create(expression);
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            if (this.falseBranch != null && this.trueBranch != null) {
                if (GaiaXExpression.Companion.isCondition(this.value.desireData(obj))) {
                    return this.trueBranch.desireData(obj);
                }
                return this.falseBranch.desireData(obj);
            }
            return this.value.desireData(obj);
        }

        public GTernaryValue3(GaiaXExpression value, GaiaXExpression gaiaXExpression, GaiaXExpression gaiaXExpression2) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
            this.trueBranch = gaiaXExpression;
            this.falseBranch = gaiaXExpression2;
        }
    }

    public static final class GText extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final String value;

        public final GText copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GText(value);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GText) && Intrinsics.areEqual(this.value, ((GText) obj).value);
            }
            return true;
        }

        public int hashCode() {
            String str = this.value;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GText(value='");
            sb.append(this.value);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public static final class Companion {
            public final GText create(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new GText(value);
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (expression.length() > 0) {
                    return true;
                }
                return false;
            }
        }

        public GText(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            if (Intrinsics.areEqual(this.value, "null")) {
                return null;
            }
            return this.value;
        }
    }

    public static final class GTextValue extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final List<GaiaXExpression> values;

        private Object[] getObjects() {
            return new Object[]{this.values};
        }

        public final GTextValue copy(List<GaiaXExpression> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            return new GTextValue(values);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof GTextValue) {
                return CheckNpe.checkEqual(((GTextValue) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("GaiaXExpression$GTextValue:%s", getObjects());
        }

        public final List<GaiaXExpression> getValues() {
            return this.values;
        }

        public GTextValue() {
            this(new ArrayList());
        }

        public GTextValue(List<GaiaXExpression> values) {
            Intrinsics.checkNotNullParameter(values, "values");
            this.values = values;
        }

        public static final class Companion {
            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                if (StringsKt__StringsJVMKt.startsWith$default(expression, "@", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) expression, (CharSequence) " + ", false, 2, (Object) null)) {
                    return false;
                }
                return true;
            }

            public final GTextValue create(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                GTextValue gTextValue = new GTextValue(new ArrayList());
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) expression, new String[]{" + "}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    gTextValue.getValues().add(GaiaXExpression.Companion.create(it.next()));
                }
                return gTextValue;
            }
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            StringBuilder sb = new StringBuilder();
            Iterator<T> it = this.values.iterator();
            while (it.hasNext()) {
                Object objDesireData = ((GaiaXExpression) it.next()).desireData(obj);
                if (objDesireData != null) {
                    sb.append(objDesireData);
                }
            }
            return sb.toString();
        }
    }

    public static final class GValue extends GaiaXExpression {
        public static final Companion Companion = new Companion();
        public final String value;

        public final GValue copy(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new GValue(value);
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof GValue) && Intrinsics.areEqual(this.value, ((GValue) obj).value);
            }
            return true;
        }

        public int hashCode() {
            String str = this.value;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression, com.alibaba.gaiax.template.GXIExpression
        public Object expression() {
            return this.value;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GValue(value='");
            sb.append(this.value);
            sb.append("')");
            return StringBuilderCache.release(sb);
        }

        public GValue(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            if (obj != null) {
                return JsonExt.INSTANCE.getAnyExt(obj, this.value);
            }
            return null;
        }

        public static final class Companion {
            public final GValue create(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                try {
                    Matcher matcher = GaiaXExpression.Companion.getValueRegex().matcher(expression);
                    if (matcher != null && matcher.find()) {
                        String strGroup = matcher.group(1);
                        Intrinsics.checkNotNullExpressionValue(strGroup, "matcher.group(1)");
                        return new GValue(strGroup);
                    }
                } catch (Exception unused) {
                }
                return new GValue("");
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                try {
                    Companion companion = GaiaXExpression.Companion;
                    if (companion.getValueFullRegex().matcher(expression).find()) {
                        Matcher matcher = companion.getValueRegex().matcher(expression);
                        int i = 0;
                        while (true) {
                            if (!matcher.find()) {
                                if (i == 1) {
                                    return true;
                                }
                            } else {
                                i++;
                                if (i >= 2) {
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception unused) {
                }
                return false;
            }
        }

        public final void setData(Object obj, Object target) throws JSONException {
            Intrinsics.checkNotNullParameter(target, "target");
            if (obj != null) {
                JsonExt.INSTANCE.setValueExt(obj, this.value, target);
            }
        }
    }

    public static final class GNull extends GaiaXExpression {
        public static final Companion Companion = new Companion();

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return null;
        }

        public String toString() {
            return "GNull()";
        }

        public static final class Companion {
            public final GNull create() {
                return new GNull();
            }

            public final boolean isExpression(String expression) {
                Intrinsics.checkNotNullParameter(expression, "expression");
                return Intrinsics.areEqual(expression, "null");
            }
        }
    }

    @Override // com.alibaba.gaiax.template.GXIExpression
    public Object value(Object obj) {
        return desireData(obj);
    }

    public static final class Self extends GaiaXExpression {
        public static final Self INSTANCE = new Self();

        @Override // com.alibaba.gaiax.adapter.GaiaXExpression
        public Object desireData(Object obj) {
            return obj;
        }

        public String toString() {
            return "Self()";
        }

        public final boolean isExpression(String expression) {
            Intrinsics.checkNotNullParameter(expression, "expression");
            return Intrinsics.areEqual("$$", expression);
        }
    }
}
