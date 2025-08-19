package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.SoftInputMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538270q1W extends Param<SoftInputMode> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        SoftInputMode value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    public C1538270q1W(SoftInputMode softInputMode) {
        super(softInputMode);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1538270q1W(ISchemaData data) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        initWithData(data, "soft_input_mode", null);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final SoftInputMode stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (SoftInputMode softInputMode : SoftInputMode.values()) {
            if (Intrinsics.areEqual(string, softInputMode.getValue())) {
                return softInputMode;
            }
        }
        return null;
    }
}
