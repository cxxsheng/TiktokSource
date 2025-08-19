package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.view.HotSpotXTabSkyLightView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1B1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202351B1i implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public boolean LIZIZ = true;
    public final C2202371B1k LIZJ = new C2202371B1k();
    public final C2202361B1j LIZLLL = new JsEventSubscriber() { // from class: X.1B1j
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (Intrinsics.areEqual(jsEvent.getEventName(), "hotspot_tab_render_finish")) {
                C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_RENDER_FINISH);
                Iterator<InterfaceC2202451B1s> it = this.a.LIZJ.a.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
    };

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
        EventCenter.unregisterJsEventSubscriber("hotspot_tab_render_finish", this.LIZLLL);
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        C1009330cGO c1009330cGO;
        Fragment fragment;
        EventCenter.registerJsEventSubscriber("hotspot_tab_render_finish", this.LIZLLL);
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            C2202371B1k c2202371B1k = this.LIZJ;
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2202401B1n.class, c2202371B1k, fragment);
        }
    }

    public final void LJ() throws JSONException {
        View viewLLLZZ;
        C1009330cGO c1009330cGO;
        ALog.d("FEBridgeStateComponent", "updateData");
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            viewLLLZZ = c1009330cGO.LLLZZ();
        } else {
            viewLLLZZ = null;
        }
        if (viewLLLZZ instanceof HotSpotXTabSkyLightView) {
            ((HotSpotXTabSkyLightView) viewLLLZZ).LIZ("updateData", null, null);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) throws JSONException {
        LJ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1B1j] */
    public C2202351B1i(WeakReference<C1009330cGO> weakReference) {
        this.LIZ = weakReference;
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) throws JSONException {
        View viewLLLZZ;
        String previousPage;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            viewLLLZZ = c1009330cGO2.LLLZZ();
        } else {
            viewLLLZZ = null;
        }
        if (viewLLLZZ instanceof HotSpotXTabSkyLightView) {
            HotSpotXTabSkyLightView hotSpotXTabSkyLightView = (HotSpotXTabSkyLightView) viewLLLZZ;
            WeakReference<C1009330cGO> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1009330cGO = weakReference2.get()) != null) {
                previousPage = c1009330cGO.getPreviousPage();
            } else {
                previousPage = null;
            }
            hotSpotXTabSkyLightView.LIZ("didClose", previousPage, null);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) throws JSONException {
        View viewLLLZZ;
        String previousPage;
        C1009330cGO c1009330cGO;
        C1009330cGO c1009330cGO2;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            viewLLLZZ = c1009330cGO2.LLLZZ();
        } else {
            viewLLLZZ = null;
        }
        if (viewLLLZZ instanceof HotSpotXTabSkyLightView) {
            HotSpotXTabSkyLightView hotSpotXTabSkyLightView = (HotSpotXTabSkyLightView) viewLLLZZ;
            WeakReference<C1009330cGO> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1009330cGO = weakReference2.get()) != null) {
                previousPage = c1009330cGO.getPreviousPage();
            } else {
                previousPage = null;
            }
            hotSpotXTabSkyLightView.LIZ("didOpen", previousPage, null);
        }
        if (this.LIZIZ) {
            this.LIZIZ = false;
        } else {
            LJ();
        }
    }
}
