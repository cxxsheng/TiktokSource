package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.StickPointVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoBottomBarViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiModeViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel$startMusicStickPoint$1;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter;
import com.ss.android.vesdk.VESize;
import com.ss.ugc.aweme.creative.ImportAICutData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AM3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AM3 implements C1AL4 {
    public C1AML LIZ;
    public C1ALJ LIZIZ;
    public AVMusic LIZLLL;
    public C1AMJ LJ;
    public VideoSegment LJI;
    public AVMusic LJII;
    public boolean LJIIIZ;
    public long LJIIJ;
    public C1ALM LJIIJJI;
    public List<AVMusic> LJIIL;
    public C1AMP LJIILIIL;
    public InterfaceC2181971AKy LJIILJJIL;
    public int LJIILL;
    public ImportAICutData LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public CutVideoStickerPointMusicViewModel LJIJI;
    public CutVideoMultiModeViewModel LJIJJ;
    public CutVideoBottomBarViewModel LJIJJLI;
    public CutVideoEditViewModel LJIL;
    public CutVideoViewModel LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public final StickPointVideoPresenter LIZJ = new StickPointVideoPresenter();
    public final C1AM7 LJFF = new C1AM7();
    public String LJIIIIZZ = "sync_page_recommend";

    @Override // X.C1AL4
    public final C1ALJ LJFF() {
        return this.LIZIZ;
    }

    @Override // X.C1AL4
    public final void LJI() {
        C0S1H c0s1h = this.LIZJ.LIZ;
        if (c0s1h != null) {
            c0s1h.LJIJJLI(0);
        }
        String str = C1900810zSG.LIZ;
    }

    public final boolean LJIIJ() {
        CutVideoMultiModeViewModel cutVideoMultiModeViewModel = this.LJIJJ;
        if (cutVideoMultiModeViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiModeViewModel");
            cutVideoMultiModeViewModel = null;
        }
        if (cutVideoMultiModeViewModel.a == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C1AL4
    public final void LIZLLL() {
        C1ALJ c1alj = this.LIZIZ;
        if (c1alj != null) {
            c1alj.LIZ(false);
        }
        C0S1H c0s1h = this.LIZJ.LIZ;
        if (c0s1h != null) {
            c0s1h.LJIJJLI(1);
        }
        this.LIZJ.LJFF();
        this.LIZJ.LJII();
        C1AMJ c1amj = this.LJ;
        if (c1amj != null) {
            c1amj.LJJ(false, true);
        }
    }

    public final List<VideoSegment> LJII() {
        C1AMJ c1amj = this.LJ;
        if (c1amj != null) {
            Intrinsics.checkNotNull(c1amj);
            if (!C676810QZw.LIZ(c1amj.LJIJJLI())) {
                ArrayList arrayList = new ArrayList();
                C1AMJ c1amj2 = this.LJ;
                Intrinsics.checkNotNull(c1amj2);
                for (VideoSegment videoSegment : c1amj2.LJIJJLI()) {
                    if (!videoSegment.j) {
                        arrayList.add(videoSegment);
                    }
                }
                return arrayList;
            }
            return null;
        }
        return null;
    }

    public final List<VideoSegment> LJIIIIZZ() {
        C1AMJ c1amj = this.LJ;
        if (c1amj != null) {
            Intrinsics.checkNotNull(c1amj);
            if (!C676810QZw.LIZ(c1amj.LJIJJLI())) {
                ArrayList arrayList = new ArrayList();
                C1AMJ c1amj2 = this.LJ;
                Intrinsics.checkNotNull(c1amj2);
                for (VideoSegment videoSegment : c1amj2.LJIJJLI()) {
                    if (!videoSegment.j && !videoSegment.r && !this.LJFF.LJIIJJI.contains(videoSegment.LJI(false)) && !C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                        arrayList.add(videoSegment);
                    }
                }
                return arrayList;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoStickerPointMusicViewModel] */
    public final void LJIIIZ(boolean z) {
        C1ALJ c1alj = this.LIZIZ;
        if (c1alj != null) {
            c1alj.LIZ(true);
        }
        CutVideoViewModel cutVideoViewModel = null;
        if (this.LIZLLL != null) {
            CutVideoStickerPointMusicViewModel cutVideoStickerPointMusicViewModel = this.LJIJI;
            if (cutVideoStickerPointMusicViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
                cutVideoStickerPointMusicViewModel = null;
            }
            CutVideoViewModel cutVideoViewModel2 = this.LJJ;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            int i = cutVideoViewModel2.dl1().LJIL;
            CutVideoViewModel cutVideoViewModel3 = this.LJJ;
            if (cutVideoViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
            } else {
                cutVideoViewModel = cutVideoViewModel3;
            }
            boolean z2 = cutVideoViewModel.dl1().LJJ;
            cutVideoStickerPointMusicViewModel.getClass();
            cutVideoStickerPointMusicViewModel.setState(new CutVideoStickerPointMusicViewModel$startMusicStickPoint$1(false, i, z2));
        } else {
            ?? r0 = this.LJIJI;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("musicViewModel");
            } else {
                cutVideoViewModel = r0;
            }
            cutVideoViewModel.getClass();
            cutVideoViewModel.setState(new ALambdaS49S0010000_46(false, 27));
            this.LIZJ.LJIIIIZZ(0L);
        }
        C1AMJ c1amj = this.LJ;
        if (c1amj != null) {
            c1amj.LJJ(true, z);
        }
    }

    @Override // X.C1AL4
    public final void LIZIZ(int i, VideoSegment videoSegment) {
        this.LIZJ.LJFF = i;
        this.LJI = videoSegment;
        if (LJIIJ()) {
            this.LIZJ.LJII();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0LPj, X.0S75] */
    @Override // X.C1AL4
    public final void LJ(boolean z, boolean z2) {
        final int i;
        if (z) {
            StickPointVideoPresenter stickPointVideoPresenter = this.LIZJ;
            VideoSegment videoSegment = this.LJI;
            if (videoSegment == null) {
                stickPointVideoPresenter.getClass();
            } else {
                C0S1H c0s1h = stickPointVideoPresenter.LIZ;
                if (c0s1h != null) {
                    c0s1h.LJJJJ(videoSegment.a, C1ANI.LIZJ(videoSegment.k));
                }
            }
        }
        if (LJIIJ()) {
            C1AMJ c1amj = this.LJ;
            if (c1amj != null) {
                c1amj.LJJI();
            }
            final StickPointVideoPresenter stickPointVideoPresenter2 = this.LIZJ;
            CutVideoViewModel cutVideoViewModel = this.LJJ;
            if (cutVideoViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel = null;
            }
            final int i2 = cutVideoViewModel.dl1().LJIL;
            CutVideoViewModel cutVideoViewModel2 = this.LJJ;
            if (cutVideoViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cutVideoViewModel");
                cutVideoViewModel2 = null;
            }
            final boolean z3 = cutVideoViewModel2.dl1().LJJ;
            final ?? r4 = new InterfaceC546680LPj() { // from class: X.0S75
                @Override // X.InterfaceC546680LPj
                public final void LIZ(int i3) {
                }

                @Override // X.InterfaceC546680LPj
                public final void onFailed() {
                }
            };
            InterfaceC720030S6c interfaceC720030S6c = stickPointVideoPresenter2.LIZLLL;
            if (interfaceC720030S6c != null) {
                if (z2) {
                    i = 4;
                } else if (z) {
                    i = 6;
                } else {
                    i = 7;
                }
                if (z2) {
                    stickPointVideoPresenter2.LJIIL(new InterfaceC546680LPj() { // from class: X.0S74
                        @Override // X.InterfaceC546680LPj
                        public final void onFailed() {
                            InterfaceC546680LPj interfaceC546680LPj = r4;
                            if (interfaceC546680LPj != null) {
                                interfaceC546680LPj.onFailed();
                            }
                        }

                        @Override // X.InterfaceC546680LPj
                        public final void LIZ(int i3) {
                            StickPointVideoPresenter stickPointVideoPresenter3 = stickPointVideoPresenter2;
                            stickPointVideoPresenter3.LJIIIZ(stickPointVideoPresenter3.LIZIZ, i, i2, z3, r4);
                        }
                    }, true);
                } else if (z) {
                    List<VideoSegment> listLIZJ = interfaceC720030S6c.LIZJ();
                    if (!C676810QZw.LIZ(listLIZJ)) {
                        ArrayList arrayList = new ArrayList();
                        if (listLIZJ != null) {
                            Iterator<T> it = listLIZJ.iterator();
                            while (it.hasNext()) {
                                StickPointVideoSegment stickPointVideoSegment = ((VideoSegment) it.next()).p;
                                if (stickPointVideoSegment != null) {
                                    arrayList.add(stickPointVideoSegment.clone());
                                }
                            }
                        }
                        AVMusic aVMusic = stickPointVideoPresenter2.LIZIZ;
                        if (aVMusic != null) {
                            HashMap<String, List<StickPointVideoSegment>> map = stickPointVideoPresenter2.LIZJ;
                            Intrinsics.checkNotNull(aVMusic);
                            map.put(aVMusic.getMusicId(), arrayList);
                        }
                    }
                    stickPointVideoPresenter2.LJIIIZ(stickPointVideoPresenter2.LIZIZ, i, i2, z3, r4);
                } else {
                    stickPointVideoPresenter2.LJIIIZ(stickPointVideoPresenter2.LIZIZ, i, i2, z3, r4);
                }
            } else {
                throw new IllegalArgumentException("stickpoint listener not init");
            }
        }
        this.LJI = null;
    }

    @Override // X.C1AL4
    public final void LIZ(int i, int i2, C2181981AKz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (LJIIJ()) {
            this.LIZJ.LJIIJJI(i, i2, listener);
        }
    }

    @Override // X.C1AL4
    public final void LIZJ(float f, float f2, float f3) {
        VESize vESizeLJJ;
        Integer numValueOf;
        float[] fArr;
        int i;
        C1AMP c1amp = this.LJIILIIL;
        if (c1amp != null) {
            C0S1H c0s1h = c1amp.LIZ.LIZJ.LIZ;
            C1ALM c1alm = null;
            if (c0s1h != null && (vESizeLJJ = c0s1h.LJJ()) != null) {
                int i2 = vESizeLJJ.height;
                int i3 = vESizeLJJ.width;
                C1AMP c1amp2 = this.LJIILIIL;
                if (c1amp2 != null) {
                    VideoSegment videoSegment = c1amp2.LIZ.LJI;
                    if (videoSegment == null) {
                        i = 0;
                    } else {
                        Intrinsics.checkNotNull(videoSegment);
                        i = videoSegment.k;
                    }
                    numValueOf = Integer.valueOf(i);
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                int iIntValue = numValueOf.intValue();
                if (i3 != 0 && i2 != 0) {
                    if (iIntValue % 180 == 90) {
                        fArr = new float[]{f / i2, f3 / i3};
                    } else {
                        fArr = new float[]{f / i3, f3 / i2};
                    }
                } else {
                    fArr = new float[]{1.0f, 1.0f};
                }
                float fMin = Math.min(fArr[0], fArr[1]);
                float f4 = (f2 - f3) / 2;
                C1AMP c1amp3 = this.LJIILIIL;
                if (c1amp3 != null) {
                    float f5 = iIntValue;
                    int i4 = (int) f4;
                    C0S1H c0s1h2 = c1amp3.LIZ.LIZJ.LIZ;
                    if (c0s1h2 != null) {
                        c0s1h2.LJJIIZ(fMin, fMin, f5, 0, i4);
                    }
                    C1ALM c1alm2 = c1amp3.LIZ.LJIIJJI;
                    if (c1alm2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoRotateData");
                        c1alm2 = null;
                    }
                    c1alm2.LIZ = fMin;
                    C1ALM c1alm3 = c1amp3.LIZ.LJIIJJI;
                    if (c1alm3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoRotateData");
                        c1alm3 = null;
                    }
                    c1alm3.getClass();
                    C1ALM c1alm4 = c1amp3.LIZ.LJIIJJI;
                    if (c1alm4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoRotateData");
                        c1alm4 = null;
                    }
                    c1alm4.LIZIZ = 0;
                    C1ALM c1alm5 = c1amp3.LIZ.LJIIJJI;
                    if (c1alm5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("stickPointVideoRotateData");
                    } else {
                        c1alm = c1alm5;
                    }
                    c1alm.LIZJ = i4;
                }
            }
        }
    }
}
