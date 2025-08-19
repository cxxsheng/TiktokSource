package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.global.GlobalModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP9 implements InterfaceC749240TKl<GlobalModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public GlobalModel LIZJ() {
        GlobalModel globalModel = new GlobalModel(null);
        globalModel.setGlobalData(this.LIZ.globalData);
        return globalModel;
    }

    public C0TP9(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
