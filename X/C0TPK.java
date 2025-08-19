package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPK implements InterfaceC749240TKl<SmartScanModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public SmartScanModel LIZJ() {
        SmartScanModel smartScanModel = new SmartScanModel(false);
        smartScanModel.setSmartScan(this.LIZ.isSmartScan);
        return smartScanModel;
    }

    public C0TPK(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
