package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.ugc.aweme.creative.GameModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TN5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TN5 implements InterfaceC749250TKm<GameModel> {
    public final VideoPublishEditModel LIZ;

    public C0TN5(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    @Override // X.InterfaceC749250TKm
    public void LJ(GameModel gameModel) {
        GameModel gameModel2 = gameModel;
        if (gameModel2 != null) {
            EditGameModel editGameModel = this.LIZ.getEditGameModel();
            editGameModel.setGame(gameModel2.isGame());
            editGameModel.setScore(gameModel2.getScore());
        }
    }
}
