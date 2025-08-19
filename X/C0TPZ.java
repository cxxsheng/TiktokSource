package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.TextModeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPZ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPZ implements InterfaceC749250TKm<TextModeModel> {
    public final VideoPublishEditModel LIZ;

    public C0TPZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(TextModeModel textModeModel) {
        TextModeModel textModeModel2 = textModeModel;
        if (textModeModel2 != null) {
            VideoPublishEditModel videoPublishEditModel = this.LIZ;
            boolean z = true;
            if (!textModeModel2.isTextMode()) {
                z = false;
            }
            videoPublishEditModel.isTextMode = z;
        }
    }
}
