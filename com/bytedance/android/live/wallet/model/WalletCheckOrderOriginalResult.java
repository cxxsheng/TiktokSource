package com.bytedance.android.live.wallet.model;

import X.C0A4X;
import X.C1428080n9n;
import X.C1430760nE7;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public class WalletCheckOrderOriginalResult extends C1430760nE7<C1428080n9n, C0A4X> {
    public Exception exception;
    public String orderId;
    public String payChannel;
    public int retry;

    public Exception getException() {
        return this.exception;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getPayChannel() {
        return this.payChannel;
    }

    public int getRetry() {
        return this.retry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1428080n9n getData() {
        return (C1428080n9n) this.data;
    }

    public C0A4X getExtra() {
        return (C0A4X) this.extra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getStatus() {
        T t2 = this.data;
        if (t2 == 0) {
            return 0;
        }
        return ((C1428080n9n) t2).LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WalletCheckOrderOriginalResult{data=");
        sb.append(this.data);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", retry=");
        sb.append(this.retry);
        sb.append(", orderId='");
        sb.append(this.orderId);
        sb.append('\'');
        sb.append(", exception=");
        sb.append(this.exception);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setData(C1428080n9n c1428080n9n) {
        this.data = c1428080n9n;
    }

    public WalletCheckOrderOriginalResult setException(Exception exc) {
        this.exception = exc;
        return this;
    }

    public void setExtra(C0A4X c0a4x) {
        this.extra = c0a4x;
    }

    public WalletCheckOrderOriginalResult setOrderId(String str) {
        this.orderId = str;
        return this;
    }

    public void setPayChannel(String str) {
        this.payChannel = str;
    }

    public WalletCheckOrderOriginalResult setRetry(int i) {
        this.retry = i;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, X.0n9n] */
    public WalletCheckOrderOriginalResult setStatus(int i) {
        if (this.data == 0) {
            this.data = new C1428080n9n();
        }
        ((C1428080n9n) this.data).LIZ = i;
        return this;
    }
}
