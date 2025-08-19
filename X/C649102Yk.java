package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.UserModelConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Yk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C649102Yk {

    @SerializedName("data")
    public final UserModelConfig LIZ;

    @SerializedName("code")
    public final Integer LIZIZ;

    @SerializedName("msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C649102Yk)) {
            return false;
        }
        C649102Yk c649102Yk = (C649102Yk) obj;
        return Intrinsics.areEqual(this.LIZ, c649102Yk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c649102Yk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c649102Yk.LIZJ);
    }

    public final int hashCode() {
        UserModelConfig userModelConfig = this.LIZ;
        int iHashCode = (userModelConfig == null ? 0 : userModelConfig.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserModelConfigResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UserModelConfig LIZ() {
        return this.LIZ;
    }

    public C649102Yk() {
        this(null, null, null);
    }

    public C649102Yk(UserModelConfig userModelConfig, Integer num, String str) {
        this.LIZ = userModelConfig;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
