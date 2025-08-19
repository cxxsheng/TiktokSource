package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534820pvx extends Param<LaunchMode> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        LaunchMode value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final LaunchMode stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (LaunchMode launchMode : LaunchMode.values()) {
            if (Intrinsics.areEqual(string, launchMode.getValue())) {
                return launchMode;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1534820pvx(ISchemaData data, LaunchMode launchMode) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        initWithData(data, "bdx_launch_mode", launchMode);
    }
}
