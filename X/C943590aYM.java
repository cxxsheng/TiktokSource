package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParam;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.framework.SchemaParams;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943590aYM {
    public static final Bundle LIZ(SchemaParams schemaParams) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(schemaParams, "<this>");
        Bundle bundle = new Bundle();
        Field[] fields = schemaParams.getClass().getFields();
        Intrinsics.checkNotNull(fields);
        for (Field field : fields) {
            SchemaParam schemaParam = (SchemaParam) field.getAnnotation(SchemaParam.class);
            if (schemaParam != null) {
                String strKey = schemaParam.key();
                Object obj = field.get(schemaParams);
                if (obj instanceof Boolean) {
                    bundle.putBoolean(strKey, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    bundle.putInt(strKey, ((Number) obj).intValue());
                } else if (obj instanceof Long) {
                    bundle.putLong(strKey, ((Number) obj).longValue());
                } else if (obj instanceof String) {
                    bundle.putString(strKey, (String) obj);
                } else if (obj instanceof Float) {
                    bundle.putFloat(strKey, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    bundle.putDouble(strKey, ((Number) obj).doubleValue());
                }
            }
        }
        return bundle;
    }
}
