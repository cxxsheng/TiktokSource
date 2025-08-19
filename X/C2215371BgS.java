package X;

import android.app.AppOpsManager;

/* renamed from: X.1BgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215371BgS {
    public static int LIZ(AppOpsManager appOpsManager, String str, int i, String str2) {
        return appOpsManager.noteOp(str, i, str2);
    }

    public static int LIZIZ(AppOpsManager appOpsManager, String str, int i, String str2) {
        return appOpsManager.noteOpNoThrow(str, i, str2);
    }
}
