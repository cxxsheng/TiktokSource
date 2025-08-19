package com.bytedance.android.live.ai.impl.recognition.asr.task;

/* loaded from: classes16.dex */
public class RecognizeException extends Exception {
    public int code;

    public int getCode() {
        return this.code;
    }

    public RecognizeException(int i, String str) {
        this(i, str, null);
    }

    public RecognizeException(int i, String str, Throwable th) {
        super(str, th);
        this.code = i;
    }
}
