package X;

import com.bytedance.android.live.livepkaudience.seat.PkSeatAnimationView;
import com.bytedance.android.live.livepkaudience.seat.SeatAnimTaskState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CN6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN6 {
    public final Map<String, PkSeatAnimationView> LIZ = new LinkedHashMap();

    public final void LIZ(C0CO7 event) {
        SeatAnimTaskState taskState;
        C316910CNq c316910CNq;
        Intrinsics.checkNotNullParameter(event, "event");
        PkSeatAnimationView pkSeatAnimationView = (PkSeatAnimationView) ((LinkedHashMap) this.LIZ).get(event.LIZ.LIZ.getIdString());
        if (pkSeatAnimationView != null && (taskState = pkSeatAnimationView.getTaskState()) != null && taskState != SeatAnimTaskState.LINK_SUC_ANIM && taskState != SeatAnimTaskState.GUEST_BATTLE_ANIM) {
            PkSeatAnimationView pkSeatAnimationView2 = (PkSeatAnimationView) ((LinkedHashMap) this.LIZ).get(event.LIZ.LIZ.getIdString());
            if (pkSeatAnimationView2 != null && (c316910CNq = pkSeatAnimationView2.a) != null) {
                c316910CNq.LIZIZ.LIZ(event);
            }
        }
    }
}
