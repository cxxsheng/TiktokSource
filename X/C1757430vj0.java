package X;

import com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0vj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757430vj0 implements AdTrackUrlsHandler {
    public AdTrackUrlsHandler LIZ;

    @Override // com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler
    public final void adTrackUrls(List<String> list, JSONObject jSONObject) {
        AdTrackUrlsHandler adTrackUrlsHandler = this.LIZ;
        if (adTrackUrlsHandler != null) {
            adTrackUrlsHandler.adTrackUrls(list, jSONObject);
        }
    }
}
