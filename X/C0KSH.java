package X;

import android.app.Fragment;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend", imports = {}))
/* renamed from: X.0KSH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KSH extends Fragment {
    public C0JYF a;
    public final Map<Integer, View> b = new LinkedHashMap();

    @Override // android.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.b).clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r12, java.lang.String[] r13, int[] r14) {
        /*
            r11 = this;
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "grantResults"
            r2 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r4 = 102612(0x190d4, float:1.4379E-40)
            r7 = r11
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7)
            r3 = 1
            r1 = 0
            if (r0 != 0) goto L75
            r0 = 3
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r12)
            r8[r1] = r0
            r8[r3] = r13
            r0 = 2
            r8[r0] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r7, r8)
            if (r0 != 0) goto L75
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r10.<init>(r1, r0)
            r0 = 21118820(0x1423f64, float:3.5677653E-38)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r5 = "android/app/Fragment"
            java.lang.String r6 = "onRequestPermissionsResult"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L75
        L52:
            X.0JYF r8 = r7.a
            if (r8 == 0) goto L8c
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            int r7 = r13.length
            r6 = 0
            r3 = 0
        L5e:
            if (r6 >= r7) goto L79
            r5 = r13[r6]
            int r4 = r3 + 1
            if (r3 < 0) goto L71
            int r0 = r2.length
            if (r3 >= r0) goto L71
            r3 = r2[r3]
            r0 = -1
            if (r3 != r0) goto L71
            r9.add(r5)
        L71:
            int r6 = r6 + 1
            r3 = r4
            goto L5e
        L75:
            super.onRequestPermissionsResult(r12, r13, r2)
            goto L52
        L79:
            boolean r0 = r9.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L8d
            java.lang.String[] r0 = new java.lang.String[r1]
            java.lang.Object[] r0 = r9.toArray(r0)
            java.lang.String[] r0 = (java.lang.String[]) r0
            r8.LIZ(r0)
        L8c:
            return
        L8d:
            r8.onAllGranted()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0KSH.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
