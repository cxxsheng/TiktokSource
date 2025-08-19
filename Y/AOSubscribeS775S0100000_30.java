package Y;

import X.C1429770nCW;
import X.C1462970o44;
import X.C1469540oEf;
import X.C1476850oQS;
import X.C1476860oQT;
import X.C1606010rmm;
import X.C1929407aL;
import X.C19779012Kb;
import X.C1C0R;
import X.C659730PnU;
import X.InterfaceC1162204Zt;
import X.InterfaceC1430280nDL;
import X.InterfaceC1630620sQT;
import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader;
import com.bytedance.android.live.broadcastgame.opengame.test.OpenPlatformPerformancePanel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AOSubscribeS775S0100000_30 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<HttpResponse> observableEmitter) {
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
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS775S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$6(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        if (iHostLiveOpenPlatformLJIJJ != null) {
            iHostLiveOpenPlatformLJIJJ.preloadMiniGame(((C1469540oEf) aOSubscribeS775S0100000_30.l0).LIZLLL);
        }
    }

    public static final void subscribe$0(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            it.onNext(((C19779012Kb) aOSubscribeS775S0100000_30.l0).LIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.clo3.CloudNetworkExecutor$doOnBuildRequest$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            if (!it.isDisposed()) {
                it.onError(e);
            } else {
                ALogger.d("CloudNetworkExecutor", e.getMessage());
            }
        }
        it.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            it.onNext(((InterfaceC1430280nDL) aOSubscribeS775S0100000_30.l0).LIZ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.n.ou.OpenNetworkExecutor$setDoOnRequestFinish$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            if (!it.isDisposed()) {
                it.onError(e);
            } else {
                ALogger.d("OpenNetworkExecutor", e.getMessage());
            }
        }
        it.onComplete();
    }

    public static final void subscribe$5(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter emmiter) {
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        final AObjectS143S0100000_3 aObjectS143S0100000_3 = new AObjectS143S0100000_3(emmiter, 15);
        DataCenter dataCenter = (DataCenter) aOSubscribeS775S0100000_30.l0;
        if (dataCenter != null) {
            dataCenter.observe("data_online_changed_list", aObjectS143S0100000_3);
        }
        final DataCenter dataCenter2 = (DataCenter) aOSubscribeS775S0100000_30.l0;
        emmiter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0ohU
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                DataCenter dataCenter3 = dataCenter2;
                if (dataCenter3 != null) {
                    dataCenter3.removeObserver(aObjectS143S0100000_3);
                }
            }
        });
    }

    public static final void subscribe$7(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(emitter, 214);
        final DataCenter dataCenter = (DataCenter) aOSubscribeS775S0100000_30.l0;
        emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0ohK
            @Override // X.InterfaceC1630620sQT
            public final void cancel() {
                dataCenter.removeObserver("data_online_changed_list", aObjectS153S0100000_15);
            }
        });
        ((DataCenter) aOSubscribeS775S0100000_30.l0).observeForever("data_online_changed_list", aObjectS153S0100000_15);
    }

    public static final void subscribe$1(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) aOSubscribeS775S0100000_30.l0).compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String strMd5Hex = DigestUtils.md5Hex(byteArray);
        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
        Intrinsics.checkNotNull(strMd5Hex);
        ReportPicUploader.LJ = strMd5Hex;
        String str = ReportPicUploader.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoBitmapShotWhenReport before insert cache all md5 = ");
        sb.append(ReportPicUploader.LIZIZ(ReportPicUploader.LIZJ()));
        ALogger.i(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("videoBitmapShotWhenReport md5 = ");
        sb2.append(strMd5Hex);
        ALogger.i(str, StringBuilderCache.release(sb2));
        ReportPicUploader.LIZJ().put(strMd5Hex, byteArray);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("videoBitmapShotWhenReport after insert cache all md5 =");
        sb3.append(ReportPicUploader.LIZIZ(ReportPicUploader.LIZJ()));
        ALogger.i(str, StringBuilderCache.release(sb3));
        ((Bitmap) aOSubscribeS775S0100000_30.l0).recycle();
    }

    public static final void subscribe$4(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter emitter) {
        Object objCreateFailure;
        InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDL;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C659730PnU c659730PnU = (C659730PnU) aOSubscribeS775S0100000_30.l0;
        try {
            if (C1429770nCW.LIZ.getValue().booleanValue()) {
                interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(c659730PnU.LIZ(), CollectionsKt__CollectionsKt.emptyList(), Boolean.valueOf(c659730PnU.LIZIZ));
            } else {
                interfaceC1430280nDL = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).get(c659730PnU.LIZ(), CollectionsKt__CollectionsKt.emptyList(), Boolean.valueOf(c659730PnU.LIZIZ));
            }
            HttpResponse httpResponseLIZ = interfaceC1430280nDL.LIZ();
            String strLIZ = httpResponseLIZ.LIZ("x-gecko-proxy-pkgid");
            byte[] bArr = httpResponseLIZ.LJ;
            Intrinsics.checkNotNull(bArr);
            emitter.onNext(new C1C0R(new JSONObject(new String(bArr, Charsets.UTF_8)), strLIZ));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.sc.im.ge.GeckoCDNDataSource$provide$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.onError(thM1869exceptionOrNullimpl);
        }
        emitter.onComplete();
    }

    public static final void subscribe$3(AOSubscribeS775S0100000_30 aOSubscribeS775S0100000_30, ObservableEmitter it) {
        boolean z;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPl1;
        Intrinsics.checkNotNullParameter(it, "it");
        float fLIZJ = ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getOpenPlatformPerfProvider().LIZJ();
        float fLIZLLL = ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getOpenPlatformPerfProvider().LIZLLL();
        float fLIZ = ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getOpenPlatformPerfProvider().LIZ();
        float uIStallRate = ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getOpenPlatformPerfProvider().getUIStallRate();
        float fLIZIZ = ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getOpenPlatformPerfProvider().LIZIZ();
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162204ZtPl1 = c1462970o44LIZ.pl1()) != null && interfaceC1162204ZtPl1.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getClass();
            String strLIZ = OpenPlatformPerformancePanel.LIZ(fLIZLLL);
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).getClass();
            String strLIZ2 = OpenPlatformPerformancePanel.LIZ(uIStallRate);
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZJ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(fLIZIZ)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            it.onNext(new C1476850oQS(strLIZ, str, strLIZ2, str2, str3));
        } else {
            OpenPlatformPerformancePanel openPlatformPerformancePanel = (OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0;
            int i = openPlatformPerformancePanel.n + 1;
            openPlatformPerformancePanel.n = i;
            float f = openPlatformPerformancePanel.h + fLIZLLL;
            openPlatformPerformancePanel.h = f;
            float f2 = i;
            float f3 = f / f2;
            float f4 = openPlatformPerformancePanel.j + fLIZ;
            openPlatformPerformancePanel.j = f4;
            openPlatformPerformancePanel.i = f4 / f2;
            float f5 = openPlatformPerformancePanel.l + uIStallRate;
            openPlatformPerformancePanel.l = f5;
            openPlatformPerformancePanel.k = f5 / f2;
            float f6 = openPlatformPerformancePanel.g + fLIZJ;
            openPlatformPerformancePanel.g = f6;
            openPlatformPerformancePanel.f = f6 / f2;
            if (fLIZIZ > openPlatformPerformancePanel.f5726m) {
                openPlatformPerformancePanel.f5726m = fLIZIZ;
            }
            if (fLIZJ < 13.0f) {
                openPlatformPerformancePanel.o++;
            }
            openPlatformPerformancePanel.p = openPlatformPerformancePanel.o / f2;
            String strLIZ3 = OpenPlatformPerformancePanel.LIZ(f3);
            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            String strLIZ4 = OpenPlatformPerformancePanel.LIZ(((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).k);
            String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            String strLIZ5 = OpenPlatformPerformancePanel.LIZ(((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).p);
            String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((OpenPlatformPerformancePanel) aOSubscribeS775S0100000_30.l0).f5726m)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            it.onNext(new C1476860oQT(strLIZ3, str4, strLIZ4, str5, strLIZ5, str6));
        }
        it.onComplete();
    }
}
