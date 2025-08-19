package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.025Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C025Y {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
        for (StackTraceElement it : stackTrace) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String className = it.getClassName();
            if (className != null && className.length() != 0) {
                String className2 = it.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className2, "it.className");
                if (!StringsKt__StringsJVMKt.startsWith$default(className2, "com.bytedance.timonbase.pipeline.TimonPipeline", false, 2, null)) {
                    String className3 = it.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className3, "it.className");
                    if (!StringsKt__StringsJVMKt.startsWith$default(className3, "com.bytedance.timon_monitor_impl.basicpipline", false, 2, null)) {
                        String className4 = it.getClassName();
                        Intrinsics.checkExpressionValueIsNotNull(className4, "it.className");
                        if (!StringsKt__StringsJVMKt.startsWith$default(className4, "com.bytedance.timon_monitor_impl.TimonPipelineActionInvoker", false, 2, null)) {
                            String className5 = it.getClassName();
                            Intrinsics.checkExpressionValueIsNotNull(className5, "it.className");
                            if (!StringsKt__StringsJVMKt.startsWith$default(className5, "com.bytedance.timon_monitor_impl.TimonActionInvoker", false, 2, null)) {
                                String className6 = it.getClassName();
                                Intrinsics.checkExpressionValueIsNotNull(className6, "it.className");
                                if (!StringsKt__StringsJVMKt.startsWith$default(className6, "com.bytedance.helios.sdk.ActionInvoker", false, 2, null)) {
                                    String className7 = it.getClassName();
                                    Intrinsics.checkExpressionValueIsNotNull(className7, "it.className");
                                    if (!StringsKt__StringsJVMKt.startsWith$default(className7, "com.bytedance.helios.statichook", false, 2, null)) {
                                        arrayList.add(it);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(th.getClass().getName());
        sb.append(": ");
        sb.append(message);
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
