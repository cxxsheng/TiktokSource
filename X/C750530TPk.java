package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750530TPk implements InterfaceC749250TKm<LiveModel> {
    public final VideoPublishEditModel LIZ;

    public C750530TPk(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(LiveModel liveModel) {
        LiveModel liveModel2 = liveModel;
        if (liveModel2 != null) {
            this.LIZ.livePublishModel = liveModel2;
        }
    }
}
