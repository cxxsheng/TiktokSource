package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPX implements InterfaceC749250TKm<NearbyModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPX(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(NearbyModel nearbyModel) {
        NearbyModel nearbyModel2 = nearbyModel;
        if (nearbyModel2 != null) {
            this.LIZ.nearbyModel = nearbyModel2;
        }
    }
}
