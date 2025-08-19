package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1801906us {
    public final DataCenter LIZ;

    public C1801906us(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
    }

    public void LIZ(int i) {
        if (i != 10) {
            if (i == 11) {
                this.LIZ.lambda$put$1("data_has_commerce_shopping_list", Boolean.FALSE);
                return;
            }
            return;
        }
        this.LIZ.lambda$put$1("data_has_commerce_shopping_list", Boolean.TRUE);
    }
}
