package com.bytedance.accountseal.sdk;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ProcessResult {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final ProcessResult copy(int i, String str, String str2, String vType) {
        Intrinsics.checkNotNullParameter(vType, "vType");
        return new ProcessResult(i, str, str2, vType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessResult)) {
            return false;
        }
        ProcessResult processResult = (ProcessResult) obj;
        return this.LIZ == processResult.LIZ && Intrinsics.areEqual(this.LIZIZ, processResult.LIZIZ) && Intrinsics.areEqual(this.LIZJ, processResult.LIZJ) && Intrinsics.areEqual(this.LIZLLL, processResult.LIZLLL);
    }

    public int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessResult(code=");
        sb.append(this.LIZ);
        sb.append(", token=");
        sb.append(this.LIZIZ);
        sb.append(", mobile=");
        sb.append(this.LIZJ);
        sb.append(", vType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.LIZ;
    }

    public final String getMobile() {
        return this.LIZJ;
    }

    public final String getToken() {
        return this.LIZIZ;
    }

    public final String getVType() {
        return this.LIZLLL;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", this.LIZ);
        jSONObject.put("token", this.LIZIZ);
        jSONObject.put("mobile", this.LIZJ);
        jSONObject.put("verify_type", this.LIZLLL);
        return jSONObject;
    }

    public ProcessResult(int i, String str, String str2, String vType) {
        Intrinsics.checkNotNullParameter(vType, "vType");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = vType;
    }
}
