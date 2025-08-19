package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750490TPg implements InterfaceC749250TKm<SmartVideoModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749250TKm
    public void LJ(SmartVideoModel smartVideoModel) {
        this.LIZ.setSmartVideoModel(smartVideoModel);
    }

    public C750490TPg(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
