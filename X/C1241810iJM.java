package X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0iJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241810iJM {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);

    public static void LIZ(String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if (str != null) {
            C1239070iEw.LJ(str, "#local_uid#");
        }
        if (str2 != null) {
            C1239070iEw.LJ(str2, "#local_did#");
        }
        if (str3 != null) {
            C1239070iEw.LJ(str3, "#local_session_id#");
        }
    }
}
