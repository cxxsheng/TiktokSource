package X;

import com.bytedance.android.livesdk.revenue.pushstream.RevLiveStreamImpl;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487350ohO extends AbstractC1487160oh5<C0C3I> {
    public final WeakHashMap<InterfaceC639450Ovs, InterfaceC20946216rB> b;

    public final InterfaceC20946216rB LJIIJ() {
        InterfaceC639450Ovs interfaceC639450OvsGuestLiveStream = ((C0C3I) this.a).guestLiveStream();
        if (interfaceC639450OvsGuestLiveStream == null) {
            return null;
        }
        InterfaceC20946216rB interfaceC20946216rB = this.b.get(interfaceC639450OvsGuestLiveStream);
        if (interfaceC20946216rB != null) {
            return interfaceC20946216rB;
        }
        RevLiveStreamImpl revLiveStreamImpl = new RevLiveStreamImpl(interfaceC639450OvsGuestLiveStream);
        this.b.put(interfaceC639450OvsGuestLiveStream, revLiveStreamImpl);
        return revLiveStreamImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1487350ohO(C0C3I instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.b = new WeakHashMap<>();
    }
}
