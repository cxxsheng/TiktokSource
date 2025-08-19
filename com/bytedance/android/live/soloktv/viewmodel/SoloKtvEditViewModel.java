package com.bytedance.android.live.soloktv.viewmodel;

import X.AbstractC660220PoH;
import X.C0C07;
import X.C0PRB;
import X.C0PRD;
import X.C289910BHu;
import X.C307640Bux;
import X.C652520Pbr;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C656200Phn;
import X.C659790Pna;
import X.C659800Pnb;
import X.C659810Pnc;
import X.C659820Pnd;
import X.C659830Pne;
import X.C659840Pnf;
import X.C659850Png;
import X.C660040Pnz;
import X.C660050Po0;
import X.C660160PoB;
import X.C660170PoC;
import X.C660230PoI;
import X.C660240PoJ;
import X.C660280PoN;
import X.C660290PoO;
import X.C660300PoP;
import X.C660310PoQ;
import X.C660320PoR;
import X.C660540Pon;
import X.C660550Poo;
import X.C660700Pp3;
import X.C660770PpA;
import X.C668970Q5s;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.Surface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.ktv.common.model.bean.TuningEffectItem;
import com.bytedance.android.live.soloktv.floatwindow.SaveProgressFloatWindowManager;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiViewResourceV2;
import com.bytedance.android.live.soloktv.view.FakeViewRoot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.bytedance.ies.audiorecord.api.IAudioEffectService;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvEditViewModel extends ViewModel implements C0PRB {
    public SoloKtvTimelineManager b;
    public SoloKtvTimelineManager c;
    public Activity e;
    public C653900Pe5 g;
    public int h;
    public TuningEffectItem i;
    public List<TuningEffectItem> j;
    public String k;
    public SaveProgressFloatWindowManager n;
    public Function0<Unit> o;
    public final MutableLiveData<C660160PoB> a = new MutableLiveData<>();
    public final C0PRD d = new C0PRD();
    public final int f = 20;
    public float l = 1.0f;

    /* renamed from: m, reason: collision with root package name */
    public float f6204m = 1.0f;
    public final CompositeDisposable p = new CompositeDisposable();

    @Override // X.C0PRB
    public final void iz0() {
        C307640Bux.LIZIZ(this.a, AFLambdaS369S0000000_15.get$arr$(111));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.p.dispose();
    }

    @Override // X.C0PRB
    public final void Pt0() {
        C307640Bux.LIZIZ(this.a, AFLambdaS369S0000000_15.get$arr$(112));
        TuningEffectItem tuningEffectItemLIZJ = this.d.LIZJ();
        if (tuningEffectItemLIZJ != null) {
            C652520Pbr c652520Pbr = C652520Pbr.LIZ;
            String name = tuningEffectItemLIZJ.getName();
            c652520Pbr.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            this.d.LIZIZ(tuningEffectItemLIZJ, new SoloKtvEditViewModel$changeTuningEffect$1(this, tuningEffectItemLIZJ, false));
        }
    }

    @Override // X.C0PRB
    public final void Z70(List<TuningEffectItem> newEffectList) {
        Intrinsics.checkNotNullParameter(newEffectList, "newEffectList");
        Zk1(newEffectList);
        this.j = newEffectList;
        C307640Bux.LIZIZ(this.a, new ALambdaS899S0100000_15(newEffectList, (List<TuningEffectItem>) 377));
        TuningEffectItem tuningEffectItemLIZJ = this.d.LIZJ();
        if (tuningEffectItemLIZJ != null) {
            C652520Pbr c652520Pbr = C652520Pbr.LIZ;
            String name = tuningEffectItemLIZJ.getName();
            c652520Pbr.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            this.d.LIZIZ(tuningEffectItemLIZJ, new SoloKtvEditViewModel$changeTuningEffect$1(this, tuningEffectItemLIZJ, false));
        }
    }

    public final void Zk1(List<TuningEffectItem> list) {
        Object next;
        TuningEffectItem tuningEffectItem = this.i;
        if (tuningEffectItem != null && list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(tuningEffectItem, next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TuningEffectItem tuningEffectItem2 = (TuningEffectItem) next;
            if (tuningEffectItem2 != null) {
                tuningEffectItem2.setSelected(tuningEffectItem.isSelected());
            }
        }
    }

    @Override // X.C0PRB
    public final void uf0(List<TuningEffectItem> newEffectList) {
        TuningEffectItem tuningEffectItemLIZJ;
        Intrinsics.checkNotNullParameter(newEffectList, "newEffectList");
        Zk1(newEffectList);
        this.j = newEffectList;
        C307640Bux.LIZIZ(this.a, new ALambdaS899S0100000_15(newEffectList, (List<TuningEffectItem>) 376));
        if (newEffectList.size() > 1 && (tuningEffectItemLIZJ = this.d.LIZJ()) != null) {
            C652520Pbr c652520Pbr = C652520Pbr.LIZ;
            String name = tuningEffectItemLIZJ.getName();
            c652520Pbr.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            this.d.LIZIZ(tuningEffectItemLIZJ, new SoloKtvEditViewModel$changeTuningEffect$1(this, tuningEffectItemLIZJ, false));
        }
    }

    public final void Yk1(AbstractC660220PoH action) {
        IPlayer iPlayer;
        float fFloatValue;
        C653890Pe4 c653890Pe4LIZIZ;
        float fFloatValue2;
        C653890Pe4 c653890Pe4LIZIZ2;
        int iIntValue;
        String strLJIIJ;
        float fLJIIJJI;
        float fFloatValue3;
        float fLJ;
        float fFloatValue4;
        float fLJIIJJI2;
        IAudioEffectService iAudioEffectService;
        C653890Pe4 c653890Pe4LIZIZ3;
        C653890Pe4 c653890Pe4LIZIZ4;
        C653890Pe4 c653890Pe4LIZIZ5;
        C653890Pe4 c653890Pe4LIZIZ6;
        C653890Pe4 c653890Pe4LIZIZ7;
        C653890Pe4 c653890Pe4LIZIZ8;
        Intrinsics.checkNotNullParameter(action, "action");
        String strLJIIJ2 = null;
        if (action instanceof C660170PoC) {
            C660170PoC c660170PoC = (C660170PoC) action;
            Activity activity = c660170PoC.LIZ;
            C653900Pe5 c653900Pe5 = c660170PoC.LIZIZ;
            FakeViewRoot fakeViewRoot = c660170PoC.LIZJ;
            int i = c660170PoC.LIZLLL;
            C660770PpA c660770PpA = c660170PoC.LJ;
            this.e = activity;
            this.g = c653900Pe5;
            Integer numLIZ = C0C07.LJLI.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 0) {
                iIntValue = ((Number) C668970Q5s.LJJJ.getValue(null, C668970Q5s.LIZ[39])).intValue();
                if (iIntValue <= 0) {
                    iIntValue = 0;
                }
            } else {
                Intrinsics.checkNotNull(numLIZ);
                iIntValue = numLIZ.intValue();
            }
            this.h = iIntValue;
            C653900Pe5 c653900Pe52 = this.g;
            if (c653900Pe52 != null && (c653890Pe4LIZIZ8 = c653900Pe52.LIZIZ()) != null) {
                strLJIIJ = c653890Pe4LIZIZ8.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            this.k = strLJIIJ;
            C653900Pe5 c653900Pe53 = this.g;
            float fLJ2 = 0.5f;
            if (c653900Pe53 != null && (c653890Pe4LIZIZ7 = c653900Pe53.LIZIZ()) != null) {
                fLJIIJJI = c653890Pe4LIZIZ7.LJIIJJI();
            } else {
                fLJIIJJI = 0.5f;
            }
            int i2 = SoloKtvTimelineManager.LJJ;
            if (C668970Q5s.LJJJLL().getEnable() > 0) {
                fFloatValue3 = C668970Q5s.LJJJLL().getEditVoiceVolumeScale();
            } else {
                fFloatValue3 = ((Number) C668970Q5s.LJJII.getValue(null, C668970Q5s.LIZ[25])).floatValue();
            }
            this.f6204m = fLJIIJJI * fFloatValue3;
            C653900Pe5 c653900Pe54 = this.g;
            if (c653900Pe54 != null && (c653890Pe4LIZIZ6 = c653900Pe54.LIZIZ()) != null) {
                fLJ = c653890Pe4LIZIZ6.LJ();
            } else {
                fLJ = 0.5f;
            }
            if (C668970Q5s.LJJJLL().getEnable() > 0) {
                fFloatValue4 = C668970Q5s.LJJJLL().getEditBgmVolumeScale();
            } else {
                fFloatValue4 = ((Number) C668970Q5s.LJJII.getValue(null, C668970Q5s.LIZ[25])).floatValue();
            }
            this.l = fLJ * fFloatValue4;
            MutableLiveData<C660160PoB> mutableLiveData = this.a;
            C653900Pe5 c653900Pe55 = this.g;
            if (c653900Pe55 != null && (c653890Pe4LIZIZ5 = c653900Pe55.LIZIZ()) != null) {
                fLJIIJJI2 = c653890Pe4LIZIZ5.LJIIJJI();
            } else {
                fLJIIJJI2 = 0.5f;
            }
            int i3 = (int) (fLJIIJJI2 * 100.0f);
            C653900Pe5 c653900Pe56 = this.g;
            if (c653900Pe56 != null && (c653890Pe4LIZIZ4 = c653900Pe56.LIZIZ()) != null) {
                fLJ2 = c653890Pe4LIZIZ4.LJ();
            }
            mutableLiveData.setValue(new C660160PoB(i3, (int) (fLJ2 * 100.0f), this.h, 0.0f, 0L, IPlayer.PlayerStatus.PLAYING, true, null, null));
            SoloKtvTimelineManager soloKtvTimelineManager = new SoloKtvTimelineManager(c653900Pe5, fakeViewRoot, this.l, this.f6204m, this.k, -this.h, c660770PpA, i, 0, false, CameraPositionConfigMaxFrameSize.DEFAULT);
            this.b = soloKtvTimelineManager;
            C653900Pe5 c653900Pe57 = this.g;
            if (c653900Pe57 != null && (c653890Pe4LIZIZ3 = c653900Pe57.LIZIZ()) != null) {
                strLJIIJ2 = c653890Pe4LIZIZ3.LJIIJ();
            }
            if (!soloKtvTimelineManager.LJIL && (iAudioEffectService = soloKtvTimelineManager.LJIJI.LIZ.LIZ) != null) {
                iAudioEffectService.setTuningEffect(strLJIIJ2);
            }
            SoloKtvTimelineManager soloKtvTimelineManager2 = this.b;
            if (soloKtvTimelineManager2 != null) {
                soloKtvTimelineManager2.LJIIJJI = new IPlayer.PlayerListener() { // from class: com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel$init$1
                    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
                    public final void onStatusChanged(IPlayer.PlayerStatus playerStatus) {
                        C307640Bux.LIZIZ(this.LIZ.a, new ALambdaS899S0100000_15(playerStatus, 375));
                    }

                    @Override // com.ss.bytedance.ies.videoclip.api.player.IPlayer.PlayerListener
                    public final void onPositionChanged(final CMTime cMTime) {
                        SoloKtvTimelineManager soloKtvTimelineManager3 = this.LIZ.b;
                        if (soloKtvTimelineManager3 != null) {
                            long jLJI = soloKtvTimelineManager3.LJI();
                            if (jLJI > 0 && cMTime != null) {
                                final float timeSeconds = ((long) (cMTime.getTimeSeconds() * 1000.0f)) / jLJI;
                                C307640Bux.LIZIZ(this.LIZ.a, new Function1<C660160PoB, C660160PoB>() { // from class: com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel$init$1$onPositionChanged$1$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ C660160PoB invoke(C660160PoB c660160PoB) {
                                        C660160PoB setState = c660160PoB;
                                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                                        return C660160PoB.LIZ(setState, 0, 0, 0, timeSeconds, (long) (cMTime.getTimeSeconds() * 1000), null, null, null, 487);
                                    }
                                });
                            }
                        }
                    }
                };
            }
            this.p.add(this.d.LJI(this));
            Disposable disposableLJIIJ = this.d.LJIIJ(this);
            if (disposableLJIIJ != null) {
                this.p.add(disposableLJIIJ);
                return;
            }
            return;
        }
        if (action instanceof C660310PoQ) {
            int i4 = ((C660310PoQ) action).LIZ;
            C653900Pe5 c653900Pe58 = this.g;
            if (c653900Pe58 != null && (c653890Pe4LIZIZ2 = c653900Pe58.LIZIZ()) != null) {
                c653890Pe4LIZIZ2.LJJ(i4 / 100.0f);
            }
            float f = i4 / 100.0f;
            int i5 = SoloKtvTimelineManager.LJJ;
            if (C668970Q5s.LJJJLL().getEnable() > 0) {
                fFloatValue2 = C668970Q5s.LJJJLL().getEditVoiceVolumeScale();
            } else {
                fFloatValue2 = ((Number) C668970Q5s.LJJII.getValue(null, C668970Q5s.LIZ[25])).floatValue();
            }
            this.f6204m = f * fFloatValue2;
            C307640Bux.LIZIZ(this.a, new ALambdaS30S0001000_15(i4, 4));
            SoloKtvTimelineManager soloKtvTimelineManager3 = this.b;
            if (soloKtvTimelineManager3 == null) {
                return;
            }
            float f2 = this.f6204m;
            ITimeLine iTimeLine = soloKtvTimelineManager3.LJIIIIZZ;
            if (iTimeLine == null) {
                return;
            }
            iTimeLine.updateTrackVolume(SoloKtvTimelineManager.LJJIIJ, f2);
            return;
        }
        if (action instanceof C660300PoP) {
            int i6 = ((C660300PoP) action).LIZ;
            C653900Pe5 c653900Pe59 = this.g;
            if (c653900Pe59 != null && (c653890Pe4LIZIZ = c653900Pe59.LIZIZ()) != null) {
                c653890Pe4LIZIZ.LJIILLIIL(i6 / 100.0f);
            }
            float f3 = i6 / 100.0f;
            int i7 = SoloKtvTimelineManager.LJJ;
            if (C668970Q5s.LJJJLL().getEnable() > 0) {
                fFloatValue = C668970Q5s.LJJJLL().getEditBgmVolumeScale();
            } else {
                fFloatValue = ((Number) C668970Q5s.LJJII.getValue(null, C668970Q5s.LIZ[25])).floatValue();
            }
            this.l = f3 * fFloatValue;
            C307640Bux.LIZIZ(this.a, new ALambdaS30S0001000_15(i6, 2));
            SoloKtvTimelineManager soloKtvTimelineManager4 = this.b;
            if (soloKtvTimelineManager4 == null) {
                return;
            }
            float f4 = this.l;
            ITimeLine iTimeLine2 = soloKtvTimelineManager4.LJIIIIZZ;
            if (iTimeLine2 == null) {
                return;
            }
            iTimeLine2.updateTrackVolume(SoloKtvTimelineManager.LJJIII, f4);
            return;
        }
        if (action instanceof C659840Pnf) {
            int i8 = this.h + this.f;
            if (i8 > 300) {
                i8 = 300;
            }
            bl1(i8, true);
            return;
        }
        if (action instanceof C659850Png) {
            int i9 = this.h - this.f;
            if (i9 < -300) {
                i9 = -300;
            }
            bl1(i9, true);
            return;
        }
        if (action instanceof C660280PoN) {
            C660280PoN c660280PoN = (C660280PoN) action;
            bl1(c660280PoN.LIZ, c660280PoN.LIZIZ);
            return;
        }
        if (action instanceof C660240PoJ) {
            C660240PoJ c660240PoJ = (C660240PoJ) action;
            C653900Pe5 c653900Pe510 = c660240PoJ.LIZ;
            FakeViewRoot fakeViewRoot2 = c660240PoJ.LIZIZ;
            Bitmap bitmap = c660240PoJ.LIZJ;
            al1(c653900Pe510, fakeViewRoot2);
            SaveProgressFloatWindowManager saveProgressFloatWindowManager = this.n;
            if (saveProgressFloatWindowManager == null) {
                return;
            }
            saveProgressFloatWindowManager.LIZIZ(this.e, bitmap, C660550Poo.LIZ);
            return;
        }
        if (action instanceof C660230PoI) {
            C660230PoI c660230PoI = (C660230PoI) action;
            C653900Pe5 c653900Pe511 = c660230PoI.LIZ;
            FakeViewRoot fakeViewRoot3 = c660230PoI.LIZIZ;
            Bitmap bitmap2 = c660230PoI.LIZJ;
            al1(c653900Pe511, fakeViewRoot3);
            SaveProgressFloatWindowManager saveProgressFloatWindowManager2 = this.n;
            if (saveProgressFloatWindowManager2 == null) {
                return;
            }
            saveProgressFloatWindowManager2.LIZIZ(this.e, bitmap2, C660540Pon.LIZ);
            return;
        }
        if (action instanceof C660700Pp3) {
            action.getClass();
            al1(null, null);
            SaveProgressFloatWindowManager saveProgressFloatWindowManager3 = this.n;
            if (saveProgressFloatWindowManager3 == null) {
                return;
            }
            saveProgressFloatWindowManager3.LIZ(this.e);
            return;
        }
        if (action instanceof C659800Pnb) {
            C659800Pnb c659800Pnb = (C659800Pnb) action;
            Surface surface = c659800Pnb.LIZ;
            int i10 = c659800Pnb.LIZIZ;
            int i11 = c659800Pnb.LIZJ;
            SoloKtvTimelineManager soloKtvTimelineManager5 = this.b;
            if (soloKtvTimelineManager5 == null) {
                return;
            }
            soloKtvTimelineManager5.LIZIZ(surface, i10, i11);
            return;
        }
        if (action instanceof C659790Pna) {
            float f5 = ((C659790Pna) action).LIZ;
            SoloKtvTimelineManager soloKtvTimelineManager6 = this.b;
            if (soloKtvTimelineManager6 == null) {
                return;
            }
            soloKtvTimelineManager6.LJIIIIZZ(f5);
            return;
        }
        if (action instanceof C659830Pne) {
            SoloKtvTimelineManager soloKtvTimelineManager7 = this.b;
            if (soloKtvTimelineManager7 == null) {
                return;
            }
            soloKtvTimelineManager7.LJIIIZ();
            return;
        }
        if (action instanceof C660040Pnz) {
            SoloKtvTimelineManager soloKtvTimelineManager8 = this.b;
            if (soloKtvTimelineManager8 == null || (iPlayer = soloKtvTimelineManager8.LJIIIZ) == null) {
                return;
            }
            iPlayer.pause();
            return;
        }
        if (action instanceof C660050Po0) {
            SoloKtvTimelineManager soloKtvTimelineManager9 = this.b;
            if (soloKtvTimelineManager9 == null) {
                return;
            }
            soloKtvTimelineManager9.LJII();
            return;
        }
        if (action instanceof C659820Pnd) {
            SoloKtvTimelineManager soloKtvTimelineManager10 = this.b;
            if (soloKtvTimelineManager10 == null) {
                return;
            }
            MidiViewResourceV2 midiViewResourceV2 = soloKtvTimelineManager10.LJIIJ;
            if (midiViewResourceV2 != null) {
                midiViewResourceV2.LIZJ();
            }
            IPlayer iPlayer2 = soloKtvTimelineManager10.LJIIIZ;
            if (iPlayer2 == null) {
                return;
            }
            iPlayer2.stop();
            return;
        }
        if (action instanceof C659810Pnc) {
            SoloKtvTimelineManager soloKtvTimelineManager11 = this.b;
            if (soloKtvTimelineManager11 == null) {
                return;
            }
            soloKtvTimelineManager11.LJIL = true;
            ITimeLine iTimeLine3 = soloKtvTimelineManager11.LJIIIIZZ;
            if (iTimeLine3 == null) {
                return;
            }
            iTimeLine3.release();
            return;
        }
        if (action instanceof C660320PoR) {
            TuningEffectItem tuningEffectItem = ((C660320PoR) action).LIZ;
            C652520Pbr c652520Pbr = C652520Pbr.LIZ;
            String name = tuningEffectItem.getName();
            c652520Pbr.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            this.d.LIZIZ(tuningEffectItem, new SoloKtvEditViewModel$changeTuningEffect$1(this, tuningEffectItem, true));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void al1(C653900Pe5 c653900Pe5, FakeViewRoot fakeViewRoot) {
        C660770PpA c660770PpALJIIIIZZ;
        C653890Pe4 c653890Pe4LIZIZ;
        float f = this.l;
        float f2 = this.f6204m;
        int i = -this.h;
        String str = this.k;
        if (c653900Pe5 != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
            c660770PpALJIIIIZZ = c653890Pe4LIZIZ.LJIIIIZZ();
        } else {
            c660770PpALJIIIIZZ = null;
        }
        this.c = new SoloKtvTimelineManager(c653900Pe5, fakeViewRoot, f, f2, str, i, c660770PpALJIIIIZZ, 0, SoloKtvTimelineManager.LJJIZ, false, 640);
        C660290PoO c660290PoO = SaveProgressFloatWindowManager.LJIIJ;
        SaveProgressFloatWindowManager saveProgressFloatWindowManagerLIZ = C656200Phn.LIZ();
        saveProgressFloatWindowManagerLIZ.LJ = this.c;
        saveProgressFloatWindowManagerLIZ.LIZLLL(this.e);
        this.n = saveProgressFloatWindowManagerLIZ;
    }

    public final void bl1(int i, boolean z) {
        C307640Bux.LIZIZ(this.a, new ALambdaS30S0001000_15(i, 3));
        if (z) {
            PluginProperty<Integer> pluginProperty = C0C07.LJLI;
            Integer numValueOf = Integer.valueOf(i);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, numValueOf);
            this.h = i;
            SoloKtvTimelineManager soloKtvTimelineManager = this.b;
            if (soloKtvTimelineManager != null) {
                long j = -i;
                ITimeLine iTimeLine = soloKtvTimelineManager.LJIIIIZZ;
                if (iTimeLine != null) {
                    iTimeLine.updateTrackAlign(SoloKtvTimelineManager.LJJIIJ, j, soloKtvTimelineManager.LJIIZILJ);
                }
            }
            Function0<Unit> function0 = this.o;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
