package X;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.bytedance.common.profilesdk.deximage.Deximage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.oat.Dex2OatImpl;
import java.io.File;
import java.util.Set;

/* renamed from: X.0Hrx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458660Hrx {
    public static Context LIZ;

    public static void LIZ(int i, String str) {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJ) {
            Set<String> set = c458800HsB.LJJI;
            if (set != null && !set.isEmpty() && c458800HsB.LJJI.contains(str)) {
                return;
            }
            String strLJIIL = C458640Hrv.LJIIL(i, str);
            String strLIZLLL = C458640Hrv.LIZLLL(i, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZLLL);
            sb.append(File.separator);
            sb.append(C458650Hrw.LIZLLL(strLJIIL));
            String strRelease = StringBuilderCache.release(sb);
            if (Build.VERSION.SDK_INT <= 28) {
                C458650Hrw.LIZ(1, strLJIIL, strRelease);
                return;
            }
            if (!c458800HsB.LJFF || !c458800HsB.LIZ(str)) {
                return;
            }
            Dex2OatImpl.LIZJ();
            Dex2OatImpl.LIZLLL(i, str);
            Dex2OatImpl.LIZ(i, "quicken", str);
            Dex2OatImpl.LJ(i, str);
        }
    }

    public static void LIZIZ(int i, String str) {
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJ && c458800HsB.LJFF && c458800HsB.LIZ(str)) {
            String strLJIIL = C458640Hrv.LJIIL(i, str);
            String strLIZLLL = C458640Hrv.LIZLLL(i, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZLLL);
            sb.append(File.separator);
            sb.append(C458650Hrw.LIZLLL(strLJIIL));
            String strRelease = StringBuilderCache.release(sb);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 <= 28) {
                if (i2 <= 27) {
                    C458650Hrw.LIZ(3, strLJIIL, strRelease);
                    return;
                }
                try {
                    int iCompose = Deximage.compose(LIZ, strLJIIL, strLIZLLL, "PCL[]", false);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fullDex2Oat >>> result=");
                    sb2.append(iCompose);
                    MiraLogger.LIZJ("mira/install", StringBuilderCache.release(sb2));
                    return;
                } catch (Exception e) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fullDex2Oat >>> error=");
                    sb3.append(Log.getStackTraceString(e));
                    MiraLogger.LIZIZ("mira/install", StringBuilderCache.release(sb3), null);
                    return;
                }
            }
            Dex2OatImpl.LIZJ();
            Dex2OatImpl.LIZLLL(i, str);
            Dex2OatImpl.LIZ(i, "speed", str);
            Dex2OatImpl.LJ(i, str);
        }
    }
}
