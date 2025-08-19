package X;

import com.bytedance.ttnet.TTNetInit;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0qqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570030qqk implements InterfaceC1570100qqr {
    public final Integer LIZ;

    @Override // X.InterfaceC1570100qqr
    public final int LIZIZ() {
        return 11;
    }

    @Override // X.InterfaceC1570100qqr
    public final Object LIZ() {
        int iIntValue;
        int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
        Integer num = this.LIZ;
        boolean z = false;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        if (effectiveConnectionType >= iIntValue) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public C1570030qqk(Integer num) {
        this.LIZ = num;
    }
}
