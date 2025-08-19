package X;

import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1614570s0a extends AbstractC1614710s0o {
    public final BannerInRoomCollection.BannerInfo LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1614570s0a) {
            return CheckNpe.checkEqual(((C1614570s0a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActivityBannerViewState$LoadMessageBannerState:%s,%s", LIZ());
    }

    public C1614570s0a(BannerInRoomCollection.BannerInfo bannerInfo, int i) {
        Intrinsics.checkNotNullParameter(bannerInfo, "bannerInfo");
        this.LIZ = bannerInfo;
        this.LIZIZ = i;
    }
}
