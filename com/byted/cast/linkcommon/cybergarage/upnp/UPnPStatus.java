package com.byted.cast.linkcommon.cybergarage.upnp;

import com.byted.cast.linkcommon.cybergarage.http.HTTPStatus;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public class UPnPStatus {
    public int code;
    public String description = "";

    public int getCode() {
        return this.code;
    }

    public String getDescription() {
        return this.description;
    }

    public UPnPStatus() {
        setCode(0);
        setDescription("");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPnPStatus{code='");
        sb.append(this.code);
        sb.append('\'');
        sb.append(", description='");
        sb.append(this.description);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public static final String code2String(int i) {
        if (i != 412) {
            if (i != 501) {
                switch (i) {
                    case 401:
                        return "Invalid Action";
                    case 402:
                        return "Invalid Args";
                    case 403:
                        return "Out of Sync";
                    case 404:
                        return "Invalid Var";
                    default:
                        return HTTPStatus.code2String(i);
                }
            }
            return "Action Failed";
        }
        return "Precondition Failed";
    }

    public UPnPStatus(int i, String str) {
        setCode(i);
        setDescription(str);
    }
}
