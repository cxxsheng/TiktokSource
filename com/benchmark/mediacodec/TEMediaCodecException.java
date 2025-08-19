package com.benchmark.mediacodec;

/* loaded from: classes30.dex */
public class TEMediaCodecException extends Exception {
    public TEMediaCodecException(Exception exc) {
        super(exc.getCause());
    }
}
