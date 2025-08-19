package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TLK implements InterfaceC749240TKl<TranscodingModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public TranscodingModel LIZJ() {
        TranscodingModel transcodingModel = this.LIZ.getTranscodingModel();
        Intrinsics.checkNotNullExpressionValue(transcodingModel, "getTranscodingModel(...)");
        return transcodingModel;
    }

    public C0TLK(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
