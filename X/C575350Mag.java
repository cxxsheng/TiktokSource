package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPicBindReportMob;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575350Mag {
    public static final /* synthetic */ int LIZ = 0;

    public static C575360Mah LIZLLL(boolean z) {
        if (((Number) StoryPicBindReportMob.LIZ.getValue()).intValue() == 0) {
            return null;
        }
        return new C575360Mah(z, SystemClock.elapsedRealtimeNanos(), 32762);
    }

    public static void LIZ(C575360Mah c575360Mah, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (c575360Mah != null) {
            c575360Mah.LJII = SystemClock.elapsedRealtimeNanos();
            c575360Mah.LJIIJ = type;
        }
    }

    public static void LIZIZ(C575360Mah c575360Mah, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (c575360Mah != null) {
            c575360Mah.LJIIIIZZ = SystemClock.elapsedRealtimeNanos();
            c575360Mah.LJIIIZ = type;
        }
    }

    public static void LIZJ(C575360Mah c575360Mah, String size) {
        boolean z;
        Intrinsics.checkNotNullParameter(size, "size");
        if (size.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c575360Mah != null) {
                c575360Mah.LJIILJJIL = "origin";
            }
        } else {
            if (c575360Mah == null) {
                return;
            }
            c575360Mah.LJIILJJIL = size;
        }
    }
}
