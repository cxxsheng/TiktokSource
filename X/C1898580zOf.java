package X;

import com.ss.android.agilelogger.ALog;

/* renamed from: X.0zOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898580zOf {
    public static volatile ALog.LogInstance LIZ;

    public static ALog.LogInstance LIZ() {
        if (LIZ == null) {
            LIZ = ALog.createInstance("creative_tools", C2268221DjV.LIZIZ());
        }
        return LIZ;
    }
}
