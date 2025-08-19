package X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGH {
    public final FragmentActivity LIZ;
    public final Intent LIZIZ;
    public final InterfaceC687550QrG LIZJ;
    public final Function0<InterfaceC688630Qt0> LIZLLL;
    public final Function0<C0RGR> LJ;
    public final Function0<InterfaceC692550QzK> LJFF;
    public final InterfaceC689590QuY LJI;
    public final InterfaceC687510QrC LJII;
    public final InterfaceC688550Qss LJIIIIZZ;
    public final ShortVideoContext LJIIIZ;
    public final C0GX3 LJIIJ;
    public final Fragment LJIIJJI;
    public final NavigationScene LJIIL;
    public ArrayList<Music> LJIILIIL;

    public final void LIZIZ() {
        Effect currentEffect = this.LIZLLL.invoke().B().getCurrentEffect();
        if (C699860RQn.LJIJJ(currentEffect) || (C699860RQn.LJIL(currentEffect) && !C701690RXo.LJ().LJIIJJI)) {
            this.LJ.invoke().T5(true);
        }
    }

    public final void LIZ(AVChooseMusicResult aVChooseMusicResult) {
        this.LJ.invoke().A7(aVChooseMusicResult.isCancelCurrentMusic(), aVChooseMusicResult.getMusicOrigin(), aVChooseMusicResult.getMusic(), aVChooseMusicResult.getMusicLocalPath());
        this.LJ.invoke().xe(aVChooseMusicResult);
        C701690RXo.LJ().LJIIJJI = true;
        this.LJIIIZ.T1 = false;
        if (!aVChooseMusicResult.isCancelCurrentMusic()) {
            LIZIZ();
        }
    }

    public C0RGH(FragmentActivity activity, Intent intent, InterfaceC690560Qw7 cameraApi, Function0 stickerApiComponent, Function0 chooseMusicApi, Function0 smartScanComponent, InterfaceC689590QuY interfaceC689590QuY, InterfaceC687510QrC interfaceC687510QrC, InterfaceC688550Qss interfaceC688550Qss, ShortVideoContext shortVideoContext, C0GX3 c0gx3, Fragment fragment, NavigationScene navigationScene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        Intrinsics.checkNotNullParameter(chooseMusicApi, "chooseMusicApi");
        Intrinsics.checkNotNullParameter(smartScanComponent, "smartScanComponent");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(navigationScene, "navigationScene");
        this.LIZ = activity;
        this.LIZIZ = intent;
        this.LIZJ = cameraApi;
        this.LIZLLL = stickerApiComponent;
        this.LJ = chooseMusicApi;
        this.LJFF = smartScanComponent;
        this.LJI = interfaceC689590QuY;
        this.LJII = interfaceC687510QrC;
        this.LJIIIIZZ = interfaceC688550Qss;
        this.LJIIIZ = shortVideoContext;
        this.LJIIJ = c0gx3;
        this.LJIIJJI = fragment;
        this.LJIIL = navigationScene;
    }
}
