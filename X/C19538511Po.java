package X;

import X.C19538511Po;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.bridge.BaseDownloadParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19538511Po implements InterfaceC1568610qoS {
    public final Context LIZ;
    public final InterfaceC19538311Pm LIZIZ;
    public final CompositeDisposable LIZJ;
    public final C19538411Pn LIZLLL;

    @Override // X.InterfaceC1568610qoS
    public final void onPause() {
        this.LIZLLL.LIZLLL();
    }

    @Override // X.InterfaceC1568610qoS
    public final void onDestroy() {
        C19538411Pn c19538411Pn = this.LIZLLL;
        c19538411Pn.LIZLLL();
        C19550011Tz c19550011Tz = C19550511Ue.LIZLLL(c19538411Pn.LJ).LIZIZ;
        Iterator<Object> it = c19550011Tz.LIZLLL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if ((next instanceof SoftReference) && ((SoftReference) next).get() == c19538411Pn) {
                c19550011Tz.LIZLLL.remove(next);
                break;
            }
        }
        ((HashMap) c19538411Pn.LIZIZ).clear();
        ((HashMap) c19538411Pn.LIZJ).clear();
        ((HashMap) c19538411Pn.LIZLLL).clear();
        c19538411Pn.LJ = null;
        this.LIZJ.dispose();
    }

    @Override // X.InterfaceC1568610qoS
    public final void LIZIZ(final C11U8 c11u8) {
        try {
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.gamecp.business.downloadmanager.GameBridgeDownloadHandler$getDownloadManagementList$runnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C19538511Po c19538511Po = this.a;
                    this.a.LIZJ.add(Observable.create(new ObservableOnSubscribe() { // from class: X.11UQ
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<List<C11UN>> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            C19550511Ue.LIZLLL(c19538511Po.LIZ).getClass();
                            C11UR c11ur = C11US.LIZ;
                            List<DownloadInfo> allDownloadInfo = Downloader.getInstance(C11XO.LIZ()).getAllDownloadInfo();
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(c11ur.LJFF(allDownloadInfo));
                            arrayList.addAll(c11ur.LJ(allDownloadInfo));
                            ArrayList arrayList2 = new ArrayList();
                            if (C11XO.LIZ() != null) {
                                if (allDownloadInfo != null) {
                                    C11UL c11ul = C11MF.LIZ;
                                    c11ul.getClass();
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator<C11XA> it = c11ul.LJ.values().iterator();
                                    while (it.hasNext()) {
                                        arrayList3.add(Long.valueOf(it.next().LIZ.LIZ));
                                    }
                                    for (DownloadInfo downloadInfo : allDownloadInfo) {
                                        if (DownloadStatus.isDownloadOver(downloadInfo.getStatus())) {
                                            try {
                                                C11P8 c11p8 = new C11P8();
                                                c11p8.LIZ.LIZ = downloadInfo.getUrl().hashCode();
                                                c11p8.LIZ.LJIIJ = downloadInfo.getUrl();
                                                String packageName = downloadInfo.getPackageName();
                                                C11UI c11ui = c11p8.LIZ;
                                                c11ui.LJFF = packageName;
                                                c11ui.LIZJ = false;
                                                c11p8.LIZ.LJJI = downloadInfo.getAppVersionCode();
                                                c11p8.LIZ.LJIILJJIL = downloadInfo.getMimeType();
                                                c11p8.LIZ.LJIILIIL = downloadInfo.getName();
                                                c11p8.LIZ.LJI = downloadInfo.getIconUrl();
                                                c11p8.LIZ.LJJIJLIJ = downloadInfo.isIgnoreInterceptor();
                                                c11p8.LIZ.LJJIL = downloadInfo.getInstalledTimeStamp();
                                                boolean zIsHasDoInstallation = downloadInfo.isHasDoInstallation();
                                                C11UI c11ui2 = c11p8.LIZ;
                                                c11ui2.LJJJI = zIsHasDoInstallation ? 1 : 0;
                                                if (downloadInfo.getExtra() != null && downloadInfo.getExtra() != "") {
                                                    JSONObject jSONObject = new JSONObject(downloadInfo.getExtra());
                                                    c11ui2.LJIIIZ = jSONObject;
                                                    if (jSONObject.optString("business_type") != "") {
                                                        c11ui2.LIZLLL = Integer.parseInt(jSONObject.optString("business_type"));
                                                    }
                                                }
                                                if (downloadInfo.getDownloadSettingString() != null && downloadInfo.getDownloadSettingString() != "") {
                                                    c11ui2.LJIJJ = new JSONObject(downloadInfo.getDownloadSettingString());
                                                }
                                                C11XF c11xf = new C11PC().LIZ;
                                                C11PB c11pb = new C11PB();
                                                int linkMode = downloadInfo.getLinkMode();
                                                C11XE c11xe = c11pb.LIZ;
                                                c11xe.LIZ = linkMode;
                                                C11XA c11xa = new C11XA(c11ui2, c11xf, c11xe, downloadInfo.getId());
                                                if (arrayList3.contains(Long.valueOf(c11xa.LIZ.LIZ))) {
                                                    c11ul.LJIIJJI(c11xa);
                                                }
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.g.do.ut.ToolUtils", "transferDownloadInfoIntoNativeDownloadModel", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                    }
                                }
                                List<C11UN> listLJFF = c11ur.LJFF(allDownloadInfo);
                                List<C11UN> listLJ = c11ur.LJ(allDownloadInfo);
                                Iterator it2 = new ArrayList(C11MF.LIZ.LJ.values()).iterator();
                                while (it2.hasNext()) {
                                    C11XA c11xa2 = (C11XA) it2.next();
                                    if (c11xa2.LIZJ.LIZIZ != 2 && C11ZL.LJJII(c11xa2) && !C11UR.LIZIZ(arrayList2, c11xa2) && !C11UR.LIZ(listLJFF, c11xa2) && !C11UR.LIZ(listLJ, c11xa2)) {
                                        arrayList2.add(C11UR.LIZJ(c11xa2, 4));
                                    }
                                }
                                c11ur.LJI(arrayList2, 3);
                                arrayList2 = C11UR.LIZLLL(arrayList2);
                            }
                            arrayList.addAll(arrayList2);
                            emitter.onNext(arrayList);
                            emitter.onComplete();
                        }
                    }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c11u8, 44), 21), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c11u8, 45), 21)));
                }
            };
            C11MF.LIZ.getClass();
            runnable.run();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadmanager.GameBridgeDownloadHandler", "gdowman3li", "java/lang/Exception", ProfileManager.VERSION);
            if (c11u8 != null) {
                c11u8.onFailed();
            }
        }
    }

    @Override // X.InterfaceC1568610qoS
    public final void LIZ(Context context) {
        C19538411Pn c19538411Pn = this.LIZLLL;
        c19538411Pn.getClass();
        GameCPLogger.LIZ("AppAdDownloadHandlerController", "onResume download bind, add downloadStatusChangeListener");
        for (Map.Entry entry : ((HashMap) c19538411Pn.LIZIZ).entrySet()) {
            if (entry != null && !TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null) {
                C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context);
                int i = c19538411Pn.LJFF;
                InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) ((HashMap) c19538411Pn.LIZJ).get(entry.getKey());
                C11UM c11um = (C11UM) entry.getValue();
                c19550511UeLIZLLL.getClass();
                C11UO.LIZ(new C11PR(c19550511UeLIZLLL, context, i, interfaceC19536711Ow, c11um));
            }
        }
    }

    @Override // X.InterfaceC1568610qoS
    public final void cancelDownload(JSONObject jSONObject) throws JSONException {
        final boolean z;
        if (jSONObject == null || this.LIZIZ == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        BaseDownloadParams baseDownloadParams = new BaseDownloadParams();
        baseDownloadParams.extractFields(jSONObjectOptJSONObject2);
        C11UI c11uiLIZ = C11UF.LIZ(baseDownloadParams);
        C19538411Pn c19538411Pn = this.LIZLLL;
        c19538411Pn.getClass();
        if (c11uiLIZ != null && jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("force");
            final JSONObject jSONObject2 = new JSONObject();
            C11ZL.LJJIIJ(jSONObject2, "cancel_source", jSONObjectOptJSONObject.optString("from_scene"));
            final C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(c19538411Pn.LJ);
            final String str = c11uiLIZ.LJIIJ;
            if (iOptInt != 0) {
                z = true;
            } else {
                z = false;
            }
            c19550511UeLIZLLL.getClass();
            C11UO.LIZ(new Runnable() { // from class: X.11OU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c19550511UeLIZLLL.LIZIZ.LIZJ(str, z, jSONObject2);
                }
            });
            ((HashMap) c19538411Pn.LIZLLL).put(c11uiLIZ.LJIIJ, jSONObjectOptJSONObject);
        }
    }

    @Override // X.InterfaceC1568610qoS
    public final void unSubscribe(JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        BaseDownloadParams baseDownloadParams = new BaseDownloadParams();
        baseDownloadParams.extractFields(jSONObjectOptJSONObject2);
        C11UI c11uiLIZ = C11UF.LIZ(baseDownloadParams);
        C19538411Pn c19538411Pn = this.LIZLLL;
        if (c19538411Pn.LIZ != null && c11uiLIZ != null) {
            ((HashMap) c19538411Pn.LIZIZ).remove(c11uiLIZ.LJIIJ);
            C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(c19538411Pn.LJ);
            String str = c11uiLIZ.LJIIJ;
            int i = c19538411Pn.LJFF;
            c19550511UeLIZLLL.getClass();
            C11UO.LIZ(new RunnableC19549811Tx(c19550511UeLIZLLL, str, i));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("message", "success");
                jSONObject2.put("status", "unsubscribed");
                jSONObject2.put("appad", jSONObjectOptJSONObject);
                InterfaceC19538311Pm interfaceC19538311Pm = c19538411Pn.LIZ;
                if (interfaceC19538311Pm != null) {
                    interfaceC19538311Pm.LJI(jSONObject2);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadmanager.GameDownloadHandlerController", "unsub1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C19538511Po(Context context, InterfaceC19538311Pm interfaceC19538311Pm) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = interfaceC19538311Pm;
        int i = C19530711Mo.LIZ;
        this.LIZJ = new CompositeDisposable();
        this.LIZLLL = new C19538411Pn(context, interfaceC19538311Pm);
    }

    @Override // X.InterfaceC1568610qoS
    public final void subscribe(Context context, JSONObject jSONObject) throws JSONException {
        C11UM c11umLIZJ;
        if (context == null || jSONObject == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsb app ad subscribe, params: ");
        sb.append(jSONObject);
        GameCPLogger.LIZ("GameAppDownloadHandlerController", StringBuilderCache.release(sb));
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        BaseDownloadParams baseDownloadParams = new BaseDownloadParams();
        baseDownloadParams.extractFields(jSONObjectOptJSONObject);
        C11UI c11uiLIZ = C11UF.LIZ(baseDownloadParams);
        if (jSONObjectOptJSONObject != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt("call_scene");
            if (iOptInt != 0) {
                c11uiLIZ.LJJIJIL = iOptInt;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has("room_id") && jSONObjectOptJSONObject2.has("anchor_id")) {
                try {
                    long j = c11uiLIZ.LIZ;
                    if (j == 0) {
                        c11umLIZJ = C11MF.LIZ.LIZJ(c11uiLIZ.LJIIJ.hashCode());
                    } else {
                        c11umLIZJ = C11MF.LIZ.LIZJ(j);
                    }
                    if (c11umLIZJ != null && c11umLIZJ.getExtra() != null && c11umLIZJ.getExtra().length() > 0) {
                        Iterator<String> itKeys = c11umLIZJ.getExtra().keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            c11uiLIZ.LJIIIZ.put(next, c11umLIZJ.getExtra().opt(next));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadmanager.GameBridgeDownloadHandler", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        final C19538411Pn c19538411Pn = this.LIZLLL;
        if (c19538411Pn.LIZ != null) {
            InterfaceC19536711Ow interfaceC19536711Ow = new InterfaceC19536711Ow(jSONObjectOptJSONObject) { // from class: X.11Pl
                public final JSONObject LIZ;

                @Override // X.InterfaceC19536711Ow
                public final void LIZ(C11UM c11um) {
                }

                @Override // X.InterfaceC19536711Ow
                public final void LIZJ(C11PW c11pw) throws JSONException {
                    LJIIJ("status", "installed");
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJFF(boolean z) throws JSONException {
                    if (z) {
                        LJIIJ("status", "update");
                    } else {
                        LJIIJ("status", "idle");
                    }
                }

                @Override // X.InterfaceC19536711Ow
                public final void LIZIZ(C11PW c11pw) throws JSONException {
                    LJIIJ("status", "download_failed", "total_bytes", String.valueOf(c11pw.LIZJ), "current_bytes", String.valueOf(c11pw.LIZLLL));
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJIIIIZZ(C11PW c11pw) throws JSONException {
                    LJIIJ("status", "download_finished", "total_bytes", String.valueOf(c11pw.LIZJ), "current_bytes", String.valueOf(c11pw.LIZLLL));
                }

                public final void LJIIJ(String... strArr) throws JSONException {
                    if (strArr.length % 2 == 0) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("message", "success");
                            jSONObject2.put("appad", this.LIZ);
                            for (int i = 0; i < strArr.length; i += 2) {
                                jSONObject2.put(strArr[i], strArr[i + 1]);
                            }
                            this.LIZIZ.LIZ.LJI(jSONObject2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadmanager.GameDownloadHandlerController$JsAdDownloadStatusChangeListener", "sencalbac", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }

                {
                    this.LIZ = jSONObjectOptJSONObject;
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJ(C11PW c11pw, int i) throws JSONException {
                    LJIIJ("status", "download_paused", "total_bytes", String.valueOf(c11pw.LIZJ), "current_bytes", String.valueOf(c11pw.LIZLLL));
                }

                @Override // X.InterfaceC19536711Ow
                public final void LJI(C11PW c11pw, int i) throws JSONException {
                    LJIIJ("status", "download_active", "total_bytes", String.valueOf(c11pw.LIZJ), "current_bytes", String.valueOf(c11pw.LIZLLL));
                }
            };
            C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context);
            int i = c19538411Pn.LJFF;
            c19550511UeLIZLLL.getClass();
            C11UO.LIZ(new C11PR(c19550511UeLIZLLL, context, i, interfaceC19536711Ow, c11uiLIZ));
            ((HashMap) c19538411Pn.LIZIZ).put(c11uiLIZ.LJIIJ, c11uiLIZ);
            ((HashMap) c19538411Pn.LIZJ).put(c11uiLIZ.LJIIJ, interfaceC19536711Ow);
            ((HashMap) c19538411Pn.LIZLLL).put(c11uiLIZ.LJIIJ, jSONObjectOptJSONObject);
        }
    }

    @Override // X.InterfaceC1568610qoS
    public final C11UI download(Context context, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        C11XE c11xe;
        String strOptString;
        String strOptString2;
        C11XF c11xf;
        int iOptInt;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("jsb app ad download, params: ");
        sb.append(jSONObject);
        GameCPLogger.LIZ("GameAppDownloadHandlerController", StringBuilderCache.release(sb));
        String strOptString3 = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        } else {
            jSONObjectOptJSONObject = null;
        }
        BaseDownloadParams baseDownloadParams = new BaseDownloadParams();
        baseDownloadParams.extractFields(jSONObjectOptJSONObject);
        C11UI c11uiLIZ = C11UF.LIZ(baseDownloadParams);
        C11XA c11xaLJIIJ = C11MF.LIZ.LJIIJ(c11uiLIZ.LJIIJ);
        if (c11xaLJIIJ != null) {
            c11xe = c11xaLJIIJ.LIZJ;
        } else {
            C11PB c11pb = new C11PB();
            int linkMode = baseDownloadParams.getLinkMode();
            C11XE c11xe2 = c11pb.LIZ;
            c11xe2.LIZ = linkMode;
            c11xe2.LIZJ = true;
            boolean zIsEnableShowComplianceDialog = baseDownloadParams.isEnableShowComplianceDialog();
            c11xe = c11pb.LIZ;
            c11xe.LJII = zIsEnableShowComplianceDialog;
        }
        if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("call_scene")) != 0) {
            c11uiLIZ.LJJIJIL = iOptInt;
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("tag");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "live_ad") && c11uiLIZ.LIZ == 0) {
            c11uiLIZ.LIZ = baseDownloadParams.hashCode();
            JSONObject jSONObject2 = c11uiLIZ.LJIIIZ;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject2.put("log_extra", c11uiLIZ.LJ);
            c11uiLIZ.LJIIIZ = jSONObject2;
        }
        if (c11xaLJIIJ != null) {
            c11xf = c11xaLJIIJ.LIZIZ;
        } else {
            if (jSONObject != null) {
                strOptString2 = jSONObject.optString("tag");
            } else {
                strOptString2 = null;
            }
            if (Intrinsics.areEqual(strOptString2, "live_ad") && c11uiLIZ.LIZ == 0) {
                String eventTag = baseDownloadParams.getEventTag();
                String eventRefer = baseDownloadParams.getEventRefer();
                c11xf = new C11PC().LIZ;
                c11xf.LIZIZ = eventTag;
                c11xf.LIZ = eventTag;
                c11xf.LJIIJJI = eventRefer;
                c11xf.LJIIIIZZ = 0;
                c11xf.LJIIIZ = false;
                c11xf.LJIIJ = true;
            } else {
                String eventTag2 = baseDownloadParams.getEventTag();
                String eventRefer2 = baseDownloadParams.getEventRefer();
                boolean zIsV3 = baseDownloadParams.isV3();
                c11xf = new C11PC().LIZ;
                c11xf.LIZIZ = eventTag2;
                c11xf.LIZ = eventTag2;
                c11xf.LJIIJJI = eventRefer2;
                c11xf.LJIIIIZZ = 0;
                c11xf.LJIIIZ = true;
                c11xf.LJIIJ = zIsV3;
            }
        }
        if (jSONObject != null) {
            strOptString3 = jSONObject.optString("tag");
        }
        if (Intrinsics.areEqual(strOptString3, "live_ad")) {
            c11xf.LJIIIIZZ = 0;
        }
        C19538411Pn c19538411Pn = this.LIZLLL;
        if (!((HashMap) c19538411Pn.LIZIZ).containsKey(c11uiLIZ.LJIIJ)) {
            ((HashMap) c19538411Pn.LIZIZ).put(c11uiLIZ.LJIIJ, c11uiLIZ);
        }
        InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) ((HashMap) c19538411Pn.LIZJ).get(c11uiLIZ.LJIIJ);
        C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context);
        int i = c19538411Pn.LJFF;
        c19550511UeLIZLLL.getClass();
        C11UO.LIZ(new C11PR(c19550511UeLIZLLL, context, i, interfaceC19536711Ow, c11uiLIZ));
        C19550511Ue c19550511UeLIZLLL2 = C19550511Ue.LIZLLL(context);
        String str = c11uiLIZ.LJIIJ;
        long j = c11uiLIZ.LIZ;
        c19550511UeLIZLLL2.getClass();
        C11UO.LIZ(new RunnableC19538711Pq(c19550511UeLIZLLL2, str, j, c11xf, c11xe));
        return c11uiLIZ;
    }
}
