package X;

import com.bytedance.locallife.live.message.LiveLocalLifeMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2340251GcO extends C12IT {
    public final String g;
    public final String h;

    public void LJIILIIL(LiveLocalLifeMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final String businessType() {
        return "LiveLocalLife";
    }

    public AbstractC2340251GcO(String roomId, String uniqueKey) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.g = roomId;
        this.h = uniqueKey;
    }
}
