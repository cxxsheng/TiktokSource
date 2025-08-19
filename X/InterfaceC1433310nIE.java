package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.avadjust.LiveAVAdjustFragment;
import com.bytedance.android.live.effect.beauty.feedback.PreviewBeautyFeedbackManager;
import com.bytedance.android.live.effect.beauty.filter.LiveComposerFilterHelper;
import com.bytedance.android.live.effect.cameramovement.LiveCameraMovementDialog;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.bytedance.android.live.effect.sticker.presenter.LiveInteractStickerInfoManager;
import com.bytedance.android.live.effect.template.BeautifyTemplate;

/* renamed from: X.0nIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1433310nIE {
    C1434080nJT LIZ();

    C1434340nJt LIZIZ();

    LiveEffectAigcTaskManager LIZJ();

    LiveCameraMovementDialog LIZLLL(FragmentActivity fragmentActivity, LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, LiveEffectScene liveEffectScene);

    void LJ(Boolean bool);

    InterfaceC1433150nHy LJFF();

    LiveComposerFilterHelper LJI();

    LiveSoundEffectHelper LJII();

    LiveInteractStickerInfoManager LJIIIIZZ();

    InterfaceC1433620nIj LJIIIZ();

    InterfaceC1432230nGU LJIIJ();

    InterfaceC1434040nJP LJIIJJI();

    InterfaceC1435140nLB LJIIL();

    InterfaceC1423430n2I LJIILIIL();

    LiveBeautifyDialogFragment LJIILJJIL(FragmentActivity fragmentActivity, BeautifyTemplate beautifyTemplate, String str, PreviewBeautyFeedbackManager previewBeautyFeedbackManager);

    InterfaceC1433100nHt LJIILL();

    C1434190nJe LJIILLIIL();

    C1434470nK6 LJIIZILJ();

    C1434410nK0 LJIJ();

    LiveAVAdjustFragment LJIJI(FragmentActivity fragmentActivity, String str);

    InterfaceC1432340nGf getLiveComposerPresenter();
}
