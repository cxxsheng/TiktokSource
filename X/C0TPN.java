package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.tech.TechModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPN, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPN implements InterfaceC749250TKm<TechModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPN(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(TechModel techModel) {
        TechModel techModel2 = techModel;
        if (techModel2 != null) {
            this.LIZ.techData = techModel2.getTechData();
        }
    }
}
