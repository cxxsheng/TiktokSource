package X;

import com.ss.bduploader.BDImageXInfo;

/* renamed from: X.18Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21299418Gv {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final C531010KlM LIZLLL;

    public C21299418Gv(BDImageXInfo bDImageXInfo, C531010KlM c531010KlM) {
        String str;
        Integer numValueOf;
        if (bDImageXInfo != null) {
            str = bDImageXInfo.mImageTosKey;
        } else {
            str = null;
        }
        this.LIZ = str;
        if (bDImageXInfo != null) {
            numValueOf = Integer.valueOf(bDImageXInfo.mFileIndex);
        } else {
            numValueOf = null;
        }
        this.LIZIZ = numValueOf;
        this.LIZJ = bDImageXInfo != null ? bDImageXInfo.mMetaInfo : null;
        this.LIZLLL = c531010KlM;
    }
}
