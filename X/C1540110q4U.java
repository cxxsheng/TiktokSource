package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540110q4U extends Param<NavBtnType> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        NavBtnType value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final /* bridge */ /* synthetic */ NavBtnType stringToValue(String str) {
        return LIZ(str);
    }

    public static NavBtnType LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (NavBtnType navBtnType : NavBtnType.values()) {
            if (Intrinsics.areEqual(string, navBtnType.getValue()) || Intrinsics.areEqual(string, navBtnType.getAliasValue())) {
                return navBtnType;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.NavBtnType, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final NavBtnType objectToValue(Object value) {
        Integer num;
        NavBtnType navBtnTypeLIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Integer) || (num = (Integer) value) == null || (navBtnTypeLIZ = LIZ(String.valueOf(num.intValue()))) == null) {
            return super.objectToValue(value);
        }
        return navBtnTypeLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540110q4U(ISchemaData data, NavBtnType navBtnType) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        initWithData(data, "nav_btn_type", navBtnType);
    }
}
