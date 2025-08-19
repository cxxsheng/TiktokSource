package com.bytedance.android.live.livepullstream.api.apm;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public class EnterRoomErrorResult {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;

    public int getErrorCode() {
        return this.LIZ;
    }

    public String getLogId() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{error_code=");
        sb.append(this.LIZ);
        sb.append(", error_desc='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", log_id='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setErrorCode(int i) {
        this.LIZ = i;
    }

    public void setErrorDesc(String str) {
        this.LIZIZ = str;
    }

    public void setLogId(String str) {
        this.LIZJ = str;
    }
}
