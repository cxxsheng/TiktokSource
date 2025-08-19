package X;

import com.bytedance.grecorder.UnityRecorderV2;
import org.json.JSONException;

/* renamed from: X.0wp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799640wp5 implements InterfaceC1799880wpT {
    public final /* synthetic */ InterfaceC1799880wpT LIZ;
    public final /* synthetic */ UnityRecorderV2 LIZIZ;

    @Override // X.InterfaceC1799880wpT
    public final void onSuccess(String str) throws JSONException {
        C1799610wp2.onUnityStopEvent(1, "onSuccess", null, this.LIZIZ.LJI);
        InterfaceC1799880wpT interfaceC1799880wpT = this.LIZ;
        if (interfaceC1799880wpT != null) {
            interfaceC1799880wpT.onSuccess(str);
        }
    }

    public C1799640wp5(UnityRecorderV2 unityRecorderV2, InterfaceC1799880wpT interfaceC1799880wpT) {
        this.LIZIZ = unityRecorderV2;
        this.LIZ = interfaceC1799880wpT;
    }

    @Override // X.InterfaceC1799880wpT
    public final void onError(int i, String str) {
        C1799610wp2.onUnityStopEvent(0, "onError", null, this.LIZIZ.LJI);
        InterfaceC1799880wpT interfaceC1799880wpT = this.LIZ;
        if (interfaceC1799880wpT != null) {
            interfaceC1799880wpT.onError(i, str);
        }
    }
}
