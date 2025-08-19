package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCustomBusinessParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GLF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GLF {
    public final String LIZ;
    public final AICreationLoraCustomBusinessParams LIZIZ;

    public C0GLF() {
        this((String) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GLF)) {
            return false;
        }
        C0GLF c0glf = (C0GLF) obj;
        return Intrinsics.areEqual(this.LIZ, c0glf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0glf.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams = this.LIZIZ;
        return iHashCode + (aICreationLoraCustomBusinessParams != null ? aICreationLoraCustomBusinessParams.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCLoraCreatePortraitJumperBizData(aiRoleEnterMethod=");
        sb.append(this.LIZ);
        sb.append(", aiLoraCustomParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0GLF(String str, int i) {
        this((i & 1) != 0 ? null : str, (AICreationLoraCustomBusinessParams) null);
    }

    public C0GLF(String str, AICreationLoraCustomBusinessParams aICreationLoraCustomBusinessParams) {
        this.LIZ = str;
        this.LIZIZ = aICreationLoraCustomBusinessParams;
    }
}
