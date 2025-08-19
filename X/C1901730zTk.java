package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901730zTk {
    public static final Class<?> LIZ(Field field) {
        Intrinsics.checkNotNullParameter(field, "<this>");
        try {
            Type genericType = field.getGenericType();
            Intrinsics.checkNotNull(genericType, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            Type type = ((ParameterizedType) genericType).getActualTypeArguments()[0];
            if (type instanceof Class) {
                return (Class) type;
            }
            if (type instanceof WildcardType) {
                Type type2 = ((WildcardType) type).getUpperBounds()[0];
                Intrinsics.checkNotNull(type2, "null cannot be cast to non-null type java.lang.Class<*>");
                return (Class) type2;
            }
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                Intrinsics.checkNotNull(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
                return (Class) rawType;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.co.tra28", "gcol5par1ty", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TransMarkProcessor, --->  getCollectionParameterType, FiledName : ");
            sb.append(field.getName());
            sb.append(" , FieldArgumentsType : ");
            Type genericType2 = field.getGenericType();
            Intrinsics.checkNotNull(genericType2, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
            sb.append(((ParameterizedType) genericType2).getActualTypeArguments()[0]);
            interfaceC1382700lybLIZJ.e(StringBuilderCache.release(sb));
            return null;
        }
    }
}
