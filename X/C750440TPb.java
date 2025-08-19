package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750440TPb implements InterfaceC749240TKl<OriginTextModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public OriginTextModel LIZJ() {
        return this.LIZ.getOriginTextModel();
    }

    public C750440TPb(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
