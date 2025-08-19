package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556780qVN implements InterfaceC1556790qVO {
    public final C1556810qVQ LIZIZ(String creativeId) {
        AwemeRawAd awemeRawAdLIZIZ;
        Map<String, CardStruct> cardInfos;
        AwemeRawAd awemeRawAdLIZIZ2;
        Map<String, CardStruct> cardInfos2;
        CardStruct cardStruct;
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(creativeId);
        if (awemeLJIIJJI != null && awemeLJIIJJI.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI)) != null && (cardInfos = awemeRawAdLIZIZ.getCardInfos()) != null && cardInfos.containsKey("7") && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJIIJJI)) != null && (cardInfos2 = awemeRawAdLIZIZ2.getCardInfos()) != null && (cardStruct = cardInfos2.get("7")) != null) {
            AdCardServiceImpl.LIZ().setCloudGameCardInfo(cardStruct);
        }
        return new C1556810qVQ(this, awemeLJIIJJI);
    }

    @Override // X.InterfaceC1556790qVO
    public void onV3Event(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jSONObject, "com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.AdXPlayerDependImpl", "com.ss.android.ugc.aweme.ad_xplayer_impl.service_impl.AdXPlayerDependImpl", "onV3Event", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.os.Bundle LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6, java.lang.String r7, java.lang.String r8) {
        /*
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            if (r6 != 0) goto L8
            return r2
        L8:
            int r1 = r8.hashCode()
            r0 = -1745976628(0xffffffff97ee82cc, float:-1.5413407E-24)
            if (r1 == r0) goto Le3
            r0 = -1080702939(0xffffffffbf95c825, float:-1.1701704)
            if (r1 == r0) goto Ld7
            r0 = 1270270966(0x4bb6cbf6, float:2.3959532E7)
            if (r1 != r0) goto L23
            java.lang.String r0 = "xplayer_end_mask"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto Leb
        L23:
            r0 = 0
        L24:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r5 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r5 == 0) goto Ld6
            if (r0 == 0) goto L35
            java.lang.String r1 = "bundle_webview_background"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r2.putInt(r1, r0)
        L35:
            java.lang.String r0 = "url"
            r2.putString(r0, r7)
            java.lang.Long r0 = r5.getCreativeId()
            long r3 = X.C0G0D.LJII(r0)
            java.lang.String r0 = "ad_id"
            r2.putLong(r0, r3)
            java.lang.String r1 = "ad_type"
            java.lang.String r0 = r5.getType()
            r2.putString(r1, r0)
            java.lang.String r1 = "ad_system_origin"
            int r0 = r5.getSystemOrigin()
            r2.putInt(r1, r0)
            com.ss.android.ugc.aweme.app.SharePrefCache r0 = com.ss.android.ugc.aweme.app.SharePrefCache.inst()
            com.ss.android.ugc.aweme.app.SharePrefCacheItem r0 = r0.getJsActlogUrl()
            java.lang.Object r1 = r0.getCache()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "ad_js_url"
            r2.putString(r0, r1)
            java.lang.String r1 = "aweme_id"
            java.lang.String r0 = r6.getAid()
            r2.putString(r1, r0)
            java.lang.String r0 = "show_load_dialog"
            r3 = 0
            r2.putBoolean(r0, r3)
            java.lang.String r1 = "bundle_download_app_log_extra"
            java.lang.String r0 = r5.getLogExtra()
            r2.putString(r1, r0)
            java.lang.String r1 = "bundle_download_url"
            java.lang.String r0 = r5.getDownloadUrl()
            r2.putString(r1, r0)
            java.lang.String r0 = "bundle_web_url"
            r2.putString(r0, r7)
            java.lang.String r1 = "bundle_ad_quick_app_url"
            java.lang.String r0 = r5.getQuickAppUrl()
            r2.putString(r1, r0)
            java.lang.String r1 = "bundle_forbidden_jump"
            r0 = 1
            r2.putBoolean(r1, r0)
            java.lang.String r1 = "hide_web_button"
            boolean r0 = r5.isHideWebButton()
            r2.putBoolean(r1, r0)
            java.lang.String r0 = "bundle_show_download_status_bar"
            r2.putBoolean(r0, r3)
            java.lang.String r1 = "SM-G9550"
            java.lang.String r0 = android.os.Build.MODEL
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Ld1
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r0 = "BRAND"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r1.toLowerCase()
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "samsung"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto Ld6
        Ld1:
            java.lang.String r0 = "bundle_fix_webview"
            r2.putBoolean(r0, r3)
        Ld6:
            return r2
        Ld7:
            java.lang.String r0 = "xplayer_middle_hori_dialog"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L23
            java.lang.String r0 = "#00000000"
            goto L24
        Le3:
            java.lang.String r0 = "xplayer_middle_dialog"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L23
        Leb:
            java.lang.String r0 = "#88000000"
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1556780qVN.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, java.lang.String):android.os.Bundle");
    }

    @Override // X.InterfaceC1556790qVO
    public void onV1Event(String tag, String label, JSONObject jSONObject, String creativeId, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ(tag, label, creativeId, null, str, null);
        c19818112ZcLIZ.LJIIJ(jSONObject);
        c19818112ZcLIZ.LJIIIZ();
    }
}
