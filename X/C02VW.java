package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TypeCastException;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02VW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02VW {
    public final Class<?> LIZ;
    public Class<?> LIZIZ;
    public HashMap<Integer, Method> LIZJ;
    public final Set<String> LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);

    static {
        Intrinsics.checkExpressionValueIsNotNull(C02VW.class.getSimpleName(), "InterfaceParser::class.java.simpleName");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r21v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    public final HashMap<Integer, Method> LIZIZ() throws Exception {
        Field[] declaredFields;
        HashMap map;
        boolean z;
        boolean z2;
        Throwable th;
        String string;
        C1248360iTv c1248360iTv = new C1248360iTv("parseBinderCodes");
        Throwable th2 = null;
        th2 = null;
        th2 = null;
        try {
            Class<?> cls = this.LIZ;
            if (cls != null) {
                declaredFields = cls.getDeclaredFields();
            } else {
                declaredFields = null;
            }
            map = new HashMap();
            z = false;
            z2 = true;
        } catch (Throwable th3) {
            th = th3;
        }
        if (declaredFields != null) {
            int length = declaredFields.length;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                Intrinsics.checkExpressionValueIsNotNull(field, "field");
                String fieldName = field.getName();
                field.setAccessible(z2);
                Intrinsics.checkExpressionValueIsNotNull(fieldName, "fieldName");
                if (StringsKt__StringsJVMKt.startsWith$default(fieldName, "TRANSACTION_", z, 2, th2)) {
                    string = fieldName.substring(12);
                    Intrinsics.checkNotNullExpressionValue(string, "(this as java.lang.String).substring(startIndex)");
                } else if (StringsKt__StringsJVMKt.endsWith$default(fieldName, "_TRANSACTION", z, 2, th2)) {
                    ?? Split$default = StringsKt__StringsKt.split$default((CharSequence) fieldName, new String[]{"_"}, z, (int) z, 6, (Object) th2);
                    StringBuilder sb = new StringBuilder();
                    int size = Split$default.size() - 2;
                    ?? r1 = z;
                    if (size >= 0) {
                        while (true) {
                            try {
                                String str = (String) Split$default.get(r1);
                                StringBuilder sb2 = new StringBuilder(str.length());
                                for (int i2 = 0; i2 < str.length(); i2++) {
                                    sb2.append(Character.toLowerCase(str.charAt(i2)));
                                }
                                String string2 = sb2.toString();
                                Intrinsics.checkExpressionValueIsNotNull(string2, "sb.toString()");
                                if (r1 > 0) {
                                    sb.append(StringsKt__StringsJVMKt.capitalize(string2));
                                } else {
                                    sb.append(string2);
                                }
                                if (r1 == size) {
                                    break;
                                }
                                r1++;
                            } catch (Throwable th4) {
                                th = th4;
                                th2 = null;
                            }
                        }
                    }
                    string = sb.toString();
                } else {
                    string = null;
                }
                if (string != null) {
                    Object obj = field.get(null);
                    if (obj != null) {
                        try {
                            int iIntValue = ((Integer) obj).intValue();
                            Set<String> set = this.LIZLLL;
                            if (set == null || set.contains(string)) {
                                map.put(Integer.valueOf(iIntValue), string);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            th2 = null;
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    th = th5;
                    th2 = null;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.hel2.bin.InterfaceParser", "parseBinderCodes", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th6) {
                            th = th6;
                            th2 = th;
                            AutoCloseableKt.closeFinally(c1248360iTv, th2);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
                i++;
                th2 = null;
                z = false;
                z2 = true;
            }
        }
        AutoCloseableKt.closeFinally(c1248360iTv, th2);
        C1248360iTv c1248360iTv2 = new C1248360iTv("parseBinderMethods");
        try {
            Class<?> cls2 = this.LIZIZ;
            ?? declaredMethods = th2;
            if (cls2 != null) {
                try {
                    declaredMethods = cls2.getDeclaredMethods();
                } catch (Throwable th8) {
                    th = th8;
                    th = null;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.hel2.bin.InterfaceParser", "parseBinderMethods", "java/lang/Throwable", ProfileManager.VERSION);
                        try {
                            throw th;
                        } catch (Throwable th9) {
                            th = th9;
                            th = th;
                            AutoCloseableKt.closeFinally(c1248360iTv2, th);
                            throw th;
                        }
                    } catch (Throwable th10) {
                        th = th10;
                    }
                }
            }
            HashMap map2 = new HashMap();
            if (declaredMethods != 0) {
                for (?? it : declaredMethods) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    String name = it.getName();
                    Set<String> set2 = this.LIZLLL;
                    if (set2 == null || set2.contains(name)) {
                        Intrinsics.checkExpressionValueIsNotNull(name, "name");
                        map2.put(name, it);
                    }
                }
            }
            Set<String> set3 = this.LIZLLL;
            if (set3 != null) {
                set3.clear();
            }
            AutoCloseableKt.closeFinally(c1248360iTv2, null);
            HashMap map3 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object obj2 = map2.get(entry.getValue());
                if (obj2 != null) {
                    map3.put(entry.getKey(), obj2);
                }
            }
            this.LJ.set(true);
            return map3;
        } catch (Throwable th11) {
            th = th11;
            th = null;
        }
    }

    public final Method LIZ(int i) {
        HashMap<Integer, Method> map;
        if (this.LJ.get()) {
            map = this.LIZJ;
        } else {
            synchronized (this) {
                if (this.LIZJ == null) {
                    this.LIZJ = LIZIZ();
                }
            }
            map = this.LIZJ;
        }
        if (map != null) {
            return map.get(Integer.valueOf(i));
        }
        return null;
    }

    public C02VW(String str, Collection<String> collection) {
        Class<?> stubClass = null;
        try {
            new StringBuilder();
            stubClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C(str, "$Stub"));
            Intrinsics.checkExpressionValueIsNotNull(stubClass, "stubClass");
            this.LIZIZ = stubClass.getInterfaces()[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.hel2.bin.InterfaceParser", "getStubClass", "java/lang/Exception", ProfileManager.VERSION);
            try {
                stubClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
                this.LIZIZ = stubClass;
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.hel2.bin.InterfaceParser", "getStubClass", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        this.LIZ = stubClass;
        if (collection != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.LIZLLL = linkedHashSet;
            linkedHashSet.addAll(collection);
        }
    }
}
