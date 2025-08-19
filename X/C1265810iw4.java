package X;

/* renamed from: X.0iw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265810iw4 {
    public static final char[] LIZIZ = {'(', 'N', 'a', 't', 'i', 'v', 'e', ' ', 'M', 'e', 't', 'h', 'o', 'd', ')'};
    public static final char[] LIZJ = {'(', 'U', 'n', 'k', 'n', 'o', 'w', 'n', ' ', 'S', 'o', 'u', 'r', 'c', 'e', ')'};
    public static final char[] LIZLLL = {'(', 'U', 'n', 'k', 'n', 'o', 'w', 'n', ' ', 'S', 'o', 'u', 'r', 'c', 'e', ':'};
    public final C1265760ivz LIZ;

    public C1265810iw4(C1265760ivz c1265760ivz) {
        this.LIZ = c1265760ivz;
    }

    public final void LIZ(char c) {
        this.LIZ.LIZ(c);
    }

    public final void LIZJ(char[] cArr) {
        if (cArr.length != 0) {
            this.LIZ.LIZ.LJ(cArr);
        }
    }

    public final void LIZIZ(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        int lineNumber = stackTraceElement.getLineNumber();
        boolean zIsNativeMethod = stackTraceElement.isNativeMethod();
        if (className.length() != 0) {
            this.LIZ.LIZLLL(className);
        }
        this.LIZ.LIZ('.');
        if (methodName.length() != 0) {
            this.LIZ.LIZLLL(methodName);
        }
        if (zIsNativeMethod) {
            LIZJ(LIZIZ);
            return;
        }
        if (fileName != null) {
            if (stackTraceElement.getLineNumber() >= 0) {
                this.LIZ.LIZ('(');
                if (fileName.length() != 0) {
                    this.LIZ.LIZLLL(fileName);
                }
                this.LIZ.LIZ(':');
                this.LIZ.LIZIZ(lineNumber);
                LIZ(')');
                return;
            }
            this.LIZ.LIZ('(');
            if (fileName.length() != 0) {
                this.LIZ.LIZLLL(fileName);
            }
            LIZ(')');
            return;
        }
        if (lineNumber >= 0) {
            LIZJ(LIZLLL);
            this.LIZ.LIZIZ(lineNumber);
            LIZ(')');
            return;
        }
        LIZJ(LIZJ);
    }
}
