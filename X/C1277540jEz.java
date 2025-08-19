package X;

import com.bytedance.mt.protector.impl.EqualsProtectorUtils;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;

/* renamed from: X.0jEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277540jEz {
    public static String LIZ(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        th.printStackTrace(new PrintStream(byteArrayOutputStream));
        return byteArrayOutputStream.toString();
    }

    public static Throwable LIZIZ(Class cls, Throwable th) {
        if (th.getStackTrace() != null && th.getStackTrace().length != 0) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null && !EqualsProtectorUtils.equals(stackTraceElement.getClassName(), cls.getName())) {
                    arrayList.add(stackTraceElement);
                }
            }
            th.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
        }
        return th;
    }
}
