package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527030pjO extends Param<Float> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Float value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Float, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Float objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Float)) {
            return super.objectToValue(value);
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Float stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            return Float.valueOf(Float.parseFloat(string));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.flo33", "strtva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1527030pjO(ISchemaData data, String key, Float f) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, f);
    }
}
