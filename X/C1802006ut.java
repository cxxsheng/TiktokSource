package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1802006ut extends C1801906us {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1802006ut(DataCenter dataCenter) {
        super(dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.C1801906us
    public final void LIZ(int i) {
        super.LIZ(i);
        C1460190nza c1460190nza = (C1460190nza) this.LIZ.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
        if (i != 0) {
            if (i == 1) {
                if (c1460190nza == null || !c1460190nza.LJIIJ) {
                    return;
                }
                c1460190nza.LJIIJ = false;
                this.LIZ.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
                return;
            }
            switch (i) {
                case 8:
                    this.LIZ.lambda$put$1("data_commerce_flash_info", new InterfaceC1481580oY5() { // from class: X.06uu
                        @Override // X.InterfaceC1481580oY5
                        public final boolean hasAuth() {
                            return true;
                        }

                        @Override // X.InterfaceC1481580oY5
                        public final boolean isOpen() {
                            return true;
                        }
                    });
                    break;
                case 9:
                    this.LIZ.lambda$put$1("data_commerce_flash_info", null);
                    break;
                case 10:
                    if (c1460190nza != null && (!c1460190nza.LJIIJ)) {
                        c1460190nza.LJIIJ = true;
                        this.LIZ.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
                        break;
                    }
                    break;
                case 11:
                    if (c1460190nza != null && c1460190nza.LJIIJ) {
                        c1460190nza.LJIIJ = false;
                        this.LIZ.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
                        break;
                    }
                    break;
            }
            return;
        }
        if (c1460190nza == null || !(!c1460190nza.LJIIJ)) {
            return;
        }
        c1460190nza.LJIIJ = true;
        this.LIZ.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
    }
}
