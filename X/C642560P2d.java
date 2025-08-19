package X;

import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642560P2d {
    public final String LIZ;
    public final EventCategory LIZIZ;
    public final C0P5A LIZJ;
    public final Function1<C0P2L, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C642560P2d)) {
            return false;
        }
        C642560P2d c642560P2d = (C642560P2d) obj;
        return Intrinsics.areEqual(this.LIZ, c642560P2d.LIZ) && this.LIZIZ == c642560P2d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c642560P2d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c642560P2d.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0P5A c0p5a = this.LIZJ;
        return ((iHashCode + (c0p5a == null ? 0 : c0p5a.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventListener(subscriptionId=");
        sb.append(this.LIZ);
        sb.append(", eventCategory=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C642560P2d(String subscriptionId, EventCategory eventCategory, C0P5A c0p5a, Function1<? super C0P2L, Unit> callback) {
        Intrinsics.checkNotNullParameter(subscriptionId, "subscriptionId");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = subscriptionId;
        this.LIZIZ = eventCategory;
        this.LIZJ = c0p5a;
        this.LIZLLL = callback;
    }
}
