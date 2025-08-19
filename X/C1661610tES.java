package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.PhotosMusicBeatsDriver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661610tES {
    public final C1661240tDr LIZ;
    public final ISlidesPhotosView LIZIZ;
    public final C1661510tEI LIZJ;
    public boolean LIZLLL;
    public AbstractC1661980tF3 LJ;
    public PhotosMusicBeatsDriver LJFF;
    public C1661970tF2 LJI;
    public C1661670tEY LJII;
    public final IPlayerManager LJIIIIZZ;
    public int LJIIIZ;
    public final C1661630tEU LJIIJ;

    public final InterfaceC1661650tEW LIZIZ() {
        Function0<? extends InterfaceC1661650tEW> function0 = this.LIZJ.f3588m;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    public final void LIZJ() {
        String aid;
        InterfaceC1661730tEe slidesProgressCallback;
        InterfaceC1661730tEe slidesProgressCallback2;
        InterfaceC1661730tEe slidesProgressCallback3;
        InterfaceC1661650tEW interfaceC1661650tEWLIZIZ = LIZIZ();
        if (interfaceC1661650tEWLIZIZ != null && (slidesProgressCallback3 = interfaceC1661650tEWLIZIZ.getSlidesProgressCallback()) != null) {
            slidesProgressCallback3.onPlayCompleted(this.LIZJ.d);
        }
        int imageCount = this.LIZIZ.getImageCount();
        C1661510tEI c1661510tEI = this.LIZJ;
        int i = c1661510tEI.e + 1;
        if (!c1661510tEI.f && imageCount > 1) {
            InterfaceC1661650tEW interfaceC1661650tEWLIZIZ2 = LIZIZ();
            if (interfaceC1661650tEWLIZIZ2 != null && (slidesProgressCallback2 = interfaceC1661650tEWLIZIZ2.getSlidesProgressCallback()) != null) {
                slidesProgressCallback2.checkNextEnabled();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SPC gotoNextProgress ");
            Aweme aweme = this.LIZ.LIZLLL;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            if ((i >= imageCount && !this.LIZ.LIZJ.getEnableLoopPlay()) || (this.LIZ.LIZJ.getEnableLoopPlay() && i >= 10000)) {
                InterfaceC1661650tEW interfaceC1661650tEWLIZIZ3 = LIZIZ();
                if (interfaceC1661650tEWLIZIZ3 != null && (slidesProgressCallback = interfaceC1661650tEWLIZIZ3.getSlidesProgressCallback()) != null) {
                    slidesProgressCallback.checkRepeatEnabled();
                }
                this.LIZIZ.setCurrentPosition(0, false, 0L, false);
                Aweme aweme2 = this.LIZ.LIZLLL;
                if (aweme2 != null && aweme2.isAd() && C21629519e6.LJJJIL(this.LIZ.LIZLLL)) {
                    FeedRawAdLogServiceImpl.LJLLI().onAdEvent(this.LIZ.LIZLLL, "draw_ad", "play", "replay", null);
                    return;
                }
                return;
            }
            this.LIZJ.bl1();
            C1661510tEI c1661510tEI2 = this.LIZJ;
            c1661510tEI2.getClass();
            if (!C1660490tCe.LJIIJJI(c1661510tEI2.l) ? !this.LIZLLL : !this.LIZLLL) {
                this.LIZIZ.setCurrentPosition(i, true, 0L, false);
            } else {
                this.LIZIZ.setCurrentPosition(i, false, 0L, false);
            }
        }
    }

    public final void LIZLLL() {
        long jLLIILZL;
        float f;
        String aid;
        Music music;
        int duration;
        AbstractC1661980tF3 abstractC1661980tF3 = this.LJ;
        if (abstractC1661980tF3 != null && abstractC1661980tF3.LLIIZ()) {
            C1661510tEI c1661510tEI = this.LIZJ;
            c1661510tEI.getClass();
            if (C1660490tCe.LJIIJJI(c1661510tEI.l)) {
                Aweme aweme = this.LIZJ.l;
                if (C1660490tCe.LJIIJJI(aweme) && aweme != null && aweme.isSlidesBeat == 1) {
                    AbstractC1661980tF3 abstractC1661980tF32 = this.LJ;
                    if (abstractC1661980tF32 != null) {
                        jLLIILZL = abstractC1661980tF32.LLIILZL();
                    } else {
                        jLLIILZL = 0;
                    }
                    Aweme aweme2 = this.LIZJ.l;
                    if (aweme2 != null && (music = aweme2.getMusic()) != null && (duration = music.getDuration()) > 0) {
                        f = jLLIILZL / (duration * 1000);
                    } else {
                        f = 0.0f;
                    }
                    float f2 = f * 100;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SPV enterFrom:");
                    sb.append(this.LIZ.LIZJ.getEnterFrom());
                    sb.append(" seekMusicPlay(");
                    sb.append(f2);
                    sb.append(")  currentP:");
                    sb.append(this.LIZJ.d);
                    sb.append(' ');
                    Aweme aweme3 = this.LIZ.LIZLLL;
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    ALog.i("slides_clip", StringBuilderCache.release(sb));
                    IPlayerManager iPlayerManager = this.LJIIIIZZ;
                    if (iPlayerManager != null) {
                        iPlayerManager.seek(f2);
                    }
                }
            }
        }
    }

    public final void LJFF(boolean z) {
        this.LJIIJ.LJIIIIZZ(z);
    }

    public final long LIZ(long j, boolean z) {
        Video video;
        AbstractC1661980tF3 abstractC1661980tF3;
        InterfaceC1661720tEd interfaceC1661720tEd;
        C1661510tEI c1661510tEI = this.LIZJ;
        c1661510tEI.getClass();
        if (!C1660490tCe.LIZLLL(c1661510tEI.d, c1661510tEI.l) && (abstractC1661980tF3 = this.LJ) != null && abstractC1661980tF3.LLIIZ() && (((interfaceC1661720tEd = this.LIZJ.c) != null && interfaceC1661720tEd.isPlaying()) || z)) {
            AbstractC1661980tF3 abstractC1661980tF32 = this.LJ;
            if (abstractC1661980tF32 != null) {
                long jLLIL = abstractC1661980tF32.LLIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("calculateNextTaskDuration driver.getNextBeatDuration():");
                sb.append(jLLIL);
                StringBuilderCache.release(sb);
                return jLLIL;
            }
            return j;
        }
        if (!this.LIZJ.al1()) {
            return j;
        }
        ImageUrlStruct imageUrlStructYk1 = this.LIZJ.Yk1();
        if (imageUrlStructYk1 != null && (video = imageUrlStructYk1.video) != null) {
            return video.getDuration();
        }
        return 1800L;
    }

    public C1661610tES(C1661240tDr params, ISlidesPhotosView slidesPhotosView, C1661510tEI mSlidesItemViewModel, C1661620tET mProgressTaskCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesPhotosView, "slidesPhotosView");
        Intrinsics.checkNotNullParameter(mSlidesItemViewModel, "mSlidesItemViewModel");
        Intrinsics.checkNotNullParameter(mProgressTaskCallback, "mProgressTaskCallback");
        this.LIZ = params;
        this.LIZIZ = slidesPhotosView;
        this.LIZJ = mSlidesItemViewModel;
        this.LJIIIIZZ = C1690690tzM.LIZJ();
        this.LJIIIZ = params.LIZJ.getVideoInitialStartTimeMs();
        C1661630tEU c1661630tEU = new C1661630tEU();
        c1661630tEU.f = mProgressTaskCallback;
        c1661630tEU.l = new InterfaceC1661800tEl() { // from class: X.0tEV
            /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
            @Override // X.InterfaceC1661800tEl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ() {
                /*
                    r6 = this;
                    X.0tES r0 = r6.LIZ
                    X.0tEW r0 = r0.LIZIZ()
                    if (r0 == 0) goto L4b
                    kotlin.jvm.functions.Function2 r4 = r0.getLoopListener()
                    if (r4 == 0) goto L4b
                    X.0tES r2 = r6.LIZ
                    X.0tEU r1 = r2.LJIIJ
                    boolean r0 = r1.g
                    r5 = 1
                    if (r0 == 0) goto L4e
                    boolean r0 = r1.h
                    if (r0 != 0) goto L4e
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.dl1()
                    if (r0 != 0) goto L4e
                    r0 = 1
                L24:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    X.0tES r2 = r6.LIZ
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.al1()
                    if (r0 == 0) goto L4c
                    X.0tEU r1 = r2.LJIIJ
                    boolean r0 = r1.g
                    if (r0 == 0) goto L4c
                    boolean r0 = r1.h
                    if (r0 != 0) goto L4c
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.dl1()
                    if (r0 == 0) goto L4c
                L44:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                    r4.invoke(r3, r0)
                L4b:
                    return
                L4c:
                    r5 = 0
                    goto L44
                L4e:
                    r0 = 0
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1661640tEV.LIZ():void");
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
            @Override // X.InterfaceC1661800tEl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ() {
                /*
                    r6 = this;
                    X.0tES r0 = r6.LIZ
                    X.0tEW r0 = r0.LIZIZ()
                    if (r0 == 0) goto L4b
                    kotlin.jvm.functions.Function2 r4 = r0.getRealLoopListener()
                    if (r4 == 0) goto L4b
                    X.0tES r2 = r6.LIZ
                    X.0tEU r1 = r2.LJIIJ
                    boolean r0 = r1.g
                    r5 = 1
                    if (r0 == 0) goto L4e
                    boolean r0 = r1.h
                    if (r0 != 0) goto L4e
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.dl1()
                    if (r0 != 0) goto L4e
                    r0 = 1
                L24:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
                    X.0tES r2 = r6.LIZ
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.al1()
                    if (r0 == 0) goto L4c
                    X.0tEU r1 = r2.LJIIJ
                    boolean r0 = r1.g
                    if (r0 == 0) goto L4c
                    boolean r0 = r1.h
                    if (r0 != 0) goto L4c
                    X.0tEI r0 = r2.LIZJ
                    boolean r0 = r0.dl1()
                    if (r0 == 0) goto L4c
                L44:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                    r4.invoke(r3, r0)
                L4b:
                    return
                L4c:
                    r5 = 0
                    goto L44
                L4e:
                    r0 = 0
                    goto L24
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1661640tEV.LIZIZ():void");
            }
        };
        this.LJIIJ = c1661630tEU;
    }

    public final void LJ(long j, boolean z, boolean z2, boolean z3, boolean z4) {
        Long lValueOf;
        long jLIZ = LIZ(j, z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV enterFrom:");
        sb.append(this.LIZ.LIZJ.getEnterFrom());
        sb.append(" startProgressTask driverDuration:");
        sb.append(jLIZ);
        sb.append(" currentP:");
        sb.append(this.LIZJ.d);
        sb.append(" position: musicPosition: ");
        IPlayerManager iPlayerManager = this.LJIIIIZZ;
        String aid = null;
        if (iPlayerManager != null) {
            lValueOf = Long.valueOf(iPlayerManager.getCurrentPosition());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        Aweme aweme = this.LIZ.LIZLLL;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        ALog.i("slides_clip", StringBuilderCache.release(sb));
        this.LJIIJ.LJI(jLIZ, z, z3, z4);
    }
}
