package X;

import androidx.navigation.Navigator;
import androidx.navigation.NavigatorProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14cB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20343614cB {
    @JvmStatic
    public static String LIZ(Class navigatorClass) {
        Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
        Map<Class<?>, String> map = NavigatorProvider.LIZIZ;
        String strValue = (String) ((LinkedHashMap) map).get(navigatorClass);
        if (strValue == null) {
            Navigator.Name name = (Navigator.Name) navigatorClass.getAnnotation(Navigator.Name.class);
            if (name != null && (strValue = name.value()) != null && strValue.length() > 0) {
                map.put(navigatorClass, strValue);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No @Navigator.Name annotation found for ");
                sb.append(navigatorClass.getSimpleName());
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
        }
        Intrinsics.checkNotNull(strValue);
        return strValue;
    }
}
