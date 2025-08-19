package X;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.aweme.commercialize.applink.AppLinkHelper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19808012Vf {
    public static final String LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "wx76fdd06dde311af3";
        }
        LIZ = (String) callScope.getCallResult().value;
    }

    public static final boolean LJ(Context context, C12VK appLinkModel, AppLinkEventConfig appLinkEventConfig, final Function0<Unit> function0) throws JSONException {
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "eventConfig");
        if (AdRouteOutCertExp.LIZ()) {
            JSONObject jSONObject = appLinkEventConfig.LJII;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            jSONObject.put("ticket", C12VS.LIZ(appLinkModel));
            C12VQ c12vqLIZ = C12VN.LIZ(appLinkEventConfig.LIZ());
            Intrinsics.checkNotNull(c12vqLIZ);
            Object obj = appLinkEventConfig.LJIIJ;
            AppLinkEventConfig appLinkEventConfig2 = c12vqLIZ.LIZ;
            appLinkEventConfig2.LJIIJ = obj;
            appLinkEventConfig2.LJII = jSONObject;
            appLinkEventConfig = c12vqLIZ.LIZ();
        }
        boolean z = AppLinkHelper.LIZ;
        C12WV c12wv = new C12WV() { // from class: X.12Vi
            @Override // X.C12WV
            public final void onSuccess() {
            }

            @Override // X.C12WV
            public final void onFailed() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        };
        Intrinsics.checkNotNullParameter(appLinkEventConfig, "appLinkEventConfig");
        if (!AppLinkHelper.LIZ) {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            AppLinkHelper.LIZLLL(application);
        }
        C19808412Vj.LIZ.getClass();
        boolean zLJFF = C19808412Vj.LJFF(context, appLinkModel, appLinkEventConfig, c12wv);
        if (zLJFF) {
            long j = appLinkModel.LIZIZ;
            int i = (int) (j ^ (j >>> 32));
            ConvertPageType convertPageType = ConvertPageType.OTHER_APP_PAGE;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Constants.PACKAGE_NAME, appLinkModel.LJI);
            C787810Uoa.LIZLLL(i, convertPageType, jSONObject2);
            long j2 = appLinkModel.LIZIZ;
            C787810Uoa.LIZIZ((int) (j2 ^ (j2 >>> 32)));
        }
        return zLJFF;
    }

    public static final boolean LIZJ(Context context, C19808212Vh c19808212Vh, AwemeRawAd awemeRawAd, WeChatMiniAppInfo weChatMiniAppInfo, Function0 function0) {
        if (context == null || awemeRawAd == null) {
            return false;
        }
        if (weChatMiniAppInfo == null && (weChatMiniAppInfo = awemeRawAd.getWeChatMiniAppInfo()) == null) {
            return false;
        }
        if (weChatMiniAppInfo.getWcOpenMethod() == 3) {
            return LIZ(context, c19808212Vh, awemeRawAd, weChatMiniAppInfo, function0);
        }
        return LIZIZ(context, c19808212Vh, awemeRawAd, weChatMiniAppInfo, function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0125 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(android.content.Context r6, X.C19808212Vh r7, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r8, com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo r9, kotlin.jvm.functions.Function0 r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19808012Vf.LIZ(android.content.Context, X.12Vh, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo, kotlin.jvm.functions.Function0):boolean");
    }

    public static final boolean LIZIZ(Context context, C19808212Vh c19808212Vh, AwemeRawAd awemeRawAd, WeChatMiniAppInfo weChatMiniAppInfo, Function0 function0) throws JSONException {
        long jLongValue;
        String string;
        C19808212Vh c19808212Vh2;
        String str;
        String str2;
        String wcMiniAppSdkUrl;
        String str3;
        if (awemeRawAd.isUseOpenUrl() && !TextUtils.isEmpty(awemeRawAd.getOpenUrl())) {
            Intent intent = new Intent();
            intent.setData(Uri.parse(awemeRawAd.getOpenUrl()));
            if (ToolUtils.isInstalledApp(context, intent)) {
                return false;
            }
        }
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        weChatMiniAppInfo.setCid(jLongValue);
        weChatMiniAppInfo.setLogExtra(awemeRawAd.getLogExtra());
        weChatMiniAppInfo.setPageUrl(awemeRawAd.getWebUrl());
        Long groupId = awemeRawAd.getGroupId();
        if (groupId == null || (string = groupId.toString()) == null) {
            string = "0";
        }
        weChatMiniAppInfo.setGroupId(string);
        if (c19808212Vh == null) {
            c19808212Vh2 = new C19808212Vh(0);
        } else {
            c19808212Vh2 = c19808212Vh;
        }
        String str4 = null;
        if (c19808212Vh != null) {
            str = c19808212Vh.LIZIZ;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            if (c19808212Vh != null) {
                str4 = c19808212Vh.LIZIZ;
            }
        } else {
            str4 = "button";
        }
        c19808212Vh2.LIZIZ = str4;
        if (c19808212Vh == null || (str2 = c19808212Vh.LIZ) == null) {
            str2 = "draw_ad";
        }
        c19808212Vh2.LIZ = str2;
        boolean zIsUseOpenUrl = awemeRawAd.isUseOpenUrl();
        Intrinsics.checkNotNullParameter(context, "context");
        int i = c19808212Vh2.LIZJ;
        if ((i != 2 && i != 25 && i != 45 && i != 38 && i != 6 && i != 76 && !zIsUseOpenUrl) || (wcMiniAppSdkUrl = weChatMiniAppInfo.getWcMiniAppSdkUrl()) == null || wcMiniAppSdkUrl.length() == 0 || weChatMiniAppInfo.getWcSkipType() != 2) {
            return false;
        }
        C12VM c12vm = new C12VM();
        String advId = weChatMiniAppInfo.getAdvId();
        String str5 = "";
        if (advId == null) {
            advId = "";
        }
        c12vm.LIZ = advId;
        String siteId = weChatMiniAppInfo.getSiteId();
        if (siteId == null) {
            siteId = "";
        }
        c12vm.LIZJ = siteId;
        String pageUrl = weChatMiniAppInfo.getPageUrl();
        if (pageUrl == null) {
            pageUrl = "";
        }
        c12vm.LIZIZ = pageUrl;
        String logExtra = weChatMiniAppInfo.getLogExtra();
        if (logExtra == null) {
            logExtra = "";
        }
        c12vm.LJII = logExtra;
        String wcMiniAppSdkUrl2 = weChatMiniAppInfo.getWcMiniAppSdkUrl();
        if (wcMiniAppSdkUrl2 == null) {
            wcMiniAppSdkUrl2 = "";
        }
        c12vm.LIZLLL = wcMiniAppSdkUrl2;
        String userName = weChatMiniAppInfo.getUserName();
        if (userName == null) {
            userName = "";
        }
        c12vm.LJIIIIZZ = userName;
        String path = weChatMiniAppInfo.getPath();
        if (path == null) {
            path = "";
        }
        c12vm.LJIIIZ = path;
        C12VO c12vo = new C12VO();
        c12vo.LIZ.LIZIZ = weChatMiniAppInfo.getCid();
        String logExtra2 = weChatMiniAppInfo.getLogExtra();
        if (logExtra2 != null) {
            str5 = logExtra2;
        }
        c12vo.LIZ.LJ = str5;
        c12vo.LIZ.LJIIJJI = c12vm;
        C12VK c12vkLIZ = c12vo.LIZ();
        C12VQ c12vq = new C12VQ();
        String str6 = c19808212Vh2.LIZ;
        AppLinkEventConfig appLinkEventConfig = c12vq.LIZ;
        appLinkEventConfig.LIZLLL = str6;
        appLinkEventConfig.LJ = c19808212Vh2.LIZIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("wc_skip_type", weChatMiniAppInfo.getWcSkipType());
        jSONObject.put("wc_open_method", 2);
        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) C21403418ij.LIZ).get(String.valueOf(weChatMiniAppInfo.getCid()));
        if (c21403318ii != null && (str3 = c21403318ii.LJIJ) != null) {
            jSONObject.put("card_name", str3);
        }
        c12vq.LIZ.LJII = jSONObject;
        return LJ(context, c12vkLIZ, c12vq.LIZ(), function0);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZLLL(android.content.Context r6, java.lang.String r7, java.lang.String r8, int r9, X.C1548480qHz r10, X.C1548490qI0 r11) {
        /*
            r0 = 0
            if (r7 == 0) goto L51
            if (r8 == 0) goto L51
            X.12VM r5 = new X.12VM
            r5.<init>()
            r5.LJIIIIZZ = r7
            r5.LJIIIZ = r8
            r5.LJIIJ = r9
            r4 = 1
            r3 = 0
            if (r10 == 0) goto L46
            java.lang.String r2 = r10.LJIILIIL()
            int r0 = r2.length()
            if (r0 <= 0) goto L46
        L1e:
            X.12VO r1 = new X.12VO
            r1.<init>()
            X.12VK r0 = r1.LIZ
            r0.LJIIIIZZ = r4
            boolean r0 = com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp.LIZ()
            if (r0 == 0) goto L30
            r1.LJFF(r2)
        L30:
            X.12VK r0 = r1.LIZ
            r0.LJIIJJI = r5
            X.12VK r1 = r1.LIZ()
            X.12VQ r0 = new X.12VQ
            r0.<init>()
            com.ss.android.ad.applinksdk.model.AppLinkEventConfig r0 = r0.LIZ()
            boolean r0 = LJ(r6, r1, r0, r3)
            return r0
        L46:
            if (r11 == 0) goto L4e
            java.lang.String r2 = r11.LJIIIZ()
            if (r2 != 0) goto L1e
        L4e:
            java.lang.String r2 = ""
            goto L1e
        L51:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19808012Vf.LIZLLL(android.content.Context, java.lang.String, java.lang.String, int, X.0qHz, X.0qI0):boolean");
    }
}
