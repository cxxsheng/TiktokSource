package com.alibaba.wireless.security.open;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes41.dex */
public class SecException extends Exception {
    public int a;

    public SecException(int i) {
        this.a = i;
    }

    public SecException(String str, int i) {
        super(str);
        this.a = i;
    }

    public SecException(String str, Throwable th, int i) {
        super(str, th);
        this.a = i;
    }

    public SecException(Throwable th, int i) {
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
