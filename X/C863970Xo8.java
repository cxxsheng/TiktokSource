package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.AvatarSize;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.LiveStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xo8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863970Xo8 {
    public final C863980Xo9 LIZ;
    public final LiveStatus LIZIZ;
    public final boolean LIZJ;
    public final AvatarSize LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C863970Xo8() {
        this(null, null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C863970Xo8)) {
            return false;
        }
        C863970Xo8 c863970Xo8 = (C863970Xo8) obj;
        return Intrinsics.areEqual(this.LIZ, c863970Xo8.LIZ) && this.LIZIZ == c863970Xo8.LIZIZ && this.LIZJ == c863970Xo8.LIZJ && this.LIZLLL == c863970Xo8.LIZLLL && Intrinsics.areEqual(this.LJ, c863970Xo8.LJ) && Intrinsics.areEqual(this.LJFF, c863970Xo8.LJFF);
    }

    public final int hashCode() {
        C863980Xo9 c863980Xo9 = this.LIZ;
        int iHashCode = (c863980Xo9 == null ? 0 : c863980Xo9.hashCode()) * 31;
        LiveStatus liveStatus = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (liveStatus == null ? 0 : liveStatus.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarStyle(markConfig=");
        sb.append(this.LIZ);
        sb.append(", liveStatus=");
        sb.append(this.LIZIZ);
        sb.append(", showTopic=");
        sb.append(this.LIZJ);
        sb.append(", avatarSize=");
        sb.append(this.LIZLLL);
        sb.append(", animationStartColor=");
        sb.append(this.LJ);
        sb.append(", animationEndColor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C863970Xo8(C863980Xo9 c863980Xo9, LiveStatus liveStatus, AvatarSize avatarSize, String str, String str2, int i) {
        c863980Xo9 = (i & 1) != 0 ? null : c863980Xo9;
        liveStatus = (i & 2) != 0 ? null : liveStatus;
        avatarSize = (i & 8) != 0 ? AvatarSize.SIZE_40 : avatarSize;
        str = (i & 16) != 0 ? null : str;
        str2 = (i & 32) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(avatarSize, "avatarSize");
        this.LIZ = c863980Xo9;
        this.LIZIZ = liveStatus;
        this.LIZJ = false;
        this.LIZLLL = avatarSize;
        this.LJ = str;
        this.LJFF = str2;
    }
}
