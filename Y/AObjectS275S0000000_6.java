package Y;

import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.revenue.common.HybridPropertyUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes52.dex */
public class AObjectS275S0000000_6 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS275S0000000_6(int i) {
        this.$t = i;
    }

    public static final Object invoke$5(AObjectS275S0000000_6 aObjectS275S0000000_6, Object obj, Object obj2) {
        String k = (String) obj;
        String d = (String) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(d, "d");
        String string = HybridPropertyUtilsKt.LIZ.getString(k, d);
        if (string != null) {
            return string;
        }
        return d;
    }

    public static final Object invoke$2(AObjectS275S0000000_6 aObjectS275S0000000_6, Object obj, Object obj2) {
        Integer intOrNull;
        String k = (String) obj;
        int iIntValue = ((Integer) obj2).intValue();
        Intrinsics.checkNotNullParameter(k, "k");
        String string = HybridPropertyUtilsKt.LIZ.getString(k, null);
        if (string != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return Integer.valueOf(iIntValue);
    }

    public static final Object invoke$3(AObjectS275S0000000_6 aObjectS275S0000000_6, Object obj, Object obj2) {
        Long longOrNull;
        String k = (String) obj;
        long jLongValue = ((Long) obj2).longValue();
        Intrinsics.checkNotNullParameter(k, "k");
        String string = HybridPropertyUtilsKt.LIZ.getString(k, null);
        if (string != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
            jLongValue = longOrNull.longValue();
        }
        return Long.valueOf(jLongValue);
    }

    public static final Object invoke$4(AObjectS275S0000000_6 aObjectS275S0000000_6, Object obj, Object obj2) {
        Float floatOrNull;
        String k = (String) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        Intrinsics.checkNotNullParameter(k, "k");
        String string = HybridPropertyUtilsKt.LIZ.getString(k, null);
        if (string != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) != null) {
            fFloatValue = floatOrNull.floatValue();
        }
        return Float.valueOf(fFloatValue);
    }

    public static final Object invoke$0(AObjectS275S0000000_6 aObjectS275S0000000_6, Object obj, Object d) {
        Object objCreateFailure;
        String k = (String) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(d, "d");
        String string = HybridPropertyUtilsKt.LIZ.getString(k, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (Map.Entry<String, JsonElement> entry : JsonUtil.parseObject(string).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().getAsString());
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.com.HybridPropertyUtilsKt", "pastrtstrma", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return new LinkedHashMap();
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS275S0000000_6 r1, java.lang.Object r2, java.lang.Object r3) {
        /*
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            java.lang.String r0 = "k"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            android.content.SharedPreferences r1 = com.bytedance.android.live.revenue.common.HybridPropertyUtilsKt.LIZ
            r0 = 0
            java.lang.String r2 = r1.getString(r2, r0)
            if (r2 == 0) goto L3c
            int r1 = r2.hashCode()
            r0 = 48
            if (r1 == r0) goto L57
            r0 = 49
            if (r1 == r0) goto L4c
            r0 = 3569038(0x36758e, float:5.001287E-39)
            if (r1 == r0) goto L41
            r0 = 97196323(0x5cb1923, float:1.9099262E-35)
            if (r1 != r0) goto L3c
            java.lang.String r0 = "false"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L36:
            if (r0 == 0) goto L3c
            boolean r3 = r0.booleanValue()
        L3c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            return r0
        L41:
            java.lang.String r0 = "true"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L36
        L4c:
            java.lang.String r0 = "1"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L36
        L57:
            java.lang.String r0 = "0"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS275S0000000_6.invoke$1(Y.AObjectS275S0000000_6, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
