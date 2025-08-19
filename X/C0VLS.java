package X;

import com.ss.android.ugc.aweme.account.bean.KevaDelegate;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0VLS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VLS {
    public static final C0VLS LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final KevaDelegate LIZJ;
    public static final KevaDelegate LIZLLL;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C0VLS.class, "lastSubmissionDay", "getLastSubmissionDay()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C0VLS.class, "todaySubmissionTimes", "getTodaySubmissionTimes()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C0VLS();
        LIZJ = new KevaDelegate("account_one_key_login_phone_number_submission", "last_submission_day", 0);
        LIZLLL = new KevaDelegate("account_one_key_login_phone_number_submission", "current_submission_times", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZ(com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean r13) {
        /*
            java.lang.String r0 = "phone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "login_suggest_method"
            java.lang.String r0 = "one_click"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r7 = 0
            r2[r7] = r0
            java.lang.String r1 = "carrier_one_click_is_show"
            java.lang.String r0 = "1"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r12 = 1
            r2[r12] = r0
            java.util.HashMap r5 = kotlin.collections.MapsKt.hashMapOf(r2)
            X.0VLS r0 = X.C0VLS.LIZ
            r0.getClass()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.account.business.settings.AccountPhoneNumberSubmissionFrequencySettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            long r0 = java.lang.System.currentTimeMillis()
            int r1 = com.ss.android.ugc.aweme.utils.DateUtils.LIZIZ(r0)
            com.ss.android.ugc.aweme.account.bean.KevaDelegate r6 = X.C0VLS.LIZJ
            kotlin.reflect.KProperty<java.lang.Object>[] r11 = X.C0VLS.LIZIZ
            r0 = r11[r7]
            java.lang.Object r0 = r6.LIZIZ(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 <= r0) goto L58
            com.ss.android.ugc.aweme.account.bean.KevaDelegate r2 = X.C0VLS.LIZLLL
            r1 = r11[r12]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r2.LIZJ(r1, r0)
        L58:
            com.ss.android.ugc.aweme.account.bean.KevaDelegate r4 = X.C0VLS.LIZLLL
            r0 = r11[r12]
            java.lang.Object r0 = r4.LIZIZ(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 >= r3) goto Lee
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = r13.getMobile()
            java.lang.String r0 = "getMobile(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = "^\\d{3}\\*\\*\\*\\*\\d{4}$"
            r1.<init>(r0)
            boolean r0 = r1.matches(r8)
            if (r0 == 0) goto Lb6
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 3
            java.lang.String r0 = r8.substring(r7, r0)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r3.append(r0)
            int r0 = r8.length()
            int r1 = r0 + (-4)
            int r0 = r8.length()
            java.lang.String r0 = r8.substring(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r3.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            java.lang.String r1 = X.C813590Vp4.LIZ(r1)
            if (r1 != 0) goto Lb8
        Lb6:
            java.lang.String r1 = ""
        Lb8:
            java.lang.String r0 = "fonoblend"
            r5.put(r0, r1)
            java.lang.String r1 = "fonoblend_ts"
            java.lang.String r0 = java.lang.String.valueOf(r9)
            r5.put(r1, r0)
            long r0 = java.lang.System.currentTimeMillis()
            int r0 = com.ss.android.ugc.aweme.utils.DateUtils.LIZIZ(r0)
            r1 = r11[r7]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LIZJ(r1, r0)
            r0 = r11[r12]
            java.lang.Object r0 = r4.LIZIZ(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            r1 = r11[r12]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.LIZJ(r1, r0)
        Lee:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VLS.LIZ(com.ss.android.ugc.aweme.account.bean.OneLoginPhoneBean):java.util.HashMap");
    }
}
