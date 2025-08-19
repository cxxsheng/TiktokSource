package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.douyin.janna.Janna;
import com.douyin.janna.api.CapabilityType;
import java.time.LocalDateTime;

/* renamed from: X.13mH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20151413mH {
    public static boolean LIZIZ(Context context) {
        return C1281950jM6.LJIIZILJ(context).LIZIZ.LIZLLL;
    }

    public static C20156413n5 LIZ(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        C20164113oK c20164113oK;
        AbstractC20163113oA abstractC20163113oA;
        Janna janna = C1290030jZ8.LIZ;
        if (janna != null) {
            if (!janna.LIZ) {
                janna.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
            }
            if (janna.LIZ && (abstractC20163113oA = (c20164113oK = janna.LIZIZ).LIZIZ) != null) {
                if (!abstractC20163113oA.LJI(CapabilityType.GET_POWER_STATS)) {
                    C1282260jMb.LIZ("PlatformAdapter", "getPowerStats, not has this capability");
                    return null;
                }
                return c20164113oK.LIZIZ.LJFF(localDateTime, localDateTime2, -1L);
            }
            return null;
        }
        return null;
    }
}
