package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView;
import com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender;
import com.ss.android.ugc.aweme.sticker.ui.InteractStickerContentView;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.flash_mob.FlashMobStickerModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ssh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739400Ssh extends BaseInteractStickerRender<C739020Ss5> {
    public final FlashMobStickerModel LIZLLL;
    public final C739360Ssd LJ;

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final InteractStickerContentView LJJIII() {
        return this.LJ;
    }

    @Override // X.AbstractC733370Siy
    public final float LJIILLIIL() {
        float scaleMax = C739420Ssj.LIZ().getScaleMax();
        if (scaleMax <= 0.0f) {
            return 1.25f;
        }
        return scaleMax;
    }

    @Override // X.AbstractC733370Siy
    public final float LJIIZILJ() {
        float scaleMin = C739420Ssj.LIZ().getScaleMin();
        if (scaleMin <= 0.0f) {
            return 0.4f;
        }
        return scaleMin;
    }

    @Override // com.ss.android.ugc.aweme.sticker.render.BaseInteractStickerRender
    public final void LJJIIJ() {
        String str = this.LIZLLL.getBizModel().text;
        View coreView = this.LJ.getCoreView();
        Intrinsics.checkNotNull(coreView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractCommonStickerView");
        FlashMobInteractCommonStickerView flashMobInteractCommonStickerView = (FlashMobInteractCommonStickerView) coreView;
        flashMobInteractCommonStickerView.updateTitle(str);
        flashMobInteractCommonStickerView.H1(this.LIZLLL.getBizModel().type);
        User user = C2268221DjV.LIZ().getAccountService().getCurUser();
        if (this.LIZLLL.getBizModel().isJoinMode) {
            this.LIZLLL.getBizModel();
            Intrinsics.checkNotNullParameter(user, "curUser");
            new ArrayList();
            return;
        }
        Intrinsics.checkNotNullParameter(user, "user");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C739400Ssh(Context context, FlashMobStickerModel model, C734710Sl8 coordinateTransformer) {
        super(model.getUiConfig());
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.LIZLLL = model;
        this.LJ = new C739360Ssd(context, model, coordinateTransformer);
    }
}
