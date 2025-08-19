package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707750uQs {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Float LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public C1707750uQs() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1707750uQs)) {
            return false;
        }
        C1707750uQs c1707750uQs = (C1707750uQs) obj;
        return Intrinsics.areEqual(this.LIZ, c1707750uQs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1707750uQs.LIZIZ) && this.LIZJ == c1707750uQs.LIZJ && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1707750uQs.LIZLLL) && this.LJ == c1707750uQs.LJ && Intrinsics.areEqual(this.LJFF, c1707750uQs.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Float f = this.LIZLLL;
        return ((((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatSayHiData(query=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(", showQuery=");
        sb.append(this.LIZJ);
        sb.append(", truncationIndex=");
        sb.append(this.LIZLLL);
        sb.append(", isFromSkill=");
        sb.append(this.LJ);
        sb.append(", skillMessageMethod=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1707750uQs(int i) {
        this("", "", true, null, false, "");
    }

    public C1707750uQs(String query, String response, boolean z, Float f, boolean z2, String skillMessageMethod) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(skillMessageMethod, "skillMessageMethod");
        this.LIZ = query;
        this.LIZIZ = response;
        this.LIZJ = z;
        this.LIZLLL = f;
        this.LJ = z2;
        this.LJFF = skillMessageMethod;
    }
}
