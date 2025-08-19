package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.RecordModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPW implements InterfaceC749240TKl<RecordModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public RecordModel LIZJ() {
        return this.LIZ.getRecordModel();
    }

    public C0TPW(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
