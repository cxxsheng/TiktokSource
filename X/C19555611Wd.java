package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19555611Wd {
    public final C11UT LIZ;
    public final InterfaceC1515860pRN LIZIZ;
    public final ContextProviderFactory LIZJ;
    public final InterfaceC1515940pRV LIZLLL;

    public final void LIZ(Context context, JSONObject jSONObject) throws JSONException, NumberFormatException {
        AdDownloadEventConfig adDownloadEventConfigBuild;
        if (context != null && jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            C19555711We c19555711WeLIZ = C1545550qDG.LIZ(this.LIZJ);
            c19555711WeLIZ.LIZLLL(jSONObjectOptJSONObject);
            AdDownloadModel adDownloadModelLIZIZ = c19555711WeLIZ.LIZIZ();
            AdDownloadController.Builder builder = new AdDownloadController.Builder();
            builder.setLinkMode(c19555711WeLIZ.LJIL);
            builder.setDownloadMode(c19555711WeLIZ.LJIJI);
            builder.setIsEnableBackDialog(true);
            builder.setIsEnableMultipleDownload(c19555711WeLIZ.LJIILLIIL);
            builder.setEnableShowComplianceDialog(!c19555711WeLIZ.LJJIJ);
            AdDownloadController adDownloadControllerBuild = builder.build();
            if (c19555711WeLIZ.LJIIL) {
                int i = c19555711WeLIZ.LJJII;
                if (i != -1 && i != 1) {
                    String str = c19555711WeLIZ.LJIILJJIL;
                    String str2 = c19555711WeLIZ.LJIILL;
                    if (i == -1) {
                        i = 1;
                    }
                    boolean z = c19555711WeLIZ.LJJIII;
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
                    String str3 = c19555711WeLIZ.LJIILJJIL;
                    String str4 = c19555711WeLIZ.LJIILL;
                    if (i == -1) {
                        i = 1;
                    }
                    adDownloadEventConfigBuild = C19555711We.LIZ(i, str3, str4);
                }
            } else {
                String str5 = c19555711WeLIZ.LJIILJJIL;
                String str6 = c19555711WeLIZ.LJIILL;
                AdDownloadEventConfig.Builder builder3 = new AdDownloadEventConfig.Builder();
                builder3.setClickItemTag(str5);
                builder3.setClickButtonTag(str5);
                builder3.setRefer(str6);
                builder3.setDownloadScene(0);
                builder3.setIsEnableClickEvent(true);
                builder3.setIsEnableV3Event(false);
                adDownloadEventConfigBuild = builder3.build();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("extParam");
            if (jSONObjectOptJSONObject2 != null) {
                adDownloadEventConfigBuild.setExtraEventObject(new C19557211Wt(jSONObjectOptJSONObject2.optString("refer"), c19555711WeLIZ.LIZIZ, c19555711WeLIZ.LJ(), c19555711WeLIZ.LJIJ, c19555711WeLIZ.LJJIJIIJI, jSONObjectOptJSONObject2.optJSONObject("ad_extra_data")));
            }
            if (jSONObject.has("tag")) {
                adDownloadEventConfigBuild.setClickButtonTag(jSONObject.optString("tag"));
            }
            if (TextUtils.equals(jSONObject.optString("tag", ""), "live_ad") && adDownloadModelLIZIZ.getId() == 0) {
                adDownloadModelLIZIZ.setAdId(c19555711WeLIZ.hashCode());
            }
            C11UT c11ut = this.LIZ;
            c11ut.getClass();
            String str7 = C11UT.LJI;
            C0KZV.LIZ(str7);
            if (adDownloadModelLIZIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download context == null:");
                sb.append(false);
                sb.append(" downloadModel == null:");
                sb.append(true);
                StringBuilderCache.release(sb);
                C0KZV.LIZIZ(str7);
            } else if (c19555711WeLIZ.LJJ) {
                String str8 = c19555711WeLIZ.LJIIJ;
                if (str8 != null) {
                    if (c19555711WeLIZ.LJJI) {
                        ThreadUtils.LIZIZ().execute(new RunnableC19561511Yk(c11ut, str8, context, adDownloadModelLIZIZ, adDownloadEventConfigBuild, jSONObjectOptJSONObject, c19555711WeLIZ));
                    } else {
                        c11ut.LIZ(context, adDownloadModelLIZIZ, adDownloadEventConfigBuild, jSONObjectOptJSONObject, c19555711WeLIZ, str8);
                    }
                }
            } else {
                if (!((HashMap) c11ut.LIZIZ).containsKey(adDownloadModelLIZIZ.getDownloadUrl())) {
                    ((HashMap) c11ut.LIZIZ).put(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ);
                }
                TTDownloader.inst(context).bind(context, c11ut.LJFF, (DownloadStatusChangeListener) ((HashMap) c11ut.LIZJ).get(adDownloadModelLIZIZ.getDownloadUrl()), adDownloadModelLIZIZ);
                TTDownloader.inst(context).action(adDownloadModelLIZIZ.getDownloadUrl(), adDownloadModelLIZIZ.getId(), 2, adDownloadEventConfigBuild, adDownloadControllerBuild);
            }
            RifleEventCenter.LIZLLL.getClass();
            C1515000pPz.LIZ().LIZ(EventType.DOWNLOAD_APP_METHOD, new InterfaceC1513470pNW() { // from class: X.11Wf
            });
        }
    }

    public C19555611Wd(Context context, ContextProviderFactory contextProviderFactory, C1514980pPx c1514980pPx, C1541760q79 c1541760q79) {
        this.LIZIZ = c1514980pPx;
        this.LIZJ = contextProviderFactory;
        this.LIZ = new C11UT(context, this.LIZIZ);
        this.LIZLLL = c1541760q79;
    }
}
