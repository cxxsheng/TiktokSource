package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.IMLongCoverSizeSetting;
import kotlin.Pair;

/* renamed from: X.18p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21442418p1 {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZLLL(C1744940vOr c1744940vOr) {
        int i;
        int iLJ = IMLongCoverSizeSetting.LIZ().LJ();
        int iLIZLLL = IMLongCoverSizeSetting.LIZ().LIZLLL();
        if (c1744940vOr != null && c1744940vOr.LIZ > 0 && (i = c1744940vOr.LIZIZ) > 0 && i <= iLJ) {
            return new Pair(String.valueOf(i), String.valueOf((int) (iLIZLLL * (i / iLJ))));
        }
        return new Pair(String.valueOf(iLJ), String.valueOf(iLIZLLL));
    }

    public static Pair LIZJ(C1744940vOr c1744940vOr) {
        int i;
        int iLIZIZ = IMLongCoverSizeSetting.LIZ().LIZIZ();
        int iLIZ = IMLongCoverSizeSetting.LIZ().LIZ();
        if (c1744940vOr != null && (i = c1744940vOr.LIZ) > 0 && c1744940vOr.LIZIZ > 0 && i <= iLIZIZ) {
            return new Pair(String.valueOf(i), String.valueOf((int) (iLIZ * (i / iLIZIZ))));
        }
        return new Pair(String.valueOf(iLIZIZ), String.valueOf(IMLongCoverSizeSetting.LIZ().LIZ()));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0150  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<com.ss.bduploader.BDVideoUploader, kotlin.Pair<java.lang.Long, java.lang.String>> LIZIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2 r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21442418p1.LIZIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2, java.lang.String, boolean):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0137  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<com.ss.bduploader.BDImageUploader, kotlin.Pair<java.lang.Long, java.lang.String>> LIZ(X.C1744840vOh r13, com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2 r14, int r15, java.lang.String r16, X.C1744940vOr r17) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21442418p1.LIZ(X.0vOh, com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadConfigV2, int, java.lang.String, X.0vOr):kotlin.Pair");
    }
}
