package com.bytedance.android.live.ai.impl.recognition.nlp.task;

/* loaded from: classes16.dex */
public class NlpRecognizeException extends Exception {
    public int code;

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public NlpRecognizeException(int i, String str) {
        this(i, str, null);
    }

    public NlpRecognizeException(int i, String str, Throwable th) {
        super(str, th);
        this.code = i;
    }
}
