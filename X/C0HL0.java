package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HL0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HL0 {
    @JvmStatic
    public static final void LIZ(File file, StackTraceElement[] stackTraceElementArr) throws IOException {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkExpressionValueIsNotNull(str, "dateformat.format(System.currentTimeMillis())");
        ArrayList arrayList = new ArrayList();
        FileWriter fileWriter = new FileWriter(new File(file, ".stacks"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OOM Time:");
        sb.append(str);
        arrayList.add(StringBuilderCache.release(sb));
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(String.valueOf(stackTraceElement.getLineNumber()));
            sb2.append(" className = ");
            sb2.append(stackTraceElement.getClassName());
            sb2.append(", methodName = ");
            sb2.append(stackTraceElement.getMethodName());
            arrayList.add(StringBuilderCache.release(sb2));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append('\n');
            fileWriter.write(StringBuilderCache.release(sb3));
        }
        fileWriter.close();
    }
}
