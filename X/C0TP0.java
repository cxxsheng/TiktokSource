package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creative.CaptionModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP0, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP0 implements InterfaceC749250TKm<CaptionModel> {
    public final VideoPublishEditModel LIZ;

    public C0TP0(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(CaptionModel captionModel) {
        if (captionModel != null) {
            this.LIZ.setCaptionModel((CaptionModel) GsonUtil.fromJson(GsonUtil.toJson(captionModel), CaptionModel.class));
        }
    }
}
