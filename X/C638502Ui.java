package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.02Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C638502Ui {
    public static C639102Uo LIZIZ;
    public static C639002Un LIZLLL;
    public static final Method[] LIZ = new Method[0];
    public static final Field[] LIZJ = new Field[0];

    /* JADX WARN: Type inference failed for: r0v5, types: [X.02Un] */
    public static Field[] LJ(Class cls) {
        if (LIZLLL == null) {
            LIZLLL = new AbstractC638702Uk<Field[]>() { // from class: X.02Un
                @Override // X.AbstractC638702Uk
                public final List<? extends AbstractC638702Uk<Field[]>.a> LIZ() {
                    return Arrays.asList(new AbstractC638702Uk<Field[]>.a() { // from class: X.02Up
                        @Override // X.AbstractC638702Uk.a
                        public final Method LIZ() {
                            return Class.class.getDeclaredMethod("getDeclaredFieldsUnchecked", Boolean.TYPE);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.reflect.Field[]] */
                        @Override // X.AbstractC638702Uk.a
                        public final Field[] LIZIZ(Object obj, Object[] objArr) {
                            return super.LIZIZ(obj, Boolean.FALSE);
                        }
                    }, new AbstractC638702Uk<Field[]>.a() { // from class: X.02Ul
                        @Override // X.AbstractC638702Uk.a
                        public final Method LIZ() {
                            return Class.class.getDeclaredMethod("getDeclaredFields", Boolean.TYPE, List.class);
                        }

                        /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[], java.lang.reflect.Field[]] */
                        @Override // X.AbstractC638702Uk.a
                        public final Field[] LIZIZ(Object obj, Object[] objArr) {
                            ArrayList arrayList = new ArrayList();
                            super.LIZIZ(obj, Boolean.FALSE, arrayList);
                            return arrayList.toArray(new Field[arrayList.size()]);
                        }
                    });
                }
            };
        }
        return LIZLLL.LIZIZ(cls, new Object[0]);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.02Uo] */
    public static Method[] LJI(Class cls) {
        if (LIZIZ == null) {
            LIZIZ = new AbstractC638702Uk<Method[]>() { // from class: X.02Uo
                @Override // X.AbstractC638702Uk
                public final List<? extends AbstractC638702Uk<Method[]>.a> LIZ() {
                    return Arrays.asList(new AbstractC638702Uk<Method[]>.a() { // from class: X.02Uq
                        @Override // X.AbstractC638702Uk.a
                        public final Method LIZ() {
                            return Class.class.getDeclaredMethod("getDeclaredMethodsUnchecked", Boolean.TYPE);
                        }

                        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.reflect.Method[]] */
                        @Override // X.AbstractC638702Uk.a
                        public final Method[] LIZIZ(Object obj, Object[] objArr) {
                            return super.LIZIZ(obj, Boolean.FALSE);
                        }
                    }, new AbstractC638702Uk<Method[]>.a() { // from class: X.02Um
                        @Override // X.AbstractC638702Uk.a
                        public final Method LIZ() {
                            return Class.class.getDeclaredMethod("getDeclaredMethods", Boolean.TYPE, List.class);
                        }

                        /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object[], java.lang.reflect.Method[]] */
                        @Override // X.AbstractC638702Uk.a
                        public final Method[] LIZIZ(Object obj, Object[] objArr) {
                            ArrayList arrayList = new ArrayList();
                            super.LIZIZ(obj, Boolean.FALSE, arrayList);
                            return arrayList.toArray(new Method[arrayList.size()]);
                        }
                    });
                }
            };
        }
        return LIZIZ.LIZIZ(cls, new Object[0]);
    }

    public static Field[] LIZLLL(Class cls) {
        Field[] declaredFields = LIZJ;
        try {
            declaredFields = cls.getDeclaredFields();
            return declaredFields;
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref14", "getDeclaredFields", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            try {
                Field[] fieldArrLJ = LJ(cls);
                ArrayList arrayList = new ArrayList(fieldArrLJ.length);
                for (Field field : fieldArrLJ) {
                    try {
                        field.getType();
                        arrayList.add(field);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.reparo.co.ut.ref14", "getDeclaredFields", "java/lang/Throwable", ProfileManager.VERSION);
                        C2331391G7q.LIZLLL("Error when getDeclaredFields for " + cls, th);
                    }
                }
                declaredFields = new Field[arrayList.size()];
                return (Field[]) arrayList.toArray(declaredFields);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.ut.ref14", "getDeclaredFields", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                return declaredFields;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.reparo.co.ut.ref14", "getDeclaredFields", "java/lang/Throwable", ProfileManager.VERSION);
                C2331391G7q.LIZJ("Err when getDeclaredFields for cls " + cls, th2);
                return declaredFields;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.reparo.co.ut.ref14", "getDeclaredFields", "java/lang/Throwable", ProfileManager.VERSION);
            return declaredFields;
        }
    }

    public static C701402hl<Method[], NoClassDefFoundError> LJFF(Class cls) {
        Method[] declaredMethods = LIZ;
        try {
            declaredMethods = cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref14", "getDeclaredMethods", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            try {
                Method[] methodArrLJI = LJI(cls);
                ArrayList arrayList = new ArrayList(methodArrLJI.length);
                for (Method method : methodArrLJI) {
                    try {
                        method.getReturnType();
                        method.getParameterTypes();
                        arrayList.add(method);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.reparo.co.ut.ref14", "getDeclaredMethods", "java/lang/Throwable", ProfileManager.VERSION);
                        C2331391G7q.LIZLLL("Error when getDeclaredMethods for " + cls, th);
                        e.addSuppressed(th);
                    }
                }
                Method[] methodArr = new Method[arrayList.size()];
                arrayList.toArray(methodArr);
                int i = Build.VERSION.SDK_INT;
                if (i != 26 && i != 27) {
                    return new C701402hl<>(methodArr, null);
                }
                return new C701402hl<>(methodArr, e);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.ut.ref14", "getDeclaredMethods", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.reparo.co.ut.ref14", "getDeclaredMethods", "java/lang/Throwable", ProfileManager.VERSION);
                C2331391G7q.LIZJ("Err when getDeclaredMethods for cls " + cls, th2);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.reparo.co.ut.ref14", "getDeclaredMethods", "java/lang/Throwable", ProfileManager.VERSION);
            C2331391G7q.LIZJ("Err when getDeclaredMethods for cls " + cls, th3);
        }
        return new C701402hl<>(declaredMethods, null);
    }

    public static Field LIZ(Class cls, String str) throws NoSuchFieldException, SecurityException {
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                    return declaredField;
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref14", "finfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + cls);
    }

    public static Method LIZIZ(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> cls = obj.getClass();
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                }
                return declaredMethod;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref14", "finmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Method LIZJ(Class cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Class[] clsArr2 = new Class[clsArr.length + 1];
        System.arraycopy(clsArr, 0, clsArr2, 1, clsArr.length);
        for (Class superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            String name = superclass.getName();
            HashMap<String, Class> map = C638602Uj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append("_PeerPatchClass");
            Class cls2 = map.get(StringBuilderCache.release(sb));
            if (cls2 != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("findPeerPatchClass ");
                sb2.append(cls2.getName());
                C2331381G7p.LIZJ("Reparo", StringBuilderCache.release(sb2));
                try {
                    clsArr2[0] = superclass;
                    Method declaredMethod = cls2.getDeclaredMethod(C638602Uj.LJ(superclass.getName(), str), clsArr2);
                    if (!declaredMethod.isAccessible()) {
                        declaredMethod.setAccessible(true);
                        return declaredMethod;
                    }
                    return declaredMethod;
                } catch (NoSuchMethodException e) {
                    CatcherTrace.reportThrowable(e, "c.b.reparo.co.ut.ref14", "findMethodWithPeer", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                }
            }
            try {
                Method declaredMethod2 = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod2.isAccessible()) {
                    declaredMethod2.setAccessible(true);
                    return declaredMethod2;
                }
                return declaredMethod2;
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.reparo.co.ut.ref14", "findMethodWithPeer", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Method ");
        sb3.append(str);
        sb3.append(" with parameters ");
        sb3.append(Arrays.asList(clsArr));
        sb3.append(" not found in ");
        sb3.append(cls);
        throw new NoSuchMethodException(StringBuilderCache.release(sb3));
    }
}
