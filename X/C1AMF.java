package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickPointMusicController;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AMF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMF implements InterfaceC2182281AMd {
    public final /* synthetic */ C1AME LIZ;

    @Override // X.InterfaceC2182281AMd
    public final void LJII() {
        this.LIZ.d.LIZJ();
    }

    @Override // X.InterfaceC2182281AMd
    public final void LIZ() {
        C1AMI c1ami = this.LIZ.b;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        c1ami.LIZIZ();
    }

    @Override // X.InterfaceC2182281AMd
    public final void LIZIZ() {
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116104, this.LIZ.getApplicationContext());
    }

    @Override // X.InterfaceC2182281AMd
    public final void LIZLLL() {
        C1AMI c1ami = this.LIZ.b;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        c1ami.showLoadingView();
    }

    @Override // X.InterfaceC2182281AMd
    public final void LJI() {
        C1AMI c1ami = this.LIZ.b;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        c1ami.LIZJ();
    }

    @Override // X.InterfaceC2182281AMd
    public final List<VideoSegment> LJIIIIZZ() {
        return this.LIZ.LLJJIJIIJIL().LJII();
    }

    @Override // X.InterfaceC2182281AMd
    public final void LJFF() {
        this.LIZ.LLJJIJIIJIL().LJJIFFI = true;
        if (this.LIZ.LLJJIJIIJIL().LIZJ.LIZJ()) {
            this.LIZ.LLJJIJIIJIL().LJJI = true;
        }
        C0S1H c0s1h = this.LIZ.LLJJIJIIJIL().LIZJ.LIZ;
        if (c0s1h != null) {
            c0s1h.pause();
        }
    }

    @Override // X.InterfaceC2182281AMd
    public final void LJIIIZ() {
        if (this.LIZ.LLJJIJIIJIL().LIZJ.LIZJ()) {
            this.LIZ.LLJJIJIIJIL().LJJI = true;
        }
        C0S1H c0s1h = this.LIZ.LLJJIJIIJIL().LIZJ.LIZ;
        if (c0s1h != null) {
            c0s1h.pause();
        }
    }

    public C1AMF(C1AME c1ame) {
        this.LIZ = c1ame;
    }

    @Override // X.InterfaceC2182281AMd
    public final void LIZJ(int i) {
        C1AMI c1ami = this.LIZ.b;
        if (c1ami == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicView");
            c1ami = null;
        }
        c1ami.LIZ(i);
    }

    @Override // X.InterfaceC2182281AMd
    public final void LJ(AVMusic aVMusic, int i, String musicFrom) {
        Intrinsics.checkNotNullParameter(musicFrom, "musicFrom");
        if (aVMusic == null) {
            if (this.LIZ.LLJJIJIIJIL().LJJI) {
                this.LIZ.LLJJIJIIJIL().LIZJ.LIZLLL();
                this.LIZ.LLJJIJIIJIL().LJJI = false;
            }
            this.LIZ.d.LIZ();
            return;
        }
        AVMusic aVMusic2 = this.LIZ.e;
        CutVideoViewModel cutVideoViewModel = null;
        if (aVMusic2 != null) {
            Intrinsics.checkNotNull(aVMusic2);
            if (!TextUtils.isEmpty(aVMusic2.getMusicId())) {
                AVMusic aVMusic3 = this.LIZ.e;
                Intrinsics.checkNotNull(aVMusic3);
                if (Intrinsics.areEqual(aVMusic3.getMusicId(), aVMusic.getMusicId())) {
                    CutVideoStickPointMusicController cutVideoStickPointMusicController = this.LIZ.c;
                    if (cutVideoStickPointMusicController == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
                        cutVideoStickPointMusicController = null;
                    }
                    if (cutVideoStickPointMusicController.LJIIL == i) {
                        if (this.LIZ.LLJJIJIIJIL().LJJI) {
                            this.LIZ.LLJJIJIIJIL().LIZJ.LIZLLL();
                            this.LIZ.LLJJIJIIJIL().LJJI = false;
                        }
                        this.LIZ.d.LIZ();
                        return;
                    }
                }
            }
        }
        CutVideoViewModel cutVideoViewModel2 = this.LIZ.l;
        if (cutVideoViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            cutVideoViewModel2 = null;
        }
        cutVideoViewModel2.dl1().LJIILIIL = musicFrom;
        C1AM3 c1am3LLJJIJIIJIL = this.LIZ.LLJJIJIIJIL();
        c1am3LLJJIJIIJIL.getClass();
        c1am3LLJJIJIIJIL.LJIIIIZZ = musicFrom;
        C1AME c1ame = this.LIZ;
        c1ame.e = aVMusic;
        c1ame.LLJJIJIIJIL().LIZLLL = aVMusic;
        CutVideoStickPointMusicController cutVideoStickPointMusicController2 = this.LIZ.c;
        if (cutVideoStickPointMusicController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicViewController");
            cutVideoStickPointMusicController2 = null;
        }
        cutVideoStickPointMusicController2.LJIIL = i;
        C1AME c1ame2 = this.LIZ;
        CutVideoViewModel cutVideoViewModel3 = c1ame2.l;
        if (cutVideoViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
        } else {
            cutVideoViewModel = cutVideoViewModel3;
        }
        boolean z = cutVideoViewModel.dl1().LJJ;
        c1ame2.d.LIZJ();
        c1ame2.LLJJIJIIJIL().LIZJ.LJIIIZ(c1ame2.e, 2, i, z, new C1AMH(c1ame2, false));
    }
}
