package X;

import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;

/* renamed from: X.0jGM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278390jGM {
    public static void LIZ(Exception exc) {
        FeedCommonLogger.LIZ.LIZIZ("", exc);
    }

    public static void LIZJ(String str, String str2) {
        FeedCommonLogger.LIZ.i(str, str2);
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        FeedCommonLogger.LIZ.e(str, str2, th);
    }

    public static void LIZLLL(int i, String str, String str2) {
        FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
        if (!C464000I1j.LIZIZ()) {
            FeedCommonLogger.LJIIIIZZ().LJI(str, str2, null, null, null, i, null);
        }
    }
}
