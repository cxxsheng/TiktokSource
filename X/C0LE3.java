package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LE3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LE3 {
    public static boolean LIZIZ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        int i = shareData.LJFF & 255;
        if (i == 5) {
            Aweme aweme = shareData.LJJJLIIL;
            if (aweme == null) {
                return false;
            }
            if (aweme.isMultiImage()) {
                if (C0LEE.LJIIJ().getImageUseNewStyle() != 1) {
                    return false;
                }
            } else if (C0LEE.LJIIJ().getVideoUseNewStyle() != 1) {
                return false;
            }
            return true;
        }
        if (i == 1) {
            if (C0LEE.LJIIJ().getImageUseNewStyle() != 1) {
                return false;
            }
            return true;
        }
        if (i == 2) {
            if (C0LEE.LJIIJ().getVideoUseNewStyle() != 1) {
                return false;
            }
            return true;
        }
        if (i != 7 || C0LEE.LJIIJ().getTextUseNewStyle() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService r12, com.ss.android.ugc.aweme.common.BaseShareContext r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LE3.LIZ(com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService, com.ss.android.ugc.aweme.common.BaseShareContext, java.util.Map):void");
    }
}
