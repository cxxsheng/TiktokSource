package com.bytedance.android.gamecp.base.network.exception;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes35.dex */
public class NetworkErrorException extends IOException {
    public String message;
    public int statusCode;

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Override // java.lang.Throwable
    public String toString() {
        String string = super.toString();
        if (string != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append("NetworkErrorException{statusCode=");
            sb.append(this.statusCode);
            sb.append(", message='");
            sb.append(this.message);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        return string;
    }

    public NetworkErrorException(int i, String str) {
        this.statusCode = i;
        this.message = str;
    }

    public NetworkErrorException(int i, String str, String str2, Throwable th) {
        super(str2, th);
        this.statusCode = i;
        this.message = str;
    }
}
