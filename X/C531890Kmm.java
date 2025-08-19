package X;

import com.ss.bduploader.BDVideoInfo;

/* renamed from: X.0Kmm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531890Kmm {
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C531890Kmm(BDVideoInfo bDVideoInfo) {
        String str;
        String str2;
        Long lValueOf;
        String str3;
        if (bDVideoInfo != null) {
            str = bDVideoInfo.mVideoId;
        } else {
            str = null;
        }
        this.LIZ = str;
        if (bDVideoInfo != null) {
            str2 = bDVideoInfo.mCoverUri;
        } else {
            str2 = null;
        }
        this.LIZIZ = str2;
        if (bDVideoInfo != null) {
            lValueOf = Long.valueOf(bDVideoInfo.mErrorCode);
        } else {
            lValueOf = null;
        }
        this.LIZJ = lValueOf;
        if (bDVideoInfo != null) {
            str3 = bDVideoInfo.mErrorMsg;
        } else {
            str3 = null;
        }
        this.LIZLLL = str3;
        this.LJ = bDVideoInfo != null ? bDVideoInfo.mVideoMediaInfo : null;
    }
}
