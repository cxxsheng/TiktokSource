package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14TH, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14TH {
    public volatile int LIZ;
    public volatile int LIZIZ;
    public volatile String LIZJ;
    public volatile int LIZLLL;
    public volatile C14TG LJ;
    public volatile C14TF LJFF;

    public C14TH() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14TH)) {
            return false;
        }
        C14TH c14th = (C14TH) obj;
        return this.LIZ == c14th.LIZ && this.LIZIZ == c14th.LIZIZ && Intrinsics.areEqual(this.LIZJ, c14th.LIZJ) && this.LIZLLL == c14th.LIZLLL && Intrinsics.areEqual(this.LJ, c14th.LJ) && Intrinsics.areEqual(this.LJFF, c14th.LJFF);
    }

    public final int hashCode() {
        return (((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ == null ? 0 : this.LJ.hashCode())) * 31) + (this.LJFF != null ? this.LJFF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImActiveStateResult(imActiveState=");
        sb.append(this.LIZ);
        sb.append(", imPageState=");
        sb.append(this.LIZIZ);
        sb.append(", pageScene=");
        sb.append(this.LIZJ);
        sb.append(", imDataState=");
        sb.append(this.LIZLLL);
        sb.append(", receiveMsgState=");
        sb.append(this.LJ);
        sb.append(", netState=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C14TH(int i) {
        this.LIZ = 0;
        this.LIZIZ = 0;
        this.LIZJ = "";
        this.LIZLLL = 0;
        this.LJ = null;
        this.LJFF = null;
    }
}
