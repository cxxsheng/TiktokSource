package X;

import org.json.JSONObject;

/* renamed from: X.0zBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890560zBj extends AbstractC1890570zBk {
    public final InterfaceC1890590zBm LIZ;

    public C1890560zBj(InterfaceC1890590zBm interfaceC1890590zBm) {
        this.LIZ = interfaceC1890590zBm;
    }

    @Override // com.optimize.statistics.ImageTraceListener
    public final void onImageLoaded(boolean z, String str, JSONObject jSONObject) {
        this.LIZ.LIZ(z, jSONObject);
    }
}
