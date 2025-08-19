package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21446918pk {
    public final long LIZ;
    public final C21446718pi LIZIZ;
    public final C21447418pp LIZJ;
    public final InterfaceC21446318pe LIZLLL;
    public final C21447018pl LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21446918pk)) {
            return false;
        }
        C21446918pk c21446918pk = (C21446918pk) obj;
        return this.LIZ == c21446918pk.LIZ && Intrinsics.areEqual(this.LIZIZ, c21446918pk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21446918pk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21446918pk.LIZLLL) && Intrinsics.areEqual(this.LJ, c21446918pk.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        C21446718pi c21446718pi = this.LIZIZ;
        int iHashCode = (i + (c21446718pi == null ? 0 : c21446718pi.hashCode())) * 31;
        C21447418pp c21447418pp = this.LIZJ;
        int iHashCode2 = (iHashCode + (c21447418pp == null ? 0 : c21447418pp.hashCode())) * 31;
        InterfaceC21446318pe interfaceC21446318pe = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (interfaceC21446318pe == null ? 0 : interfaceC21446318pe.hashCode())) * 31;
        C21447018pl c21447018pl = this.LJ;
        return iHashCode3 + (c21447018pl != null ? c21447018pl.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskUnit(taskId=");
        sb.append(this.LIZ);
        sb.append(", uploadResult=");
        sb.append(this.LIZIZ);
        sb.append(", concurrentUploadByFile=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", progerss=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21446918pk(long j, C21446718pi c21446718pi, C21447418pp c21447418pp, InterfaceC21446318pe interfaceC21446318pe, C21447018pl c21447018pl) {
        this.LIZ = j;
        this.LIZIZ = c21446718pi;
        this.LIZJ = c21447418pp;
        this.LIZLLL = interfaceC21446318pe;
        this.LJ = c21447018pl;
    }
}
