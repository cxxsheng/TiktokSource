package X;

import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20046913Pc implements InterfaceC1777920wG3 {
    public final /* synthetic */ SimVideoUrlModel LIZ;

    public /* synthetic */ C20046913Pc(SimVideoUrlModel simVideoUrlModel) {
        this.LIZ = simVideoUrlModel;
    }

    @Override // X.InterfaceC1777920wG3
    public final Object get() {
        Integer numValueOf;
        SimVideoUrlModel simVideoUrlModel = this.LIZ;
        int iIntValue = -1;
        if (simVideoUrlModel != null) {
            C13NO hitBitrate = simVideoUrlModel.getHitBitrate();
            if (hitBitrate == null || (numValueOf = Integer.valueOf(hitBitrate.getQualityType())) == null) {
                numValueOf = -1;
            }
            iIntValue = numValueOf.intValue();
        }
        return Integer.valueOf(iIntValue);
    }
}
