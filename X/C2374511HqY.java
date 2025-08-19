package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.1HqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374511HqY extends AbstractC2372851Hns {
    public static final String[] a = {"static-put", "static-get", "instance-put", "instance-get", "invoke-static", "invoke-instance", "invoke-constructor", "invoke-direct", "invoke-interface"};

    @Override // X.AbstractC2372861Hnt
    public final String LJ() {
        return "method handle";
    }

    @Override // X.InterfaceC2372871Hnu
    public final C2372761Hnj getType() {
        return C2372761Hnj.s;
    }

    public final String toString() {
        StringBuilderCache.get().append("method-handle{");
        toHuman();
        throw null;
    }

    @Override // X.InterfaceC2372911Hny
    public final String toHuman() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a[0]);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        throw null;
    }

    @Override // X.AbstractC2372861Hnt
    public final int LIZLLL(AbstractC2372861Hnt abstractC2372861Hnt) {
        abstractC2372861Hnt.getClass();
        throw null;
    }
}
