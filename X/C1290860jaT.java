package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nativebuffer.SuperBuffer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.gson.internal.Primitives;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290860jaT {
    public static Object LIZJ;
    public static Field LIZLLL;
    public static Keva LJFF;
    public static final JsonParser LIZ = new JsonParser();
    public static final Object LIZIZ = new Object();
    public static final ConcurrentHashMap<TypeToken, ObjectConstructor> LJ = new ConcurrentHashMap<>();
    public static volatile Gson LJI = null;
    public static final String LJII = "*&^#_";
    public static final String LJIIIIZZ = "*&^#@T_";
    public static Long LJIIIZ = null;

    public static Keva LJI() {
        Keva keva = LJFF;
        if (keva == null) {
            Keva repo = Keva.getRepo("ab_repo_cold_boot");
            LJFF = repo;
            return repo;
        }
        return keva;
    }

    public static long LIZLLL() {
        Long l = LJIIIZ;
        if (l != null) {
            return l.longValue();
        }
        Long lValueOf = Long.valueOf(Long.parseLong(C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0")));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildTime = ");
        sb.append(lValueOf);
        StringBuilderCache.release(sb);
        if (lValueOf == null) {
            LJIIIZ = 0L;
        } else {
            LJIIIZ = lValueOf;
        }
        return LJIIIZ.longValue();
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static Object LIZJ(Gson gson, byte[] bArr) {
        Object obj = null;
        ?? LIZ2 = 0;
        obj = null;
        if (bArr != null && bArr.length != 0) {
            try {
                LIZ2 = LIZ(gson, bArr);
                return LIZ2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bin3.bin4", "fbin4", "java/lang/Throwable", ProfileManager.VERSION);
                Log.getStackTraceString(th);
                EnsureManager.ensureNotReachHere(th, "fromBin", LIZ2);
                obj = LIZ2;
            }
        }
        return obj;
    }

    public static Object LIZ(Gson gson, byte[] bArr) {
        SuperBuffer superBuffer = new SuperBuffer();
        try {
            superBuffer.create();
            superBuffer.fromBits(bArr, 0, bArr.length);
            if (superBuffer.readInt() == 1112756046) {
                return LIZIZ(superBuffer.readByte(), superBuffer.readByte(), superBuffer, gson);
            }
            throw new IllegalArgumentException("deserializeObject bytes is not binson bytes");
        } finally {
            superBuffer.destroy();
        }
    }

    public static <T> T LJII(Gson gson, Class<T> cls) throws NoSuchFieldException, SecurityException {
        Object obj = LIZJ;
        ConstructorConstructor constructorConstructor = null;
        if (obj != LIZIZ) {
            if (obj != null) {
                constructorConstructor = (ConstructorConstructor) obj;
            } else {
                try {
                    Field declaredField = LIZLLL;
                    if (declaredField == null) {
                        declaredField = Gson.class.getDeclaredField("constructorConstructor");
                        declaredField.setAccessible(true);
                        LIZLLL = declaredField;
                    }
                    constructorConstructor = (ConstructorConstructor) declaredField.get(gson);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bin3.bin4", "gcon32", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (constructorConstructor == null) {
                    LIZJ = LIZIZ;
                } else {
                    LIZJ = constructorConstructor;
                }
            }
        }
        if (constructorConstructor != null) {
            TypeToken<T> typeToken = TypeToken.get((Class) cls);
            ConcurrentHashMap<TypeToken, ObjectConstructor> concurrentHashMap = LJ;
            ObjectConstructor objectConstructor = concurrentHashMap.get(typeToken);
            if (objectConstructor == null) {
                objectConstructor = constructorConstructor.get(typeToken);
                concurrentHashMap.put(typeToken, objectConstructor);
            }
            return objectConstructor.construct();
        }
        throw new IllegalArgumentException("newInstance");
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], char[], boolean[], byte[]], vars: [r3v13 ??, r3v20 ??, r3v14 ??, r3v15 ??, r3v16 ??, r3v17 short[], r3v18 char[], r3v19 boolean[], r3v21 byte[]]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:553)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public static java.lang.Object LIZIZ(byte r10, byte r11, com.bytedance.nativebuffer.SuperBuffer r12, com.google.gson.Gson r13) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1290860jaT.LIZIZ(byte, byte, com.bytedance.nativebuffer.SuperBuffer, com.google.gson.Gson):java.lang.Object");
    }

    public static void LJIIIIZZ(byte b, Object obj, SuperBuffer superBuffer, C1290830jaQ c1290830jaQ) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Object objLIZIZ;
        int i = 0;
        if (obj == null) {
            superBuffer.writeByte((byte) 0);
            return;
        }
        Class<?> cls = obj.getClass();
        if (Primitives.isWrapperType(cls)) {
            C1290870jaU.LJ(superBuffer, obj, cls);
            return;
        }
        if (cls == String.class) {
            superBuffer.writeByte((byte) 17);
            superBuffer.writeString((String) obj);
            return;
        }
        if (obj instanceof JsonElement) {
            superBuffer.writeByte((byte) 18);
            superBuffer.writeString(((JsonElement) obj).toString());
            do {
                Object objLIZIZ2 = c1290830jaQ.LIZIZ();
                if (objLIZIZ2 == C1290830jaQ.LIZJ) {
                    i++;
                } else {
                    if (objLIZIZ2 != C1290830jaQ.LIZLLL) {
                        throw new IllegalStateException("tree error " + objLIZIZ2);
                    }
                    i--;
                }
            } while (i != 0);
            return;
        }
        if (cls.isArray()) {
            if (c1290830jaQ.LIZ() && c1290830jaQ.LIZIZ() == C1290830jaQ.LIZJ) {
                Class<?> componentType = obj.getClass().getComponentType();
                if (componentType.isPrimitive()) {
                    if (Byte.TYPE.equals(componentType)) {
                        byte[] bArr = (byte[]) obj;
                        superBuffer.writeByte((byte) -127);
                        superBuffer.writeInt(bArr.length);
                        int length = bArr.length;
                        while (i < length) {
                            superBuffer.writeByte(bArr[i]);
                            i++;
                        }
                    } else if (Boolean.TYPE.equals(componentType)) {
                        boolean[] zArr = (boolean[]) obj;
                        superBuffer.writeByte((byte) -126);
                        superBuffer.writeInt(zArr.length);
                        int length2 = zArr.length;
                        while (i < length2) {
                            superBuffer.writeByte(zArr[i] ? (byte) 1 : (byte) 0);
                            i++;
                        }
                    } else if (Character.TYPE.equals(componentType)) {
                        char[] cArr = (char[]) obj;
                        superBuffer.writeByte((byte) -125);
                        superBuffer.writeInt(cArr.length);
                        int length3 = cArr.length;
                        while (i < length3) {
                            superBuffer.writeInt(cArr[i]);
                            i++;
                        }
                    } else if (Short.TYPE.equals(componentType)) {
                        short[] sArr = (short[]) obj;
                        superBuffer.writeByte((byte) -124);
                        superBuffer.writeInt(sArr.length);
                        int length4 = sArr.length;
                        while (i < length4) {
                            superBuffer.writeInt(sArr[i]);
                            i++;
                        }
                    } else if (Integer.TYPE.equals(componentType)) {
                        int[] iArr = (int[]) obj;
                        superBuffer.writeByte((byte) -123);
                        superBuffer.writeInt(iArr.length);
                        int length5 = iArr.length;
                        while (i < length5) {
                            superBuffer.writeInt(iArr[i]);
                            i++;
                        }
                    } else if (Float.TYPE.equals(componentType)) {
                        float[] fArr = (float[]) obj;
                        superBuffer.writeByte((byte) -122);
                        superBuffer.writeInt(fArr.length);
                        int length6 = fArr.length;
                        while (i < length6) {
                            superBuffer.writeFloat(fArr[i]);
                            i++;
                        }
                    } else if (Long.TYPE.equals(componentType)) {
                        long[] jArr = (long[]) obj;
                        superBuffer.writeByte((byte) -121);
                        superBuffer.writeInt(jArr.length);
                        int length7 = jArr.length;
                        while (i < length7) {
                            superBuffer.writeLong(jArr[i]);
                            i++;
                        }
                    } else if (Double.TYPE.equals(componentType)) {
                        double[] dArr = (double[]) obj;
                        superBuffer.writeByte((byte) -120);
                        superBuffer.writeInt(dArr.length);
                        int length8 = dArr.length;
                        while (i < length8) {
                            superBuffer.writeDouble(dArr[i]);
                            i++;
                        }
                    }
                } else if (Primitives.isWrapperType(componentType)) {
                    if (Byte.class.equals(componentType)) {
                        Byte[] bArr2 = (Byte[]) obj;
                        superBuffer.writeByte((byte) -119);
                        superBuffer.writeInt(bArr2.length);
                        int length9 = bArr2.length;
                        while (i < length9) {
                            superBuffer.writeByte(bArr2[i].byteValue());
                            i++;
                        }
                    } else if (Boolean.class.equals(componentType)) {
                        Boolean[] boolArr = (Boolean[]) obj;
                        superBuffer.writeByte((byte) -118);
                        superBuffer.writeInt(boolArr.length);
                        int length10 = boolArr.length;
                        while (i < length10) {
                            superBuffer.writeByte(boolArr[i].booleanValue() ? (byte) 1 : (byte) 0);
                            i++;
                        }
                    } else if (Character.class.equals(componentType)) {
                        Character[] chArr = (Character[]) obj;
                        superBuffer.writeByte((byte) -117);
                        superBuffer.writeInt(chArr.length);
                        int length11 = chArr.length;
                        while (i < length11) {
                            superBuffer.writeInt(chArr[i].charValue());
                            i++;
                        }
                    } else if (Short.class.equals(componentType)) {
                        Short[] shArr = (Short[]) obj;
                        superBuffer.writeByte((byte) -116);
                        superBuffer.writeInt(shArr.length);
                        int length12 = shArr.length;
                        while (i < length12) {
                            superBuffer.writeInt(shArr[i].shortValue());
                            i++;
                        }
                    } else if (Integer.class.equals(componentType)) {
                        Integer[] numArr = (Integer[]) obj;
                        superBuffer.writeByte((byte) -115);
                        superBuffer.writeInt(numArr.length);
                        int length13 = numArr.length;
                        while (i < length13) {
                            superBuffer.writeInt(numArr[i].intValue());
                            i++;
                        }
                    } else if (Float.class.equals(componentType)) {
                        Float[] fArr2 = (Float[]) obj;
                        superBuffer.writeByte((byte) -114);
                        superBuffer.writeInt(fArr2.length);
                        int length14 = fArr2.length;
                        while (i < length14) {
                            superBuffer.writeFloat(fArr2[i].floatValue());
                            i++;
                        }
                    } else if (Long.class.equals(componentType)) {
                        Long[] lArr = (Long[]) obj;
                        superBuffer.writeByte((byte) -113);
                        superBuffer.writeInt(lArr.length);
                        int length15 = lArr.length;
                        while (i < length15) {
                            superBuffer.writeLong(lArr[i].longValue());
                            i++;
                        }
                    } else if (Double.class.equals(componentType)) {
                        Double[] dArr2 = (Double[]) obj;
                        superBuffer.writeByte((byte) -112);
                        superBuffer.writeInt(dArr2.length);
                        int length16 = dArr2.length;
                        while (i < length16) {
                            superBuffer.writeDouble(dArr2[i].doubleValue());
                            i++;
                        }
                    }
                } else {
                    Object[] objArr = (Object[]) obj;
                    if (componentType == String.class) {
                        superBuffer.writeByte((byte) -111);
                        superBuffer.writeInt(objArr.length);
                        int length17 = objArr.length;
                        while (i < length17) {
                            superBuffer.writeString((String) objArr[i]);
                            i++;
                        }
                    } else {
                        Class<?> cls2 = objArr.getClass();
                        superBuffer.writeByte((byte) -109);
                        superBuffer.writeString(cls2.getComponentType().getName());
                        superBuffer.writeInt(objArr.length);
                        while (i < objArr.length) {
                            LJIIIIZZ(b, objArr[i], superBuffer, c1290830jaQ);
                            i++;
                        }
                    }
                }
                if (c1290830jaQ.LIZ() && c1290830jaQ.LIZIZ() == C1290830jaQ.LIZLLL) {
                    return;
                } else {
                    throw new IllegalArgumentException("serializeArray end");
                }
            }
            throw new IllegalArgumentException("serializeArray begin");
        }
        if (!Collection.class.isAssignableFrom(cls) && !Map.class.isAssignableFrom(cls)) {
            if (c1290830jaQ.LIZ() && c1290830jaQ.LIZIZ() == C1290830jaQ.LIZJ) {
                superBuffer.writeByte((byte) 19);
                superBuffer.writeString(cls.getName());
                int dataPosition = superBuffer.getDataPosition();
                superBuffer.writeInt(0);
                int i2 = 0;
                while (c1290830jaQ.LIZ() && (objLIZIZ = c1290830jaQ.LIZIZ()) != C1290830jaQ.LIZLLL) {
                    i2++;
                    try {
                        Field field = (Field) objLIZIZ;
                        if (b == 1) {
                            InterfaceC1259170ilM.LIZ.getClass();
                            Class<?> declaringClass = field.getDeclaringClass();
                            int i3 = 0;
                            for (Class<?> superclass = cls; declaringClass != superclass; superclass = superclass.getSuperclass()) {
                                i3++;
                            }
                            superBuffer.writeByte((byte) i3);
                            superBuffer.writeString(field.getName());
                            Class<?> type = field.getType();
                            field.setAccessible(true);
                            Object obj2 = field.get(obj);
                            if (obj2 == null) {
                                superBuffer.writeByte((byte) 0);
                            } else if (!type.isPrimitive() && !Primitives.isWrapperType(type)) {
                                LJIIIIZZ(b, obj2, superBuffer, c1290830jaQ);
                            } else {
                                C1290870jaU.LJ(superBuffer, obj2, type);
                            }
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("getFieldManger version = ");
                            sb.append((int) b);
                            throw new IllegalArgumentException(StringBuilderCache.release(sb));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.bin3.bin4", "ser6obinn", "java/lang/Throwable", ProfileManager.VERSION);
                        c1290830jaQ.LIZJ();
                        throw th;
                    }
                }
                int dataPosition2 = superBuffer.getDataPosition();
                superBuffer.setDataPosition(dataPosition);
                superBuffer.writeInt(i2);
                superBuffer.setDataPosition(dataPosition2);
                return;
            }
            c1290830jaQ.LIZJ();
            throw new IllegalArgumentException("serializeObjectInner");
        }
        if (c1290830jaQ.LIZ() && c1290830jaQ.LIZIZ() == C1290830jaQ.LIZJ) {
            C1290900jaX c1290900jaX = new C1290900jaX(b, c1290830jaQ);
            Class<?> cls3 = obj.getClass();
            if (Collection.class.isAssignableFrom(cls3)) {
                superBuffer.writeByte((byte) 32);
                superBuffer.writeString(cls3.getName());
                Collection collection = (Collection) obj;
                superBuffer.writeInt(collection.size());
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    C1290870jaU.LIZLLL(superBuffer, it.next(), c1290900jaX);
                }
            } else if (Map.class.isAssignableFrom(cls3)) {
                superBuffer.writeByte((byte) 33);
                superBuffer.writeString(cls3.getName());
                Map map = (Map) obj;
                superBuffer.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    C1290870jaU.LIZLLL(superBuffer, entry.getKey(), c1290900jaX);
                    C1290870jaU.LIZLLL(superBuffer, entry.getValue(), c1290900jaX);
                }
            }
            if (c1290830jaQ.LIZ() && c1290830jaQ.LIZIZ() == C1290830jaQ.LIZLLL) {
                return;
            } else {
                throw new IllegalArgumentException("serializeContainer end");
            }
        }
        throw new IllegalArgumentException("serializeContainer begin");
    }
}
