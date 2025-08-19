package X;

import com.bytedance.android.monitorV2.base.BaseMonitorData;
import com.bytedance.android.monitorV2.entity.NativeCommon;
import com.bytedance.android.monitorV2.entity.UnifyErrorDomain;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546900qFR extends BaseMonitorData {
    public final NativeCommon LIZ;
    public int LIZIZ;
    public C1546980qFZ LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;

    public final void LIZ(int i) {
        this.LIZIZ = i;
        this.LIZ.addContext("stage", Integer.valueOf(i));
    }

    public C1546900qFR(NativeCommon commonData) throws JSONException {
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        this.LIZ = commonData;
        this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainReserved.getErrorDomain(), "", 0);
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        commonData.addContext("stage", 0);
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jSONObject) throws JSONException {
        JsonUtils.safePut(jSONObject, "stage", this.LIZIZ);
        JsonUtils.safePut(jSONObject, "js_exception_count", this.LIZLLL);
        JsonUtils.safePut(jSONObject, "native_error_count", this.LJ);
        JsonUtils.safePut(jSONObject, "static_count", this.LJFF);
        JsonUtils.safePut(jSONObject, "fetch_error_count", this.LJI);
        JsonUtils.safePut(jSONObject, "jsb_error_count", this.LJII);
        JsonUtils.safePut(jSONObject, "res_loader_error_count", this.LJIIIIZZ);
        JsonUtils.safePut(jSONObject, "res_loader_error_template_count", this.LJIIIZ);
        JsonUtils.safePut(jSONObject, "render_status", this.LJIIJ);
        JsonUtils.safePut(jSONObject, "dom_state", this.LJIIJJI);
        JsonUtils.safePut(jSONObject, "rendering_phase", this.LJIIL);
        JsonUtils.safePut(jSONObject, "js_hang", this.LJIILIIL);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void LIZIZ(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof CommonEvent) {
            String eventType = event.getEventType();
            switch (eventType.hashCode()) {
                case -892481938:
                    if (eventType.equals("static")) {
                        this.LJFF++;
                        break;
                    }
                    break;
                case 281935726:
                    if (eventType.equals("fetchError")) {
                        this.LJI++;
                        break;
                    }
                    break;
                case 299602137:
                    if (eventType.equals("js_exception")) {
                        this.LIZLLL++;
                        break;
                    }
                    break;
                case 1521451035:
                    if (eventType.equals("res_loader_error")) {
                        this.LJIIIIZZ++;
                        break;
                    }
                    break;
                case 1727072305:
                    if (eventType.equals("nativeError")) {
                        this.LJ++;
                        break;
                    }
                    break;
                case 1830775838:
                    if (eventType.equals("res_loader_error_template")) {
                        this.LJIIIZ++;
                        break;
                    }
                    break;
                case 1910899023:
                    if (eventType.equals("jsbError")) {
                        this.LJII++;
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ(CommonEvent event, int i, String message) {
        C1546980qFZ c1546980qFZ;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(message, "message");
        String eventType = event.getEventType();
        switch (eventType.hashCode()) {
            case -892481938:
                if (eventType.equals("static")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainStaticResource.getErrorDomain(), message, i);
                    break;
                }
                break;
            case 281935726:
                if (eventType.equals("fetchError")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainFetch.getErrorDomain(), message, i);
                    break;
                }
                break;
            case 299602137:
                if (eventType.equals("js_exception")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainJS.getErrorDomain(), message, i);
                    break;
                }
                break;
            case 1521451035:
                if (eventType.equals("res_loader_error")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainResourceLoader.getErrorDomain(), message, i);
                    break;
                }
                break;
            case 1727072305:
                if (eventType.equals("nativeError")) {
                    if (Intrinsics.areEqual(event.getNativeBase().containerType, "web")) {
                        c1546980qFZ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainEngineWeb.getErrorDomain(), message, i);
                    } else {
                        c1546980qFZ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainEngineLynx.getErrorDomain(), message, i);
                    }
                    this.LIZJ = c1546980qFZ;
                    break;
                }
                break;
            case 1830775838:
                if (eventType.equals("res_loader_error_template")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainResourceLoader.getErrorDomain(), message, i);
                    break;
                }
                break;
            case 1910899023:
                if (eventType.equals("jsbError")) {
                    this.LIZJ = new C1546980qFZ(UnifyErrorDomain.AnnieXUnifyErrorDomainContainerJSB.getErrorDomain(), message, i);
                    break;
                }
                break;
        }
    }
}
