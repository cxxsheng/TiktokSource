package X;

import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.util.ArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462250Hxk {
    public static final Method LIZ;

    static {
        try {
            Method declaredMethod = BaseBundle.class.getDeclaredMethod("unparcel", new Class[0]);
            LIZ = declaredMethod;
            if (declaredMethod == null) {
                Intrinsics.throwNpe();
            }
            declaredMethod.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.com.ut.IntentParser", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZIZ(Intent intent, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Map mapLIZ;
        boolean z2;
        Object obj;
        try {
            Field extrasField = Intent.class.getDeclaredField("mExtras");
            Intrinsics.checkExpressionValueIsNotNull(extrasField, "extrasField");
            extrasField.setAccessible(true);
            obj = extrasField.get(intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.com.ut.IntentParser", "paint2", "java/lang/Exception", ProfileManager.VERSION);
            mapLIZ = null;
        }
        if (obj != null) {
            mapLIZ = LIZ((Bundle) obj, z);
            Uri data = intent.getData();
            if (mapLIZ == null && data == null) {
                return "";
            }
            String type = intent.getType();
            StringBuilder sb = new StringBuilder("Intent: {");
            if (data != null) {
                sb.append("data=");
                sb.append(data);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (type != null) {
                if (type.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    sb.append("type=");
                    sb.append(type);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append("bundle=");
            sb.append(String.valueOf(mapLIZ));
            sb.append("}");
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            return string;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.os.Bundle");
    }

    public static Map LIZ(Bundle bundle, boolean z) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class superclass = Bundle.class.getSuperclass();
        if (superclass != null) {
            Field mapField = superclass.getDeclaredField("mMap");
            Intrinsics.checkExpressionValueIsNotNull(mapField, "mapField");
            mapField.setAccessible(true);
            Method method = LIZ;
            if (method != null) {
                method.invoke(bundle, new Object[0]);
            }
            Object obj = mapField.get(bundle);
            if (!(obj instanceof ArrayMap)) {
                obj = null;
            }
            ArrayMap arrayMap = (ArrayMap) obj;
            if (arrayMap == null) {
                return null;
            }
            ArrayMap arrayMap2 = new ArrayMap();
            for (Map.Entry entry : arrayMap.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Bundle) {
                    arrayMap2.put(key.toString(), LIZ((Bundle) value, z));
                } else {
                    String string = "*";
                    if (value instanceof Object[]) {
                        String string2 = key.toString();
                        if (!z) {
                            string = Arrays.toString((Object[]) value);
                        }
                        arrayMap2.put(string2, string);
                    } else if (value instanceof int[]) {
                        String string3 = key.toString();
                        if (!z) {
                            string = Arrays.toString((int[]) value);
                            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                        }
                        arrayMap2.put(string3, string);
                    } else if (value instanceof float[]) {
                        String string4 = key.toString();
                        if (!z) {
                            string = Arrays.toString((float[]) value);
                            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                        }
                        arrayMap2.put(string4, string);
                    } else if (value instanceof double[]) {
                        String string5 = key.toString();
                        if (!z) {
                            string = Arrays.toString((double[]) value);
                            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                        }
                        arrayMap2.put(string5, string);
                    } else if (value instanceof char[]) {
                        String string6 = key.toString();
                        if (!z) {
                            string = Arrays.toString((char[]) value);
                            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                        }
                        arrayMap2.put(string6, string);
                    } else if (value instanceof byte[]) {
                        String string7 = key.toString();
                        if (!z) {
                            string = Arrays.toString((byte[]) value);
                            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
                        }
                        arrayMap2.put(string7, string);
                    } else {
                        String string8 = key.toString();
                        if (z) {
                            value = "*";
                        }
                        arrayMap2.put(string8, value);
                    }
                }
            }
            return arrayMap2;
        }
        return MapsKt__MapsKt.emptyMap();
    }
}
