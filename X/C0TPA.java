package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.tech.TechModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPA implements InterfaceC749240TKl<TechModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public TechModel LIZJ() {
        TechModel techModel = new TechModel(null);
        techModel.setTechData(this.LIZ.techData);
        return techModel;
    }

    public C0TPA(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
