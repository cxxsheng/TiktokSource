package com.android.dex.util;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes49.dex */
public class ExceptionWithContext extends RuntimeException {
    public StringBuffer context;

    public String getContext() {
        return this.context.toString();
    }

    public ExceptionWithContext(Throwable th) {
        this(null, th);
    }

    public ExceptionWithContext(String str) {
        this(str, null);
    }

    public void printContext(PrintWriter printWriter) {
        printWriter.println(getMessage());
        printWriter.print(this.context);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        printStream.println(this.context);
    }

    public void addContext(String str) {
        if (str != null) {
            this.context.append(str);
            if (!str.endsWith("\n")) {
                this.context.append('\n');
                return;
            }
            return;
        }
        throw new NullPointerException("str == null");
    }

    public void printContext(PrintStream printStream) {
        printStream.println(getMessage());
        printStream.print(this.context);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        printWriter.println(this.context);
    }

    public static ExceptionWithContext withContext(Throwable th, String str) {
        ExceptionWithContext exceptionWithContext;
        if (th instanceof ExceptionWithContext) {
            exceptionWithContext = (ExceptionWithContext) th;
        } else {
            exceptionWithContext = new ExceptionWithContext(th);
        }
        exceptionWithContext.addContext(str);
        return exceptionWithContext;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExceptionWithContext(String str, Throwable th) {
        if (str == null) {
            if (th != null) {
                str = th.getMessage();
            } else {
                str = null;
            }
        }
        super(str, th);
        if (th instanceof ExceptionWithContext) {
            String string = ((ExceptionWithContext) th).context.toString();
            StringBuffer stringBuffer = new StringBuffer(string.length() + CameraPositionSearchWaitTime.DEFAULT);
            this.context = stringBuffer;
            stringBuffer.append(string);
            return;
        }
        this.context = new StringBuffer(CameraPositionSearchWaitTime.DEFAULT);
    }
}
