package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TP7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TP7 implements InterfaceC749240TKl<AIGCStickerModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public AIGCStickerModel LIZJ() {
        AIGCStickerModel aIGCStickerModel = this.LIZ.aigcStickerModel;
        if (aIGCStickerModel != null) {
            return C2313071FZe.LIZ(aIGCStickerModel);
        }
        return null;
    }

    public C0TP7(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
