package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;

/* renamed from: X.0Rbg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703370Rbg {
    public final MusicModel LIZ;
    public String LIZIZ;

    public final boolean LIZ() {
        String strLIZIZ;
        UrlModel url;
        String urlKey;
        UrlModel url2;
        if (this.LIZ != null && this.LIZIZ != null) {
            InterfaceC2259851DQm interfaceC2259851DQmLJ = IMusicExternalServiceKt.LIZ().LJ();
            String strLIZIZ2 = null;
            if (interfaceC2259851DQmLJ != null) {
                String str = this.LIZIZ;
                MusicModel musicModel = this.LIZ;
                if (musicModel != null && (url2 = musicModel.getUrl()) != null) {
                    urlKey = url2.getUrlKey();
                } else {
                    urlKey = null;
                }
                strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(str, urlKey);
            } else {
                strLIZIZ = null;
            }
            if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
                InterfaceC2259851DQm interfaceC2259851DQmLJ2 = IMusicExternalServiceKt.LIZ().LJ();
                if (interfaceC2259851DQmLJ2 != null) {
                    String str2 = this.LIZIZ;
                    MusicModel musicModel2 = this.LIZ;
                    if (musicModel2 != null && (url = musicModel2.getUrl()) != null) {
                        strLIZIZ2 = url.getUrlKey();
                    }
                    strLIZIZ2 = interfaceC2259851DQmLJ2.LIZIZ(str2, strLIZIZ2);
                }
                this.LIZIZ = String.valueOf(strLIZIZ2);
                return true;
            }
            return false;
        }
        return false;
    }

    public C703370Rbg(MusicModel musicModel, String str) {
        this.LIZ = musicModel;
        this.LIZIZ = str;
    }
}
