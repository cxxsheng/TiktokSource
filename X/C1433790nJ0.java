package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.effect.LiveBeautifyDialogFragment;
import com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate;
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
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0nJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433790nJ0 implements InterfaceC1433310nIE {
    public final HashMap<BeautifyTemplate, LiveBeautifyDialogFragment> LIZ = new HashMap<>();
    public InterfaceC1432340nGf LIZIZ;
    public InterfaceC1432230nGU LIZJ;
    public C1434340nJt LIZLLL;
    public C1434470nK6 LJ;
    public C1434190nJe LJFF;
    public InterfaceC1433620nIj LJI;
    public C1433930nJE LJII;
    public LiveSoundEffectHelper LJIIIIZZ;
    public C1434410nK0 LJIIIZ;
    public LiveComposerFilterHelper LJIIJ;
    public C1433680nIp LJIIJJI;
    public LiveInteractStickerInfoManager LJIIL;
    public LiveEffectAigcTaskManager LJIILIIL;
    public InterfaceC1423430n2I LJIILJJIL;
    public InterfaceC1435140nLB LJIILL;
    public C1434080nJT LJIILLIIL;
    public C1433700nIr LJIIZILJ;
    public InterfaceC1433100nHt LJIJ;
    public final LiveEffectContextFactoryDelegate$Type LJIJI;

    @Override // X.InterfaceC1433310nIE
    public final C1434080nJT LIZ() {
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new C1434080nJT(this.LJIJI);
        }
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC1433310nIE
    public final C1434340nJt LIZIZ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C1434340nJt(this.LJIJI);
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveEffectAigcTaskManager LIZJ() {
        if (this.LJIILIIL == null) {
            this.LJIILIIL = new LiveEffectAigcTaskManager();
        }
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1433150nHy LJFF() {
        if (this.LJIIZILJ == null) {
            this.LJIIZILJ = new C1433700nIr(this.LJIJI);
        }
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveComposerFilterHelper LJI() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new LiveComposerFilterHelper(this.LJIJI);
        }
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveSoundEffectHelper LJII() {
        if (this.LJIIIIZZ == null) {
            this.LJIIIIZZ = new LiveSoundEffectHelper(this.LJIJI);
        }
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveInteractStickerInfoManager LJIIIIZZ() {
        if (this.LJIIL == null) {
            this.LJIIL = new LiveInteractStickerInfoManager();
        }
        return this.LJIIL;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1434040nJP LJIIJJI() {
        if (this.LJII == null) {
            this.LJII = new C1433930nJE(this.LJIJI);
        }
        return this.LJII;
    }

    @Override // X.InterfaceC1433310nIE
    public final C1434190nJe LJIILLIIL() {
        if (this.LJFF == null) {
            this.LJFF = new C1434190nJe(this.LJIJI);
        }
        return this.LJFF;
    }

    @Override // X.InterfaceC1433310nIE
    public final C1434470nK6 LJIIZILJ() {
        if (this.LJ == null) {
            this.LJ = new C1434470nK6(this.LJIJI);
        }
        return this.LJ;
    }

    @Override // X.InterfaceC1433310nIE
    public final C1434410nK0 LJIJ() {
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new C1434410nK0(this.LJIJI);
        }
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1433620nIj LJIIIZ() {
        if (this.LJI == null) {
            this.LJI = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LIZLLL();
        }
        return this.LJI;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1432230nGU LJIIJ() {
        if (this.LIZJ == null) {
            this.LIZJ = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LIZ();
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1435140nLB LJIIL() {
        if (this.LJIILL == null) {
            this.LJIILL = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LJ();
        }
        return this.LJIILL;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1423430n2I LJIILIIL() {
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LIZJ();
        }
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1433100nHt LJIILL() {
        if (this.LJIJ == null) {
            this.LJIJ = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LJFF();
        }
        return this.LJIJ;
    }

    @Override // X.InterfaceC1433310nIE
    public final InterfaceC1432340nGf getLiveComposerPresenter() {
        if (this.LIZIZ == null) {
            this.LIZIZ = ((IMiddlewareEffectServiceDelegate) ServiceManager.getService(IMiddlewareEffectServiceDelegate.class)).baseEffectService(this.LJIJI).LIZIZ();
        }
        return this.LIZIZ;
    }

    public C1433790nJ0(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type) {
        this.LJIJI = liveEffectContextFactoryDelegate$Type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    @Override // X.InterfaceC1433310nIE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.lang.Boolean r14) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1433790nJ0.LJ(java.lang.Boolean):void");
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveAVAdjustFragment LJIJI(FragmentActivity fragmentActivity, String str) {
        LiveAVAdjustFragment liveAVAdjustFragment = new LiveAVAdjustFragment(this.LJIJI, str);
        liveAVAdjustFragment.show(fragmentActivity.getSupportFragmentManager(), "LiveAVAdjustFragment");
        return liveAVAdjustFragment;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveCameraMovementDialog LIZLLL(FragmentActivity fragmentActivity, LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type, LiveEffectScene liveEffectScene) {
        LiveCameraMovementDialog liveCameraMovementDialog = new LiveCameraMovementDialog(liveEffectContextFactoryDelegate$Type, liveEffectScene);
        liveCameraMovementDialog.show(fragmentActivity.getSupportFragmentManager(), "LiveCameraMovementDialog");
        return liveCameraMovementDialog;
    }

    @Override // X.InterfaceC1433310nIE
    public final LiveBeautifyDialogFragment LJIILJJIL(FragmentActivity fragmentActivity, BeautifyTemplate beautifyTemplate, String str, PreviewBeautyFeedbackManager previewBeautyFeedbackManager) {
        Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("LiveBeautifyDialogFragment");
        if (fragmentFindFragmentByTag != null && fragmentFindFragmentByTag.isAdded() && (fragmentFindFragmentByTag instanceof LiveBeautifyDialogFragment)) {
            return (LiveBeautifyDialogFragment) fragmentFindFragmentByTag;
        }
        if (!this.LIZ.containsKey(beautifyTemplate)) {
            this.LIZ.put(beautifyTemplate, LiveBeautifyDialogFragment.newInstance(beautifyTemplate, str, this.LJIJI, previewBeautyFeedbackManager));
        }
        LiveBeautifyDialogFragment liveBeautifyDialogFragmentNewInstance = this.LIZ.get(beautifyTemplate);
        if (liveBeautifyDialogFragmentNewInstance == null) {
            this.LIZ.remove(beautifyTemplate);
            liveBeautifyDialogFragmentNewInstance = LiveBeautifyDialogFragment.newInstance(beautifyTemplate, str, this.LJIJI, previewBeautyFeedbackManager);
            this.LIZ.put(beautifyTemplate, liveBeautifyDialogFragmentNewInstance);
        }
        if (!liveBeautifyDialogFragmentNewInstance.isViewValid() && !liveBeautifyDialogFragmentNewInstance.isShowing()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveBeautifyDialogFragment");
            sb.append(beautifyTemplate.toString());
            String strRelease = StringBuilderCache.release(sb);
            Fragment fragmentFindFragmentByTag2 = fragmentActivity.getSupportFragmentManager().findFragmentByTag(strRelease);
            if (fragmentFindFragmentByTag2 != null && fragmentFindFragmentByTag2.isVisible()) {
                return liveBeautifyDialogFragmentNewInstance;
            }
            liveBeautifyDialogFragmentNewInstance.updateEffectEnterContext(System.currentTimeMillis());
            if (liveBeautifyDialogFragmentNewInstance.isAdded()) {
                return liveBeautifyDialogFragmentNewInstance;
            }
            liveBeautifyDialogFragmentNewInstance.show(fragmentActivity.getSupportFragmentManager(), strRelease);
        }
        return liveBeautifyDialogFragmentNewInstance;
    }
}
