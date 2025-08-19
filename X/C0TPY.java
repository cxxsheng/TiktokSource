package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPY implements InterfaceC749250TKm<SmartScanModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPY(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(SmartScanModel smartScanModel) {
        SmartScanModel smartScanModel2 = smartScanModel;
        if (smartScanModel2 != null) {
            this.LIZ.isSmartScan = smartScanModel2.isSmartScan();
        }
    }
}
