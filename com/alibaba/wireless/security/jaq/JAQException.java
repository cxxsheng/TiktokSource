package com.alibaba.wireless.security.jaq;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class JAQException extends Exception {
    public int a;

    public JAQException(int i) {
        this.a = i;
    }

    public JAQException(String str, int i) {
        super(str);
        this.a = i;
    }

    public JAQException(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }

    public JAQException(Throwable th, int i) {
        super(th);
        this.a = i;
    }

    public int getErrorCode() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode = ");
        sb.append(getErrorCode());
        printStream.println(StringBuilderCache.release(sb));
        super.printStackTrace(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorCode = ");
        sb.append(getErrorCode());
        printWriter.println(StringBuilderCache.release(sb));
        super.printStackTrace(printWriter);
    }

    public void setErrorCode(int i) {
        this.a = i;
    }
}
