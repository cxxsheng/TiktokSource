package com.bytedance.android.horizon.presenter.playcontrol;

import X.C0BRW;
import X.C1657430t7i;
import X.C1660260tCH;
import X.C1660990tDS;
import X.C1662000tF5;
import X.C1662030tF8;
import X.C1662050tFA;
import X.C1664430tJ0;
import X.InterfaceC1343810kxs;
import X.InterfaceC1660220tCD;
import X.InterfaceC1660280tCJ;
import X.InterfaceC1660310tCM;
import X.InterfaceC1660580tCn;
import X.InterfaceC1660950tDO;
import X.InterfaceC1660960tDP;
import X.InterfaceC1661380tE5;
import X.InterfaceC1662040tF9;
import X.InterfaceC1662260tFV;
import X.InterfaceC20181013r3;
import Y.AObserverS259S0100000_29;
import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.chainlog.ChainLogScopeType;
import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.api.IHorizonView;
import com.bytedance.android.horizon.base.HorizonItemViewModelOwner;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonModel;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.music.MusicPlayVM;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes28.dex */
public class DefaultPlayController implements InterfaceC1660580tCn, HorizonItemViewModelOwner, InterfaceC1660310tCM, InterfaceC1660280tCJ {
    public boolean a;
    public HorizonModel b;
    public float c;
    public final HorizonItemViewModel d;
    public final C1662030tF8 e;
    public final MusicPlayVM f;
    public final C1662050tFA g;
    public final C1662000tF5 h;
    public String i;
    public final AObserverS259S0100000_29 j;
    public final AObserverS259S0100000_29 k;
    public final AObserverS263S0100000_33 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObserverS263S0100000_33 f5544m;
    public final AObserverS259S0100000_29 n;
    public final AObserverS263S0100000_33 o;
    public final AObserverS263S0100000_33 p;
    public final AObserverS263S0100000_33 q;
    public final AObserverS259S0100000_29 r;
    public final AObserverS263S0100000_33 s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Boolean> f5545t;
    public final C1657430t7i u;
    public final HorizonParams v;

    @Override // X.InterfaceC1660310tCM
    public String getTag() {
        return "DefaultPlayController";
    }

    @Override // X.InterfaceC1660580tCn
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1660580tCn
    public void onSelected(boolean z) {
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setSingleLoop(boolean z) {
    }

    public InterfaceC1662040tF9 LJ() {
        return this.h;
    }

    public Function0<Boolean> LJII() {
        return this.f5545t;
    }

    @Override // X.InterfaceC1660280tCJ, X.InterfaceC1657510t7q
    public final C1657430t7i LJJII() {
        return this.u;
    }

    public boolean LIZJ() {
        if (this.b == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1657510t7q
    public final InterfaceC1661380tE5 LJJII() {
        return this.u;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final boolean enableAutoPlay() {
        return this.d.f;
    }

    public final int getCurrentPosition() {
        return this.d.getCurrentPosition();
    }

    public long LJFF() {
        return (long) (MA() / RangesKt___RangesKt.coerceAtLeast(this.c, 1.0f));
    }

    public final InterfaceC1660960tDP LJIILIIL() {
        InterfaceC1660950tDO interfaceC1660950tDO = this.v.LJIIJ;
        if (interfaceC1660950tDO != null) {
            return interfaceC1660950tDO.LJIIIIZZ();
        }
        return null;
    }

    @Override // X.InterfaceC1660580tCn
    public long MA() {
        return this.v.LIZIZ().LJIILIIL;
    }

    @Override // com.bytedance.android.horizon.base.HorizonItemViewModelOwner
    public final String getUniqueKey() {
        String uniqueKey;
        IHorizonView iHorizonView = this.v.LJIIIZ;
        if (iHorizonView == null || (uniqueKey = iHorizonView.getUniqueKey()) == null) {
            return "";
        }
        return uniqueKey;
    }

    @Override // X.InterfaceC1660580tCn
    public final void unbind() {
        LJ().unBind();
        this.b = null;
    }

    public boolean LIZIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660950tDO interfaceC1660950tDO = this.v.LJIIJ;
        if (interfaceC1660950tDO != null && (horizonProgressEnable = interfaceC1660950tDO.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) {
            return false;
        }
        return true;
    }

    public long LIZLLL() {
        return (long) (this.v.LIZIZ().LJIIL / RangesKt___RangesKt.coerceAtLeast(this.c, 1.0f));
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void initialLoop() {
        C1660260tCH.LIZ(this, "initialLoop").LIZLLL();
        LJ().lC(100.0f, 100.0f, false, 300L, this.d.getCurrentPosition());
    }

    @Override // X.InterfaceC1660580tCn
    public final void onConfigChanged() {
        LJ().FE(LIZLLL());
        LJ().zD(this.v.LIZIZ().LJIJ);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void startSingleLoop() {
        this.d.fl1(true);
        C1660260tCH.LIZ(this, "startSingleLoop").LIZLLL();
        LJIILL(0L, true, true, false);
    }

    public boolean LIZ() {
        IHorizonProgressEnable horizonProgressEnable;
        InterfaceC1660950tDO interfaceC1660950tDO = this.v.LJIIJ;
        if ((interfaceC1660950tDO != null && (horizonProgressEnable = interfaceC1660950tDO.getHorizonProgressEnable()) != null && !horizonProgressEnable.checkTaskEnable()) || this.d.dl1()) {
            return false;
        }
        return this.d.f;
    }

    public final boolean LJI() {
        HorizonStruct horizonStructYk1;
        Function0<Boolean> function0 = this.d.b;
        if (function0 != null && function0.invoke().booleanValue() && (horizonStructYk1 = this.d.Yk1()) != null && horizonStructYk1.getVideoModel() != null) {
            return true;
        }
        return false;
    }

    public boolean LJIIIIZZ() {
        MusicPlayVM musicPlayVM = this.f;
        if (musicPlayVM == null || !musicPlayVM.a) {
            return false;
        }
        InterfaceC1662260tFV interfaceC1662260tFVYk1 = musicPlayVM.Yk1();
        Intrinsics.checkNotNullExpressionValue(interfaceC1662260tFVYk1, "musicPlayVM.player");
        InterfaceC1343810kxs playState = interfaceC1662260tFVYk1.getPlayState();
        Intrinsics.checkNotNullExpressionValue(playState, "musicPlayVM.player.playState");
        if (!playState.isPlaying()) {
            return false;
        }
        return true;
    }

    public boolean LJIILJJIL() {
        IHorizonProgressEnable horizonProgressEnable;
        IHorizonProgressEnable horizonProgressEnable2;
        InterfaceC1660950tDO interfaceC1660950tDO = this.v.LJIIJ;
        Boolean boolCheckNextEnabled = null;
        if (interfaceC1660950tDO != null && (horizonProgressEnable = interfaceC1660950tDO.getHorizonProgressEnable()) != null && horizonProgressEnable.checkNextEnabled() != null) {
            InterfaceC1660950tDO interfaceC1660950tDO2 = this.v.LJIIJ;
            if (interfaceC1660950tDO2 != null && (horizonProgressEnable2 = interfaceC1660950tDO2.getHorizonProgressEnable()) != null) {
                boolCheckNextEnabled = horizonProgressEnable2.checkNextEnabled();
            }
            return Intrinsics.areEqual(boolCheckNextEnabled, Boolean.FALSE);
        }
        if (LJI() && this.d.dl1()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void pauseLoop() {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "pauseLoop");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (LJI()) {
            c1664430tJ0LIZ.LIZIZ("invoke player pausePlayVideoClip");
            InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
            if (interfaceC1660960tDPLJIILIIL != null) {
                interfaceC1660960tDPLJIILIIL.LJII();
            }
        } else {
            c1664430tJ0LIZ.LIZIZ(" progressController.pause()");
            LJ().pause();
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void stopLoop() {
        HorizonPagerAdapter.Holder currentViewHolder;
        C1660260tCH.LIZ(this, "stopLoop").LIZLLL();
        if (LJI()) {
            InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
            if (interfaceC1660960tDPLJIILIIL != null) {
                IHorizonView iHorizonView = this.v.LJIIIZ;
                if (iHorizonView != null) {
                    currentViewHolder = iHorizonView.getCurrentViewHolder();
                } else {
                    currentViewHolder = null;
                }
                interfaceC1660960tDPLJIILIIL.LJJIIZI(currentViewHolder);
                return;
            }
            return;
        }
        LJ().stop(false);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void onDragByUser() {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onDragByUser");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "config_stopByDragEnabled", Boolean.valueOf(this.v.LIZIZ().LJIJJ));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "isStopLoopByDrag", Boolean.valueOf(this.d.dl1()));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (this.v.LIZIZ().LJIJJ && !this.d.dl1()) {
            this.d.fl1(true);
            if (!LJI()) {
                LJ().stop(false);
                LJ().lC(100.0f, 100.0f, this.d.dl1(), 300L, getCurrentPosition());
            }
        }
        this.d.h.LJI(Boolean.TRUE);
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void restartLoop() {
        HorizonPagerAdapter.Holder currentViewHolder;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "restartLoop");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (!LJI() && this.d.f) {
            c1664430tJ0LIZ.LIZIZ("isPhotoClip, gotoNextProgress and startLoop");
            LJ().vi();
            LJ().lC(0.0f, 0.0f, false, 300L, getCurrentPosition());
            startLoop(false);
        } else {
            c1664430tJ0LIZ.LIZIZ("isInDynamicClip");
            HorizonItemViewModel horizonItemViewModel = this.d;
            if (horizonItemViewModel.f) {
                horizonItemViewModel.fl1(false);
            }
            if (LJ().isStarted()) {
                c1664430tJ0LIZ.LIZIZ("invoke player resumePlayVideoClip");
                InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
                if (interfaceC1660960tDPLJIILIIL != null) {
                    IHorizonView iHorizonView = this.v.LJIIIZ;
                    if (iHorizonView != null) {
                        currentViewHolder = iHorizonView.getCurrentViewHolder();
                    } else {
                        currentViewHolder = null;
                    }
                    interfaceC1660960tDPLJIILIIL.LJJIIZ(currentViewHolder);
                }
            } else {
                c1664430tJ0LIZ.LIZIZ("startLoop");
                startLoop(false);
            }
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void resumeLoop() {
        HorizonPagerAdapter.Holder currentViewHolder;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "resumeLoop");
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (LJI()) {
            if (!Intrinsics.areEqual(this.i, this.d.Zk1())) {
                c1664430tJ0LIZ.LIZIZ("resumeLoop -> startPlay!!!");
                LJIILL(LIZLLL(), true, false, false);
            } else {
                c1664430tJ0LIZ.LIZIZ("resumeLoop");
                InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
                if (interfaceC1660960tDPLJIILIIL != null) {
                    IHorizonView iHorizonView = this.v.LJIIIZ;
                    if (iHorizonView != null) {
                        currentViewHolder = iHorizonView.getCurrentViewHolder();
                    } else {
                        currentViewHolder = null;
                    }
                    interfaceC1660960tDPLJIILIIL.LJJIIZ(currentViewHolder);
                }
            }
        } else {
            LJ().resume();
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void updateSpeed(float f) {
        this.c = f;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        LJ().onPageScrollStateChanged(i);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void setEnableAutoPlay(boolean z) {
        this.d.f = z;
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void addIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
        if (interfaceC1660960tDPLJIILIIL != null) {
            interfaceC1660960tDPLJIILIIL.addIPlayListener(interfaceC20181013r3);
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void removeIPlayListener(InterfaceC20181013r3 interfaceC20181013r3) {
        InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
        if (interfaceC1660960tDPLJIILIIL != null) {
            interfaceC1660960tDPLJIILIIL.removeIPlayListener(interfaceC20181013r3);
        }
    }

    public void LJIIIZ(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onBuffering");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "video_id", videoId);
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(this.i, videoId) && LJI() && LJ().isStarted()) {
            LJ().pause();
        }
    }

    public void LJIIJJI(String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onVideoComplete");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "video_id", videoId);
        c1664430tJ0LIZ.LIZLLL();
        if (Intrinsics.areEqual(this.i, videoId) && LJI() && LJ().isStarted()) {
            LJ().seek(100.0f, true);
            if (LJIILJJIL()) {
                LJ().lC(0.0f, 0.0f, false, 300L, getCurrentPosition());
                LJ().vu(false, 0L, true, true, false, 0.0f);
            }
        }
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void startLoop(boolean z) {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "startLoop");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "reset", Boolean.valueOf(z));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "auto_play_enable", Boolean.valueOf(this.d.f));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        if (z) {
            IPlayController.DefaultImpls.reset$default(this, 0, 0L, 2, null);
        }
        if (LJI()) {
            this.d.fl1(false);
            LJIILL(LIZLLL(), true, false, false);
            c1664430tJ0LIZ.LIZJ();
        } else {
            HorizonItemViewModel horizonItemViewModel = this.d;
            if (horizonItemViewModel.f) {
                horizonItemViewModel.fl1(false);
                LJIILL(LIZLLL(), true, true, false);
            } else {
                LJ().lC(100.0f, 100.0f, false, 300L, this.d.getCurrentPosition());
            }
            c1664430tJ0LIZ.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIL(java.lang.String r19) {
        /*
            r18 = this;
            java.lang.String r0 = "videoId"
            r1 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "onVideoPlaying"
            r4 = r18
            X.0tJ0 r3 = X.C1660260tCH.LIZ(r4, r0)
            java.lang.String r0 = "video_id"
            X.C1664430tJ0.LIZ(r3, r0, r1)
            com.bytedance.android.chainlog.ChainLogScopeType r0 = com.bytedance.android.chainlog.ChainLogScopeType.BEGIN
            r3.LJ(r0)
            java.lang.String r0 = r4.i
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L2e
            boolean r0 = r4.LJI()
            if (r0 == 0) goto L2e
            java.lang.String r0 = "videoId != latestVideoId"
            r3.LIZIZ(r0)
        L2e:
            java.lang.String r0 = r4.i
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4d
            boolean r0 = r4.LJI()
            if (r0 == 0) goto L4d
            X.0tF9 r0 = r4.LJ()
            boolean r0 = r0.isPaused()
            if (r0 == 0) goto L51
            X.0tF9 r0 = r4.LJ()
            r0.resume()
        L4d:
            r3.LIZJ()
            return
        L51:
            X.0tDP r0 = r4.LJIILIIL()
            r9 = 0
            if (r0 == 0) goto La2
            X.0jzG r0 = r0.getPlayStateInfo()
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.LJI()
            if (r0 == 0) goto La2
            long r5 = r0.getDuration()
            long r7 = r0.getCurrentPosition()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto La2
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 < 0) goto La2
            float r2 = (float) r7
            float r0 = (float) r5
            float r2 = r2 / r0
            r0 = 100
            float r0 = (float) r0
            float r2 = r2 * r0
        L7d:
            java.lang.String r1 = "progress"
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            X.C1664430tJ0.LIZ(r3, r1, r0)
            X.0tF9 r10 = r4.LJ()
            r11 = 0
            r12 = 0
            r14 = 1
            r15 = r14
            r16 = r11
            r17 = r2
            r10.vu(r11, r12, r14, r15, r16, r17)
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 != 0) goto L4d
            X.0tF9 r0 = r4.LJ()
            r0.LLJLL()
            goto L4d
        La2:
            r2 = 0
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.horizon.presenter.playcontrol.DefaultPlayController.LJIIL(java.lang.String):void");
    }

    @Override // X.InterfaceC1660580tCn
    public void bind(HorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = model;
        if (!this.a) {
            LifecycleOwner lifecycleOwner = this.v.LIZ;
            if (lifecycleOwner != null) {
                if (this.v.LIZIZ().LJJ) {
                    this.e.n.LJ(this.j);
                    this.e.d.LJ(this.k);
                    this.e.o.LJ(this.l);
                    this.e.b.LJ(this.f5544m);
                    this.e.c.LJ(this.p);
                    this.e.e.LJ(this.r);
                    this.e.h.LJ(this.s);
                    this.e.i.LJ(this.q);
                    this.e.j.LJ(this.n);
                    this.e.k.LJ(this.o);
                } else {
                    this.e.n.LIZJ(lifecycleOwner, this.j);
                    this.e.d.LIZJ(lifecycleOwner, this.k);
                    this.e.o.LIZJ(lifecycleOwner, this.l);
                    this.e.b.LIZJ(lifecycleOwner, this.f5544m);
                    this.e.c.LIZJ(lifecycleOwner, this.p);
                    this.e.e.LIZJ(lifecycleOwner, this.r);
                    this.e.h.LIZJ(lifecycleOwner, this.s);
                    this.e.i.LIZJ(lifecycleOwner, this.q);
                    this.e.j.LIZJ(lifecycleOwner, this.n);
                    this.e.k.LIZJ(lifecycleOwner, this.o);
                }
            }
            this.a = true;
        }
        this.d.b = LJII();
        LJ().bind(model);
        this.d.f = this.v.LIZIZ().LJII;
        LJ().Qo();
    }

    public DefaultPlayController(HorizonParams params) {
        Object objCreateFailure;
        Object objCreateFailure2;
        MusicPlayVM musicPlayVMLIZ;
        Fragment fragment;
        InterfaceC1660950tDO interfaceC1660950tDO;
        InterfaceC1660950tDO interfaceC1660950tDO2;
        Intrinsics.checkNotNullParameter(params, "params");
        this.v = params;
        this.c = 1.0f;
        try {
            String name = HorizonItemViewModel.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "viewModelClass.java.name");
            String strConcat = name.concat(getUniqueKey());
            C0BRW c0brw = new C0BRW();
            LifecycleOwner lifecycleOwner = params.LIZ;
            Fragment fragment2 = (Fragment) (lifecycleOwner instanceof Fragment ? lifecycleOwner : null);
            if (fragment2 == null || (objCreateFailure = ViewModelProviders.of(fragment2, c0brw).get(strConcat, (Class<Object>) HorizonItemViewModel.class)) == null) {
                LifecycleOwner lifecycleOwner2 = params.LIZ;
                FragmentActivity fragmentActivity = (FragmentActivity) (lifecycleOwner2 instanceof FragmentActivity ? lifecycleOwner2 : null);
                if (fragmentActivity != null) {
                    objCreateFailure = ViewModelProviders.of(fragmentActivity, c0brw).get(strConcat, (Class<Object>) HorizonItemViewModel.class);
                } else {
                    objCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hor.pre.playcontrol.DefaultPlayController", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        HorizonItemViewModel horizonItemViewModel = (HorizonItemViewModel) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure));
        if (horizonItemViewModel == null && ((interfaceC1660950tDO2 = this.v.LJIIJ) == null || (horizonItemViewModel = interfaceC1660950tDO2.getHorizonItemViewModel()) == null)) {
            horizonItemViewModel = new HorizonItemViewModel();
        }
        this.d = horizonItemViewModel;
        HorizonParams horizonParams = this.v;
        try {
            String name2 = C1662030tF8.class.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "viewModelClass.java.name");
            String strConcat2 = name2.concat(getUniqueKey());
            C0BRW c0brw2 = new C0BRW();
            LifecycleOwner lifecycleOwner3 = horizonParams.LIZ;
            Fragment fragment3 = (Fragment) (lifecycleOwner3 instanceof Fragment ? lifecycleOwner3 : null);
            if (fragment3 == null || (objCreateFailure2 = ViewModelProviders.of(fragment3, c0brw2).get(strConcat2, (Class<Object>) C1662030tF8.class)) == null) {
                LifecycleOwner lifecycleOwner4 = horizonParams.LIZ;
                FragmentActivity fragmentActivity2 = (FragmentActivity) (lifecycleOwner4 instanceof FragmentActivity ? lifecycleOwner4 : null);
                if (fragmentActivity2 != null) {
                    objCreateFailure2 = ViewModelProviders.of(fragmentActivity2, c0brw2).get(strConcat2, (Class<Object>) C1662030tF8.class);
                } else {
                    objCreateFailure2 = null;
                }
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.hor.pre.playcontrol.DefaultPlayController", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        C1662030tF8 c1662030tF8 = (C1662030tF8) ((ViewModel) (Result.m1872isFailureimpl(objCreateFailure2) ? null : objCreateFailure2));
        if (c1662030tF8 == null && ((interfaceC1660950tDO = this.v.LJIIJ) == null || (c1662030tF8 = interfaceC1660950tDO.LJ()) == null)) {
            c1662030tF8 = new C1662030tF8();
        }
        this.e = c1662030tF8;
        HorizonParams horizonParams2 = this.v;
        FragmentActivity activity = horizonParams2.LIZIZ;
        if (activity == null && ((fragment = horizonParams2.getFragment()) == null || (activity = fragment.getActivity()) == null)) {
            InterfaceC1660220tCD interfaceC1660220tCDLIZLLL = this.v.LIZLLL();
            MusicPlayVM.e.getClass();
            musicPlayVMLIZ = C1660990tDS.LIZIZ(interfaceC1660220tCDLIZLLL);
        } else {
            MusicPlayVM.e.getClass();
            musicPlayVMLIZ = C1660990tDS.LIZ(activity);
        }
        this.f = musicPlayVMLIZ;
        C1662050tFA c1662050tFA = new C1662050tFA(this);
        this.g = c1662050tFA;
        this.h = new C1662000tF5(this.v, c1662050tFA);
        this.i = "";
        this.j = new AObserverS259S0100000_29(this, 0);
        this.k = new AObserverS259S0100000_29(this, 3);
        this.l = new AObserverS263S0100000_33(this, 26);
        this.f5544m = new AObserverS263S0100000_33(this, 28);
        this.n = new AObserverS259S0100000_29(this, 1);
        this.o = new AObserverS263S0100000_33(this, 27);
        this.p = new AObserverS263S0100000_33(this, 29);
        this.q = new AObserverS263S0100000_33(this, 25);
        this.r = new AObserverS259S0100000_29(this, 2);
        this.s = new AObserverS263S0100000_33(this, 30);
        this.f5545t = new ALambdaS864S0100000_33(this, 38);
        this.d.k = new ALambdaS864S0100000_33(this, 33);
        this.d.l = new ALambdaS864S0100000_33(this, 34);
        this.d.f5554m = new ALambdaS864S0100000_33(this, 35);
        this.d.i = new ALambdaS864S0100000_33(this, 36);
        this.d.j = new ALambdaS864S0100000_33(this, 37);
        this.u = C1660260tCH.LIZIZ("PlayControl", this.v.LJIILL, new ALambdaS917S0100000_33(this, 18));
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        float f;
        long jLIZLLL;
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "onPageSelected");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "checkVideoClipPlayable", Boolean.valueOf(LIZIZ()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "checkPhotoClipPlayable", Boolean.valueOf(LIZ()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "isStopByDrag", Boolean.valueOf(this.d.dl1()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "progressController.isPaused", Boolean.valueOf(LJ().isPaused()));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        LJ().onPageSelected(i);
        if (LJI()) {
            if (LIZIZ()) {
                if (this.d.dl1()) {
                    LJ().lC(0.0f, 0.0f, this.d.dl1(), 300L, getCurrentPosition());
                }
                LJIILL(0L, false, false, false);
            } else {
                if (this.d.dl1()) {
                    LJ().stop(false);
                }
                LJ().lC(100.0f, 0.0f, this.d.dl1(), 300L, getCurrentPosition());
            }
            c1664430tJ0LIZ.LIZJ();
            return;
        }
        if (LIZ()) {
            if (LJ().isPaused() && (this.v.LIZIZ().LJIJJ || !LJIIIIZZ())) {
                LJ().reset();
                LJ().lC(0.0f, 0.0f, false, 300L, getCurrentPosition());
            } else {
                if (getCurrentPosition() != 0) {
                    this.d.getClass();
                    jLIZLLL = LIZLLL() + LJFF();
                } else {
                    jLIZLLL = LIZLLL();
                }
                this.d.fl1(false);
                LJIILL(jLIZLLL, false, true, false);
            }
        } else {
            if (this.d.dl1()) {
                LJ().stop(false);
            }
            InterfaceC1662040tF9 interfaceC1662040tF9LJ = LJ();
            int currentPosition = getCurrentPosition();
            if (LIZJ()) {
                f = 0.0f;
            } else {
                f = 100.0f;
            }
            interfaceC1662040tF9LJ.lC(100.0f, f, this.d.dl1(), 300L, currentPosition);
        }
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public void seek(float f, boolean z) {
        C1660260tCH.LIZ(this, "seek").LIZLLL();
        LJ().seek(f, z);
    }

    @Override // com.bytedance.android.horizon.base.IPlayController
    public final void reset(int i, long j) {
        C1664430tJ0 c1664430tJ0LIZ = C1660260tCH.LIZ(this, "reset");
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "position", Integer.valueOf(i));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "current_position", Integer.valueOf(this.d.getCurrentPosition()));
        C1664430tJ0.LIZ(c1664430tJ0LIZ, "delay", Long.valueOf(j));
        c1664430tJ0LIZ.LJ(ChainLogScopeType.BEGIN);
        stopLoop();
        if (this.d.getCurrentPosition() != i && !this.v.LIZIZ().LJFF) {
            if (this.v.LIZIZ().LJIJI) {
                HorizonItemViewModel horizonItemViewModel = this.d;
                int currentPosition = (horizonItemViewModel.c - horizonItemViewModel.getCurrentPosition()) + i;
                IHorizonView iHorizonView = this.v.LJIIIZ;
                if (iHorizonView != null) {
                    iHorizonView.setCurrentPosition(currentPosition, false, j);
                }
            } else {
                IHorizonView iHorizonView2 = this.v.LJIIIZ;
                if (iHorizonView2 != null) {
                    iHorizonView2.setCurrentPosition(i, false, j);
                }
            }
        }
        LJ().h0(i);
        c1664430tJ0LIZ.LIZJ();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        LJ().onPageScrolled(i, f, i2);
    }

    public void LJIIJ(float f, long j, float f2) {
        LJ().lC(f, f2, false, j, getCurrentPosition());
        if (f == 100.0f) {
            if (!LJIILJJIL()) {
                if (this.g.checkTaskEnable()) {
                    InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
                    if (interfaceC1660960tDPLJIILIIL != null) {
                        interfaceC1660960tDPLJIILIIL.LIZLLL();
                    }
                    LJ().vi();
                    return;
                }
                return;
            }
            LJ().ky();
        }
    }

    public void LJIILL(long j, boolean z, boolean z2, boolean z3) {
        HorizonPagerAdapter.Holder currentViewHolder;
        if (LJI()) {
            this.i = this.d.Zk1();
            InterfaceC1660960tDP interfaceC1660960tDPLJIILIIL = LJIILIIL();
            if (interfaceC1660960tDPLJIILIIL != null) {
                IHorizonView iHorizonView = this.v.LJIIIZ;
                if (iHorizonView != null) {
                    currentViewHolder = iHorizonView.getCurrentViewHolder();
                } else {
                    currentViewHolder = null;
                }
                interfaceC1660960tDPLJIILIIL.LJIILL(currentViewHolder);
                return;
            }
            return;
        }
        LJ().vu(true, j, z, z2, z3, 0.0f);
    }
}
