package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP5 implements InterfaceC749250TKm<DemonstrationContent> {
    public final VideoPublishEditModel LIZ;

    public C0TP5(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(DemonstrationContent demonstrationContent) {
        if (demonstrationContent != null) {
            this.LIZ.setDemonstrationContent((DemonstrationContent) GsonUtil.fromJson(GsonUtil.toJson(demonstrationContent), DemonstrationContent.class));
        }
    }
}
