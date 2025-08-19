package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210138174z extends AbstractC1487160oh5<AnonymousClass1752> {
    public final void LJIIJ() {
        ((AnonymousClass1752) this.a).Q9();
    }

    public final boolean LJIIJJI() {
        return ((AnonymousClass1752) this.a).isRtcEngineOn();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210138174z(AnonymousClass1752 instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    public final void LJIILIIL(AnonymousClass1753 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((AnonymousClass1752) this.a).Cf(new AnonymousClass1751(callback));
    }
}
