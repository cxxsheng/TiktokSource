package X;

import android.content.ContentProviderOperation;
import android.content.ContentValues;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C636202Tl {
    public static final Field LIZ;
    public static final Map<String, ? extends Object> LIZIZ = MapsKt__MapsKt.emptyMap();
    public static final Set<? extends Map.Entry<String, ? extends Object>> LIZJ = SetsKt__SetsKt.emptySet();

    static {
        try {
            Field declaredField = ContentProviderOperation.class.getDeclaredField("mValues");
            LIZ = declaredField;
            if (declaredField == null) {
                Intrinsics.throwNpe();
            }
            declaredField.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.com.ut.ContentValuesParser", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZ(ContentValues contentValues, boolean z) {
        Iterable<Map.Entry> iterableValueSet;
        if (contentValues != null) {
            try {
                iterableValueSet = contentValues.valueSet();
                if (iterableValueSet == null) {
                    iterableValueSet = LIZJ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.hel2.com.ut.ContentValuesParser", "getValues", "java/lang/Exception", ProfileManager.VERSION);
                iterableValueSet = LIZJ;
            }
            StringBuilder sb = new StringBuilder("{");
            for (Map.Entry entry : iterableValueSet) {
                sb.append((String) entry.getKey());
                sb.append("=");
                if (z) {
                    sb.append("*");
                } else {
                    sb.append(entry.getValue());
                }
                sb.append(", ");
            }
            sb.append("}");
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            return string;
        }
        return "{}";
    }
}
