package X;

import Y.AComparatorS72S0000000_19;
import Y.AConsumerS130S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.taskcenter.panel.model.PanelInfo;
import com.bytedance.android.live.profit.taskcenter.panel.trace.LiveTaskPanelTraceMonitor;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17vw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21230517vw {
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final PriorityQueue<PanelInfo> LIZIZ = new PriorityQueue<>(11, new AComparatorS72S0000000_19(4));
    public final List<InterfaceC21231317w4> LIZJ = new ArrayList();
    public final List<InterfaceC21231517w6> LIZLLL = new ArrayList();
    public HybridDialog LJ;

    public final void LJ() {
        Object obj;
        Object obj2;
        final C1481970oYi c1481970oYi;
        PropertyOwner propertyOwner;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showNextPanel start currentPanel.state=");
        PanelInfo panelInfoPeek = this.LIZIZ.peek();
        HybridDialog hybridDialogShowHybridDialog = null;
        if (panelInfoPeek != null && (propertyOwner = panelInfoPeek.LJIIIIZZ) != null) {
            obj = propertyOwner.c;
        } else {
            obj = null;
        }
        sb.append(obj);
        LIZ(StringBuilderCache.release(sb));
        final PanelInfo panelInfoPeek2 = this.LIZIZ.peek();
        if (panelInfoPeek2 != null && panelInfoPeek2.LJIIIIZZ.c == PanelInfo.State.WAITING) {
            LIZ("checkMutexStrategy");
            List<InterfaceC21231317w4> list = this.LIZJ;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (!((InterfaceC21231317w4) it.next()).LIZJ(panelInfoPeek2)) {
                        return;
                    }
                }
            }
            panelInfoPeek2.LIZIZ(PanelInfo.State.READY, null);
            LIZ("showNextPanel showHybridDialog");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showHybridDialog start curState=");
            PropertyOwner propertyOwner2 = panelInfoPeek2.LJIIIIZZ;
            if (propertyOwner2 != null) {
                obj2 = propertyOwner2.c;
            } else {
                obj2 = null;
            }
            sb2.append(obj2);
            LIZ(StringBuilderCache.release(sb2));
            final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("panel_info", String.valueOf(panelInfoPeek2)));
            if (C1481610oY8.LIZ().booleanValue()) {
                c1481970oYi = new C1481970oYi();
                c1481970oYi.LIZJ = panelInfoPeek2.LIZIZ;
                c1481970oYi.LIZLLL("OPEN_CONTAINER_START");
            } else {
                c1481970oYi = null;
            }
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBaseBrowserService != null) {
                hybridDialogShowHybridDialog = iBaseBrowserService.showHybridDialog(panelInfoPeek2.LIZ, panelInfoPeek2.LIZIZ, new CommonLifecycle() { // from class: X.17vz
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareComponentStart() {
                        C1481970oYi c1481970oYi2 = c1481970oYi;
                        if (c1481970oYi2 != null) {
                            c1481970oYi2.LIZLLL("PREPARE_COMPONENT");
                        }
                        this.getClass();
                        C21230517vw.LIZ("showHybridDialog onPrepareComponentStart");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onRelease() {
                        Dialog dialog;
                        super.onRelease();
                        PanelInfo panelInfo = panelInfoPeek2;
                        PanelInfo.State state = PanelInfo.State.DISMISSED;
                        HybridDialog hybridDialog = this.LJ;
                        if (hybridDialog != null) {
                            dialog = hybridDialog.getDialog();
                        } else {
                            dialog = null;
                        }
                        panelInfo.LIZIZ(state, dialog);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        Dialog dialog;
                        C1481970oYi c1481970oYi2 = c1481970oYi;
                        if (c1481970oYi2 != null) {
                            c1481970oYi2.LIZLLL("ON_PAGE_FINISH");
                            c1481970oYi2.LJI();
                        }
                        mapMutableMapOf.put("hybrid_state", "load_success");
                        C21230517vw c21230517vw = this;
                        String step = LiveTaskPanelTraceMonitor.Step.PANEL_SHOW_HYBRID_SUCCESS.getStep();
                        Map<String, String> map = mapMutableMapOf;
                        c21230517vw.getClass();
                        C21230517vw.LIZLLL(step, map);
                        PanelInfo panelInfo = panelInfoPeek2;
                        PanelInfo.State state = PanelInfo.State.SHOWING;
                        HybridDialog hybridDialog = this.LJ;
                        if (hybridDialog != null) {
                            dialog = hybridDialog.getDialog();
                        } else {
                            dialog = null;
                        }
                        panelInfo.LIZIZ(state, dialog);
                        this.getClass();
                        C21230517vw.LIZ("showHybridDialog onLoadSuccess");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadStart(View view, boolean z) {
                        C1481970oYi c1481970oYi2 = c1481970oYi;
                        if (c1481970oYi2 != null) {
                            c1481970oYi2.LIZLLL("LOAD_URL");
                        }
                        this.getClass();
                        C21230517vw.LIZ("showHybridDialog onLoadStart");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                        Intrinsics.checkNotNullParameter(scheme, "scheme");
                        Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                        C1481970oYi c1481970oYi2 = c1481970oYi;
                        if (c1481970oYi2 != null) {
                            c1481970oYi2.LIZLLL("PREPARE_DATA");
                        }
                        this.getClass();
                        C21230517vw.LIZ("showHybridDialog onPrepareInitDataStart");
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str, String str2) {
                        Dialog dialog;
                        super.onLoadFail(view, str, str2);
                        PanelInfo panelInfo = panelInfoPeek2;
                        PanelInfo.State state = PanelInfo.State.DISMISSED;
                        HybridDialog hybridDialog = this.LJ;
                        if (hybridDialog != null) {
                            dialog = hybridDialog.getDialog();
                        } else {
                            dialog = null;
                        }
                        panelInfo.LIZIZ(state, dialog);
                        C21230517vw c21230517vw = this;
                        Uri uri = panelInfoPeek2.LIZIZ;
                        c21230517vw.getClass();
                        C1148670ft8.LIZIZ(0, this.LIZIZ.size(), C21230517vw.LIZJ(uri));
                    }
                }, panelInfoPeek2.LIZJ, null);
            }
            this.LJ = hybridDialogShowHybridDialog;
        }
    }

    public static void LIZ(String str) {
        ALogger.i("TaskPanelManager", str);
    }

    public static String LIZJ(Uri uri) {
        Uri uriLIZJ;
        if (uri != null) {
            try {
                C1641610siC c1641610siCLIZLLL = new C1641610siC(uri).LIZLLL("url");
                if (c1641610siCLIZLLL != null && (uriLIZJ = c1641610siCLIZLLL.LIZJ()) != null) {
                    String path = uriLIZJ.getPath();
                    if (path != null) {
                        return path;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.taskcenter.pa.TaskPanelManager", "gurpat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public static void LIZLLL(String str, Map map) {
        LiveTaskPanelTraceMonitor.LIZ(LiveTaskPanelTraceMonitor.EventName.TTLIVE_TASK_PANEL_MANAGE.getEventName(), str, map);
    }

    public final void LIZIZ(Context context, Uri uri, Bundle bundle, InterfaceDialogInterfaceOnDismissListenerC1481950oYg callBack) throws NumberFormatException {
        Integer numValueOf;
        int iIntValue;
        int i;
        int i2;
        int i3;
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (this.LIZ.isDisposed()) {
            return;
        }
        String queryParameter = uri.getQueryParameter("priority_level");
        Dialog dialog = null;
        if (queryParameter != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
        } else {
            numValueOf = null;
        }
        boolean z2 = true;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addPanel uri=");
        sb.append(uri);
        sb.append(" priority=");
        sb.append(iIntValue);
        LIZ(StringBuilderCache.release(sb));
        String queryParameter2 = uri.getQueryParameter(Scene.SCENE_SERVICE);
        String str2 = "";
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("daily_limit");
        if (queryParameter3 != null) {
            i = Integer.parseInt(queryParameter3);
        } else {
            i = 0;
        }
        String queryParameter4 = uri.getQueryParameter("lifetime_limit");
        if (queryParameter4 != null) {
            i2 = Integer.parseInt(queryParameter4);
        } else {
            i2 = 0;
        }
        String queryParameter5 = uri.getQueryParameter("activity_id");
        if (queryParameter5 != null) {
            str2 = queryParameter5;
        }
        String queryParameter6 = uri.getQueryParameter("min_interval");
        if (queryParameter6 != null) {
            i3 = Integer.parseInt(queryParameter6);
        } else {
            i3 = 0;
        }
        C21231117w2 c21231117w2 = new C21231117w2(queryParameter2, i, i2, str2, i3);
        LIZ("checkFrequencyStrategy");
        List<InterfaceC21231517w6> list = this.LIZLLL;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            z = true;
        } else {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (!((InterfaceC21231517w6) it.next()).LIZIZ(c21231117w2)) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf.booleanValue()) {
            boolValueOf.booleanValue();
            PanelInfo panelInfo = new PanelInfo(context, uri, bundle, iIntValue, c21231117w2, callBack);
            LIZLLL(LiveTaskPanelTraceMonitor.Step.CREATE_PANEL_INFO.getStep(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel_info", panelInfo.toString())));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("observePanelState curState=");
            sb2.append(panelInfo.LJIIIIZZ.c);
            LIZ(StringBuilderCache.release(sb2));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cur_state", panelInfo.LJIIIIZZ.c), TuplesKt.to("panel_info", panelInfo.toString()));
            LIZLLL(LiveTaskPanelTraceMonitor.Step.OBSERVE_PANEL_STATE.getStep(), mapMutableMapOf);
            RxUtilKt.LIZIZ(panelInfo.LJIIIIZZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(this, (C21230517vw) panelInfo, (PanelInfo) mapMutableMapOf, (Map<String, ? extends Object>) 19), 141)), this.LIZ);
            if (iIntValue == 10) {
                PanelInfo panelInfoPeek = this.LIZIZ.peek();
                if (panelInfoPeek != null) {
                    PanelInfo.State state = PanelInfo.State.DISMISSED;
                    HybridDialog hybridDialog = this.LJ;
                    if (hybridDialog != null) {
                        dialog = hybridDialog.getDialog();
                    }
                    panelInfoPeek.LIZIZ(state, dialog);
                }
            } else {
                this.LIZIZ.add(panelInfo);
            }
            LJ();
        } else {
            LIZ("checkFrequency false");
            z2 = false;
        }
        String strLIZJ = LIZJ(uri);
        int size = this.LIZIZ.size();
        HashMap mapLIZ = C1148670ft8.LIZ();
        mapLIZ.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZJ);
        mapLIZ.put("priority", String.valueOf(iIntValue));
        if (z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapLIZ.put("is_frequency_pass", str);
        mapLIZ.put("queue_size", String.valueOf(size));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapLIZ);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_task_add_panel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
