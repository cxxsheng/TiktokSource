package X;

import android.graphics.Color;

/* renamed from: X.1Bny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2220031Bny {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        if ((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d) + (Color.blue(i) * 0.114d) < 127.0d) {
            return true;
        }
        return false;
    }
}
