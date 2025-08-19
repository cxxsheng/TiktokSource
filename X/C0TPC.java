package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.ug.UgModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPC implements InterfaceC749240TKl<UgModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public UgModel LIZJ() {
        UgModel ugModel = new UgModel(null);
        ugModel.setUgData(this.LIZ.ugData);
        return ugModel;
    }

    public C0TPC(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
