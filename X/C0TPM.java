package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.global.GlobalModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPM, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPM implements InterfaceC749250TKm<GlobalModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPM(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(GlobalModel globalModel) {
        GlobalModel globalModel2 = globalModel;
        if (globalModel2 != null) {
            this.LIZ.globalData = globalModel2.getGlobalData();
        }
    }
}
