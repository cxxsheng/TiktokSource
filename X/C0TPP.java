package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.ugc.aweme.creative.TextModeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TPP, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TPP implements InterfaceC749240TKl<TextModeModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public TextModeModel LIZJ() {
        TextModeModel textModeModel = new TextModeModel(false);
        textModeModel.setTextMode(this.LIZ.isTextMode);
        return textModeModel;
    }

    public C0TPP(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
