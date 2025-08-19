package X;

import android.os.Debug;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0jAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275050jAy {
    public static final C1275050jAy LIZ = new C1275050jAy();
    public static final String LIZIZ = Reflection.getOrCreateKotlinClass(C1275050jAy.class).getQualifiedName();
    public static final String LIZJ = Reflection.getOrCreateKotlinClass(C1275140jB7.class).getQualifiedName();
    public static final ConcurrentHashMap<Integer, C1275100jB3> LIZLLL = new ConcurrentHashMap<>();
    public static final CopyOnWriteArrayList<C1275060jAz> LJ = new CopyOnWriteArrayList<>();
    public static final ConcurrentHashMap<String, ConcurrentHashMap<Integer, C1275110jB4>> LJFF = new ConcurrentHashMap<>();
    public static final AtomicInteger LJI = new AtomicInteger(0);
    public static volatile int LJII;
    public static C1272990j7e LJIIIIZZ;
    public static InterfaceC1275130jB6 LJIIIZ;

    public static String LIZIZ(String str) {
        if (str == null) {
            return "_error";
        }
        switch (str.hashCode()) {
            case -2089974291:
                if (!str.equals("Gson->string")) {
                    return "_error";
                }
                return "->string";
            case -1058203539:
                if (!str.equals("string->Gson")) {
                    return "_error";
                }
                return "->object";
            case -24555191:
                if (!str.equals("string->JSONObject")) {
                    return "_error";
                }
                return "->object";
            case 1779731529:
                if (!str.equals("JSONObject->string")) {
                    return "_error";
                }
                return "->string";
            default:
                return "_error";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(int r26) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1275050jAy.LIZJ(int):void");
    }

    @JvmStatic
    public static final void LIZ(C1275100jB3 jsonPreModel, int i, String parseType) {
        Intrinsics.checkNotNullParameter(jsonPreModel, "jsonPreModel");
        Intrinsics.checkNotNullParameter(parseType, "parseType");
        if (LJI.get() <= 0) {
            return;
        }
        jsonPreModel.LIZLLL = System.currentTimeMillis();
        jsonPreModel.LJ = Debug.threadCpuTimeNanos();
        jsonPreModel.LJFF = parseType;
        LIZLLL.put(Integer.valueOf(i), jsonPreModel);
    }
}
