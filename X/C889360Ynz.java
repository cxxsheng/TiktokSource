package X;

import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ynz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889360Ynz {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final InterfaceC537170KvI LJI;
    public final CompletionBlock<InterfaceC889340Ynx> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C889360Ynz)) {
            return false;
        }
        C889360Ynz c889360Ynz = (C889360Ynz) obj;
        return Intrinsics.areEqual(this.LIZ, c889360Ynz.LIZ) && this.LIZIZ == c889360Ynz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c889360Ynz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c889360Ynz.LIZLLL) && Intrinsics.areEqual(this.LJ, c889360Ynz.LJ) && Intrinsics.areEqual(this.LJFF, c889360Ynz.LJFF) && Intrinsics.areEqual(this.LJI, c889360Ynz.LJI) && Intrinsics.areEqual(this.LJII, c889360Ynz.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        JSONObject jSONObject = this.LJFF;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        InterfaceC537170KvI interfaceC537170KvI = this.LJI;
        int iHashCode3 = (iHashCode2 + (interfaceC537170KvI == null ? 0 : interfaceC537170KvI.hashCode())) * 31;
        CompletionBlock<InterfaceC889340Ynx> completionBlock = this.LJII;
        return iHashCode3 + (completionBlock != null ? completionBlock.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCardStatusChangeEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", awemeIndex=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(", action=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", iReturn=");
        sb.append(this.LJI);
        sb.append(", callback=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C889360Ynz(String awemeId, int i, String sessionId, String action, String source, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<InterfaceC889340Ynx> completionBlock) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = awemeId;
        this.LIZIZ = i;
        this.LIZJ = sessionId;
        this.LIZLLL = action;
        this.LJ = source;
        this.LJFF = jSONObject;
        this.LJI = interfaceC537170KvI;
        this.LJII = completionBlock;
    }
}
