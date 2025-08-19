package X;

import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNH, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TNH implements InterfaceC749240TKl<SmartVideoModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public SmartVideoModel LIZJ() {
        SmartVideoModelSession smartVideoModelSessionDataSnapshot = this.LIZ.getSmartVideoModel().dataSnapshot();
        Intrinsics.checkNotNullExpressionValue(smartVideoModelSessionDataSnapshot, "dataSnapshot(...)");
        return smartVideoModelSessionDataSnapshot;
    }

    public C0TNH(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
