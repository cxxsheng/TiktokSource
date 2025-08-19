package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.ability.BaseAbility;
import com.lynx.animax.setting.AnimaXSettingValue;
import com.lynx.animax.util.AnimaXLog;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0wOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783350wOo {
    public static final String LIZ;
    public static int LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static final ConcurrentHashMap<String, String> LJIIIIZZ;

    static {
        String lowerCase = Build.MODEL.toLowerCase();
        LIZ = lowerCase;
        LIZIZ = -1;
        LIZJ = Arrays.asList("m6 note", "m721c").contains(lowerCase);
        LIZLLL = "vivo".equalsIgnoreCase(Build.MANUFACTURER);
        LJ = false;
        LJFF = false;
        LJI = false;
        LJII = false;
        LJIIIIZZ = new ConcurrentHashMap<>();
    }

    public static boolean LIZJ(String str) {
        if (str != null && !str.isEmpty()) {
            if (ProfileManager.VERSION.equals(str) || "true".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r5, com.lynx.animax.ability.BaseAbility r6) {
        /*
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r4 = X.C1783350wOo.LJIIIIZZ
            java.lang.Object r0 = r4.get(r5)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L4d
            java.lang.Class<X.0wOp> r1 = X.InterfaceC1783360wOp.class
            X.0wOu r0 = r6.LIZLLL
            X.0wOq r3 = r0.LIZ(r1)
            X.0wOp r3 = (X.InterfaceC1783360wOp) r3
            java.lang.String r2 = "DeviceUtil"
            if (r3 == 0) goto L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Get value from trail service, key: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.animax.util.AnimaXLog.LIZIZ(r2, r0)
            com.lynx.animax.setting.AnimaXSettingValue r0 = r3.LIZ(r5)
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto L4a
        L35:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Failed get settings value, key: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.lynx.animax.util.AnimaXLog.LIZ(r2, r0)
            java.lang.String r0 = ""
        L4a:
            r4.putIfAbsent(r5, r0)
        L4d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1783350wOo.LIZ(java.lang.String, com.lynx.animax.ability.BaseAbility):java.lang.String");
    }

    public static boolean LIZIZ(String str, BaseAbility baseAbility) {
        AnimaXSettingValue animaXSettingValueLIZ;
        String str2;
        InterfaceC1783360wOp interfaceC1783360wOp = (InterfaceC1783360wOp) baseAbility.LIZLLL.LIZ(InterfaceC1783360wOp.class);
        if (interfaceC1783360wOp == null) {
            return false;
        }
        try {
            animaXSettingValueLIZ = interfaceC1783360wOp.LIZ(str);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isInSettingList fail, message");
            sb.append(th.getMessage());
            AnimaXLog.LIZ("DeviceUtil", StringBuilderCache.release(sb));
        }
        if (animaXSettingValueLIZ == null) {
            return false;
        }
        if (animaXSettingValueLIZ.LIZLLL()) {
            return LIZJ(animaXSettingValueLIZ.LIZIZ());
        }
        if (animaXSettingValueLIZ.LIZJ()) {
            Collection<String> collectionLIZ = animaXSettingValueLIZ.LIZ();
            if (collectionLIZ.isEmpty() || (str2 = LIZ) == null || str2.isEmpty() || !collectionLIZ.contains(str2)) {
                return false;
            }
            return true;
        }
        return false;
    }
}
