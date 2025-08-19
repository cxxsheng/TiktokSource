package X;

import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21183817oP implements InterfaceC21184017oR, C07VH {
    public final InterfaceC1417570msq a;
    public final ConcurrentHashMap<String, ITTCJPayComponent> b;

    @Override // X.C07VH
    public final void onStart() {
        this.b.clear();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
    }

    @Override // X.InterfaceC21184017oR
    public final JSONObject LJIILIIL() {
        ITTCJPayComponent iTTCJPayComponent = this.b.get("recharge_panel");
        if (iTTCJPayComponent != null) {
            return iTTCJPayComponent.getDynamicBizParams();
        }
        return null;
    }

    @Override // X.InterfaceC21184017oR
    public final ITTCJPayComponent LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return this.b.get(scene);
    }

    public C21183817oP(InterfaceC1417570msq cjPayService) {
        Intrinsics.checkNotNullParameter(cjPayService, "cjPayService");
        this.a = cjPayService;
        this.b = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC21184017oR
    public final JSONObject LJFF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITTCJPayComponent iTTCJPayComponent = this.b.get(scene);
        if (iTTCJPayComponent != null) {
            return iTTCJPayComponent.getPayParams();
        }
        return null;
    }

    @Override // X.InterfaceC21184017oR
    public final boolean LJJIJIL(JSONObject jSONObject) {
        ITTCJPayComponent iTTCJPayComponent = this.b.get("recharge_panel");
        if (iTTCJPayComponent != null) {
            return iTTCJPayComponent.refresh(jSONObject);
        }
        return false;
    }

    @Override // X.InterfaceC21184017oR
    public final void release(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITTCJPayComponent iTTCJPayComponentRemove = this.b.remove(scene);
        if (iTTCJPayComponentRemove != null) {
            iTTCJPayComponentRemove.release();
        }
    }

    @Override // X.InterfaceC21184017oR
    public final ITTCJPayComponent LJJJJ(IPayLifecycle iPayLifecycle, IHostApi iHostApi) {
        return this.a.LJJJI(iPayLifecycle, iHostApi);
    }

    @Override // X.InterfaceC21184017oR
    public final void LJJLI(String scene, ITTCJPayComponent component) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(component, "component");
        this.b.put(scene, component);
    }

    @Override // X.InterfaceC21184017oR
    public final void LJIJJ(String scene, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITTCJPayComponent iTTCJPayComponent = this.b.get(scene);
        if (iTTCJPayComponent != null) {
            iTTCJPayComponent.confirm(jSONObject);
        }
    }
}
