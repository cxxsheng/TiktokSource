package X;

import com.ss.android.ugc.aweme.ad.feed.ad3dvideo.IAdFeed3dVideoService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.telvideo.AdEffect3dVideoTurnaroundComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LynxResourcePreload;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569330qpc implements InterfaceC1573090qvg, InterfaceC1573360qw7 {
    public final C146D a;
    public AdEffect3dVideoTurnaroundComponent b;

    @Override // X.InterfaceC1573350qw6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void LIZJ() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void onUnBind() {
    }

    @Override // X.InterfaceC1573350qw6
    public final void onBind() {
        AdEffect3dVideoTurnaroundComponent adEffect3dVideoTurnaroundComponent = new AdEffect3dVideoTurnaroundComponent(this.a);
        this.b = adEffect3dVideoTurnaroundComponent;
        adEffect3dVideoTurnaroundComponent.LJJIIZ();
    }

    @Override // X.InterfaceC1573090qvg
    public final String LIZIZ() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        LynxResourcePreload lynxResourcePreload;
        List<String> urlList;
        C146D c146d = this.a;
        if (c146d != null && (aweme = c146d.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (lynxResourcePreload = awemeRawAdLIZIZ.getLynxResourcePreload()) != null) {
            IAdFeed3dVideoService.LIZ.getClass();
            IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
            if (iAdFeed3dVideoServiceLIZ != null) {
                UrlModel alphaVideoUrl = lynxResourcePreload.getAlphaVideoUrl();
                if (alphaVideoUrl != null) {
                    urlList = alphaVideoUrl.getUrlList();
                } else {
                    urlList = null;
                }
                String strLIZLLL = iAdFeed3dVideoServiceLIZ.LIZLLL(urlList);
                if (strLIZLLL == null || !new File(strLIZLLL).exists()) {
                    return null;
                }
                return strLIZLLL;
            }
        }
        return null;
    }

    @Override // X.InterfaceC1573090qvg
    public final JSONArray LJFF() throws JSONException {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        LynxResourcePreload lynxResourcePreload;
        String strLIZLLL;
        C146D c146d = this.a;
        if (c146d == null || (aweme = c146d.getAweme()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (lynxResourcePreload = awemeRawAdLIZIZ.getLynxResourcePreload()) == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        List<UrlModel> alphaVideoUrls = lynxResourcePreload.getAlphaVideoUrls();
        if (alphaVideoUrls != null) {
            for (UrlModel urlModel : alphaVideoUrls) {
                IAdFeed3dVideoService.LIZ.getClass();
                IAdFeed3dVideoService iAdFeed3dVideoServiceLIZ = IAdFeed3dVideoService.Companion.LIZ();
                if (iAdFeed3dVideoServiceLIZ == null || (strLIZLLL = iAdFeed3dVideoServiceLIZ.LIZLLL(urlModel.getUrlList())) == null || !new File(strLIZLLL).exists()) {
                    strLIZLLL = null;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", urlModel.getUri());
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZLLL);
                jSONArray.put(jSONObject);
            }
        }
        if (jSONArray.length() == 0) {
            return null;
        }
        return jSONArray;
    }

    @Override // X.InterfaceC1573360qw7
    public final void LJJIIJZLJL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public C1569330qpc(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.a = provider;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0079  */
    @Override // X.InterfaceC1573360qw7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1569150qpK r15) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1569330qpc.LJ(X.0qpK):void");
    }
}
