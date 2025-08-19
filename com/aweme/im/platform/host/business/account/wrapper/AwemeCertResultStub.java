package com.aweme.im.platform.host.business.account.wrapper;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AwemeCertResultStub {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final JSONObject LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AwemeCertResultStub)) {
            return false;
        }
        AwemeCertResultStub awemeCertResultStub = (AwemeCertResultStub) obj;
        return Intrinsics.areEqual(this.LIZ, awemeCertResultStub.LIZ) && this.LIZIZ == awemeCertResultStub.LIZIZ && this.LIZJ == awemeCertResultStub.LIZJ && this.LIZLLL == awemeCertResultStub.LIZLLL && Intrinsics.areEqual(this.LJ, awemeCertResultStub.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        JSONObject jSONObject = this.LJ;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeCertResultStub(ticket=");
        sb.append(this.LIZ);
        sb.append(", certStatus=");
        sb.append(this.LIZIZ);
        sb.append(", manualStatus=");
        sb.append(this.LIZJ);
        sb.append(", ageRange=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAgeRange() {
        return this.LIZLLL;
    }

    public final int getCertStatus() {
        return this.LIZIZ;
    }

    public AwemeCertResultStub() {
        this(null, 0, 0, 0, null);
    }

    public AwemeCertResultStub(String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = jSONObject;
    }
}
