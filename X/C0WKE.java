package X;

import com.bytedance.accountseal.sdk.IProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0WKE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WKE implements IProcessor {
    public final C825670WKk LIZ;

    public C0WKE(C825670WKk bdTuring) {
        Intrinsics.checkNotNullParameter(bdTuring, "bdTuring");
        this.LIZ = bdTuring;
    }

    public static String LIZ(int i, JSONObject jSONObject) {
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (i == 4) {
            int iOptInt3 = Integer.MIN_VALUE;
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("error_code", Integer.MIN_VALUE);
            } else {
                iOptInt = Integer.MIN_VALUE;
            }
            if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ext_data")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("state")) != null) {
                iOptInt2 = jSONObjectOptJSONObject3.optInt("identity_auth_state", Integer.MIN_VALUE);
            } else {
                iOptInt2 = Integer.MIN_VALUE;
                if (jSONObject != null) {
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iOptInt2);
                sb.append('|');
                sb.append(iOptInt3);
                sb.append('|');
                sb.append(iOptInt);
                return StringsKt__StringsJVMKt.replace$default(StringBuilderCache.release(sb), "-2147483648", "", false, 4, (Object) null);
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("ext_data");
            if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject("state")) != null) {
                iOptInt3 = jSONObjectOptJSONObject.optInt("living_detect_state", Integer.MIN_VALUE);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iOptInt2);
            sb2.append('|');
            sb2.append(iOptInt3);
            sb2.append('|');
            sb2.append(iOptInt);
            return StringsKt__StringsJVMKt.replace$default(StringBuilderCache.release(sb2), "-2147483648", "", false, 4, (Object) null);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r11.equals("verify_code") != false) goto L24;
     */
    @Override // com.bytedance.accountseal.sdk.IProcessor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean process(android.app.Activity r10, final java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, final X.C823480WBz r15) {
        /*
            r9 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r5 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L18
            java.lang.String r0 = r15.LIZJ     // Catch: org.json.JSONException -> L18
            r1.<init>(r0)     // Catch: org.json.JSONException -> L18
            goto L25
        L18:
            r4 = move-exception
            java.lang.String r3 = "c.b.acc10.sd.BdTuringProcessor"
            java.lang.String r2 = "pr"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r1 = r5
        L25:
            if (r14 == 0) goto L31
            com.bytedance.accountseal.BdAccountSeal r0 = com.bytedance.accountseal.BdAccountSeal.INSTANCE
            com.bytedance.accountseal.AccountSealConfig r0 = r0.getConfig()
            if (r0 == 0) goto L31
            r0.LIZIZ = r14
        L31:
            int r0 = r11.hashCode()
            java.lang.String r8 = "sms_upstream"
            java.lang.String r7 = "identity"
            java.lang.String r6 = "question"
            r2 = 0
            switch(r0) {
                case -1948761613: goto L55;
                case -1165870106: goto L4e;
                case -135761730: goto L47;
                case 101262849: goto L40;
                default: goto L3f;
            }
        L3f:
            return r2
        L40:
            boolean r0 = r11.equals(r8)
            if (r0 != 0) goto L5d
            return r2
        L47:
            boolean r0 = r11.equals(r7)
            if (r0 != 0) goto L5d
            return r2
        L4e:
            boolean r0 = r11.equals(r6)
            if (r0 != 0) goto L5d
            return r2
        L55:
            java.lang.String r0 = "verify_code"
            boolean r0 = r11.equals(r0)
            if (r0 == 0) goto L3f
        L5d:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "处理验证码 type:"
            r3.append(r0)
            r3.append(r11)
            com.bytedance.memoryx.StringBuilderCache.release(r3)
            kotlin.jvm.internal.Ref$IntRef r4 = new kotlin.jvm.internal.Ref$IntRef
            r4.<init>()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r8)
            r3 = 1
            if (r0 == 0) goto La0
            if (r1 == 0) goto L9e
            java.lang.String r0 = "show_success_toast"
            int r0 = r1.optInt(r0)
            if (r0 != r3) goto L9e
            r0 = 1
        L83:
            r4.element = r3
            X.0WK5 r1 = new X.0WK5
            r1.<init>(r13, r0, r14)
        L8a:
            X.0WKk r0 = r9.LIZ
            com.bytedance.bdturing.BdTuringConfig r0 = r0.LIZ
            if (r0 == 0) goto L93
            r0.setMaskCancel(r2)
        L93:
            X.0WKk r2 = r9.LIZ
            X.0WKF r0 = new X.0WKF
            r0.<init>()
            r2.LJII(r10, r1, r0)
            return r3
        L9e:
            r0 = 0
            goto L83
        La0:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r7)
            if (r0 == 0) goto Lb7
            if (r1 == 0) goto Lae
            java.lang.String r0 = "ticket"
            java.lang.String r5 = r1.optString(r0)
        Lae:
            r0 = 4
            r4.element = r0
            X.0WK2 r1 = new X.0WK2
            r1.<init>(r5, r13)
            goto L8a
        Lb7:
            X.0WK6 r1 = new X.0WK6
            r1.<init>(r14, r12)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r6)
            if (r0 == 0) goto L8a
            r1.LJIIIZ()
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WKE.process(android.app.Activity, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.0WBz):boolean");
    }
}
