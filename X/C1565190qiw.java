package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.PoiProxyImpl;
import com.ss.android.ugc.aweme.poi.utils.IPoiProxy;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565190qiw extends AbsAdRouterHandler {
    public static final /* synthetic */ int LJJLIIIJJI = 0;

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return "local_open_url_poi";
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ != null) {
            if (awemeRawAdLIZIZ.getOriginalSystemOrigin() == 72 && StringExtKt.isNotNullOrEmpty(awemeRawAdLIZIZ.getOpenUrl())) {
                return true;
            }
            return false;
        }
        return StringExtKt.isNotNullOrEmpty(this.LIZIZ.LIZJ.LIZ);
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() throws JSONException {
        Long lValueOf;
        String str;
        JSONObject jSONObject;
        if (LIZLLL() != null) {
            if (Intrinsics.areEqual("/goodsdetail", LJIIIZ().getPath())) {
                C1554520qRj c1554520qRj = this.LIZIZ;
                Context contextLJFF = LJFF();
                Uri uri = Uri.parse(LJIIIIZZ());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                return C1565200qix.LIZ(c1554520qRj, contextLJFF, uri, AwemeRawAdExtensions.LIZIZ(LIZLLL()));
            }
            return C1565200qix.LIZIZ(LJFF(), this.LIZIZ, LIZLLL());
        }
        C1554520qRj params = this.LIZIZ;
        Context contextLJFF2 = LJFF();
        Intrinsics.checkNotNullParameter(params, "params");
        String str2 = params.LIZJ.LIZ;
        if (str2.length() != 0 && C1565200qix.LIZJ(str2)) {
            Uri uriBuild = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uriBuild, "parse(...)");
            if (Intrinsics.areEqual("/goodsdetail", uriBuild.getPath())) {
                C1558850qYi c1558850qYi = params.LIZ;
                String strGenerateSession = null;
                if (c1558850qYi != null) {
                    lValueOf = Long.valueOf(c1558850qYi.LIZIZ);
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                C1558850qYi c1558850qYi2 = params.LIZ;
                if (c1558850qYi2 != null) {
                    str = c1558850qYi2.LIZJ;
                } else {
                    str = null;
                }
                if (strValueOf.length() != 0 && str != null && str.length() != 0) {
                    String queryParameter = uriBuild.getQueryParameter("common_extra");
                    if (queryParameter != null && queryParameter.length() != 0) {
                        jSONObject = new JSONObject(queryParameter);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.isNull("cid")) {
                        jSONObject.put("cid", strValueOf);
                    }
                    if (jSONObject.isNull("log_extra")) {
                        jSONObject.put("log_extra", str);
                    }
                    IPoiProxy iPoiProxyLJIIL = PoiProxyImpl.LJIIL();
                    if (iPoiProxyLJIIL != null) {
                        strGenerateSession = iPoiProxyLJIIL.generateSession(MapsKt__MapsKt.hashMapOf(TuplesKt.to("cid", strValueOf), TuplesKt.to("log_extra", str)));
                    }
                    uriBuild = AbstractC1566370qkq.LJJIIJ(uriBuild, "common_extra").buildUpon().appendQueryParameter("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("trace_session_id", strGenerateSession).build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                }
            }
            Uri uriBuild2 = uriBuild.buildUpon().appendQueryParameter("ad_creativeid", String.valueOf(params.LIZ.LIZIZ)).appendQueryParameter("ad_logextra", params.LIZ.LIZJ).build();
            Intrinsics.checkNotNull(uriBuild2);
            SmartRouter.buildRoute(contextLJFF2, C1565200qix.LIZLLL(uriBuild2, params).toString()).open();
            return true;
        }
        return false;
    }
}
