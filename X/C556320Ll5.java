package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.following.reminder.bean.UpdateSettingDataType;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ll5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556320Ll5 {
    public final User LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final UpdateSettingDataType LIZLLL;
    public final C05GQ LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C556320Ll5)) {
            return false;
        }
        C556320Ll5 c556320Ll5 = (C556320Ll5) obj;
        return Intrinsics.areEqual(this.LIZ, c556320Ll5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c556320Ll5.LIZIZ) && this.LIZJ == c556320Ll5.LIZJ && this.LIZLLL == c556320Ll5.LIZLLL && Intrinsics.areEqual(this.LJ, c556320Ll5.LJ) && this.LJFF == c556320Ll5.LJFF;
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        C05GQ c05gq = this.LJ;
        return ((iHashCode2 + (c05gq != null ? c05gq.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateSettingDataBean(user=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", openAll=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", clickListener=");
        sb.append(this.LJ);
        sb.append(", isLive=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C556320Ll5(User user, String str, boolean z, UpdateSettingDataType updateSettingDataType, C05GQ c05gq) {
        this(user, str, z, updateSettingDataType, c05gq, false);
    }

    public C556320Ll5(User user, String str, boolean z, UpdateSettingDataType type, C05GQ c05gq, boolean z2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = user;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = type;
        this.LJ = c05gq;
        this.LJFF = z2;
    }
}
