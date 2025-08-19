package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.DefaultPushType;
import com.ss.android.ugc.aweme.im.PushType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737150vCI {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final PushType LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1737150vCI)) {
            return false;
        }
        C1737150vCI c1737150vCI = (C1737150vCI) obj;
        return Intrinsics.areEqual(this.LIZ, c1737150vCI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1737150vCI.LIZIZ) && this.LIZJ == c1737150vCI.LIZJ && this.LIZLLL == c1737150vCI.LIZLLL && Intrinsics.areEqual(this.LJ, c1737150vCI.LJ) && Intrinsics.areEqual(this.LJFF, c1737150vCI.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushParamsStub(gdLabel=");
        sb.append(this.LIZ);
        sb.append(", originUri=");
        sb.append(this.LIZIZ);
        sb.append(", isFromPush=");
        sb.append(this.LIZJ);
        sb.append(", isFromMultiAccountPush=");
        sb.append(this.LIZLLL);
        sb.append(", pushType=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1737150vCI() {
        this(null, null, false, false, DefaultPushType.INSTANCE, null);
    }

    public C1737150vCI(String str, String str2, boolean z, boolean z2, PushType pushType, String str3) {
        Intrinsics.checkNotNullParameter(pushType, "pushType");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = pushType;
        this.LJFF = str3;
    }
}
