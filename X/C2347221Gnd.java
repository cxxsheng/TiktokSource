package X;

import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartState;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;

/* renamed from: X.1Gnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347221Gnd {
    public static final RoomCartIcons LIZLLL;
    public final RoomCartState LIZ;
    public final RoomCartState LIZIZ;
    public final RoomCartIcons LIZJ = LIZLLL;

    static {
        RoomCartIcons roomCartIcons;
        new C0OXY();
        C2347211Gnc roomCartSetting = EComABUtils.getRoomCartSetting();
        if (roomCartSetting != null) {
            roomCartIcons = roomCartSetting.LIZLLL;
        } else {
            roomCartIcons = null;
        }
        LIZLLL = roomCartIcons;
    }

    public C2347221Gnd(RoomCartState roomCartState, RoomCartState roomCartState2) {
        this.LIZ = roomCartState;
        this.LIZIZ = roomCartState2;
    }
}
