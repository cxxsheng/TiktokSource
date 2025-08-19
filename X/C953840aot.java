package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.HonorWallElement;
import com.bytedance.android.live.base.model.user.ProfileFansClub;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953840aot {
    public static final /* synthetic */ int LJI = 0;
    public final int LIZ;
    public final boolean LIZIZ;
    public final ProfileFansClub LIZJ;
    public final String LIZLLL;
    public final IImageModel LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953840aot)) {
            return false;
        }
        C953840aot c953840aot = (C953840aot) obj;
        return this.LIZ == c953840aot.LIZ && this.LIZIZ == c953840aot.LIZIZ && Intrinsics.areEqual(this.LIZJ, c953840aot.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953840aot.LIZLLL) && Intrinsics.areEqual(this.LJ, c953840aot.LJ) && this.LJFF == c953840aot.LJFF;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        ProfileFansClub profileFansClub = this.LIZJ;
        int iHashCode = (i + (profileFansClub == null ? 0 : profileFansClub.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel = this.LJ;
        return ((iHashCode2 + (iImageModel != null ? iImageModel.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansClubData(type=");
        sb.append(this.LIZ);
        sb.append(", showFansCount=");
        sb.append(this.LIZIZ);
        sb.append(", fansClubInfo=");
        sb.append(this.LIZJ);
        sb.append(", clubName=");
        sb.append(this.LIZLLL);
        sb.append(", fansClubIcon=");
        sb.append(this.LJ);
        sb.append(", isSubscriber=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C953840aot() {
        this(HonorWallElement.TYPE_UNKNOWN, false, null, null, null, false);
    }

    public C953840aot(int i, boolean z, ProfileFansClub profileFansClub, String str, IImageModel iImageModel, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = profileFansClub;
        this.LIZLLL = str;
        this.LJ = iImageModel;
        this.LJFF = z2;
    }
}
