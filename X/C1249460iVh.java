package X;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0iVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249460iVh {
    public final StackTraceElement[] LIZ;

    public C1249460iVh(StackTraceElement[] stackTraceElementArr) {
        this.LIZ = stackTraceElementArr;
    }

    public static List<String> LIZ(C1249460iVh[] c1249460iVhArr) {
        StackTraceElement[] stackTraceElementArr;
        String string;
        ArrayList arrayList = new ArrayList();
        if (c1249460iVhArr != null && c1249460iVhArr.length > 0) {
            for (C1249460iVh c1249460iVh : c1249460iVhArr) {
                if (c1249460iVh != null && (stackTraceElementArr = c1249460iVh.LIZ) != null && stackTraceElementArr.length > 0) {
                    if (stackTraceElementArr.length <= 0) {
                        string = "";
                    } else {
                        StringBuilder sb = new StringBuilder(stackTraceElementArr.length * 30);
                        for (int i = 0; i < stackTraceElementArr.length && i <= 40; i++) {
                            if (i == 0) {
                                "getThreadStackTrace".equals(stackTraceElementArr[0].getMethodName());
                            } else if (i == 1) {
                                if ("getStackTrace".equals(stackTraceElementArr[1].getMethodName())) {
                                }
                            } else if (i > 3) {
                                sb.append("\tat ");
                                sb.append(stackTraceElementArr[i].getClassName());
                                sb.append(".");
                                sb.append(stackTraceElementArr[i].getMethodName());
                                sb.append("(");
                                sb.append(stackTraceElementArr[i].getFileName());
                                sb.append(Constants.COLON_SEPARATOR);
                                sb.append(stackTraceElementArr[i].getLineNumber());
                                sb.append(")\n");
                            }
                        }
                        string = sb.toString();
                    }
                    arrayList.add(string);
                }
            }
        }
        return arrayList;
    }
}
