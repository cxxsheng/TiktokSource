package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444680HPb {
    public static final String LIZIZ(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        String stackTraceString = Log.getStackTraceString(exc);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(this)");
        return stackTraceString;
    }

    public static final String LIZJ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        StringBuffer buffer = stringWriter.getBuffer();
        Intrinsics.checkNotNullExpressionValue(buffer, "stringWriter.buffer");
        String string = buffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }

    public static final String LIZ(int i, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        try {
            String strLIZJ = LIZJ(th);
            int i2 = 0;
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{"\n"}, false, 0, 6, (Object) null);
            if (i <= 0) {
                return strLIZJ;
            }
            int i3 = 0;
            String strRelease = "";
            for (Object obj : listSplit$default) {
                i2++;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) obj;
                if (i > i3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(str);
                    sb.append('\n');
                    strRelease = StringBuilderCache.release(sb);
                }
                i3 = i2;
            }
            return strRelease;
        } catch (Throwable unused) {
            return "";
        }
    }
}
