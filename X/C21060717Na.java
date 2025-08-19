package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060717Na implements C07VH {
    public final C17QT a;
    public final InterfaceC1642330sjM b;
    public final C17NW c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (this.c.JK0()) {
            map.put("function_type", "ktv");
        }
    }

    public final void LIZIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("live_type", C0C7G.LIZ(this.b.getRoom().getStreamType()));
    }

    public final void LIZJ(Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (this.b.isAnchor()) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
    }

    public C21060717Na(C17QT voteRepository, InterfaceC1642330sjM roomDataService, C17NW ktvRoomService) {
        Intrinsics.checkNotNullParameter(voteRepository, "voteRepository");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(ktvRoomService, "ktvRoomService");
        this.a = voteRepository;
        this.b = roomDataService;
        this.c = ktvRoomService;
    }
}
