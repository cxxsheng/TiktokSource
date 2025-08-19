package X;

import Y.ACallableS125S0200000_31;
import android.content.Context;
import android.net.Uri;
import bolts.Task;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.LynxViewClientGroup;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.event.LynxEventDetail;
import com.ss.android.ugc.aweme.lancet.lynx.LynxJarvisTraceAB;
import com.ss.android.ugc.aweme.lancet.lynx.LynxTimingLancet;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0q3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1539480q3T extends LynxViewClientGroup {
    public String a;
    public String b;
    public WeakReference<AnnieXLynxView> c;
    public Uri d;
    public WeakReference<IAnnieXLifeCycle> e;

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onDataUpdated() {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onDataUpdated();
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onDataUpdated(annieXLynxView);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onDestroy() {
        C894320Yvz c894320Yvz;
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        IAnnieXLifeCycle iAnnieXLifeCycle = null;
        if (weakReference != null) {
            iAnnieXLifeCycle = weakReference.get();
        }
        if ((iAnnieXLifeCycle instanceof C894320Yvz) && (c894320Yvz = (C894320Yvz) iAnnieXLifeCycle) != null) {
            c894320Yvz.onDestroy();
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onPageUpdate() {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onPageUpdate();
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onPageUpdate(annieXLynxView);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onRuntimeReady() {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onRuntimeReady();
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onRuntimeReady(annieXLynxView);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onFirstScreen() {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onFirstScreen();
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onFirstScreen(annieXLynxView);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = this.a;
        monitorManager.getClass();
        MonitorManager.LJIIJ(str);
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onLoadSuccess() {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        AnnieXLynxView annieXLynxView2;
        super.onLoadSuccess();
        WeakReference<AnnieXLynxView> weakReference = this.c;
        if (weakReference != null && (annieXLynxView2 = weakReference.get()) != null) {
            annieXLynxView2.LJII(this.b);
        }
        WeakReference<IAnnieXLifeCycle> weakReference2 = this.e;
        if (weakReference2 != null && (iAnnieXLifeCycle = weakReference2.get()) != null) {
            Uri uri = this.d;
            WeakReference<AnnieXLynxView> weakReference3 = this.c;
            if (weakReference3 != null) {
                annieXLynxView = weakReference3.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onLoadUriSuccess(uri, annieXLynxView);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = this.a;
        monitorManager.getClass();
        MonitorManager.LJIJ(str);
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onLynxEvent(LynxEventDetail lynxEventDetail) {
        super.onLynxEvent(lynxEventDetail);
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onLoadFailed(String str) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onLoadFailed(str);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onLoadFailed(annieXLynxView, str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onReceivedError(String str) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onReceivedError(str);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onReceivedError(annieXLynxView, str);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        super.onScrollStart(scrollInfo);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onScrollStop(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        super.onScrollStop(scrollInfo);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onScrollStop(scrollInfo);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onTemplateBundleReady(TemplateBundle bundle) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onTemplateBundleReady(bundle);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onFirstLoadPerfReady(lynxPerfMetric);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            JSONObject jSONObject = null;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            if (lynxPerfMetric != null) {
                jSONObject = lynxPerfMetric.toJSONObject();
            }
            iAnnieXLifeCycle.onFirstLoadPerfReady(annieXLynxView, jSONObject);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onUpdatePerfReady(lynxPerfMetric);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            JSONObject jSONObject = null;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            if (lynxPerfMetric != null) {
                jSONObject = lynxPerfMetric.toJSONObject();
            }
            iAnnieXLifeCycle.onUpdatePerfReady(annieXLynxView, jSONObject);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onPageStart(String str) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        AnnieXLynxView annieXLynxView;
        super.onPageStart(str);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView = weakReference2.get();
            } else {
                annieXLynxView = null;
            }
            iAnnieXLifeCycle.onPageStart(annieXLynxView, str);
        }
        if (str != null) {
            this.d = Uri.parse(str);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str2 = this.a;
        monitorManager.getClass();
        MonitorManager.LJJIII(str2);
        if (LynxJarvisTraceAB.INSTANCE.isEnable() && str != null) {
            LynxTimingLancet.currentUrl = str;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/life_trade_c_confirm_order/", false, 2, (Object) null)) {
                C1259300ilZ lifeTradeConfirmOrderSceneMonitor = LynxTimingLancet.Companion.getLifeTradeConfirmOrderSceneMonitor();
                if (lifeTradeConfirmOrderSceneMonitor != null) {
                    lifeTradeConfirmOrderSceneMonitor.LJIILL();
                }
                LynxTimingLancet.pageStart = true;
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onTimingSetup(Map map) {
        LynxDevtool lynxDevtoolLJJ;
        AnnieXLynxView annieXLynxView;
        IAnnieXLifeCycle iAnnieXLifeCycle;
        super.onTimingSetup(map);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onTimingSetup(map);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = this.a;
        WeakReference<AnnieXLynxView> weakReference2 = this.c;
        if (weakReference2 != null && (annieXLynxView = weakReference2.get()) != null) {
            lynxDevtoolLJJ = annieXLynxView.LJJ();
        } else {
            lynxDevtoolLJJ = null;
        }
        monitorManager.getClass();
        MonitorManager.LJJIZ(str, map, lynxDevtoolLJJ);
        if (LynxJarvisTraceAB.INSTANCE.isEnable()) {
            LynxTimingLancet.Companion.reportJarvisEvent(map, new LinkedHashMap());
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onReceivedError(LynxError lynxError) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        C894320Yvz c894320Yvz;
        AnnieXLynxView annieXLynxView;
        IAnnieXLifeCycle iAnnieXLifeCycle2;
        ResourceInfo resourceInfo$anniex_release;
        AnnieXLynxView annieXLynxView2;
        IAnnieXLifeCycle iAnnieXLifeCycle3;
        AnnieXLynxView annieXLynxView3;
        super.onReceivedError(lynxError);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        AnnieXLynxView annieXLynxView4 = null;
        if (weakReference != null && (iAnnieXLifeCycle3 = weakReference.get()) != null) {
            WeakReference<AnnieXLynxView> weakReference2 = this.c;
            if (weakReference2 != null) {
                annieXLynxView3 = weakReference2.get();
            } else {
                annieXLynxView3 = null;
            }
            iAnnieXLifeCycle3.onReceivedError(annieXLynxView3, lynxError);
        }
        if (IConditionCallKt.enableLynx100ErrorFix()) {
            if (lynxError != null) {
                WeakReference<AnnieXLynxView> weakReference3 = this.c;
                if (weakReference3 != null && (annieXLynxView2 = weakReference3.get()) != null) {
                    resourceInfo$anniex_release = annieXLynxView2.getResourceInfo$anniex_release();
                } else {
                    resourceInfo$anniex_release = null;
                }
                if (lynxError.getErrorCode() == 102 && resourceInfo$anniex_release != null) {
                    Task.call(new ACallableS125S0200000_31(resourceInfo$anniex_release, this, 1), Task.BACKGROUND_EXECUTOR);
                }
            } else {
                return;
            }
        } else if (lynxError == null) {
            return;
        }
        if (lynxError.isFatal() && this.d != null) {
            WeakReference<IAnnieXLifeCycle> weakReference4 = this.e;
            if (weakReference4 != null && (iAnnieXLifeCycle2 = weakReference4.get()) != null) {
                Uri uri = this.d;
                Intrinsics.checkNotNull(uri);
                iAnnieXLifeCycle2.onLoadFail(uri, new Throwable(lynxError.toString()));
            }
            WeakReference<IAnnieXLifeCycle> weakReference5 = this.e;
            if (weakReference5 != null) {
                iAnnieXLifeCycle = weakReference5.get();
            } else {
                iAnnieXLifeCycle = null;
            }
            if ((iAnnieXLifeCycle instanceof C894320Yvz) && (c894320Yvz = (C894320Yvz) iAnnieXLifeCycle) != null) {
                WeakReference<AnnieXLynxView> weakReference6 = this.c;
                if (weakReference6 != null) {
                    annieXLynxView = weakReference6.get();
                } else {
                    annieXLynxView = null;
                }
                c894320Yvz.LIZ(annieXLynxView, lynxError.getErrorCode(), lynxError.getMsg());
            }
            MonitorManager monitorManager = MonitorManager.LIZ;
            String str = this.b;
            String str2 = this.a;
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Engine;
            String msg = lynxError.getMsg();
            if (msg == null) {
                msg = "";
            }
            WeakReference<AnnieXLynxView> weakReference7 = this.c;
            if (weakReference7 != null) {
                annieXLynxView4 = weakReference7.get();
            }
            monitorManager.getClass();
            MonitorManager.LJIILLIIL(str, errStage, str2, msg, annieXLynxView4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8 A[PHI: r1 r2 r21
      0x00e8: PHI (r1v10 java.lang.String) = 
      (r1v13 java.lang.String)
      (r1v13 java.lang.String)
      (r1v13 java.lang.String)
      (r1v14 java.lang.String)
      (r1v14 java.lang.String)
     binds: [B:40:0x00da, B:42:0x00e0, B:44:0x00e6, B:32:0x00be, B:34:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r2v6 java.lang.String) = 
      (r2v8 java.lang.String)
      (r2v8 java.lang.String)
      (r2v8 java.lang.String)
      (r2v9 java.lang.String)
      (r2v9 java.lang.String)
     binds: [B:40:0x00da, B:42:0x00e0, B:44:0x00e6, B:32:0x00be, B:34:0x00c6] A[DONT_GENERATE, DONT_INLINE]
      0x00e8: PHI (r21v2 boolean) = (r21v4 boolean), (r21v4 boolean), (r21v4 boolean), (r21v5 boolean), (r21v5 boolean) binds: [B:40:0x00da, B:42:0x00e0, B:44:0x00e6, B:32:0x00be, B:34:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0138  */
    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String shouldRedirectImageUrl(java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1539480q3T.shouldRedirectImageUrl(java.lang.String):java.lang.String");
    }

    public C1539480q3T(AnnieXLynxView annieXLynxView, String sessionId, String bid) {
        WeakReference<AnnieXLynxView> weakReference;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.a = sessionId;
        this.b = bid;
        if (annieXLynxView != null) {
            weakReference = new WeakReference<>(annieXLynxView);
        } else {
            weakReference = null;
        }
        this.c = weakReference;
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        super.onModuleMethodInvoked(str, str2, i);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onModuleMethodInvoked(str, str2, i);
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient
    public void onTimingUpdate(Map map, Map map2, String str) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        super.onTimingUpdate(map, map2, str);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.onTimingUpdate(map, map2, str);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str2 = this.a;
        monitorManager.getClass();
        MonitorManager.LJJJ(str2, str, map, map2);
        if (LynxJarvisTraceAB.INSTANCE.isEnable()) {
            LynxTimingLancet.Companion companion = LynxTimingLancet.Companion;
            companion.reportJarvisEvent(map, map2);
            String str3 = LynxTimingLancet.currentUrl;
            if (StringsKt__StringsJVMKt.equals$default(str, "__lynx_timing_actual_fmp", false, 2, null) && LynxTimingLancet.pageStart && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "/life_trade_c_confirm_order/", false, 2, (Object) null)) {
                C1259300ilZ lifeTradeConfirmOrderSceneMonitor = companion.getLifeTradeConfirmOrderSceneMonitor();
                if (lifeTradeConfirmOrderSceneMonitor != null) {
                    lifeTradeConfirmOrderSceneMonitor.LJIILLIIL();
                }
                LynxTimingLancet.pageStart = false;
            }
        }
    }

    @Override // com.lynx.tasm.LynxViewClientGroup, com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        IAnnieXLifeCycle iAnnieXLifeCycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        super.loadImage(context, str, str2, f, f2, transformer, handler);
        WeakReference<IAnnieXLifeCycle> weakReference = this.e;
        if (weakReference != null && (iAnnieXLifeCycle = weakReference.get()) != null) {
            iAnnieXLifeCycle.loadImage(context, str, str2, f, f2, transformer, handler);
        }
    }
}
