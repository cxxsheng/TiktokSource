package com.alipay.android.phone.mrpc.core;

/* loaded from: classes3.dex */
public class HttpException extends Exception {
    public static final long serialVersionUID = -6320569206365033676L;
    public int mCode;
    public String mMsg;

    public HttpException(Integer num, String str) {
        StringBuilder sb = new StringBuilder("Http Transport error");
        if (num != null) {
            sb.append("[");
            sb.append(num);
            sb.append("]");
        }
        sb.append(" : ");
        if (str != null) {
            sb.append(str);
        }
        super(sb.toString());
        this.mCode = num.intValue();
        this.mMsg = str;
    }

    public HttpException(String str) {
        super(str);
        this.mCode = 0;
        this.mMsg = str;
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMsg() {
        return this.mMsg;
    }
}
