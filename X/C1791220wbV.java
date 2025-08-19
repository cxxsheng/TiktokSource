package X;

import android.content.SharedPreferences;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0wbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791220wbV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String spKey) throws IllegalAccessException, InstantiationException {
        Object objNewInstance;
        Intrinsics.checkNotNullParameter(spKey, "spKey");
        SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
        if (String.class == String.class) {
            objNewInstance = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, spKey);
        } else {
            Object obj = null;
            if (String.class == Boolean.class) {
                Boolean boolValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, spKey, false));
                if (boolValueOf instanceof String) {
                    obj = boolValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Float.class) {
                Float fValueOf = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, spKey));
                if (fValueOf instanceof String) {
                    obj = fValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Long.class) {
                Long lValueOf = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, spKey));
                if (lValueOf instanceof String) {
                    obj = lValueOf;
                }
                objNewInstance = (String) obj;
            } else if (String.class == Integer.class) {
                Integer numValueOf = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, spKey));
                if (numValueOf instanceof String) {
                    obj = numValueOf;
                }
                objNewInstance = (String) obj;
            } else if (Set.class.isAssignableFrom(String.class)) {
                Set<String> setLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, spKey, new HashSet());
                if (setLJ instanceof String) {
                    obj = setLJ;
                }
                objNewInstance = (String) obj;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("return type no support ");
                sb.append(Reflection.getOrCreateKotlinClass(String.class));
                C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb));
                objNewInstance = String.class.newInstance();
            }
        }
        String str = (String) objNewInstance;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str != null && str.length() != 0) {
            SharedPreferences sharedPreferencesLIZIZ2 = Sp.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(jCurrentTimeMillis);
            sb2.append('#');
            sb2.append(str);
            C1791230wbW.LJII(sharedPreferencesLIZIZ2, spKey, StringBuilderCache.release(sb2));
            return;
        }
        C1791230wbW.LJII(Sp.LIZIZ(), spKey, String.valueOf(jCurrentTimeMillis));
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027c A[LOOP:1: B:64:0x0115->B:128:0x027c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(java.lang.String r23, java.util.List r24) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1791220wbV.LIZIZ(java.lang.String, java.util.List):boolean");
    }
}
