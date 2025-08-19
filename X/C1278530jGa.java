package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278530jGa implements InvocationHandler {
    public final Map<String, Object> a = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("int", 0), TuplesKt.to("float", Float.valueOf(0.0f)), TuplesKt.to("char", (char) 0), TuplesKt.to("byte", (byte) 0), TuplesKt.to("short", (short) 0), TuplesKt.to("long", 0L), TuplesKt.to("double", Double.valueOf(0.0d)), TuplesKt.to("boolean", Boolean.FALSE), TuplesKt.to("java.lang.String", ""), TuplesKt.to("java.lang.CharSequence", ""), TuplesKt.to("java.util.List", new ArrayList()), TuplesKt.to("java.util.ArrayList", new ArrayList()), TuplesKt.to("java.util.LinkedList", new LinkedList()), TuplesKt.to("java.util.Set", new LinkedHashSet()), TuplesKt.to("java.util.HashSet", new HashSet()), TuplesKt.to("java.util.LinkedHashSet", new LinkedHashSet()), TuplesKt.to("java.util.Map", new LinkedHashMap()), TuplesKt.to("java.util.HashMap", new HashMap()), TuplesKt.to("java.util.LinkedHashMap", new LinkedHashMap()), TuplesKt.to("java.util.concurrent.ConcurrentHashMap", new ConcurrentHashMap()));
    public final Map<String, String> b = MapsKt__MapsKt.mapOf(TuplesKt.to("java.lang.Integer", "int"), TuplesKt.to("java.lang.Float", "float"), TuplesKt.to("java.lang.Character", "char"), TuplesKt.to("java.lang.Byte", "byte"), TuplesKt.to("java.lang.Short", "short"), TuplesKt.to("java.lang.Long", "long"), TuplesKt.to("java.lang.Double", "double"), TuplesKt.to("java.lang.Boolean", "boolean"));

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object proxy, Method method, Object[] objArr) throws NegativeArraySizeException {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(method, "method");
        Class<?> returnType = method.getReturnType();
        String canonicalName = returnType.getCanonicalName();
        Object objValueOf = null;
        if (canonicalName != null) {
            String str = this.b.get(canonicalName);
            if (str != null) {
                canonicalName = str;
            }
        } else {
            canonicalName = null;
        }
        if (this.a.containsKey(canonicalName)) {
            objValueOf = this.a.get(canonicalName);
        } else if (returnType.isArray()) {
            Class<?> componentType = returnType.getComponentType();
            if (componentType != null) {
                objValueOf = Array.newInstance(componentType, 0);
            }
        } else if (!returnType.isAssignableFrom(Void.class) && !Intrinsics.areEqual(returnType.getName(), "void")) {
            Class<?> cls = Integer.TYPE;
            if (!returnType.isAssignableFrom(cls) && !returnType.isAssignableFrom(cls)) {
                if (!returnType.isAssignableFrom(Boolean.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Boolean") && !returnType.isAssignableFrom(Boolean.TYPE)) {
                    if (!returnType.isAssignableFrom(Byte.TYPE) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Byte") && !returnType.isAssignableFrom(Byte.TYPE)) {
                        if (!returnType.isAssignableFrom(String.class) && !Intrinsics.areEqual(returnType.getName(), "java.lang.String")) {
                            Class<?> cls2 = Float.TYPE;
                            if (!returnType.isAssignableFrom(cls2) && !returnType.isAssignableFrom(cls2) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Float")) {
                                if (!returnType.isAssignableFrom(Double.TYPE) && !returnType.isAssignableFrom(Double.TYPE) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Double")) {
                                    Class<?> cls3 = Long.TYPE;
                                    if (!returnType.isAssignableFrom(cls3) && !returnType.isAssignableFrom(cls3) && !Intrinsics.areEqual(returnType.getName(), "java.lang.Long")) {
                                        if (returnType.isInterface()) {
                                            objValueOf = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(returnType.getClassLoader(), new Class[]{returnType}, this);
                                        }
                                    } else {
                                        objValueOf = 0L;
                                    }
                                } else {
                                    objValueOf = Double.valueOf(0.0d);
                                }
                            } else {
                                objValueOf = Float.valueOf(0.0f);
                            }
                        } else {
                            objValueOf = "";
                        }
                    } else {
                        objValueOf = (byte) 0;
                    }
                } else {
                    objValueOf = Boolean.FALSE;
                }
            } else {
                objValueOf = 0;
            }
        }
        C743850Szs c743850Szs = C743850Szs.LIZJ;
        String name = method.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("returnType:");
        sb.append(method.getReturnType().getName());
        sb.append(" return:");
        sb.append(objValueOf);
        c743850Szs.LJIILIIL("stubAllDelegate", name, StringBuilderCache.release(sb));
        return objValueOf;
    }
}
