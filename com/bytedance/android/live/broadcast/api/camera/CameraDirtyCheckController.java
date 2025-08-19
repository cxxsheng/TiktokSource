package com.bytedance.android.live.broadcast.api.camera;

import X.C1450450njs;
import X.C1450520njz;
import X.C1631590sS2;
import X.InterfaceC1122360fCh;
import X.InterfaceC630950OiA;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.knadapt.UseKNPlatform;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.net.URI;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CameraDirtyCheckController {
    public static final /* synthetic */ int LJII = 0;
    public final InterfaceC639450Ovs LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final C1450450njs LIZLLL;
    public Disposable LJ;
    public Disposable LJFF;
    public String LJI;

    public final void LIZ() {
        this.LJ = C1631590sS2.LIZLLL(C1450520njz.LIZ.getValue().LIZIZ(), TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 19), 20), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(10), 20));
    }

    public final void LIZJ(String enterFrom) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Disposable disposable2 = this.LJFF;
        if ((disposable2 == null || !disposable2.isDisposed()) && (disposable = this.LJFF) != null) {
            disposable.dispose();
        }
        this.LJFF = Observable.timer(2L, TimeUnit.SECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, enterFrom, 0), 20));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0nk0] */
    public final void LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCheckDirty from:");
        sb.append(enterFrom);
        ALogger.i("CameraDirtyCheckController", StringBuilderCache.release(sb));
        if (this.LJI.length() == 0) {
            final ?? r5 = new InterfaceC1122360fCh() { // from class: X.0nk0
                @Override // X.InterfaceC1122360fCh
                public final void onFail(String error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download fail,error:");
                    sb2.append(error);
                    ALogger.i("CameraDirtyCheckController", StringBuilderCache.release(sb2));
                }

                @Override // X.InterfaceC1122360fCh
                public final void onSuccess(String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download success,path:");
                    sb2.append(path);
                    ALogger.i("CameraDirtyCheckController", StringBuilderCache.release(sb2));
                    CameraDirtyCheckController cameraDirtyCheckController = this.LIZ;
                    cameraDirtyCheckController.LJI = path;
                    cameraDirtyCheckController.LIZ.Z(cameraDirtyCheckController.LIZLLL, path);
                }
            };
            DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{"TaintSceneDetectModel"}, MapsKt__MapsKt.mutableMapOf(new Pair("TaintSceneDetectModel", CollectionsKt__CollectionsKt.mutableListOf("lens_taint_scene_detect"))), new IFetchResourceListener() { // from class: X.0fCg
                public final /* synthetic */ String LIZ = "lens_taint_scene_detect";

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onFailure(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    InterfaceC1122360fCh interfaceC1122360fCh = r5;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fetchResourcesByRequirementsAndModelNames onFailure: ");
                    sb2.append(Log.getStackTraceString(exception));
                    interfaceC1122360fCh.onFail(StringBuilderCache.release(sb2));
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onSuccess(long j) {
                    String strFindResourceUri;
                    try {
                        if (UseKNPlatform.enableKNPlatform) {
                            strFindResourceUri = AlgorithmResourceManager.Companion.getInstance().getResourceFinder().findResourceUri(this.LIZ);
                        } else {
                            strFindResourceUri = DownloadableModelSupportResourceFinder.findResourceUri(null, this.LIZ);
                        }
                        String str = "";
                        try {
                            String path = URI.create(strFindResourceUri).getPath();
                            if (!TextUtils.isEmpty(path) && new File(path).exists()) {
                                Intrinsics.checkNotNull(path);
                                str = path;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.api.ut.ModelDownloadHelper$downloadModel$1", "trgfipat2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (str.length() == 0) {
                            r5.onFail("fetchResourcesByRequirementsAndModelNames success, but tryGetFilePatch empty");
                        } else {
                            r5.onSuccess(str);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.api.ut.ModelDownloadHelper$downloadModel$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        r5.onFail("fetchResourcesByRequirementsAndModelNames success, but getResourceFinder appear exception " + e2);
                    }
                }
            });
            return;
        }
        this.LIZ.Z(this.LIZLLL, this.LJI);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0njs] */
    public CameraDirtyCheckController(InterfaceC639450Ovs liveStream, String eventPage) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.LIZ = liveStream;
        this.LIZIZ = eventPage;
        this.LIZJ = LazyKt__LazyJVMKt.lazy((CameraDirtyCheckController$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.live.broadcast.api.camera.CameraDirtyCheckController$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "CameraDirtyCheckController$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LIZLLL = new InterfaceC630950OiA() { // from class: X.0njs
            @Override // X.InterfaceC630950OiA
            public final void LIZ(final float f, final int i) {
                if (f < 0.0f) {
                    return;
                }
                if (!this.LIZ.LIZ.getStatus().LIZ() && Intrinsics.areEqual(this.LIZ.LIZIZ, "live_take_detail")) {
                    return;
                }
                Handler handler = (Handler) this.LIZ.LIZJ.getValue();
                final CameraDirtyCheckController cameraDirtyCheckController = this.LIZ;
                handler.post(new Runnable() { // from class: X.0njr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C659710PnS.LIZ(i, cameraDirtyCheckController.LIZIZ, true, f);
                    }
                });
            }
        };
        this.LJI = "";
    }
}
