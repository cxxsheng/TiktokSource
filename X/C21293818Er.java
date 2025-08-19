package X;

import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import java.util.HashMap;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21293818Er {
    public final HashMap<Integer, PriorityQueue<GameStickerInfo>> LIZ;

    public C21293818Er(String roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = new HashMap<>();
    }
}
