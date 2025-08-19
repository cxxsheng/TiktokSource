package X;

import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.ActivityTopBannerViewIntent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614880s15 extends ActivityTopBannerViewIntent {
    public final IInRoomBannerMessage LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1614880s15) && Intrinsics.areEqual(this.LIZ, ((C1614880s15) obj).LIZ);
    }

    public final int hashCode() {
        IInRoomBannerMessage iInRoomBannerMessage = this.LIZ;
        if (iInRoomBannerMessage == null) {
            return 0;
        }
        return iInRoomBannerMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerMessageEventViewIntent(bannerMessage=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1614880s15(IInRoomBannerMessage iInRoomBannerMessage) {
        this.LIZ = iInRoomBannerMessage;
    }
}
