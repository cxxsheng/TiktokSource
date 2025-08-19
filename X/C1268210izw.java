package X;

import com.bytedance.commerce.base.reflect.Reflect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0izw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268210izw {
    public static int LIZ(int i, Object obj, boolean z) throws IOException {
        int iLIZ;
        if (obj == null) {
            return 0;
        }
        Map<String, Reflect> mapFields = Reflect.on(obj).fields();
        Intrinsics.checkNotNull(mapFields);
        if ((!mapFields.isEmpty()) && z) {
            int i2 = 0;
            for (Map.Entry<String, Reflect> entry : mapFields.entrySet()) {
                Object obj2 = entry.getValue().get();
                if (obj2 instanceof Serializable) {
                    if (!(obj2 instanceof Integer) && !(obj2 instanceof Long) && !(obj2 instanceof Boolean) && !(obj2 instanceof String) && !(obj2 instanceof Double) && !(obj2 instanceof Float) && !(obj2 instanceof Iterable) && !(obj2 instanceof Map)) {
                        iLIZ = LIZ(i + 1, obj2, z);
                    } else {
                        iLIZ = LIZ(i + 1, obj2, false);
                    }
                    i2 += iLIZ;
                    StringBuilder sb = new StringBuilder();
                    for (int i3 = 0; i3 < i; i3++) {
                        sb.append(" ");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("key=");
                    sb2.append(entry.getKey());
                    sb2.append(" value=");
                    sb2.append(iLIZ);
                    sb.append(StringBuilderCache.release(sb2));
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    IMLog.i(string);
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    for (int i4 = 0; i4 < i; i4++) {
                        sb3.append(" ");
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("key=");
                    sb4.append(entry.getKey());
                    sb4.append(" not serializable");
                    sb3.append(StringBuilderCache.release(sb4));
                    String string2 = sb3.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    IMLog.i(string2);
                }
            }
            return i2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(obj);
        objectOutputStream.close();
        return byteArrayOutputStream.size();
    }
}
