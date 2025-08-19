package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.internal.C$Gson$Types;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0jaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290820jaP {
    public static final ConstructorConstructor LIZ = new ConstructorConstructor(MapsKt__MapsKt.emptyMap());
    public static final Excluder LIZIZ = Excluder.DEFAULT;
    public static final Set<TypeToken<?>> LIZJ = new HashSet();

    public static void LIZ(TypeToken type, Class rawType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(rawType, "rawType");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LIZIZ(type, rawType);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load class number: ");
            sb.append(((HashSet) LIZJ).size());
            sb.append(", cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.pe.cla12", "locla", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ClassLoadBooster loadClass error, class: ");
            sb2.append(rawType.getCanonicalName());
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(TypeToken typeToken, Class cls) {
        boolean z;
        if (cls.isInterface() || ((HashSet) LIZJ).contains(typeToken)) {
            return;
        }
        ObjectConstructor objectConstructor = LIZ.get(typeToken);
        try {
            if (!Modifier.isAbstract(cls.getModifiers())) {
                objectConstructor.construct();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.pe.cla12", "loclainn", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("objectConstructor construct error, class: ");
            sb.append(cls.getCanonicalName());
            EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
        }
        ((HashSet) LIZJ).add(typeToken);
        while (!Intrinsics.areEqual(cls, Object.class)) {
            Iterator it = ArrayIteratorKt.iterator(cls.getDeclaredFields());
            while (it.hasNext()) {
                Field field = (Field) it.next();
                Intrinsics.checkNotNull(field);
                Excluder excluder = LIZIZ;
                Intrinsics.checkNotNullExpressionValue(excluder, "excluder");
                boolean z2 = true;
                if (!excluder.excludeClass(field.getType(), true) && !excluder.excludeField(field, true)) {
                    z = true;
                } else {
                    z = false;
                }
                if (excluder.excludeClass(field.getType(), false) || excluder.excludeField(field, false)) {
                    z2 = false;
                }
                if (z || z2) {
                    Type typeResolve = C$Gson$Types.resolve(typeToken.getType(), cls, field.getGenericType());
                    TypeToken typeToken2 = TypeToken.get(typeResolve);
                    if (Collection.class.isAssignableFrom(typeToken2.getRawType())) {
                        typeToken2 = TypeToken.get(C$Gson$Types.getCollectionElementType(typeResolve, typeToken2.getRawType()));
                    }
                    if (!typeToken2.getRawType().isPrimitive()) {
                        String name = typeToken2.getRawType().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "java.lang.", false, 2, (Object) null)) {
                            Intrinsics.checkNotNull(typeToken2);
                            Class rawType = typeToken2.getRawType();
                            Intrinsics.checkNotNullExpressionValue(rawType, "getRawType(...)");
                            LIZIZ(typeToken2, rawType);
                        }
                    }
                }
            }
            typeToken = TypeToken.get(C$Gson$Types.resolve(typeToken.getType(), cls, cls.getGenericSuperclass()));
            Intrinsics.checkNotNullExpressionValue(typeToken, "get(...)");
            cls = typeToken.getRawType();
            Intrinsics.checkNotNullExpressionValue(cls, "getRawType(...)");
        }
    }
}
