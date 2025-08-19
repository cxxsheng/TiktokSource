package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.StatusFontMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0px6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1535530px6 extends Param<StatusFontMode> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        StatusFontMode value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    public C1535530px6(StatusFontMode statusFontMode) {
        super(statusFontMode);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final StatusFontMode stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        StatusFontMode.Companion.getClass();
        return C1535550px8.LIZ(string);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.StatusFontMode, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final StatusFontMode objectToValue(Object value) {
        Integer num;
        Intrinsics.checkNotNullParameter(value, "value");
        if ((value instanceof Integer) && (num = (Integer) value) != null) {
            String string = String.valueOf(num.intValue());
            Intrinsics.checkNotNullParameter(string, "string");
            StatusFontMode.Companion.getClass();
            StatusFontMode statusFontModeLIZ = C1535550px8.LIZ(string);
            if (statusFontModeLIZ != null) {
                return statusFontModeLIZ;
            }
        }
        return super.objectToValue(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1535530px6(ISchemaData data, String key, StatusFontMode statusFontMode) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, statusFontMode);
    }
}
