package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pLr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512440pLr extends Param<Long> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Long value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    public C1512440pLr(Long l) {
        super(l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Long, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Long objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Long)) {
            return super.objectToValue(value);
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Long stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            return Long.valueOf(Long.parseLong(string));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.lon39", "strtva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1512440pLr(ISchemaData data, String key, Long l) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, l);
    }
}
