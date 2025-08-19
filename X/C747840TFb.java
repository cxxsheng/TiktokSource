package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.RecordModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747840TFb implements InterfaceC749250TKm<RecordModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749250TKm
    public void LJ(RecordModel recordModel) {
        this.LIZ.setRecordModel(recordModel);
    }

    public C747840TFb(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
