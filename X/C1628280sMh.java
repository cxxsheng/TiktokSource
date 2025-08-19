package X;

import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.revenue.message.RevWrdsSettingItemImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628280sMh extends C1580640r7r {
    public final AbstractC1628250sMe c;

    public C1628280sMh(AbstractC1628250sMe original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.c = original;
        C1934807bD c1934807bD = original.LIZ;
        C1936407bT<InterfaceC1628330sMm> key = AbstractC1628250sMe.LIZJ;
        InterfaceC1628330sMm interfaceC1628330sMm = new InterfaceC1628330sMm(this) { // from class: X.0sMi
            public final C1628280sMh LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "adapter");
                this.LIZ = this;
            }

            @Override // X.InterfaceC1628330sMm
            public final RevWrdsSettingItemImpl LIZ(Class type, String key2) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(key2, "key");
                WRDSSettingItem wRDSSettingItemZk1 = this.LIZ.Zk1(type, key2);
                Intrinsics.checkNotNullParameter(wRDSSettingItemZk1, "<this>");
                return new RevWrdsSettingItemImpl(wRDSSettingItemZk1);
            }
        };
        c1934807bD.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        c1934807bD.LIZ.put(key, interfaceC1628330sMm);
    }
}
