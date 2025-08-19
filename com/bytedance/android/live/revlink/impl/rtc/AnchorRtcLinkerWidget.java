package com.bytedance.android.live.revlink.impl.rtc;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1627510sLS;
import X.C17G4;
import X.C183P;
import X.C183Q;
import X.C1978007iB;
import X.C20876116fs;
import X.C20899316jc;
import X.C20901916k2;
import X.C20991216yR;
import X.C270180Abd;
import X.C316830CNi;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702506eq;
import X.InterfaceC20862716di;
import X.InterfaceC20867216eR;
import X.InterfaceC20869316em;
import X.InterfaceC20887716hk;
import X.InterfaceC20945216r1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AnchorRtcLinkerWidget extends LiveWidget implements InterfaceC20869316em {
    public IRoom a;
    public final CompositeDisposable b = new CompositeDisposable();
    public final C1978007iB c = new C1978007iB();

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.b.dispose();
    }

    @Override // X.InterfaceC20869316em
    public final C316830CNi LJ() {
        C20991216yR c20991216yRLJLJLJ;
        InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
        if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
            return c20991216yRLJLJLJ.LJ();
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IRoom room;
        C17G4 roomContext;
        super.onCreate();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.a = room;
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            roomContext.Qv();
        }
        Pair pairLIZ = C183P.LIZ(AnchorRtcLinkerWidget$onCreate$pair$1.INSTANCE);
        C20876116fs c20876116fs = (C20876116fs) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c20876116fs.b.LIZ(c20876116fs, C20876116fs.c[0])).LIZLLL(this);
        C183Q.LIZ("rtc_linker_service", (C1627510sLS) pairLIZ.getFirst());
        this.b.add((Disposable) pairLIZ.getSecond());
    }

    @Override // X.C14OB
    public final void d5(int i, Map<String, String> map) throws JSONException {
        LiveTracingMonitorKt.EventModule eventModule;
        C1978007iB c1978007iB = this.c;
        int iLIZ = C1978007iB.LIZ(c1978007iB.LIZJ);
        int iLIZ2 = C1978007iB.LIZ(c1978007iB.LIZIZ);
        int iLIZ3 = C1978007iB.LIZ(c1978007iB.LIZ);
        c1978007iB.LIZJ.clear();
        c1978007iB.LIZIZ.clear();
        c1978007iB.LIZ.clear();
        if (iLIZ2 > 0 && iLIZ3 > 0 && iLIZ > 0) {
            if (i == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            HashMap map2 = new HashMap();
            map2.put("android_event_key", "link_widget_destroy");
            JSONObject jSONObject = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.putOpt(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("video_fps", iLIZ);
            jSONObject.put("preview_fps", iLIZ2);
            jSONObject.put("stream_fps", iLIZ3);
            InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
            if (interfaceC20945216r1LJJJLZIJ != null) {
                interfaceC20945216r1LJJJLZIJ.LIZLLL("link_widget_destroy", eventModule, map2, jSONObject, 0L);
            }
            C20899316jc c20899316jcLJJJLL = C20901916k2.LJJJLL();
            if (c20899316jcLJJJLL != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("video_fps", String.valueOf(iLIZ));
                linkedHashMap.put("preview_fps", String.valueOf(iLIZ2));
                linkedHashMap.put("streamFps", String.valueOf(iLIZ3));
                c20899316jcLJJJLL.LIZIZ(linkedHashMap);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_revenue_link_stream_info", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    @Override // X.C14OB
    public final void updatePushStreamInfo(double d, double d2, double d3) {
        int iIntValue;
        int iIntValue2;
        C1978007iB c1978007iB = this.c;
        c1978007iB.getClass();
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        int iIntValue3 = 0;
        if (interfaceC20887716hkLJIILIIL != null) {
            int iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
            if (C270180Abd.LIZ(iLIZJ, 64) || C270180Abd.LIZ(iLIZJ, 256) || C270180Abd.LIZ(iLIZJ, 4)) {
                int i = (int) d;
                if (c1978007iB.LIZJ.containsKey(Integer.valueOf(i))) {
                    HashMap<Integer, Integer> map = c1978007iB.LIZJ;
                    Integer numValueOf = Integer.valueOf(i);
                    Integer num = c1978007iB.LIZJ.get(Integer.valueOf(i));
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    map.put(numValueOf, Integer.valueOf(iIntValue2 + 1));
                } else {
                    c1978007iB.LIZJ.put(Integer.valueOf(i), 1);
                }
                if (d2 > 0.0d) {
                    int i2 = (int) d2;
                    if (c1978007iB.LIZ.containsKey(Integer.valueOf(i2))) {
                        HashMap<Integer, Integer> map2 = c1978007iB.LIZ;
                        Integer numValueOf2 = Integer.valueOf(i2);
                        Integer num2 = c1978007iB.LIZ.get(Integer.valueOf(i2));
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        map2.put(numValueOf2, Integer.valueOf(iIntValue + 1));
                    } else {
                        c1978007iB.LIZ.put(Integer.valueOf(i2), 1);
                    }
                }
                int i3 = (int) d3;
                if (c1978007iB.LIZIZ.containsKey(Integer.valueOf(i3))) {
                    HashMap<Integer, Integer> map3 = c1978007iB.LIZIZ;
                    Integer numValueOf3 = Integer.valueOf(i3);
                    Integer num3 = c1978007iB.LIZIZ.get(Integer.valueOf(i3));
                    if (num3 != null) {
                        iIntValue3 = num3.intValue();
                    }
                    map3.put(numValueOf3, Integer.valueOf(iIntValue3 + 1));
                    return;
                }
                c1978007iB.LIZIZ.put(Integer.valueOf(i3), 1);
            }
        }
    }
}
