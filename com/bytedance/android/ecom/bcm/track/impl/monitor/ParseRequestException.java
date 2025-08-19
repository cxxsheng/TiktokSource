package com.bytedance.android.ecom.bcm.track.impl.monitor;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public final class ParseRequestException extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    public ParseRequestException(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot parse request from ");
        sb.append(str2);
        sb.append(", content-type=");
        sb.append(str);
        super(StringBuilderCache.release(sb));
    }
}
