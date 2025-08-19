package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPU implements InterfaceC749240TKl<QuickStoryModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public QuickStoryModel LIZJ() {
        return this.LIZ.getQuickStoryModel();
    }

    public C0TPU(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
