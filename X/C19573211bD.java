package X;

import Y.AConsumerS97S0100000_9;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.ad.download.landpage.DownloadFinishTracker;
import com.ss.android.ugc.aweme.ad.download.landpage.ISendDownloadFinishedApi;
import com.ss.android.ugc.aweme.ad.download.na.MangoReportTask;
import com.ss.android.ugc.aweme.ad.download.utils.DownloadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19573211bD implements InterfaceC1548580qI9 {
    public Context LIZ;
    public C19573011bB LIZIZ;
    public ViewGroup LIZJ;
    public TextView LIZLLL;
    public AdDownloadController LJ;
    public AdDownloadEventConfig LJFF;
    public boolean LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public Bundle LJIILJJIL;
    public final DownloadFinishTracker LJI = new DownloadFinishTracker();
    public boolean LJIIL = true;
    public final C19573311bE LJIILIIL = new DownloadStatusChangeListener() { // from class: X.11bE
        public DownloadModel a;

        public final void LIZ() throws JSONException {
            C19573211bD c19573211bD;
            ViewGroup viewGroup;
            C19573011bB c19573011bB = this.b.LIZIZ;
            C19573011bB c19573011bB2 = null;
            if (c19573011bB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                c19573011bB = null;
            }
            if (c19573011bB.LJFF() > 0) {
                C19573011bB c19573011bB3 = this.b.LIZIZ;
                if (c19573011bB3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                    c19573011bB3 = null;
                }
                if (TextUtils.isEmpty(c19573011bB3.LJIJJ)) {
                    C19573011bB c19573011bB4 = this.b.LIZIZ;
                    if (c19573011bB4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                        c19573011bB4 = null;
                    }
                    if (!Intrinsics.areEqual(c19573011bB4.LJJJJI, "non_ad")) {
                        return;
                    }
                }
                C19573011bB c19573011bB5 = this.b.LIZIZ;
                if (c19573011bB5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                } else {
                    c19573011bB2 = c19573011bB5;
                }
                if (!c19573011bB2.LJIJI && (viewGroup = (c19573211bD = this.b).LIZJ) != null && !c19573211bD.LJIIJ && viewGroup.getVisibility() != 0) {
                    this.b.LJIIJ();
                    DownloadUtils.LJFF("landpage download status change, show native download btn");
                    ViewGroup viewGroup2 = this.b.LIZJ;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                }
            }
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onIdle() throws JSONException, Resources.NotFoundException {
            String string;
            Context context = null;
            if (!TextUtils.isEmpty(this.b.LJIIIIZZ)) {
                Context context2 = this.b.LIZ;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                string = context.getResources().getString(R.string.__res_0x7f1123bd);
            } else {
                Context context3 = this.b.LIZ;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context3;
                }
                string = context.getResources().getString(R.string.detail_download);
            }
            Intrinsics.checkNotNull(string);
            LIZIZ(R.drawable.__res_0x7f0816d9, 0, string);
            LIZ();
            this.b.LJIIIZ = 0;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onInstalled(DownloadShortInfo shortInfo) throws JSONException, Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            C19573211bD c19573211bD = this.b;
            if (c19573211bD.LJIIL) {
                c19573211bD.LJIIL = false;
                c19573211bD.LJIILIIL();
            }
            Context context = this.b.LIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getResources().getString(R.string.detail_download_open);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(R.drawable.__res_0x7f0816d9, 0, string);
            LIZ();
            this.b.LJIIIZ = 5;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFailed(DownloadShortInfo shortInfo) throws JSONException, Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            C19573211bD c19573211bD = this.b;
            if (c19573211bD.LJIIL) {
                c19573211bD.LJIIL = false;
                c19573211bD.LJIILIIL();
            }
            Context context = this.b.LIZ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getResources().getString(R.string.detail_download_restart);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(R.drawable.detail_download_bg, 0, string);
            LIZ();
            this.b.LJIIIZ = 3;
            C21426618mT.LIZJ("落地页下载失败");
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadFinished(DownloadShortInfo shortInfo) throws JSONException, Resources.NotFoundException {
            InterfaceC19773912Ic downloadDepend;
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            C19573211bD c19573211bD = this.b;
            if (c19573211bD.LJIIL) {
                c19573211bD.LJIIL = false;
                c19573211bD.LJIILIIL();
            }
            Context context = this.b.LIZ;
            C19573011bB c19573011bB = null;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String string = context.getResources().getString(R.string.detail_download_install);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(R.drawable.__res_0x7f0816d9, R.color.BGReverse, string);
            DownloadModel downloadModel = this.a;
            IAdAppDownloadService iAdAppDownloadServiceLJIIL = AppDownloadServiceDelegate.LJIIL();
            if (iAdAppDownloadServiceLJIIL != null && (downloadDepend = iAdAppDownloadServiceLJIIL.getDownloadDepend()) != null) {
                downloadDepend.LIZIZ(downloadModel);
            }
            LIZ();
            C19573211bD c19573211bD2 = this.b;
            c19573211bD2.LJIIIZ = 4;
            C19573011bB c19573011bB2 = c19573211bD2.LIZIZ;
            if (c19573011bB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                c19573011bB2 = null;
            }
            if (c19573011bB2.LJIIJJI) {
                C19573211bD c19573211bD3 = this.b;
                DownloadFinishTracker downloadFinishTracker = c19573211bD3.LJI;
                C19573011bB c19573011bB3 = c19573211bD3.LIZIZ;
                if (c19573011bB3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                } else {
                    c19573011bB = c19573011bB3;
                }
                JSONObject jSONObject = c19573011bB.LJIIIZ;
                if (jSONObject == null) {
                    downloadFinishTracker.getClass();
                } else if (!downloadFinishTracker.LIZ) {
                    long jOptLong = jSONObject.optLong("anchor_id", 0L);
                    long jOptLong2 = jSONObject.optLong("room_id", 0L);
                    String strOptString = jSONObject.optString("card_id", "");
                    if (jOptLong != 0 && jOptLong2 != 0) {
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            downloadFinishTracker.LIZ = true;
                        }
                    }
                    ((ISendDownloadFinishedApi) downloadFinishTracker.LIZIZ.getValue()).sendDownloadFinishedTrack(jOptLong, String.valueOf(jOptLong2), strOptString).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS397S0000000_39.get$arr$(194), 3), new AConsumerS97S0100000_9((Function1) AFLambdaS383S0000000_25.get$arr$(257), 3));
                }
            }
            C21426618mT.LIZJ("落地页下载完成");
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) throws JSONException {
            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            C19573211bD c19573211bD = this.b;
            if (c19573211bD.LJIIL) {
                c19573211bD.LJIIL = false;
                c19573211bD.LJIILIIL();
            }
            this.a = downloadModel;
            LIZ();
            this.b.LJIIIZ = 1;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadActive(DownloadShortInfo shortInfo, int i) throws JSONException, Resources.NotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            C19573211bD c19573211bD = this.b;
            if (c19573211bD.LJIIL) {
                c19573211bD.LJIIL = false;
                c19573211bD.LJIILIIL();
            }
            Context context = null;
            if (!TextUtils.isEmpty(this.b.LJIIIIZZ)) {
                Context context2 = this.b.LIZ;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                string = context.getResources().getString(R.string.__res_0x7f1123bd);
            } else {
                Context context3 = this.b.LIZ;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context3;
                }
                string = context.getResources().getString(R.string.__res_0x7f112641, Integer.valueOf(i));
            }
            Intrinsics.checkNotNull(string);
            LIZIZ(R.drawable.__res_0x7f0816d9, 0, string);
            LIZ();
            this.b.LJIIIZ = 1;
        }

        @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
        public final void onDownloadPaused(DownloadShortInfo shortInfo, int i) throws JSONException, Resources.NotFoundException {
            String string;
            Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
            Context context = null;
            if (!TextUtils.isEmpty(this.b.LJIIIIZZ)) {
                Context context2 = this.b.LIZ;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context2;
                }
                string = context.getResources().getString(R.string.__res_0x7f1123bd);
            } else {
                Context context3 = this.b.LIZ;
                if (context3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                } else {
                    context = context3;
                }
                string = context.getResources().getString(R.string.detail_resume_download);
            }
            Intrinsics.checkNotNull(string);
            LIZIZ(R.drawable.__res_0x7f0816d9, 0, string);
            LIZ();
            this.b.LJIIIZ = 2;
        }

        public final void LIZIZ(int i, int i2, String str) {
            TextView textView = this.b.LIZLLL;
            if (textView == null) {
                return;
            }
            textView.setText(str);
            int i3 = this.b.LJIIJJI;
            if (i3 == 0) {
                textView.setBackgroundResource(i);
            } else {
                textView.setBackgroundColor(i3);
            }
            if (i2 > 0) {
                Context context = this.b.LIZ;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i2));
            }
        }
    };

    public final int LJII() {
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup != null) {
            return viewGroup.hashCode();
        }
        return hashCode();
    }

    public final String LJFF() {
        int i = this.LJIIIZ;
        if (i == 0) {
            return "download";
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return "download";
                        }
                        return "launch";
                    }
                    return "install";
                }
                return "retry";
            }
            return "continue_download";
        }
        return "pause_download";
    }

    public final boolean LJIIIIZZ() {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String curProcessName = ToolUtils.getCurProcessName(context);
        if (TextUtils.isEmpty(curProcessName)) {
            return false;
        }
        Intrinsics.checkNotNull(curProcessName);
        if (!StringsKt__StringsKt.contains$default((CharSequence) curProcessName, (CharSequence) "minigame", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public final boolean LJIIIZ() {
        C19573011bB c19573011bB = this.LIZIZ;
        C19573011bB c19573011bB2 = null;
        if (c19573011bB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB = null;
        }
        if (c19573011bB.LJIIJJI) {
            C19573011bB c19573011bB3 = this.LIZIZ;
            if (c19573011bB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            } else {
                c19573011bB2 = c19573011bB3;
            }
            if (!c19573011bB2.LJIILL) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIJJI() {
        if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
            if (this.LJIIIZ != 1) {
                LIZLLL();
            }
            int i = this.LJIIIZ;
            if (i != 3 && i != 4 && i != 5) {
                EventBusWrapper.post(new C1333830khm(false));
                return;
            }
            return;
        }
        LIZLLL();
    }

    public final String LJI() {
        ModelManager modelManager = ModelManager.getInstance();
        C19573011bB c19573011bB = this.LIZIZ;
        C19573011bB c19573011bB2 = null;
        if (c19573011bB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB = null;
        }
        DownloadModel downloadModel = modelManager.getDownloadModel(c19573011bB.LJFF());
        if (!(downloadModel instanceof AdDownloadModel)) {
            downloadModel = null;
        }
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String downloadTaskKey = TTDownloader.inst(context).getDownloadTaskKey(downloadModel);
        if (TextUtils.isEmpty(downloadTaskKey)) {
            C19573011bB c19573011bB3 = this.LIZIZ;
            if (c19573011bB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            } else {
                c19573011bB2 = c19573011bB3;
            }
            downloadTaskKey = c19573011bB2.LJI;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("landpage download taskKey: ");
        sb.append(downloadTaskKey);
        DownloadUtils.LJFF(StringBuilderCache.release(sb));
        return downloadTaskKey;
    }

    public final void LJIILIIL() {
        C19573011bB c19573011bB = this.LIZIZ;
        C19573011bB c19573011bB2 = null;
        if (c19573011bB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB = null;
        }
        if (StringExtKt.isNotNullOrEmpty(c19573011bB.LJJJI)) {
            C19573011bB c19573011bB3 = this.LIZIZ;
            if (c19573011bB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                c19573011bB3 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(c19573011bB3.LJJJIL)) {
                C19573011bB c19573011bB4 = this.LIZIZ;
                if (c19573011bB4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                    c19573011bB4 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(c19573011bB4.LJJJJ)) {
                    String strValueOf = String.valueOf(System.currentTimeMillis());
                    C19573011bB c19573011bB5 = this.LIZIZ;
                    if (c19573011bB5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                        c19573011bB5 = null;
                    }
                    String str = c19573011bB5.LJJJJ;
                    C19573011bB c19573011bB6 = this.LIZIZ;
                    if (c19573011bB6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                        c19573011bB6 = null;
                    }
                    String str2 = c19573011bB6.LJJJIL;
                    C19573011bB c19573011bB7 = this.LIZIZ;
                    if (c19573011bB7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                    } else {
                        c19573011bB2 = c19573011bB7;
                    }
                    MangoReportTask.LIZ(str, strValueOf, str2, c19573011bB2.LJJJI);
                }
            }
        }
    }

    public final void LJ() {
        String strLJI = LJI();
        Context context = this.LIZ;
        C19573011bB c19573011bB = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (ToolUtils.isMainProcess(context)) {
            ITTDownloader iTTDownloaderLIZIZ = DownloadUtils.LIZIZ();
            C19573011bB c19573011bB2 = this.LIZIZ;
            if (c19573011bB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                c19573011bB2 = null;
            }
            long jLJFF = c19573011bB2.LJFF();
            AdDownloadEventConfig adDownloadEventConfig = this.LJFF;
            AdDownloadController adDownloadController = this.LJ;
            C19573011bB c19573011bB3 = this.LIZIZ;
            if (c19573011bB3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            } else {
                c19573011bB = c19573011bB3;
            }
            iTTDownloaderLIZIZ.action(strLJI, jLJFF, 2, adDownloadEventConfig, adDownloadController, c19573011bB.LJIIIZ);
            return;
        }
        if (LJIIIIZZ()) {
            IMergeMiniGameTTDownloaderIpcService tTDownloaderIpcService = MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService();
            C19573011bB c19573011bB4 = this.LIZIZ;
            if (c19573011bB4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            } else {
                c19573011bB = c19573011bB4;
            }
            tTDownloaderIpcService.action(strLJI, c19573011bB.LJFF(), 2, this.LJFF, this.LJ);
            return;
        }
        ITTDownloaderIpcService tTDownloaderIpcService2 = MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService();
        C19573011bB c19573011bB5 = this.LIZIZ;
        if (c19573011bB5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
        } else {
            c19573011bB = c19573011bB5;
        }
        tTDownloaderIpcService2.action(strLJI, c19573011bB.LJFF(), 2, this.LJFF, this.LJ);
    }

    public final void LJIIJ() throws JSONException {
        Serializable serializable;
        HashMap map;
        LJIIL("othershow");
        Bundle bundle = this.LJIILJJIL;
        if (bundle != null && bundle.getSerializable("dygame_info") != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle bundle2 = this.LJIILJJIL;
            String string = null;
            if (bundle2 != null) {
                serializable = bundle2.getSerializable("dygame_info");
            } else {
                serializable = null;
            }
            if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Bundle bundle3 = this.LJIILJJIL;
            if (bundle3 != null) {
                string = bundle3.getString("route");
            }
            linkedHashMap.put("route", string);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_page", "orange_activity");
            jSONObject.put("current_module", "");
            linkedHashMap.put("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            linkedHashMap.put("module_name", "download");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status", LJFF());
            linkedHashMap.put("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dygame_module_show", linkedHashMap, "com.ss.android.ugc.aweme.ad.download.landpage.AdWebDownloadHandler", "com.ss.android.ugc.aweme.ad.download.landpage.AdWebDownloadHandler", "logNativeBtnShow", "()V", "0");
        }
    }

    @Override // X.InterfaceC1548580qI9
    public final void unBind() {
        if (!this.LJII) {
            return;
        }
        C19573011bB c19573011bB = this.LIZIZ;
        C19573011bB c19573011bB2 = null;
        if (c19573011bB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB = null;
        }
        if (c19573011bB.LJFF() <= 0) {
            return;
        }
        C19573011bB c19573011bB3 = this.LIZIZ;
        if (c19573011bB3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB3 = null;
        }
        if (c19573011bB3.LJJ) {
            C19573011bB c19573011bB4 = this.LIZIZ;
            if (c19573011bB4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                c19573011bB4 = null;
            }
            String str = c19573011bB4.LJI;
            if (str != null && str.length() > 0) {
                Context context = this.LIZ;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (ToolUtils.isMainProcess(context)) {
                    ITTDownloader iTTDownloaderLIZIZ = DownloadUtils.LIZIZ();
                    C19573011bB c19573011bB5 = this.LIZIZ;
                    if (c19573011bB5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                    } else {
                        c19573011bB2 = c19573011bB5;
                    }
                    iTTDownloaderLIZIZ.unbind(c19573011bB2.LJI, LJII());
                    return;
                }
                if (LJIIIIZZ()) {
                    IMergeMiniGameTTDownloaderIpcService tTDownloaderIpcService = MiniGameServiceProxy.inst().getService().getTTDownloaderIpcService();
                    C19573011bB c19573011bB6 = this.LIZIZ;
                    if (c19573011bB6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                    } else {
                        c19573011bB2 = c19573011bB6;
                    }
                    tTDownloaderIpcService.unbind(c19573011bB2.LJI, LJII());
                    return;
                }
                ITTDownloaderIpcService tTDownloaderIpcService2 = MiniAppServiceProxy.inst().getService().getTTDownloaderIpcService();
                C19573011bB c19573011bB7 = this.LIZIZ;
                if (c19573011bB7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
                } else {
                    c19573011bB2 = c19573011bB7;
                }
                tTDownloaderIpcService2.unbind(c19573011bB2.LJI, LJII());
                return;
            }
        }
        AdWebViewDownloadManager adWebViewDownloadManagerLJ = DownloadUtils.LJ();
        C19573011bB c19573011bB8 = this.LIZIZ;
        if (c19573011bB8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
        } else {
            c19573011bB2 = c19573011bB8;
        }
        adWebViewDownloadManagerLJ.unbind(c19573011bB2.LJFF(), LJII());
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19573211bD.LIZLLL():void");
    }

    @Override // X.InterfaceC1548580qI9
    public final void LIZIZ(boolean z) {
        this.LJIIJ = z;
    }

    public final void LJIIL(String str) {
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C19573011bB c19573011bB = this.LIZIZ;
        C19573011bB c19573011bB2 = null;
        if (c19573011bB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB = null;
        }
        String cid = c19573011bB.getCid();
        if (cid == null) {
            cid = "";
        }
        C19573011bB c19573011bB3 = this.LIZIZ;
        if (c19573011bB3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
            c19573011bB3 = null;
        }
        String str2 = c19573011bB3.LIZLLL;
        C19573011bB c19573011bB4 = this.LIZIZ;
        if (c19573011bB4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adDownloadParams");
        } else {
            c19573011bB2 = c19573011bB4;
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, cid, str2, c19573011bB2.LIZJ, null);
        c19818112ZcLIZ.LIZLLL("landpage_download_btn", "refer");
        c19818112ZcLIZ.LIZJ(LJFF(), "download_status");
        c19818112ZcLIZ.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0348  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // X.InterfaceC1548580qI9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19573211bD.LIZJ(java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x02d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03b0  */
    /* JADX WARN: Type inference failed for: r0v161, types: [X.11bB] */
    /* JADX WARN: Type inference failed for: r0v165 */
    /* JADX WARN: Type inference failed for: r0v290 */
    @Override // X.InterfaceC1548580qI9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r27, android.os.Bundle r28, android.view.ViewGroup r29, android.widget.TextView r30) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19573211bD.LIZ(android.content.Context, android.os.Bundle, android.view.ViewGroup, android.widget.TextView):void");
    }
}
