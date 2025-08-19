package X;

import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "User AbsNearbyC2Component")
/* renamed from: X.0big, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988430big implements InterfaceC982040bYN {
    public final ConcurrentHashSet<InterfaceC989020bjd> a;
    public boolean b;
    public boolean c;

    @Override // X.InterfaceC982040bYN
    public final void bB0(InterfaceC989020bjd c2LifeComponent) {
        Intrinsics.checkNotNullParameter(c2LifeComponent, "c2LifeComponent");
        this.a.add(c2LifeComponent);
    }

    public C988430big(C990460blx c2LifecycleOwner) {
        Intrinsics.checkNotNullParameter(c2LifecycleOwner, "c2LifecycleOwner");
        this.a = new ConcurrentHashSet<>();
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(InterfaceC982040bYN.class, this, c2LifecycleOwner);
        this.b = true;
        this.c = true;
    }
}
