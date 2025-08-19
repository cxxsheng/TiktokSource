package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19860812gV implements C1I27 {
    public final String LIZ;

    @Override // X.C1I27
    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        return this.LIZ;
    }

    public C19860812gV(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.LIZ = permission;
    }

    @Override // X.C1I27
    public boolean LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C443480HKl c443480HKl = C443480HKl.LIZ;
        String str = this.LIZ;
        c443480HKl.getClass();
        return C443480HKl.LIZJ(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    @Override // X.C1I27
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LIZ(android.app.Activity r14) {
        /*
            r13 = this;
            java.lang.String r0 = "context"
            r9 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0HKl r0 = X.C443480HKl.LIZ
            java.lang.String r3 = r13.LIZ
            r0.getClass()
            java.lang.String r0 = "permission"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = X.C443480HKl.LIZJ(r9, r3)
            r2 = 0
            if (r0 != 0) goto L6d
            r4 = 102609(0x190d1, float:1.43786E-40)
            boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
            r0 = 1
            if (r1 != 0) goto L6e
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r2] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
            if (r0 != 0) goto L6e
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)Z"
            r12.<init>(r2, r0)
            r4 = 1923241958(0x72a257e6, float:6.431083E30)
            java.lang.String r1 = java.lang.String.valueOf(r4)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r12.proxyCallerToken = r0
            r12.setHashTokenValue(r4)
            r12.psm = r2
            r6 = 102609(0x190d1, float:1.43786E-40)
            java.lang.String r7 = "android/app/Activity"
            java.lang.String r8 = "shouldShowRequestPermissionRationale"
            java.lang.String r11 = "boolean"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L6a:
            if (r0 != 0) goto L6d
            r2 = 1
        L6d:
            return r2
        L6e:
            boolean r0 = r9.shouldShowRequestPermissionRationale(r3)
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19860812gV.LIZ(android.app.Activity):boolean");
    }

    @Override // X.C1I27
    public final boolean LIZJ(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C443480HKl c443480HKl = C443480HKl.LIZ;
        String permission = this.LIZ;
        c443480HKl.getClass();
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!HeliosOptimize.shouldSkip(102609, context)) {
            Object[] objArr = {permission};
            if (!HeliosOptimize.shouldSkip(102609, context, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-407960568));
                extraInfo.setHashTokenValue(-407960568);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", context, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return context.shouldShowRequestPermissionRationale(permission);
    }
}
