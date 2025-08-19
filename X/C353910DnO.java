package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DnO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353910DnO implements InterfaceC345601Fr {
    public final C353740Dn7 LIZ;

    public C353910DnO(C353740Dn7 tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.LIZ = tracker;
    }

    @Override // X.InterfaceC345601Fr
    public void updateCommonParams(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C353740Dn7 c353740Dn7 = this.LIZ;
        c353740Dn7.getClass();
        c353740Dn7.LJ.LIZ(params);
    }

    @Override // X.InterfaceC345601Fr
    public void tracker(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LIZ(eventName, params);
    }
}
