package X;

import com.ss.android.ugc.aweme.commerce.sdk.weaknet.ECWeakNetOptAbility;

/* renamed from: X.0NED, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NED implements InterfaceC589320MxD {
    @Override // X.InterfaceC589320MxD
    public final int E() {
        return 2;
    }

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 10;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        return true;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        ECWeakNetOptAbility.INSTANCE.tryOpenECWeakNetOpt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }
}
