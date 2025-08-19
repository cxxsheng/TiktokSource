package X;

import com.bytedance.ies.bullet.schema.param.GravityType;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539980q4H extends Param<GravityType> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        GravityType value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final GravityType stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (GravityType gravityType : GravityType.values()) {
            if (Intrinsics.areEqual(string, gravityType.getValue())) {
                return gravityType;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1539980q4H(ISchemaData data, GravityType gravityType) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        initWithData(data, "gravity", gravityType);
    }
}
