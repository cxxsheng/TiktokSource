package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750520TPj implements InterfaceC749240TKl<LiveModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public LiveModel LIZJ() {
        LiveModel liveModel = this.LIZ.livePublishModel;
        if (liveModel == null) {
            return null;
        }
        return liveModel;
    }

    public C750520TPj(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
