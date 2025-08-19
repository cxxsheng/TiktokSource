package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

/* renamed from: X.1IW3, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IW3 {

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public UrlModel LIZ;

    @SerializedName("high")
    public UrlModel LIZIZ;

    public final UrlModel LIZIZ() {
        return this.LIZ;
    }

    public C1IW3(InterfaceC965750b86 interfaceC965750b86) {
        if (interfaceC965750b86 == null) {
            return;
        }
        this.LIZ = LIZ(interfaceC965750b86.LIZ());
        this.LIZIZ = LIZ(interfaceC965750b86.getHigh());
    }

    public static UrlModel LIZ(C1IW2 c1iw2) {
        if (c1iw2 == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setHeight(Integer.valueOf(c1iw2.getHeight()));
        urlModel.setUri(c1iw2.getUri());
        urlModel.setUrlKey(c1iw2.getUrlKey());
        urlModel.setUrlList(c1iw2.getUrlList());
        urlModel.setWidth(Integer.valueOf(c1iw2.getWidth()));
        return urlModel;
    }
}
