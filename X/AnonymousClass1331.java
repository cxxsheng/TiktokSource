package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1331, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1331 {
    public final SmartInputData LIZ;
    public SmartOutputData LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1331)) {
            return false;
        }
        AnonymousClass1331 anonymousClass1331 = (AnonymousClass1331) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1331.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1331.LIZIZ);
    }

    public final int hashCode() {
        SmartInputData smartInputData = this.LIZ;
        int iHashCode = (smartInputData != null ? smartInputData.hashCode() : 0) * 31;
        SmartOutputData smartOutputData = this.LIZIZ;
        return iHashCode + (smartOutputData != null ? smartOutputData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchSmartOutputData(output=");
        sb.append(this.LIZIZ);
        sb.append(", input=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1331(SmartInputData smartInputData, SmartOutputData smartOutputData) {
        this.LIZ = smartInputData;
        this.LIZIZ = smartOutputData;
    }
}
