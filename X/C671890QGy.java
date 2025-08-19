package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671890QGy {
    public final C0QHI LIZ;
    public final GiftMetaInfo LIZIZ;
    public final C671870QGw LIZJ;
    public final C671830QGs LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671890QGy)) {
            return false;
        }
        C671890QGy c671890QGy = (C671890QGy) obj;
        return Intrinsics.areEqual(this.LIZ, c671890QGy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c671890QGy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c671890QGy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c671890QGy.LIZLLL);
    }

    public final int hashCode() {
        C0QHI c0qhi = this.LIZ;
        int iHashCode = (((c0qhi == null ? 0 : c0qhi.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        C671870QGw c671870QGw = this.LIZJ;
        return ((iHashCode + (c671870QGw != null ? c671870QGw.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RevenueDataWrapper(revenueService=");
        sb.append(this.LIZ);
        sb.append(", giftInfo=");
        sb.append(this.LIZIZ);
        sb.append(", mp4Info=");
        sb.append(this.LIZJ);
        sb.append(", positionInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C671890QGy(C0QHI c0qhi, GiftMetaInfo giftInfo, C671870QGw c671870QGw, C671830QGs positionInfo) {
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        this.LIZ = c0qhi;
        this.LIZIZ = giftInfo;
        this.LIZJ = c671870QGw;
        this.LIZLLL = positionInfo;
    }
}
