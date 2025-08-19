package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186000grL {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1186000grL)) {
            return false;
        }
        C1186000grL c1186000grL = (C1186000grL) obj;
        return Intrinsics.areEqual(this.LIZ, c1186000grL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1186000grL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1186000grL.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOperationHandleExtra(query=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", selectWordsSchema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1186000grL(String query, String str) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.LIZ = query;
        this.LIZIZ = "ai_chat_click_select_words";
        this.LIZJ = str;
    }
}
