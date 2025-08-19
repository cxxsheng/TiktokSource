package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204030hKQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1204030hKQ)) {
            return false;
        }
        C1204030hKQ c1204030hKQ = (C1204030hKQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1204030hKQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1204030hKQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1204030hKQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1204030hKQ.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCopilotTextData(deepThinkGeneration=");
        sb.append(this.LIZ);
        sb.append(", deepThinkGenerationFinish=");
        sb.append(this.LIZIZ);
        sb.append(", generation=");
        sb.append(this.LIZJ);
        sb.append(", generationFinish=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1204030hKQ() {
        this(null, null, null, null);
    }

    public C1204030hKQ(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
