package X;

import android.graphics.Point;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ohn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630720Ohn {
    public static int LIZ(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int i3 = i % i2;
            if (i3 == 0) {
                return i2;
            }
            return LIZ(i2, i3);
        }
        return 1;
    }

    public static Point LIZIZ(int i, int i2, int i3, int i4) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameServiceStrategy-displayWidth:");
        sb.append(i);
        sb.append(" displayHeight:");
        sb.append(i2);
        sb.append(" , targetWidth:");
        sb.append(i3);
        sb.append(" ,targetHeight:");
        sb.append(i4);
        ALogger.i("resolution_opti", StringBuilderCache.release(sb));
        if (i > 0 && i2 > 0) {
            if (i3 > i4) {
                z = true;
            } else {
                z = false;
            }
            float fMax = Math.max(i3, i4);
            float fMax2 = Math.max(i, i2);
            float fMin = Math.min(i, i2);
            if (fMax2 <= fMax) {
                if (z) {
                    int i5 = (int) fMax2;
                    int i6 = (int) fMin;
                    return new Point(i5 - (i5 % 16), i6 - (i6 % 16));
                }
                int i7 = (int) fMin;
                int i8 = (int) fMax2;
                return new Point(i7 - (i7 % 16), i8 - (i8 % 16));
            }
            float f = (fMin / fMax2) * fMax;
            if (z) {
                int i9 = (int) fMax;
                int i10 = (int) f;
                return new Point(i9 - (i9 % 16), i10 - (i10 % 16));
            }
            int i11 = (int) f;
            int i12 = (int) fMax;
            return new Point(i11 - (i11 % 16), i12 - (i12 % 16));
        }
        return new Point(i3, i4);
    }

    public static Point LIZJ(int i, int i2, int i3, int i4) {
        int iLIZ;
        int i5;
        int i6;
        Point point = new Point(i3, i4);
        if (i > i2) {
            iLIZ = LIZ(i, i2);
        } else {
            iLIZ = LIZ(i2, i);
        }
        int i7 = (i / iLIZ) * 16;
        int i8 = (i2 / iLIZ) * 16;
        boolean z = false;
        int i9 = i8;
        int i10 = i7;
        while (true) {
            i5 = i10 * i9;
            i6 = i3 * i4;
            if (i5 >= i6) {
                break;
            }
            i10 += i7;
            i9 += i8;
            z = true;
        }
        if (z) {
            point.x = i10;
            point.y = i9;
        } else if (i5 != i6) {
            float f = i / i2;
            if (i4 > i3) {
                point.x = (int) (f * i4);
                point.y = i4;
            } else {
                point.x = i3;
                point.y = (int) (i3 / f);
            }
        }
        C630710Ohm value = C630740Ohp.LIZ.getValue();
        if (value.LIZ() && Math.min(i, i2) >= Math.min(i3, i4)) {
            String strLJ = value.LJ();
            AnchorVideoResolutionManager.LIZ.getClass();
            if (Intrinsics.areEqual(strLJ, AnchorVideoResolutionManager.LJII) && Math.min(value.LIZJ(), value.LIZIZ()) == Math.min(i3, i4) && Math.max(value.LIZJ(), value.LIZIZ()) == Math.max(i3, i4) && point.x * point.y >= value.LIZLLL()) {
                LiveMode liveMode = LiveMode.SCREEN_RECORD;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("x:");
                sb.append(point.x);
                sb.append(",y:");
                sb.append(point.y);
                sb.append(",tw:");
                sb.append(i3);
                sb.append(",th:");
                sb.append(i4);
                sb.append(",size:");
                sb.append(point.x * point.y);
                sb.append(",max:");
                sb.append(value.LIZLLL());
                CoreLinkTrace.LJIIJ("game_broadcast_core_trace_screen_shot_fix_size", StringBuilderCache.release(sb), liveMode);
                point.x = i;
                point.y = i2;
            }
        }
        return point;
    }
}
