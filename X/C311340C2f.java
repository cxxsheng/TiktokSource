package X;

import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311340C2f {
    public boolean LIZ;
    public AvatarGender LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public boolean LJ;
    public long LJFF;

    public C311340C2f() {
        this(false, null, null, 63);
    }

    public final boolean LIZIZ() {
        String str = this.LIZLLL;
        if (str == null || str.length() == 0 || Intrinsics.areEqual("{}", this.LIZLLL)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("defaultAvatar:");
        sb.append(this.LIZ);
        sb.append(", gender=");
        sb.append(this.LIZIZ);
        sb.append(", audited=");
        sb.append(this.LJ);
        sb.append(" auditOk=");
        sb.append(this.LIZJ);
        sb.append(",avatarData=");
        sb.append(this.LIZLLL);
        sb.append(", auditId=");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C311340C2f other) {
        Intrinsics.checkNotNullParameter(other, "other");
        this.LIZ = other.LIZ;
        this.LIZJ = other.LIZJ;
        this.LIZLLL = other.LIZLLL;
        this.LJ = other.LJ;
        this.LIZIZ = other.LIZIZ;
        this.LJFF = other.LJFF;
    }

    public C311340C2f(boolean z, AvatarGender gender, String str, int i) {
        z = (i & 1) != 0 ? true : z;
        gender = (i & 2) != 0 ? AvatarGender.Male : gender;
        str = (i & 8) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.LIZ = z;
        this.LIZIZ = gender;
        this.LIZJ = false;
        this.LIZLLL = str;
        this.LJ = false;
        this.LJFF = 0L;
    }
}
