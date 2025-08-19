package Y;

import O.O;
import X.C0AED;
import X.C0OWP;
import X.C11N9;
import X.C19540711Qk;
import X.C19887812kr;
import X.InterfaceC2351691Guq;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPreviewPredictor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AOSubscribeS376S0200000_39 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<C0AED>> observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS376S0200000_39 aOSubscribeS376S0200000_39, final ObservableEmitter emitter) throws JSONException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C19540711Qk c19540711Qk = C19540711Qk.LIZ;
        Context context = (Context) aOSubscribeS376S0200000_39.l0;
        final AiDownloadPredictor aiDownloadPredictor = (AiDownloadPredictor) aOSubscribeS376S0200000_39.l1;
        c19540711Qk.LJ(context, "", new C11N9() { // from class: X.11ga
            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
            }

            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) throws JSONException {
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                ArrayList arrayList = new ArrayList();
                Iterator<C19545211Sd> it = downloadList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C0AEF.LIZ(it.next()));
                }
                emitter.onNext(arrayList);
                emitter.onComplete();
                JSONObject jSONObject = new JSONObject();
                AiDownloadPredictor aiDownloadPredictor2 = aiDownloadPredictor;
                aiDownloadPredictor2.getClass();
                jSONObject.put("user_id", HostProxy.getHostService().getUserService().getCurrentUser().getId());
                jSONObject.put("list_size", downloadList.size());
                jSONObject.put("download_list", aiDownloadPredictor2.LIZ(arrayList));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                GameCPLogger.LIZJ("explain_card_get_download_list_finish", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        });
    }

    public static final void subscribe$1(AOSubscribeS376S0200000_39 aOSubscribeS376S0200000_39, final ObservableEmitter emitter) throws JSONException {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C19540711Qk c19540711Qk = C19540711Qk.LIZ;
        Context context = (Context) aOSubscribeS376S0200000_39.l0;
        final AiDownloadPreviewPredictor aiDownloadPreviewPredictor = (AiDownloadPreviewPredictor) aOSubscribeS376S0200000_39.l1;
        c19540711Qk.LJ(context, "", new C11N9() { // from class: X.11gZ
            @Override // X.C11N9
            public final void LIZ(JSONObject jSONObject) {
            }

            @Override // X.C11N9
            public final void LIZIZ(List<C19545211Sd> downloadList) throws JSONException {
                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                ArrayList arrayList = new ArrayList();
                Iterator<C19545211Sd> it = downloadList.iterator();
                while (it.hasNext()) {
                    arrayList.add(C0AEF.LIZ(it.next()));
                }
                emitter.onNext(arrayList);
                emitter.onComplete();
                StringBuilder sb = new StringBuilder("已下载游戏数量 = ");
                sb.append(arrayList.size());
                sb.append(',');
                JSONObject jSONObject = new JSONObject();
                AiDownloadPreviewPredictor aiDownloadPreviewPredictor2 = aiDownloadPreviewPredictor;
                aiDownloadPreviewPredictor2.getClass();
                jSONObject.put("user_id", HostProxy.getHostService().getUserService().getCurrentUser().getId());
                jSONObject.put("list_size", downloadList.size());
                jSONObject.put("download_list", aiDownloadPreviewPredictor2.LIZ(arrayList));
                sb.append(jSONObject);
                C1EWE.LIZIZ(4, "AiDownloadPreviewPredictor", sb.toString());
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS376S0200000_39 aOSubscribeS376S0200000_39, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C0OWP c0owp = ((C19887812kr) aOSubscribeS376S0200000_39.l0).LJI;
        if (c0owp != null) {
            final Context context = (Context) aOSubscribeS376S0200000_39.l1;
            c0owp.LIZJ(new InterfaceC2351691Guq<String, String>() { // from class: X.02Qt
                @Override // com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver, X.InterfaceC2351701Gur
                public final Object getConfig() {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir;
                    Context context2 = context;
                    if (context2 != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context2)) != null) {
                        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "/live/ecscreenshot");
                        if (!file.exists() && !file.mkdirs()) {
                            String absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            return absolutePath;
                        }
                        String absolutePath2 = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        return absolutePath2;
                    }
                    return "";
                }

                @Override // com.bytedance.android.ec.adapter.api.handler.observe.ECConfigObserver, X.InterfaceC2351701Gur
                public final void onChanged(Object obj) {
                    final String str = (String) obj;
                    if (str != null && str.length() != 0) {
                        final ObservableEmitter<File> observableEmitter = emitter;
                        Observable.create(new ObservableOnSubscribe() { // from class: X.02Qd
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(ObservableEmitter<Object> it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                try {
                                    File[] fileArrListFiles = new File(str).listFiles();
                                    if (fileArrListFiles != null && fileArrListFiles.length != 0 && fileArrListFiles[0].isFile()) {
                                        observableEmitter.onNext(fileArrListFiles[0]);
                                        return;
                                    }
                                    throw new IllegalStateException(O.C("folder has no image , path：", str));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mes12.int2.ScreenshotMsgInterceptor$testScreenshot$1$subscribe$1$onChanged$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                                    ECExceptionMonitor.ensureNotReachHere(e);
                                    observableEmitter.tryOnError(e);
                                }
                            }
                        }).subscribeOn(Schedulers.io()).subscribe();
                    } else {
                        emitter.tryOnError(new Exception("screenshotFolderPath is empty"));
                    }
                }
            });
        } else {
            emitter.tryOnError(new IllegalArgumentException("liveRoomProvider is null !!!"));
        }
    }

    public AOSubscribeS376S0200000_39(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
