package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.025Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025Z {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:8:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r9, java.lang.Throwable r10) {
        /*
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Class r0 = r10.getClass()
            java.lang.String r0 = r0.getName()
            r8.append(r0)
            java.lang.String r0 = ": "
            r8.append(r0)
            r8.append(r9)
            r9 = 10
            r8.append(r9)
            java.lang.StackTraceElement[] r7 = r10.getStackTrace()
            java.lang.String r0 = "throwable.stackTrace"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0)
            int r6 = r7.length
            r5 = 0
            r4 = 0
        L2a:
            if (r4 >= r6) goto L5e
            r10 = r7[r4]
            java.lang.String r3 = "com.bytedance.helios.binder"
            int r0 = r3.length()
            if (r0 == 0) goto L4c
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r10, r0)
            java.lang.String r2 = r10.getClassName()
            java.lang.String r0 = "it.className"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r3, r5, r1, r0)
            if (r0 != 0) goto L5b
        L4c:
            java.lang.String r0 = "at "
            r8.append(r0)
            java.lang.String r0 = r10.toString()
            r8.append(r0)
            r8.append(r9)
        L5b:
            int r4 = r4 + 1
            goto L2a
        L5e:
            java.lang.String r1 = r8.toString()
            java.lang.String r0 = "sb.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C025Z.LIZIZ(java.lang.String, java.lang.Throwable):java.lang.String");
    }

    public static String LIZ(String str, Throwable th) {
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
        for (StackTraceElement it : stackTrace) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String className = it.getClassName();
            if (className != null && className.length() != 0) {
                String className2 = it.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className2, "it.className");
                if (!StringsKt__StringsJVMKt.startsWith$default(className2, "com.bytedance.helios.sdk.ActionInvoker", false, 2, null)) {
                    String className3 = it.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className3, "it.className");
                    if (!StringsKt__StringsJVMKt.startsWith$default(className3, "com.bytedance.timonbase.pipeline.TimonPipeline", false, 2, null)) {
                        arrayList.add(it);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(th.getClass().getName());
        sb.append(": ");
        sb.append(str);
        sb.append('\n');
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            StackTraceElement stackTraceElement = (StackTraceElement) it2.next();
            sb.append("at ");
            sb.append(stackTraceElement.toString());
            sb.append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }
}
