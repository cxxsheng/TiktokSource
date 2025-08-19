package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPV implements InterfaceC749240TKl<CommerceModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public CommerceModel LIZJ() {
        return this.LIZ.getCommerceModel();
    }

    public C0TPV(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
