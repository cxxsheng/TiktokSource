package com.byted.cast.linkcommon.cybergarage.upnp.device;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes41.dex */
public class InvalidDescriptionException extends Exception {
    public InvalidDescriptionException() {
    }

    public InvalidDescriptionException(String str) {
        super(str);
    }

    public InvalidDescriptionException(Exception exc) {
        super(exc.getMessage());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InvalidDescriptionException(String str, File file) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" (");
        sb.append(file.toString());
        sb.append(")");
        super(StringBuilderCache.release(sb));
    }
}
