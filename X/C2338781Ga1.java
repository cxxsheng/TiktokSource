package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.AnimaXPlayer;
import com.lynx.animax.util.AnimaXLog;
import com.lynx.animax.util.AnimaXMetricsCallback;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ga1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338781Ga1 extends C1139460feH {
    public final C1783410wOu LIZ;
    public WeakReference<AnimaXPlayer> LIZIZ;
    public boolean LIZJ;

    @Override // X.C1139460feH, X.InterfaceC1139450feG
    public final void LIZIZ(C1139500feL c1139500feL) {
        if (!this.LIZJ) {
            this.LIZJ = true;
            LJIIJ("onCompletion");
        }
    }

    @Override // X.C1139460feH, X.InterfaceC1139450feG
    public final void LIZJ(C1139470feI c1139470feI) {
        InterfaceC2338771Ga0 interfaceC2338771Ga0 = (InterfaceC2338771Ga0) this.LIZ.LIZ(InterfaceC2338771Ga0.class);
        if (interfaceC2338771Ga0 != null) {
            interfaceC2338771Ga0.LIZIZ(c1139470feI);
        }
    }

    public C2338781Ga1(C1783410wOu c1783410wOu) {
        this.LIZ = c1783410wOu;
        ((ConcurrentHashMap) c1783410wOu.LIZ).put(InterfaceC2338771Ga0.class, new InterfaceC2338771Ga0() { // from class: X.1GZy
            @Override // X.InterfaceC2338771Ga0
            public final void LJ() {
            }

            @Override // X.InterfaceC2338771Ga0
            public final void LIZIZ(C1139470feI c1139470feI) throws JSONException {
                int iIntValue;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("src_url", InterfaceC2338771Ga0.LIZ.LIZ);
                    jSONObject.put("msg", c1139470feI.LIZ());
                    Object obj = c1139470feI.LIZ.get("code");
                    if (obj instanceof Number) {
                        iIntValue = ((Number) obj).intValue();
                    } else {
                        iIntValue = -1;
                    }
                    jSONObject.put("code", iIntValue);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportError category: ");
                    sb.append(jSONObject);
                    AnimaXLog.LIZIZ("NativeAnimaXMonitorDefault", StringBuilderCache.release(sb));
                    ApmAgent.monitorEvent("animax_native_error", jSONObject, null, null);
                } catch (JSONException e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("JSON exception in NativeAnimaXMonitorDefault.reportError: ");
                    sb2.append(e.toString());
                    AnimaXLog.LIZ("NativeAnimaXMonitorDefault", StringBuilderCache.release(sb2));
                }
            }

            @Override // X.InterfaceC2338771Ga0
            public final void LIZJ(C1518550pVi c1518550pVi) throws JSONException {
                HashMap<String, Object> mapAsHashMap = c1518550pVi.LIZJ.asHashMap();
                String str = c1518550pVi.LIZ;
                if (str != null) {
                    mapAsHashMap.put("default", str);
                }
                JSONObject jSONObjectLIZIZ = AnonymousClass0288.LIZIZ(mapAsHashMap);
                try {
                    jSONObjectLIZIZ.put("src_url", InterfaceC2338771Ga0.LIZ.LIZ);
                    JSONObject jSONObjectLIZIZ2 = AnonymousClass0288.LIZIZ(c1518550pVi.LIZIZ.asHashMap());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportPerformance category: ");
                    sb.append(jSONObjectLIZIZ);
                    sb.append(", metric: ");
                    sb.append(jSONObjectLIZIZ2);
                    AnimaXLog.LIZIZ("NativeAnimaXMonitorDefault", StringBuilderCache.release(sb));
                    ApmAgent.monitorEvent("animax_native_performance", jSONObjectLIZIZ, jSONObjectLIZIZ2, null);
                } catch (JSONException e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("JSON exception in NativeAnimaXMonitorDefault.reportError: ");
                    sb2.append(e.toString());
                    AnimaXLog.LIZ("NativeAnimaXMonitorDefault", StringBuilderCache.release(sb2));
                }
            }
        });
    }

    public final void LJIIJ(String str) {
        AnimaXPlayer animaXPlayer;
        InterfaceC2338771Ga0 interfaceC2338771Ga0 = (InterfaceC2338771Ga0) this.LIZ.LIZ(InterfaceC2338771Ga0.class);
        WeakReference<AnimaXPlayer> weakReference = this.LIZIZ;
        if (weakReference != null && (animaXPlayer = weakReference.get()) != null && interfaceC2338771Ga0 != null) {
            animaXPlayer.LJ(new AnimaXMetricsCallback(interfaceC2338771Ga0, str));
        }
    }
}
