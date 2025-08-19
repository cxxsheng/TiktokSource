package X;

import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;

/* renamed from: X.0jzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306550jzm {
    public final TeenAlbumInfo LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final String LIZ() {
        String albumId;
        TeenAlbumInfo teenAlbumInfo = this.LIZ;
        if (teenAlbumInfo == null || (albumId = teenAlbumInfo.getAlbumId()) == null) {
            return "";
        }
        return albumId;
    }

    public C1306550jzm(TeenAlbumInfo teenAlbumInfo, int i, int i2) {
        int fakeAlbumType;
        this.LIZ = teenAlbumInfo;
        this.LIZIZ = i;
        this.LIZJ = i2;
        if (teenAlbumInfo != null) {
            fakeAlbumType = teenAlbumInfo.getFakeAlbumType();
        } else {
            fakeAlbumType = 0;
        }
        this.LIZLLL = fakeAlbumType;
    }
}
