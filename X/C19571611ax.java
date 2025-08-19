package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AppRawData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19571611ax implements InterfaceC19773912Ic {
    public InterfaceC19568211aP LIZ;

    @Override // X.InterfaceC19773912Ic
    public final ITTDownloader getDownloader() {
        return AppDownloadServiceDelegate.LJIIL().LJIIJ();
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJIIIZ() {
        return C19571211at.LIZIZ(C19571211at.LIZ, "lynx_landing_page", false, true, false, null, null, null, null, 208);
    }

    @Override // X.InterfaceC19773912Ic
    public final void LIZLLL(boolean z) {
        C19571211at.LIZIZ = z;
    }

    @Override // X.InterfaceC19773912Ic
    public final void LJIILL(PkgInfos pkgInfos) {
        C19571211at.LIZJ = pkgInfos;
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJII(AwemeRawAd awemeRawAd) {
        return C19571211at.LIZ("comment_end_ad", null, null, awemeRawAd);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJIILIIL(AwemeRawAd awemeRawAd) {
        return C19571211at.LIZ("comment_first_ad", null, null, awemeRawAd);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJI(AdDownloadEventConfig.Builder builder) {
        builder.setQuickAppEventTag("comment_end_ad");
        return builder.build();
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJIIJJI(AwemeRawAd awemeRawAd) {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag("homepage_ad");
        builder.setClickItemTag("homepage_ad");
        builder.setIsEnableV3Event(false);
        builder.setExtraEventObject(awemeRawAd);
        builder.setQuickAppEventTag("homepage_ad");
        Intrinsics.checkNotNull(builder);
        return C19571211at.LIZLLL(builder);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadController LJIIZILJ(AwemeRawAd rawAd) {
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        return C19571311au.LIZ(rawAd.getLinkMode(), rawAd.getDownloadMode(), rawAd.getLogExtra(), true, true, false, false);
    }

    @Override // X.InterfaceC19773912Ic
    public final void LIZIZ(DownloadModel downloadModel) {
        C1233330i5g c1233330i5g = C1233330i5g.LIZ;
        synchronized (c1233330i5g) {
            if (!AccountProxyService.userService().isLogin()) {
                C1233330i5g.LIZIZ.storeLong("key_download_not_login", System.currentTimeMillis());
                return;
            }
            long j = C1233330i5g.LIZIZ.getLong("key_download_not_login", -1L);
            if (j > 0) {
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
                calendar.set(11, 0);
                calendar.set(13, 0);
                calendar.set(12, 0);
                calendar.set(14, 0);
                if (j >= calendar.getTimeInMillis()) {
                    Calendar calendar2 = Calendar.getInstance();
                    Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
                    calendar2.set(11, 24);
                    calendar2.set(13, 0);
                    calendar2.set(12, 0);
                    calendar2.set(14, 0);
                    if (j < calendar2.getTimeInMillis()) {
                        return;
                    }
                }
            }
            if (downloadModel != null && !ToolUtils.isInstalledApp(downloadModel)) {
                c1233330i5g.LIZ();
            }
        }
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadController LJIJ(int i, String str) {
        return C19571311au.LIZ(0, i, str, true, true, false, false);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadModel createDownloadModel(Context context, AwemeRawAd awemeRawAd) {
        return C19571511aw.LIZ.LIZ(awemeRawAd, false, null);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadModel LJIIJ(AwemeRawAd awemeRawAd, AppRawData appRawData) {
        long jLongValue;
        String id;
        Long longOrNull;
        C19571511aw c19571511aw = C19571511aw.LIZ;
        if (appRawData == null) {
            return null;
        }
        long jLongValue2 = 0;
        try {
            id = appRawData.getId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.fac.dow11", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (id != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(id)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String openUrl = awemeRawAd.getOpenUrl();
        Long groupId = awemeRawAd.getGroupId();
        if (groupId != null) {
            jLongValue2 = groupId.longValue();
        }
        String logExtra = awemeRawAd.getLogExtra();
        String pkgName = appRawData.getPkgName();
        String downloadUrl = appRawData.getDownloadUrl();
        String appIcon = awemeRawAd.getAppIcon();
        return C19571511aw.LIZIZ(c19571511aw, jLongValue, jLongValue2, false, logExtra, downloadUrl, appRawData.getQuickAppUrl(), new DeepLink(openUrl, awemeRawAd.getWebUrl(), awemeRawAd.getWebTitle()), pkgName, appRawData.getName(), appIcon, null, false, 0, null, null, null, null, 0L, null, null, false, 2096132);
    }

    @Override // X.InterfaceC19773912Ic
    public final DownloadEventConfig LJIIL(DownloadEventConfig downloadEventConfig, String str) throws JSONException {
        if (downloadEventConfig == null) {
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setRefer("default");
            downloadEventConfig = builder.build();
        }
        JSONObject extraJson = downloadEventConfig.getExtraJson();
        if (extraJson == null) {
            extraJson = new JSONObject();
        }
        try {
            extraJson.put("business_tag", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.dep.dow73", "abustag", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (downloadEventConfig instanceof AdDownloadEventConfig) {
            ((AdDownloadEventConfig) downloadEventConfig).setExtraJson(extraJson);
        }
        HashMap map = new HashMap();
        map.put("business_tag", str);
        map.put("download_scene", String.valueOf(downloadEventConfig.getDownloadScene()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_download_business_tag", map, "com.ss.android.ugc.aweme.ad.download.depend.DownloadDependImpl", "com.ss.android.ugc.aweme.ad.download.depend.DownloadDependImpl", "addBusinessTag", "(Lcom/ss/android/download/api/download/DownloadEventConfig;Ljava/lang/String;)Lcom/ss/android/download/api/download/DownloadEventConfig;", "0");
        return downloadEventConfig;
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJFF(AwemeRawAd awemeRawAd, String str, String str2) {
        return C19571211at.LIZ(str, str2, null, awemeRawAd);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadController LJIJJ(int i, int i2, String str) {
        return C19571311au.LIZ(i, i2, str, true, false, false, false);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJIILJJIL(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        return C19571211at.LIZ(str, str2, jSONObject, awemeRawAd);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJIJI(String str, AwemeRawAd awemeRawAd, String str2, Boolean bool) {
        PkgInfos pkgInfos;
        Object objCreateFailure;
        boolean zBooleanValue = bool.booleanValue();
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        builder.setClickStartTag(str);
        builder.setClickPauseTag(str);
        builder.setClickContinueTag(str);
        builder.setClickInstallTag(str);
        builder.setClickOpenTag(str);
        builder.setIsEnableV3Event(false);
        builder.setExtraEventObject(new C19568111aO(awemeRawAd, str2, (JSONObject) null));
        builder.setQuickAppEventTag(str);
        builder.setRefer(str2);
        if (awemeRawAd != null && (pkgInfos = awemeRawAd.getPkgInfos()) != null) {
            try {
                builder.hasShowPkgInfo(zBooleanValue);
                builder.setAppPkgInfo(FastJSONObject.anyToJSONObject(GsonUtil.getGson(), pkgInfos));
                objCreateFailure = builder;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.do.fac.dow54", "caddowewref4andpki", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        AdDownloadEventConfig adDownloadEventConfigBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(adDownloadEventConfigBuild, "build(...)");
        return adDownloadEventConfigBuild;
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadEventConfig LJ(String str, String str2, JSONObject jSONObject, boolean z, boolean z2) {
        AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
        builder.setRefer(str);
        builder.setClickButtonTag(str2);
        builder.setClickStartLabel("click_start");
        builder.setClickPauseLabel("click_pause");
        builder.setClickContinueLabel("click_continue");
        builder.setClickInstallLabel("click_install");
        builder.setDownloadScene(0);
        builder.setExtraJson(jSONObject);
        builder.setIsEnableClickEvent(z);
        builder.setIsEnableV3Event(z2);
        Intrinsics.checkNotNull(builder);
        return C19571211at.LIZLLL(builder);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadModel LJIILLIIL(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        return C19571511aw.LIZIZ(C19571511aw.LIZ, j, j2, false, null, str, null, null, str2, str3, null, null, false, 0, null, null, null, jSONObject, 0L, null, null, false, 2031208);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadModel LIZJ(String creativeId, String groupId, String str, String str2, String str3, String str4, String str5, String str6, String str7) throws NumberFormatException {
        long j;
        long j2;
        JSONObject jSONObject;
        C19571511aw c19571511aw = C19571511aw.LIZ;
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        try {
            j = Long.parseLong(creativeId);
            try {
                j2 = Long.parseLong(groupId);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.fac.dow11", "cdowmodwadexd", "java/lang/Exception", ProfileManager.VERSION);
                j2 = 0;
                jSONObject = new JSONObject(str7);
                return C19571511aw.LIZIZ(c19571511aw, j, j2, false, str, str2, str6, new DeepLink(str5, "", ""), str3, str4, null, null, false, 0, null, null, null, jSONObject, 0L, null, null, false, 2031108);
            }
        } catch (Exception e2) {
            e = e2;
            j = 0;
        }
        try {
            jSONObject = new JSONObject(str7);
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ad.do.fac.dow11", "cdowmodwadexd", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        return C19571511aw.LIZIZ(c19571511aw, j, j2, false, str, str2, str6, new DeepLink(str5, "", ""), str3, str4, null, null, false, 0, null, null, null, jSONObject, 0L, null, null, false, 2031108);
    }

    @Override // X.InterfaceC19773912Ic
    public final AdDownloadModel LJIIIIZZ(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list) {
        return C19571511aw.LIZIZ(C19571511aw.LIZ, j, 0L, true, str2, str, str8, new DeepLink(str5, str6, str7), str3, str4, null, null, false, 0, null, null, list, null, -1L, null, null, false, 1932802);
    }

    @Override // X.InterfaceC19773912Ic
    public final void LIZ(Context context, String str, String str2, long j, String str3, String str4, String str5, int i, int i2, String str6, boolean z) {
        InterfaceC19568211aP interfaceC19568211aP = this.LIZ;
        if (interfaceC19568211aP != null) {
            interfaceC19568211aP.LIZ(context, str, str2, j, str3, str4, str5, i, i2, str6, z);
        }
    }
}
