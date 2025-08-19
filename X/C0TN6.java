package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.ugc.aweme.creative.GameModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TN6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TN6 implements InterfaceC749240TKl<GameModel> {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC749240TKl
    public GameModel LIZJ() {
        EditGameModel editGameModel = this.LIZ.getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        return editGameModel;
    }

    public C0TN6(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }
}
