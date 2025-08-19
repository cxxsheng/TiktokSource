package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profit.taskcenter.TaskCenterScope;
import com.bytedance.android.live.profit.taskcenter.panel.model.PanelInfo;
import com.bytedance.android.live.profit.taskcenter.panel.strategy.DialogAndTipMutex;
import com.bytedance.android.live.profit.taskcenter.panel.trace.LiveTaskPanelTraceMonitor;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS65S0500000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.17vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21230417vv implements InterfaceC1481910oYc, C07VH {
    public final TaskCenterScope a;
    public final InterfaceC1605870rmY b;
    public final CompositeDisposable c;
    public final C21230517vw d;

    @Override // X.C07VH
    public final void onStart() {
        this.b.LIZJ(this.a, InterfaceC1481910oYc.class);
        C21230517vw c21230517vw = this.d;
        c21230517vw.getClass();
        C21230517vw.LIZ("init");
        c21230517vw.LIZIZ.clear();
        ((ArrayList) c21230517vw.LIZJ).add(DialogAndTipMutex.LIZ);
        Iterator it = ((ArrayList) c21230517vw.LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21231317w4) it.next()).LIZ(c21230517vw);
        }
        List<InterfaceC21231517w6> list = c21230517vw.LIZLLL;
        ReadOnlyProperty readOnlyProperty = C17QK.LIZIZ;
        KProperty<?>[] kPropertyArr = C17QK.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[0])).booleanValue()) {
            ((ArrayList) list).add(new InterfaceC21231517w6() { // from class: X.17vx
                /* JADX WARN: Multi-variable type inference failed */
                public static HashMap LIZJ() {
                    return (HashMap) C21043717Gm.LIZIZ.getValue(null, C21043717Gm.LIZ[0]);
                }

                @Override // X.InterfaceC21231517w6
                public final void LIZ(C21231117w2 frequencyParams) throws NumberFormatException {
                    int i;
                    Intrinsics.checkNotNullParameter(frequencyParams, "frequencyParams");
                    String str = frequencyParams.LIZ;
                    if (C1419620mw9.LIZ(str) && str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                        String strRelease = StringBuilderCache.release(sb);
                        String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(new Date());
                        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("-lastShowDate");
                        String strRelease2 = StringBuilderCache.release(sb2);
                        String str3 = (String) LIZJ().get(strRelease2);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append("-showCount");
                        String strRelease3 = StringBuilderCache.release(sb3);
                        String str4 = (String) LIZJ().get(strRelease3);
                        if (str4 != null) {
                            i = Integer.parseInt(str4);
                        } else {
                            i = 0;
                        }
                        if (TextUtils.equals(str2, str3)) {
                            HashMap mapLIZJ = LIZJ();
                            mapLIZJ.put(strRelease3, String.valueOf(i + 1));
                            C21043717Gm.LIZIZ.setValue(null, C21043717Gm.LIZ[0], mapLIZJ);
                        } else {
                            HashMap mapLIZJ2 = LIZJ();
                            mapLIZJ2.put(strRelease2, str2);
                            mapLIZJ2.put(strRelease3, ProfileManager.VERSION);
                            C21043717Gm.LIZIZ.setValue(null, C21043717Gm.LIZ[0], mapLIZJ2);
                        }
                    }
                }

                @Override // X.InterfaceC21231517w6
                public final boolean LIZIZ(C21231117w2 frequencyParams) throws JSONException, NumberFormatException {
                    int i;
                    boolean z;
                    Intrinsics.checkNotNullParameter(frequencyParams, "frequencyParams");
                    int i2 = frequencyParams.LIZIZ;
                    String str = frequencyParams.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                    String strRelease = StringBuilderCache.release(sb);
                    String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(new Date());
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    HashMap mapLIZJ = LIZJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("-lastShowDate");
                    String str3 = (String) mapLIZJ.get(StringBuilderCache.release(sb2));
                    if (str3 == null) {
                        str3 = "";
                    }
                    HashMap mapLIZJ2 = LIZJ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("-showCount");
                    String str4 = (String) mapLIZJ2.get(StringBuilderCache.release(sb3));
                    if (str4 != null) {
                        i = Integer.parseInt(str4);
                    } else {
                        i = 0;
                    }
                    if (C1419620mw9.LIZ(str) && i2 > 0 && TextUtils.equals(str2, str3) && i > i2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LiveTaskPanelTraceMonitor.LIZ(LiveTaskPanelTraceMonitor.EventName.TTLIVE_TASK_PANEL_MANAGE.getEventName(), LiveTaskPanelTraceMonitor.Step.CHECK_FREQUENCY_DAILY.getStep(), MapsKt__MapsKt.mapOf(TuplesKt.to("daily_limit", String.valueOf(i2)), TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("key", strRelease), TuplesKt.to("current_date", str2), TuplesKt.to("last_data_sp", str3), TuplesKt.to("show_count_sp", String.valueOf(i)), TuplesKt.to("result", Boolean.valueOf(z))));
                    return z;
                }
            });
        }
        if (((Boolean) C17QK.LIZJ.getValue(null, kPropertyArr[1])).booleanValue()) {
            ((ArrayList) list).add(new InterfaceC21231517w6() { // from class: X.17vy
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC21231517w6
                public final void LIZ(C21231117w2 frequencyParams) throws NumberFormatException {
                    int i;
                    Intrinsics.checkNotNullParameter(frequencyParams, "frequencyParams");
                    String str = frequencyParams.LIZLLL;
                    Preference preference = C21043717Gm.LIZJ;
                    KProperty<?>[] kPropertyArr2 = C21043717Gm.LIZ;
                    String str2 = (String) ((HashMap) preference.getValue(null, kPropertyArr2[1])).get(str);
                    if (str2 != null) {
                        i = Integer.parseInt(str2);
                    } else {
                        i = 0;
                    }
                    HashMap map = (HashMap) preference.getValue(null, kPropertyArr2[1]);
                    map.put(str, String.valueOf(i + 1));
                    preference.setValue(null, kPropertyArr2[1], map);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC21231517w6
                public final boolean LIZIZ(C21231117w2 frequencyParams) throws JSONException, NumberFormatException {
                    int i;
                    boolean z;
                    Intrinsics.checkNotNullParameter(frequencyParams, "frequencyParams");
                    int i2 = frequencyParams.LIZJ;
                    String str = frequencyParams.LIZLLL;
                    String str2 = (String) ((HashMap) C21043717Gm.LIZJ.getValue(null, C21043717Gm.LIZ[1])).get(str);
                    if (str2 != null) {
                        i = Integer.parseInt(str2);
                    } else {
                        i = 0;
                    }
                    if (C1419620mw9.LIZ(str) && i2 > 0 && i > i2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LiveTaskPanelTraceMonitor.LIZ(LiveTaskPanelTraceMonitor.EventName.TTLIVE_TASK_PANEL_MANAGE.getEventName(), LiveTaskPanelTraceMonitor.Step.CHECK_FREQUENCY_LIFETIME.getStep(), MapsKt__MapsKt.mapOf(TuplesKt.to("lifetime_limit", String.valueOf(i2)), TuplesKt.to("activityId", str), TuplesKt.to("show_count_sp", String.valueOf(i)), TuplesKt.to("result", Boolean.valueOf(z))));
                    return true;
                }
            });
        }
        ALogger.i("TaskCenterService", "onStart");
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        C21230517vw c21230517vw = this.d;
        c21230517vw.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset start priorityQueue.size=");
        sb.append(c21230517vw.LIZIZ.size());
        C21230517vw.LIZ(StringBuilderCache.release(sb));
        if (c21230517vw.LIZIZ.size() > 0) {
            int size = c21230517vw.LIZIZ.size();
            HashMap mapLIZ = C1148670ft8.LIZ();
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
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_task_panel_reset", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        C21230517vw.LIZLLL(LiveTaskPanelTraceMonitor.Step.TASK_PANEL_MANAGER_RESET.getStep(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("priorityQueue_size", Integer.valueOf(c21230517vw.LIZIZ.size()))));
        c21230517vw.LIZ.clear();
        HybridDialog hybridDialog = c21230517vw.LJ;
        if (hybridDialog != null) {
            hybridDialog.close();
        }
        c21230517vw.LJ = null;
        Iterator<PanelInfo> it = c21230517vw.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(PanelInfo.State.DISMISSED, null);
        }
        c21230517vw.LIZIZ.clear();
        Iterator it2 = ((ArrayList) c21230517vw.LIZJ).iterator();
        while (it2.hasNext()) {
            ((InterfaceC21231317w4) it2.next()).LIZIZ(c21230517vw);
        }
        ((ArrayList) c21230517vw.LIZJ).clear();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reset done priorityQueue.size=");
        sb2.append(c21230517vw.LIZIZ.size());
        C21230517vw.LIZ(StringBuilderCache.release(sb2));
        ALogger.i("TaskCenterService", "onStop");
    }

    @Override // X.InterfaceC1481910oYc
    public final void cv(String step, Map extra) throws JSONException {
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LiveTaskPanelTraceMonitor.LIZ("ttlive_task_panel_manage", step, extra);
    }

    public C21230417vv(TaskCenterScope myScope, InterfaceC1605870rmY inst) {
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = myScope;
        this.b = inst;
        this.c = new CompositeDisposable();
        this.d = new C21230517vw();
    }

    @Override // X.InterfaceC1481910oYc
    public final void WU(Context context, Uri uri, Bundle bundle, C1481900oYb callBack) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            C783570Uhk.LIZ(new ALambdaS65S0500000_43(this, context, uri, bundle, callBack, 1));
        } else {
            this.d.LIZIZ(context, uri, bundle, callBack);
        }
        ALogger.i("TaskCenterService", "addPanel");
    }
}
