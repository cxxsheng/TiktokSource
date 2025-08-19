package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;

/* renamed from: X.0vOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744830vOg {
    public boolean LIZ;
    public String LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public C558620Lon LJ;
    public ImResCacheModel LJFF;
    public UrlModel LJI;
    public EncryptUrlModel LJII;
    public EncryptedVideoContent LJIIIIZZ;
    public boolean LJIIIZ;

    public final EncryptedVideoContent LIZ() {
        if (this.LIZLLL) {
            return this.LJIIIIZZ;
        }
        ImResCacheModel imResCacheModel = this.LJFF;
        if (imResCacheModel != null) {
            return imResCacheModel.getEncryptedVideoContent();
        }
        return null;
    }

    public final UrlModel LIZIZ() {
        if (this.LIZLLL) {
            return this.LJI;
        }
        ImResCacheModel imResCacheModel = this.LJFF;
        if (imResCacheModel != null) {
            return imResCacheModel.getImageContent();
        }
        return null;
    }
}
