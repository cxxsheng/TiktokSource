package X;

import com.bytedance.android.livesdk.revenue.interactivity.PublicScreenMessageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638890sdo implements InterfaceC1638900sdp, C07VH {
    public final InterfaceC1487320ohL a;
    public final InterfaceC1638400sd1 b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1638890sdo(InterfaceC1487320ohL roomService, InterfaceC1638400sd1 interactivityRoomService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(interactivityRoomService, "interactivityRoomService");
        this.a = roomService;
        this.b = interactivityRoomService;
    }

    @Override // X.InterfaceC1638900sdp
    public final void qe(PublicScreenMessageType type, String content, Integer num, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        this.b.qe(type, content, num, z, z2, z3);
    }
}
