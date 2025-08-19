package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TNL implements InterfaceC749240TKl<DyLiteParams> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public DyLiteParams LIZJ() {
        return this.LIZ.dyliteParamsImpl;
    }

    public C0TNL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
