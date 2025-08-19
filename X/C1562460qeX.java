package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.LynxKitView;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.event.LynxEventDetail;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562460qeX extends LynxViewClient {
    public final String a = "DefaultLynxViewClient";
    public Uri b;
    public final C1562610qem c;
    public IHybridKitLifeCycle d;
    public HybridContext e;
    public final InterfaceC1563890qgq f;
    public FpsTracer g;
    public final IKitView h;

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onDestroy();
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onFirstScreen();
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onLoadSuccess();
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onPageUpdate();
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdateDataWithoutChange() {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onUpdateDataWithoutChange();
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() {
        HybridKitType hybridKitType;
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onRuntimeReady();
            }
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.d;
        if (iHybridKitLifeCycle != null) {
            C1562610qem c1562610qem2 = this.c;
            if (c1562610qem2 == null || (hybridKitType = c1562610qem2.LIZ) == null) {
                hybridKitType = HybridKitType.UNKNOWN;
            }
            iHybridKitLifeCycle.onRuntimeReady(hybridKitType);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLynxViewAndJSRuntimeDestroy() {
        InterfaceC831960Wdb interfaceC831960Wdb;
        super.onLynxViewAndJSRuntimeDestroy();
        IKitView iKitView = this.h;
        if (iKitView != null) {
            LynxKitView lynxKitView = (LynxKitView) iKitView;
            String containerId = lynxKitView.getHybridContext().LJIIIIZZ;
            if (containerId == null) {
                containerId = lynxKitView.getHybridContext().getContainerId();
            }
            C1562610qem c1562610qem = lynxKitView.c;
            if (c1562610qem != null && (interfaceC831960Wdb = c1562610qem.LJIIIZ) != null) {
                interfaceC831960Wdb.onDestroy();
            }
            if (lynxKitView.i) {
                IHybridKitLifeCycle iHybridKitLifeCycle = lynxKitView.e;
                if (iHybridKitLifeCycle != null) {
                    iHybridKitLifeCycle.onClearContext();
                }
            } else {
                IHybridKitLifeCycle iHybridKitLifeCycle2 = lynxKitView.e;
                if (iHybridKitLifeCycle2 != null) {
                    iHybridKitLifeCycle2.onDestroy();
                }
            }
            C1562700qev.LIZ.remove(containerId);
            C1562700qev.LIZIZ.remove(containerId);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.lynx.hybrid.LynxKitView");
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onFirstLoadPerfReady(lynxPerfMetric);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadFailed(String str) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onLoadFailed(str);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public void onLynxEvent(LynxEventDetail lynxEventDetail) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onLynxEvent(lynxEventDetail);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(Map<String, Object> map) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onTimingSetup(map);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onUpdatePerfReady(lynxPerfMetric);
            }
        }
    }

    public final String LIZ(String str) {
        String string = new Uri.Builder().scheme("asset").authority("").path(str).build().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "Uri.Builder()\n          …      .build().toString()");
        return string;
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageStart(String str) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onPageStart(str);
            }
        }
        if (str != null) {
            this.b = Uri.parse(str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        String str;
        super.onScrollStop(scrollInfo);
        FpsTracer fpsTracer = this.g;
        if (fpsTracer != null) {
            fpsTracer.stop();
        }
        if (scrollInfo != null && (str = scrollInfo.mScrollMonitorTag) != null && str.length() > 0) {
            try {
                FpsMonitorFactory.Companion.create("spark_lynx_scroll").stop();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.DefaultLynxViewClient", "onScrollStop", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onReceivedError(LynxError lynxError) {
        Uri uri;
        IHybridKitLifeCycle iHybridKitLifeCycle;
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onReceivedError(lynxError);
            }
        }
        if (lynxError != null && lynxError.isFatal() && (uri = this.b) != null && (iHybridKitLifeCycle = this.d) != null) {
            IKitView iKitView = this.h;
            String strValueOf = String.valueOf(uri);
            HybridKitError hybridKitError = new HybridKitError();
            hybridKitError.LIZ = 210;
            hybridKitError.LIZIZ = "LynxReceiveError";
            lynxError.getErrorCode();
            lynxError.getMsg();
            iHybridKitLifeCycle.onLoadFailed(iKitView, strValueOf, hybridKitError);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        String str;
        Object objCreateFailure;
        HybridSchemaParam hybridSchemaParam;
        super.onScrollStart(scrollInfo);
        if (scrollInfo != null && (str = scrollInfo.mScrollMonitorTag) != null && str.length() > 0) {
            if (this.g == null) {
                try {
                    this.g = new FpsTracer(str);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ly.hy.DefaultLynxViewClient", "onScrollStart", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                    C595820NIj.LIZ(LogLevel.E, O.C("FpsTracer failed to initialize : ", e.getMessage()), this.a);
                }
            }
            FpsTracer fpsTracer = this.g;
            if (fpsTracer != null) {
                fpsTracer.start();
            }
            try {
                FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("spark_lynx_scroll");
                fpsMonitorCreate.putExtra("tag_name", str);
                C1562610qem c1562610qem = this.c;
                if (c1562610qem != null && (hybridSchemaParam = c1562610qem.LJIIJ) != null) {
                    fpsMonitorCreate.putExtra("url", "");
                    if (hybridSchemaParam.getUrl().length() > 0) {
                        fpsMonitorCreate.putExtra("url", hybridSchemaParam.getUrl());
                    } else {
                        fpsMonitorCreate.putExtra("url", hybridSchemaParam.getSurl());
                    }
                }
                fpsMonitorCreate.start();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.hy.DefaultLynxViewClient", "onScrollStart", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.E, O.C("FpsMonitor failed to initialize : ", thM1869exceptionOrNullimpl.getMessage()), this.a);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String shouldRedirectImageUrl(java.lang.String r34) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1562460qeX.shouldRedirectImageUrl(java.lang.String):java.lang.String");
    }

    public C1562460qeX(IKitView iKitView, C1562610qem c1562610qem, InterfaceC1563890qgq interfaceC1563890qgq) {
        this.h = iKitView;
        this.c = c1562610qem;
        this.f = interfaceC1563890qgq;
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onModuleMethodInvoked(str, str2, i);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().onTimingUpdate(map, map2, str);
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        List<LynxViewClient> list;
        C1562610qem c1562610qem = this.c;
        if (c1562610qem != null && (list = c1562610qem.LJIIZILJ) != null) {
            Iterator<LynxViewClient> it = list.iterator();
            while (it.hasNext()) {
                it.next().loadImage(context, str, str2, f, f2, transformer, completionHandler);
            }
        }
    }
}
