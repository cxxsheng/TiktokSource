package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TNG implements InterfaceC749250TKm<TranscodingModel> {
    public final VideoPublishEditModel LIZ;

    public C0TNG(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(TranscodingModel transcodingModel) {
        TranscodingModel transcodingModel2 = transcodingModel;
        if (transcodingModel2 != null) {
            this.LIZ.setTranscodingModel(transcodingModel2);
        }
    }
}
