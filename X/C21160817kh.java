package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21160817kh implements C07VH, InterfaceC921790ZzC {
    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        C20878116gC.LIZ(C21175317n2.class, C21175317n2.a);
    }

    @Override // X.InterfaceC921790ZzC
    public final void LJIIIZ(String eventName, Map<String, String> eventProperties) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventProperties, "eventProperties");
        C21175317n2.a.getClass();
        C21175317n2.LIZ(eventName, eventProperties);
    }
}
