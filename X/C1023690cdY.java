package X;

import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023690cdY implements InterfaceC773060UEb {
    public final FamiliarFeed LIZ;

    public final Aweme LIZ() {
        return this.LIZ.getAweme();
    }

    public final String LIZIZ() {
        return this.LIZ.getRequestId();
    }

    public final RoomFeedCellStruct LIZJ() {
        return this.LIZ.getRoomStruct();
    }

    public final int LIZLLL() {
        return this.LIZ.getSource();
    }

    public C1023690cdY(FamiliarFeed familiarFeed) {
        Intrinsics.checkNotNullParameter(familiarFeed, "familiarFeed");
        this.LIZ = familiarFeed;
    }
}
