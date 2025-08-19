package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614770s0u extends AbstractC1614710s0o {
    public final boolean LIZ;
    public final BannerInRoomCollection.BannerInfo LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614770s0u)) {
            return false;
        }
        C1614770s0u c1614770s0u = (C1614770s0u) obj;
        return this.LIZ == c1614770s0u.LIZ && Intrinsics.areEqual(this.LIZIZ, c1614770s0u.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1614770s0u.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        BannerInRoomCollection.BannerInfo bannerInfo = this.LIZIZ;
        int iHashCode = (i + (bannerInfo == null ? 0 : bannerInfo.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchBannerDataViewState(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", msg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614770s0u(boolean z, BannerInRoomCollection.BannerInfo bannerInfo, String str) {
        this.LIZ = z;
        this.LIZIZ = bannerInfo;
        this.LIZJ = str;
    }
}
