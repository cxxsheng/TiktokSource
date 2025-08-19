package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11WY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11WY {
    public final C11UU LIZ;
    public final InterfaceC1515670pR4 LIZIZ;
    public final InterfaceC19555411Wb LIZJ;

    public final void LIZ(JSONObject jSONObject) throws JSONException, NumberFormatException {
        if (jSONObject != null && this.LIZIZ != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C11WZ c11wzLIZ = this.LIZJ.LIZ();
            c11wzLIZ.LIZIZ(jSONObjectOptJSONObject);
            AdDownloadModel adDownloadModelLIZ = c11wzLIZ.LIZ();
            C11UU c11uu = this.LIZ;
            c11uu.getClass();
            if (adDownloadModelLIZ != null && jSONObjectOptJSONObject != null) {
                TTDownloader.inst(c11uu.LJ).cancel(adDownloadModelLIZ.getDownloadUrl());
                ((HashMap) c11uu.LIZLLL).put(adDownloadModelLIZ.getDownloadUrl(), jSONObjectOptJSONObject);
            }
        }
    }

    public final void LIZLLL(JSONObject jSONObject) throws JSONException, NumberFormatException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        C11WZ c11wzLIZ = this.LIZJ.LIZ();
        c11wzLIZ.LIZIZ(jSONObjectOptJSONObject);
        AdDownloadModel adDownloadModelLIZ = c11wzLIZ.LIZ();
        C11UU c11uu = this.LIZ;
        if (c11uu.LIZ != null && adDownloadModelLIZ != null) {
            ((HashMap) c11uu.LIZIZ).remove(adDownloadModelLIZ.getDownloadUrl());
            TTDownloader.inst(c11uu.LJ).unbind(adDownloadModelLIZ.getDownloadUrl(), c11uu.LJFF);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObjectOptJSONObject);
                InterfaceC1515670pR4 interfaceC1515670pR4 = c11uu.LIZ;
                if (interfaceC1515670pR4 != null) {
                    interfaceC1515670pR4.LIZ(jSONObject2);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.rif.do.add3", "unsub1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C11WY(Context context, C1514940pPt c1514940pPt) {
        C19555511Wc c19555511Wc = new InterfaceC19555411Wb() { // from class: X.11Wc
            @Override // X.InterfaceC19555411Wb
            public final C11WZ LIZ() {
                return new C11WZ();
            }
        };
        this.LIZIZ = c1514940pPt;
        this.LIZJ = c19555511Wc;
        this.LIZ = new C11UU(context, this.LIZIZ);
    }

    public final void LIZJ(Context context, JSONObject jSONObject) throws JSONException, NumberFormatException {
        NativeDownloadModel nativeDownloadModel;
        String str;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C11WZ c11wzLIZ = this.LIZJ.LIZ();
            c11wzLIZ.LIZIZ(jSONObjectOptJSONObject);
            AdDownloadModel adDownloadModelLIZ = c11wzLIZ.LIZ();
            adDownloadModelLIZ.setSdkMonitorScene("ad_js_method");
            C11UU c11uu = this.LIZ;
            if (c11uu.LIZ != null) {
                if (c11wzLIZ.LJIJ) {
                    long j = c11wzLIZ.LIZ;
                    if (TTDownloader.inst(c11uu.LJ).getAdWebViewDownloadManager().isDownloadInfoExisted(j) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j)) != null) {
                        AdDownloadModel adDownloadModelGenerateDownloadModel = nativeDownloadModel.generateDownloadModel();
                        C11Q8 c11q8 = new C11Q8(c11uu, adDownloadModelGenerateDownloadModel, jSONObjectOptJSONObject);
                        AdWebViewDownloadManager adWebViewDownloadManager = TTDownloader.inst(c11uu.LJ).getAdWebViewDownloadManager();
                        if (TextUtils.isEmpty(c11wzLIZ.LJIIIIZZ)) {
                            str = "";
                        } else {
                            str = c11wzLIZ.LJIIIIZZ;
                        }
                        adWebViewDownloadManager.bind(context, j, str, c11q8, c11uu.LJFF);
                        ((HashMap) c11uu.LIZIZ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), adDownloadModelGenerateDownloadModel);
                        ((HashMap) c11uu.LIZJ).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), c11q8);
                        ((HashMap) c11uu.LIZLLL).put(adDownloadModelGenerateDownloadModel.getDownloadUrl(), jSONObjectOptJSONObject);
                        return;
                    }
                    return;
                }
                C11Q8 c11q82 = new C11Q8(c11uu, adDownloadModelLIZ, jSONObjectOptJSONObject);
                TTDownloader.inst(c11uu.LJ).bind(context, c11uu.LJFF, c11q82, adDownloadModelLIZ);
                ((HashMap) c11uu.LIZIZ).put(adDownloadModelLIZ.getDownloadUrl(), adDownloadModelLIZ);
                ((HashMap) c11uu.LIZJ).put(adDownloadModelLIZ.getDownloadUrl(), c11q82);
                ((HashMap) c11uu.LIZLLL).put(adDownloadModelLIZ.getDownloadUrl(), jSONObjectOptJSONObject);
            }
        }
    }

    public final void LIZIZ(Context context, JSONObject jSONObject) throws JSONException, NumberFormatException {
        AdDownloadEventConfig adDownloadEventConfigBuild;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C11WZ c11wzLIZ = this.LIZJ.LIZ();
            c11wzLIZ.LIZIZ(jSONObjectOptJSONObject);
            AdDownloadModel adDownloadModelLIZ = c11wzLIZ.LIZ();
            AdDownloadController.Builder builder = new AdDownloadController.Builder();
            builder.setLinkMode(c11wzLIZ.LJIIZILJ);
            builder.setDownloadMode(c11wzLIZ.LJIILJJIL);
            builder.setIsEnableBackDialog(true);
            builder.setIsEnableMultipleDownload(c11wzLIZ.LJIIJJI);
            builder.setEnableShowComplianceDialog(!c11wzLIZ.LJJIII);
            AdDownloadController adDownloadControllerBuild = builder.build();
            if (c11wzLIZ.LJII) {
                if (c11wzLIZ.LJIJJLI == 1) {
                    String str = c11wzLIZ.LJIIIZ;
                    String str2 = c11wzLIZ.LJIIJ;
                    AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
                    builder2.setClickButtonTag(str);
                    builder2.setClickItemTag(str);
                    builder2.setClickStartLabel("click_start_detail");
                    builder2.setClickPauseLabel("click_pause_detail");
                    builder2.setClickContinueLabel("click_continue_detail");
                    builder2.setClickInstallLabel("click_install_detail");
                    builder2.setClickOpenLabel("click_open_detail");
                    builder2.setStorageDenyLabel("storage_deny_detail");
                    builder2.setRefer(str2);
                    builder2.setDownloadScene(1);
                    builder2.setIsEnableClickEvent(false);
                    builder2.setIsEnableNoChargeClickEvent(true);
                    builder2.setIsEnableV3Event(false);
                    adDownloadEventConfigBuild = builder2.build();
                } else {
                    String str3 = c11wzLIZ.LJIIIZ;
                    String str4 = c11wzLIZ.LJIIJ;
                    boolean z = c11wzLIZ.LJIL;
                    AdDownloadEventConfig.Builder builder3 = new AdDownloadEventConfig.Builder();
                    builder3.setClickButtonTag(str3);
                    builder3.setClickItemTag(str3);
                    builder3.setClickStartLabel("click_start");
                    builder3.setClickPauseLabel("click_pause");
                    builder3.setClickContinueLabel("click_continue");
                    builder3.setClickInstallLabel("click_install");
                    builder3.setClickOpenLabel("click_open");
                    builder3.setStorageDenyLabel("storage_deny");
                    builder3.setRefer(str4);
                    builder3.setIsEnableClickEvent(z);
                    builder3.setDownloadScene(1);
                    builder3.setIsEnableV3Event(false);
                    adDownloadEventConfigBuild = builder3.build();
                }
            } else {
                String str5 = c11wzLIZ.LJIIIZ;
                String str6 = c11wzLIZ.LJIIJ;
                AdDownloadEventConfig.Builder builder4 = new AdDownloadEventConfig.Builder();
                builder4.setClickItemTag(str5);
                builder4.setClickButtonTag(str5);
                builder4.setRefer(str6);
                builder4.setDownloadScene(0);
                builder4.setIsEnableClickEvent(true);
                builder4.setIsEnableV3Event(false);
                adDownloadEventConfigBuild = builder4.build();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("extParam");
            if (jSONObjectOptJSONObject2 != null) {
                adDownloadEventConfigBuild.setExtraEventObject(new C400601aL(jSONObjectOptJSONObject2.optString("refer"), jSONObjectOptJSONObject2.optJSONObject("ad_extra_data")));
            }
            if (jSONObject.has("tag")) {
                adDownloadEventConfigBuild.setClickButtonTag(jSONObject.optString("tag"));
            }
            if (TextUtils.equals(jSONObject.optString("tag", ""), "live_ad") && adDownloadModelLIZ.getId() == 0) {
                adDownloadModelLIZ.setAdId(c11wzLIZ.hashCode());
            }
            C11UU c11uu = this.LIZ;
            c11uu.getClass();
            if (adDownloadModelLIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download context == null:");
                sb.append(false);
                sb.append(" downloadModel == null:");
                sb.append(true);
                StringBuilderCache.release(sb);
                return;
            }
            if (c11wzLIZ.LJIJ) {
                String str7 = c11wzLIZ.LJFF;
                if (str7 == null) {
                    return;
                }
                if (c11wzLIZ.LJIJI) {
                    ThreadUtils.LIZIZ().execute(new RunnableC19561411Yj(c11uu, str7, context, adDownloadModelLIZ, adDownloadEventConfigBuild, jSONObjectOptJSONObject, c11wzLIZ));
                    return;
                } else {
                    c11uu.LIZ(context, adDownloadModelLIZ, adDownloadEventConfigBuild, jSONObjectOptJSONObject, c11wzLIZ, str7);
                    return;
                }
            }
            if (!((HashMap) c11uu.LIZIZ).containsKey(adDownloadModelLIZ.getDownloadUrl())) {
                ((HashMap) c11uu.LIZIZ).put(adDownloadModelLIZ.getDownloadUrl(), adDownloadModelLIZ);
            }
            TTDownloader.inst(context).bind(context, c11uu.LJFF, (DownloadStatusChangeListener) ((HashMap) c11uu.LIZJ).get(adDownloadModelLIZ.getDownloadUrl()), adDownloadModelLIZ);
            TTDownloader.inst(context).action(adDownloadModelLIZ.getDownloadUrl(), adDownloadModelLIZ.getId(), 2, adDownloadEventConfigBuild, adDownloadControllerBuild);
        }
    }
}
