package androidx.lifecycle;

import X.C0DT3;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PdpViewModelHelper {
    public static Method cachedPutMethod;
    public static final PdpViewModelHelper INSTANCE = new PdpViewModelHelper();
    public static final C0DT3 EmptyViewModel = new ViewModel() { // from class: X.0DT3
    };
    public static boolean canInvokeDirectly = true;

    public final void clearViewModelByKey(ViewModelStore store, String key) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(key, "key");
        if (canInvokeDirectly) {
            try {
                store.put(key, EmptyViewModel);
                return;
            } catch (Exception unused) {
                canInvokeDirectly = false;
            }
        }
        invokeViewModelStorePut(store, key, EmptyViewModel);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057 A[Catch: Exception -> 0x006a, PHI: r0
      0x0057: PHI (r0v3 java.lang.reflect.Method) = (r0v6 java.lang.reflect.Method), (r0v17 java.lang.reflect.Method) binds: [B:18:0x0055, B:6:0x001c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x006a, blocks: (B:2:0x0000, B:5:0x000c, B:19:0x0057, B:20:0x005a, B:7:0x001e, B:10:0x002e, B:8:0x002a, B:12:0x0037, B:14:0x0045, B:21:0x005c, B:23:0x0060), top: B:29:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void invokeViewModelStorePut(androidx.lifecycle.ViewModelStore r11, java.lang.String r12, androidx.lifecycle.ViewModel r13) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            r10 = this;
            java.lang.Class r3 = r11.getClass()     // Catch: java.lang.Exception -> L6a
            java.lang.reflect.Method r0 = androidx.lifecycle.PdpViewModelHelper.cachedPutMethod     // Catch: java.lang.Exception -> L6a
            r5 = 2
            r9 = 0
            r4 = 1
            if (r0 != 0) goto L5c
            r8 = 0
            java.lang.String r2 = "put"
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L1e java.lang.Exception -> L6a
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r9] = r0     // Catch: java.lang.NoSuchMethodException -> L1e java.lang.Exception -> L6a
            java.lang.Class<androidx.lifecycle.ViewModel> r0 = androidx.lifecycle.ViewModel.class
            r1[r4] = r0     // Catch: java.lang.NoSuchMethodException -> L1e java.lang.Exception -> L6a
            java.lang.reflect.Method r0 = r3.getDeclaredMethod(r2, r1)     // Catch: java.lang.NoSuchMethodException -> L1e java.lang.Exception -> L6a
            if (r0 != 0) goto L57
        L1e:
            java.lang.reflect.Method[] r6 = r3.getDeclaredMethods()     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L6a
            int r3 = r6.length     // Catch: java.lang.Exception -> L6a
            r2 = 0
            goto L2c
        L2a:
            int r2 = r2 + 1
        L2c:
            if (r2 >= r3) goto L54
            r7 = r6[r2]     // Catch: java.lang.Exception -> L6a
            java.lang.Class[] r0 = r7.getParameterTypes()     // Catch: java.lang.Exception -> L6a
            int r0 = r0.length     // Catch: java.lang.Exception -> L6a
            if (r0 != r5) goto L2a
            java.lang.Class[] r0 = r7.getParameterTypes()     // Catch: java.lang.Exception -> L6a
            r1 = r0[r9]     // Catch: java.lang.Exception -> L6a
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L2a
            java.lang.Class<androidx.lifecycle.ViewModel> r1 = androidx.lifecycle.ViewModel.class
            java.lang.Class[] r0 = r7.getParameterTypes()     // Catch: java.lang.Exception -> L6a
            r0 = r0[r4]     // Catch: java.lang.Exception -> L6a
            boolean r0 = r1.isAssignableFrom(r0)     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L2a
            r8 = r7
        L54:
            r0 = r8
            if (r0 == 0) goto L5a
        L57:
            r0.setAccessible(r4)     // Catch: java.lang.Exception -> L6a
        L5a:
            androidx.lifecycle.PdpViewModelHelper.cachedPutMethod = r0     // Catch: java.lang.Exception -> L6a
        L5c:
            java.lang.reflect.Method r1 = androidx.lifecycle.PdpViewModelHelper.cachedPutMethod     // Catch: java.lang.Exception -> L6a
            if (r1 == 0) goto L6e
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> L6a
            r0[r9] = r12     // Catch: java.lang.Exception -> L6a
            r0[r4] = r13     // Catch: java.lang.Exception -> L6a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r11, r0)     // Catch: java.lang.Exception -> L6a
            return
        L6a:
            r0 = move-exception
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.PdpViewModelHelper.invokeViewModelStorePut(androidx.lifecycle.ViewModelStore, java.lang.String, androidx.lifecycle.ViewModel):void");
    }
}
