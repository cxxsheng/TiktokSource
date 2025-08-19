package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Eii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C376490Eii {

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void checkError() {
        if (this.statusCode == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api failed, ");
        sb.append(this.statusCode);
        sb.append(", ");
        sb.append(this.statusMsg);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }
}
