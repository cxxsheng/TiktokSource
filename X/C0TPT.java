package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPT, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPT implements InterfaceC749240TKl<CaptionModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public CaptionModel LIZJ() {
        return this.LIZ.getCaptionModel();
    }

    public C0TPT(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
