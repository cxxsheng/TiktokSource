package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750460TPd implements InterfaceC749240TKl<AdvanceEditorModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public AdvanceEditorModel LIZJ() {
        return this.LIZ.getAdvanceEditorModel();
    }

    public C750460TPd(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
