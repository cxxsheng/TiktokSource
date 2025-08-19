package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pe0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1523690pe0 extends AbstractC1524090pee {
    public final Map<String, Object> LIZ = new LinkedHashMap();

    public String toString() {
        return MapsKt__MapsKt.toMap(this.LIZ).toString();
    }

    @Override // X.AbstractC1524090pee
    public final Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((LinkedHashMap) this.LIZ).get(key);
    }

    @Override // X.AbstractC1524090pee
    public boolean LJFF(Object value, String key) {
        Object intOrNull;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            if (value instanceof String) {
                if (Intrinsics.areEqual(value, "bool_true")) {
                    intOrNull = Boolean.TRUE;
                } else if (Intrinsics.areEqual(value, "bool_false")) {
                    intOrNull = Boolean.FALSE;
                } else {
                    if (StringsKt__StringsJVMKt.startsWith$default((String) value, "int_", false, 2, null)) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsJVMKt.replace$default((String) value, "int_", "", false, 4, (Object) null));
                    }
                    intOrNull = value;
                }
                if (intOrNull == null) {
                    return true;
                }
            } else {
                intOrNull = value;
            }
            this.LIZ.put(key, intOrNull);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.BaseRewritePayload", "ttmSetValue", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("got error: ");
            sb.append(e);
            sb.append(", k=");
            sb.append(key);
            sb.append(", v=");
            sb.append(value);
            C1524950pg2.LIZIZ("ttmSetValue", StringBuilderCache.release(sb), null, 12);
            return true;
        }
    }
}
