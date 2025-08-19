package X;

import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.13bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20082913bE implements InterfaceC1777920wG3 {
    public final /* synthetic */ SimVideoUrlModel LIZ;

    public /* synthetic */ C20082913bE(SimVideoUrlModel simVideoUrlModel) {
        this.LIZ = simVideoUrlModel;
    }

    @Override // X.InterfaceC1777920wG3
    public final Object get() {
        return Boolean.valueOf(SimPlayerConfigCenter.instance().playerConfig().isCache(this.LIZ));
    }
}
