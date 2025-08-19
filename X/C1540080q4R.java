package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540080q4R extends Param<PopupType> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        PopupType value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final /* bridge */ /* synthetic */ PopupType stringToValue(String str) {
        return LIZ(str);
    }

    public static PopupType LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (PopupType popupType : PopupType.values()) {
            if (Intrinsics.areEqual(string, popupType.getValue()) || Intrinsics.areEqual(string, popupType.getAliasValue())) {
                return popupType;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.PopupType, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final PopupType objectToValue(Object value) {
        Integer num;
        PopupType popupTypeLIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Integer) || (num = (Integer) value) == null || (popupTypeLIZ = LIZ(String.valueOf(num.intValue()))) == null) {
            return super.objectToValue(value);
        }
        return popupTypeLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540080q4R(ISchemaData data, String key, PopupType popupType) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, popupType);
    }
}
