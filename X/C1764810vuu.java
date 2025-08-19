package X;

import com.ss.android.ugc.aweme.property.PropertyStore;
import com.ss.android.vesdk.VEConfigCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764810vuu implements InterfaceC1783460wOz {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ VEConfigCenter.ValuePkt LIZIZ;

    @Override // X.InterfaceC1783460wOz
    public final void supportPersist() {
    }

    @Override // X.InterfaceC1783460wOz
    public final String key() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1783460wOz
    public final Object defValue() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public final String toString() {
        return defValue().toString();
    }

    @Override // X.InterfaceC1783460wOz
    public final PropertyStore.PropertyType type() {
        VEConfigCenter.DataType dataType = this.LIZIZ.getDataType();
        if (dataType != null) {
            int i = C1764670vug.LIZ[dataType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return PropertyStore.PropertyType.String;
                            }
                        } else {
                            return PropertyStore.PropertyType.Integer;
                        }
                    } else {
                        return PropertyStore.PropertyType.Float;
                    }
                } else {
                    return PropertyStore.PropertyType.Boolean;
                }
            } else {
                return PropertyStore.PropertyType.Long;
            }
        }
        return PropertyStore.PropertyType.String;
    }

    public C1764810vuu(String str, VEConfigCenter.ValuePkt valuePkt) {
        this.LIZ = str;
        this.LIZIZ = valuePkt;
    }
}
