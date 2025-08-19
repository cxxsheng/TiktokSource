package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.base.BaseBannerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s1C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614950s1C extends ActivityTopBannerViewIntent {
    public final BaseBannerWidget.BannerPosition LIZ;
    public final BannerInRoomCollection.BannerInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1614950s1C)) {
            return false;
        }
        C1614950s1C c1614950s1C = (C1614950s1C) obj;
        return this.LIZ == c1614950s1C.LIZ && Intrinsics.areEqual(this.LIZIZ, c1614950s1C.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        BannerInRoomCollection.BannerInfo bannerInfo = this.LIZIZ;
        return iHashCode + (bannerInfo == null ? 0 : bannerInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBannerListViewIntent(source=");
        sb.append(this.LIZ);
        sb.append(", bannerInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614950s1C(BaseBannerWidget.BannerPosition source, BannerInRoomCollection.BannerInfo bannerInfo) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = bannerInfo;
    }
}
