package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.DuetModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750510TPi implements InterfaceC749240TKl<DuetModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public DuetModel LIZJ() {
        return this.LIZ.getEditDuetModel();
    }

    public C750510TPi(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
