package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20961316tc {
    public final long LIZ;
    public final long LIZIZ;
    public final int LJ;
    public final String LJFF;
    public final int LIZJ = 7;
    public final int LIZLLL = 1;
    public final String LJI = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20961316tc)) {
            return false;
        }
        C20961316tc c20961316tc = (C20961316tc) obj;
        return this.LIZ == c20961316tc.LIZ && this.LIZIZ == c20961316tc.LIZIZ && this.LIZJ == c20961316tc.LIZJ && this.LIZLLL == c20961316tc.LIZLLL && this.LJ == c20961316tc.LJ && Intrinsics.areEqual(this.LJFF, c20961316tc.LJFF) && Intrinsics.areEqual(this.LJI, c20961316tc.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return ((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneParams(channelId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", fromScene=");
        sb.append(this.LIZJ);
        sb.append(", toScene=");
        sb.append(this.LIZLLL);
        sb.append(", toPlayMode=");
        sb.append(this.LJ);
        sb.append(", battleConfigSetting=");
        sb.append(this.LJFF);
        sb.append(", gameAppId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20961316tc(long j, long j2, int i, String str) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LJ = i;
        this.LJFF = str;
    }
}
