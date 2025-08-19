package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.RTSStringKt;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948700agb {
    public static final String LIZIZ(long j) {
        C948690aga c948690aga = new C948690aga(j);
        String strPadStart = RTSStringKt.padStart(2, String.valueOf(c948690aga.LIZJ()), "0");
        String strPadStart2 = RTSStringKt.padStart(2, String.valueOf(c948690aga.LIZLLL()), "0");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strPadStart);
        sb.append(':');
        sb.append(strPadStart2);
        return StringBuilderCache.release(sb);
    }

    public static final String LIZ(long j, long j2) {
        ArrayList arrayListLJIIJJI;
        if (j2 == 1) {
            arrayListLJIIJJI = C948920agx.LJIIJJI("万", "万", "亿");
        } else {
            arrayListLJIIJJI = C948920agx.LJIIJJI("w", "w", "e");
        }
        if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return String.valueOf(j);
        }
        if (j < 10000000) {
            StringBuilder sb = StringBuilderCache.get();
            int i = C949110ahG.LIZ;
            double d = 10;
            String str = C21083087q.LIZ(Math.floor((j / 10000) * d) / d, 1);
            Intrinsics.checkNotNullParameter(str, "str");
            sb.append(Double.parseDouble(str));
            sb.append((String) arrayListLJIIJJI.get(0));
            return StringBuilderCache.release(sb);
        }
        if (j >= 10000000 && j < 100000000) {
            StringBuilder sb2 = StringBuilderCache.get();
            int i2 = C949110ahG.LIZ;
            sb2.append(C21083087q.LIZ(Math.floor((j / 10000.0d) * 10.0d) / 10, 1));
            sb2.append((String) arrayListLJIIJJI.get(1));
            return StringBuilderCache.release(sb2);
        }
        if (j >= 100000000) {
            StringBuilder sb3 = StringBuilderCache.get();
            int i3 = C949110ahG.LIZ;
            double d2 = 10000;
            sb3.append(C21083087q.LIZ(Math.floor(((j / d2) / d2) * 10.0d) / 10, 1));
            sb3.append((String) arrayListLJIIJJI.get(2));
            return StringBuilderCache.release(sb3);
        }
        return "";
    }
}
