package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WW {
    public final C1515990pRa LIZ;
    public final InterfaceC1515760pRD LIZIZ;
    public final C11WX LIZJ;

    public final void LIZ(Context context, JSONObject jSONObject) throws JSONException, NumberFormatException {
        AdDownloadEventConfig adDownloadEventConfigBuild;
        HashMap map;
        long j;
        Long longOrNull;
        JSONObject jSONObjectOptJSONObject;
        if (context != null && jSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            C11WX c11wx = this.LIZJ;
            c11wx.LIZJ(jSONObjectOptJSONObject2);
            AdDownloadModel adDownloadModelLIZIZ = c11wx.LIZIZ();
            AdDownloadController.Builder builder = new AdDownloadController.Builder();
            builder.setLinkMode(c11wx.LJIL);
            builder.setDownloadMode(c11wx.LJIJI);
            int i = 1;
            builder.setIsEnableBackDialog(true);
            builder.setIsEnableMultipleDownload(c11wx.LJIILLIIL);
            builder.setEnableShowComplianceDialog(!c11wx.LJJIIZI);
            AdDownloadController adDownloadControllerBuild = builder.build();
            if (c11wx.LJIIL) {
                int i2 = c11wx.LJJIFFI;
                if (i2 != -1 && i2 != 1) {
                    String str = c11wx.LJIILJJIL;
                    String str2 = c11wx.LJIILL;
                    if (i2 != -1) {
                        i = i2;
                    }
                    boolean z = c11wx.LJJII;
                    AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
                    builder2.setClickButtonTag(str);
                    builder2.setClickItemTag(str);
                    builder2.setClickStartLabel("click_start");
                    builder2.setClickPauseLabel("click_pause");
                    builder2.setClickContinueLabel("click_continue");
                    builder2.setClickInstallLabel("click_install");
                    builder2.setClickOpenLabel("click_open");
                    builder2.setStorageDenyLabel("storage_deny");
                    builder2.setRefer(str2);
                    builder2.setIsEnableClickEvent(z);
                    builder2.setDownloadScene(i);
                    builder2.setIsEnableV3Event(false);
                    adDownloadEventConfigBuild = builder2.build();
                } else {
                    String str3 = c11wx.LJIILJJIL;
                    String str4 = c11wx.LJIILL;
                    if (i2 != -1) {
                        i = i2;
                    }
                    adDownloadEventConfigBuild = C11WX.LIZ(i, str3, str4);
                }
            } else {
                String str5 = c11wx.LJIILJJIL;
                String str6 = c11wx.LJIILL;
                AdDownloadEventConfig.Builder builder3 = new AdDownloadEventConfig.Builder();
                builder3.setClickItemTag(str5);
                builder3.setClickButtonTag(str5);
                builder3.setRefer(str6);
                builder3.setDownloadScene(0);
                builder3.setIsEnableClickEvent(true);
                builder3.setIsEnableV3Event(false);
                adDownloadEventConfigBuild = builder3.build();
            }
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("extParam")) != null) {
                adDownloadEventConfigBuild.setExtraEventObject(new C934550aJm(jSONObjectOptJSONObject.optString("refer"), jSONObjectOptJSONObject.optJSONObject("ad_extra_data"), 60));
            }
            if (jSONObject.has("tag")) {
                adDownloadEventConfigBuild.setClickButtonTag(jSONObject.optString("tag"));
            }
            if (TextUtils.equals(jSONObject.optString("tag", ""), "live_ad") && adDownloadModelLIZIZ.getId() == 0) {
                adDownloadModelLIZIZ.setAdId(c11wx.hashCode());
            }
            C1515990pRa c1515990pRa = this.LIZ;
            c1515990pRa.getClass();
            if (adDownloadModelLIZIZ != null) {
                if (c11wx.LJJ) {
                    String str7 = c11wx.LJIIJ;
                    if (str7 != null) {
                        DownloadStatusChangeListener c11q9 = (DownloadStatusChangeListener) ((HashMap) c1515990pRa.LIZJ).get(str7);
                        if (c11q9 == null) {
                            c11q9 = new C11Q9(c1515990pRa, adDownloadModelLIZIZ, jSONObjectOptJSONObject2);
                            ((HashMap) c1515990pRa.LIZJ).put(str7, c11q9);
                        }
                        TTDownloader.inst(context).getDownloadConfigure().setDownloadNetworkFactory(new C1518510pVe());
                        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(context).getAdWebViewDownloadManager();
                        boolean z2 = c11wx.LJJI;
                        String creativeId = c11wx.LIZIZ;
                        String str8 = c11wx.LJIIZILJ;
                        String strLIZLLL = c11wx.LIZLLL();
                        String str9 = c11wx.LJ;
                        String str10 = c11wx.LJI;
                        String str11 = c11wx.LJJIII;
                        String str12 = c11wx.LJIJJ;
                        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                        JSONObject jSONObject2 = new JSONObject();
                        if (!TextUtils.isEmpty(null)) {
                            map = new HashMap();
                            map.put("User-Agent", null);
                        } else {
                            map = null;
                        }
                        try {
                            j = Long.parseLong(creativeId);
                            if (str8 != null) {
                                try {
                                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str8);
                                } catch (Exception e) {
                                    e = e;
                                    CatcherTrace.reportThrowable(e, "c.b.a.ad.bri.do.dow.AdDownloadBridgeUtils", "cdowmod", "java/lang/Exception", ProfileManager.VERSION);
                                    AdDownloadModel.Builder builder4 = new AdDownloadModel.Builder();
                                    builder4.setId(j);
                                    builder4.setComplianceData(null);
                                    builder4.setLogExtra(strLIZLLL);
                                    builder4.setDownloadUrl(str7);
                                    builder4.setAppName(str9);
                                    builder4.setMimeType(null);
                                    builder4.setHeaders(map);
                                    builder4.setExtra(jSONObject2);
                                    builder4.setDeepLink(new DeepLink(str12, str11, null));
                                    QuickAppModel.Builder builder5 = new QuickAppModel.Builder();
                                    builder5.setOpenUrl(str10);
                                    builder4.setQuickAppModel(builder5.build());
                                    AdDownloadModel adDownloadModelBuild = builder4.build();
                                    Intrinsics.checkNotNullExpressionValue(adDownloadModelBuild, "Builder()\n            .s…d())\n            .build()");
                                    adWebViewDownloadManager.tryStartDownload(context, null, z2, adDownloadModelBuild, adDownloadEventConfigBuild, null, c11q9, c1515990pRa.LJI);
                                    return;
                                }
                            } else {
                                longOrNull = null;
                            }
                            jSONObject2.putOpt("ext_value", longOrNull);
                        } catch (Exception e2) {
                            e = e2;
                            j = 0;
                        }
                        AdDownloadModel.Builder builder42 = new AdDownloadModel.Builder();
                        builder42.setId(j);
                        builder42.setComplianceData(null);
                        builder42.setLogExtra(strLIZLLL);
                        builder42.setDownloadUrl(str7);
                        builder42.setAppName(str9);
                        builder42.setMimeType(null);
                        builder42.setHeaders(map);
                        builder42.setExtra(jSONObject2);
                        builder42.setDeepLink(new DeepLink(str12, str11, null));
                        QuickAppModel.Builder builder52 = new QuickAppModel.Builder();
                        builder52.setOpenUrl(str10);
                        builder42.setQuickAppModel(builder52.build());
                        AdDownloadModel adDownloadModelBuild2 = builder42.build();
                        Intrinsics.checkNotNullExpressionValue(adDownloadModelBuild2, "Builder()\n            .s…d())\n            .build()");
                        adWebViewDownloadManager.tryStartDownload(context, null, z2, adDownloadModelBuild2, adDownloadEventConfigBuild, null, c11q9, c1515990pRa.LJI);
                        return;
                    }
                    return;
                }
                if (!((HashMap) c1515990pRa.LIZIZ).containsKey(adDownloadModelLIZIZ.getDownloadUrl())) {
                    ((HashMap) c1515990pRa.LIZIZ).put(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ);
                }
                DownloadStatusChangeListener downloadStatusChangeListener = (DownloadStatusChangeListener) ((HashMap) c1515990pRa.LIZJ).get(adDownloadModelLIZIZ.getDownloadUrl());
                TTDownloader.inst(context).getDownloadConfigure().setDownloadNetworkFactory(new C1518510pVe());
                TTDownloader.inst(context).bind(context, c1515990pRa.LJI, downloadStatusChangeListener, adDownloadModelLIZIZ);
                TTDownloader.inst(context).action(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ.getId(), 2, adDownloadEventConfigBuild, adDownloadControllerBuild);
            }
        }
    }

    public C11WW(Context context, C11WX c11wx, C1515770pRE c1515770pRE, C1515790pRG c1515790pRG) {
        this.LIZIZ = c1515770pRE;
        this.LIZJ = c11wx;
        this.LIZ = new C1515990pRa(context, this.LIZIZ);
    }
}
