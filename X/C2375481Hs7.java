package X;

import bytedance.jvm.time.temporal.ChronoField;
import bytedance.jvm.time.temporal.ChronoUnit;

/* renamed from: X.1Hs7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final /* synthetic */ class C2375481Hs7 implements InterfaceC2375531HsC {
    public final /* synthetic */ int a;

    public /* synthetic */ C2375481Hs7(int i) {
        this.a = i;
    }

    @Override // X.InterfaceC2375531HsC
    public final InterfaceC2375371Hrw adjustInto(InterfaceC2375371Hrw interfaceC2375371Hrw) {
        int i;
        int i2 = this.a;
        int i3 = interfaceC2375371Hrw.get(ChronoField.DAY_OF_WEEK);
        if (i3 != i2) {
            int i4 = i3 - i2;
            if (i4 >= 0) {
                i = 7 - i4;
            } else {
                i = -i4;
            }
            return interfaceC2375371Hrw.plus(i, ChronoUnit.DAYS);
        }
        return interfaceC2375371Hrw;
    }
}
