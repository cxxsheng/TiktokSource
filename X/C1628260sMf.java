package X;

import com.bytedance.android.livesdk.revenue.message.RevWrdsSettingItemImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628260sMf<T> {
    public final Class<T> LIZ;
    public final String LIZIZ;
    public InterfaceC1628300sMj<T> LIZJ;
    public final /* synthetic */ AbstractC1628250sMe LIZLLL;

    public final InterfaceC1628300sMj<T> LIZ() {
        InterfaceC1628300sMj<T> interfaceC1628300sMj = this.LIZJ;
        if (interfaceC1628300sMj == null) {
            C1934807bD c1934807bD = this.LIZLLL.LIZ;
            C1936407bT<InterfaceC1628330sMm> key = AbstractC1628250sMe.LIZJ;
            c1934807bD.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = c1934807bD.LIZ.get(key);
            if (obj == null) {
                obj = null;
            }
            Intrinsics.checkNotNull(obj);
            RevWrdsSettingItemImpl revWrdsSettingItemImplLIZ = ((InterfaceC1628330sMm) obj).LIZ(this.LIZ, this.LIZIZ);
            this.LIZJ = revWrdsSettingItemImplLIZ;
            return revWrdsSettingItemImplLIZ;
        }
        return interfaceC1628300sMj;
    }

    public C1628260sMf(AbstractC1628250sMe abstractC1628250sMe, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = abstractC1628250sMe;
        this.LIZ = type;
        this.LIZIZ = "LotteryInfoSyncData";
    }
}
