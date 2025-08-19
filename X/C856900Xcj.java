package X;

import android.content.Context;
import android.os.Process;
import com.bytedance.oscar.logger.LLog;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856900Xcj {
    public final void LIZ(String str, String str2, Object... objArr) {
        String packageName;
        if (objArr.length != 0) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), "java.lang.String.format(format, *args)");
        }
        LLog lLog = LLog.LJIIIZ;
        StringBuilder sb = new StringBuilder();
        lLog.getClass();
        sb.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
        sb.append(' ');
        sb.append(Process.myPid());
        sb.append('-');
        sb.append(Process.myTid());
        sb.append('/');
        Context context = LLog.LIZIZ;
        if (context != null) {
            packageName = context.getPackageName();
        } else {
            packageName = null;
        }
        sb.append(packageName);
        sb.append(" E/");
        sb.append(str);
        sb.append(": ");
        sb.append(str2);
        sb.append('\n');
        LLog.LJIIIZ(sb.toString());
    }
}
