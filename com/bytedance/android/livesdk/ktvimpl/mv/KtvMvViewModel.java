package com.bytedance.android.livesdk.ktvimpl.mv;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0PV8;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWB;
import X.C0PWC;
import X.C0PWE;
import X.C0PX6;
import X.C0PX7;
import X.C264810AJg;
import X.C268820AYr;
import X.C268840AYt;
import X.C268860AYv;
import X.C442650HHg;
import X.C650160PVj;
import X.C650240PVr;
import X.C652010Pb2;
import X.C657660Pk9;
import X.C909610ZfY;
import X.InterfaceC657690PkC;
import X.InterfaceC658790Ply;
import android.content.Context;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.message.KtvStreamSingSyncData;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMvViewModel extends AbsKWidgetViewModel implements InterfaceC658790Ply, C0PX7 {
    public InterfaceC657690PkC d;
    public KtvStreamSingSyncData e;
    public IMultiScenePreviewStatistics f;
    public boolean g;
    public C0PX6 h;
    public final NextLiveData<Integer> i;
    public final NextLiveData<Boolean> j;
    public final NextLiveData<Integer> k;
    public Function1<? super String, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final KtvMvPlayer f6779m;
    public final KtvMvModel n;
    public final MvPlayController o;
    public String p;
    public boolean q;
    public C0PVZ r;

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel
    public final void Yk1() {
    }

    @Override // X.InterfaceC658790Ply
    public void ZA0() {
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.o.LIZJ();
        MvPlayController mvPlayController = this.o;
        mvPlayController.LIZ.release();
        mvPlayController.LJI = 0;
        mvPlayController.LJFF();
        this.n.LJ();
        this.g = true;
    }

    @Override // X.InterfaceC658790Ply
    public final void p20() {
        this.q = false;
        boolean zAreEqual = Intrinsics.areEqual(this.f6779m.LJIILL(), this.n.g);
        if (!Intrinsics.areEqual(Boolean.valueOf(zAreEqual), this.j.getValue())) {
            this.j.setValue(Boolean.valueOf(zAreEqual));
        }
    }

    @Override // X.C0PX7
    public final void mT0(Function0<Unit> clearListener) {
        Intrinsics.checkNotNullParameter(clearListener, "clearListener");
    }

    @Override // X.C0PX7
    public final void ad(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.n.ad(result);
        boolean z = result.LIZIZ instanceof C0PV8;
    }

    @Override // X.C0PX7
    public final void Ir(List<MusicPanel> list) {
        this.n.Ir(list);
        List<MusicPanel> listLIZLLL = this.d.LIZLLL();
        if (listLIZLLL != null && listLIZLLL.isEmpty()) {
            C0PVZ c0pvz = this.r;
            if (((c0pvz instanceof C650160PVj) || (c0pvz instanceof C0PWC)) && this.e == null) {
                this.o.LIZLLL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PX7
    public final void mJ(KtvStreamSingSyncData syncData) {
        String str;
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        this.e = syncData;
        MvPlayController mvPlayController = this.o;
        mvPlayController.getClass();
        C264810AJg c264810AJg = syncData.videoInfo;
        String str2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (c264810AJg != null && (str = c264810AJg.b) != null) {
            MvPlayController.LJ(mvPlayController, new C268840AYt(new C268820AYr(-1L, objArr3 == true ? 1 : 0, "", objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 24), str, c264810AJg.c, c264810AJg.e, c264810AJg.d), false, null, 3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playPreviewMv, vid: ");
        if (c264810AJg != null) {
            str2 = c264810AJg.b;
        }
        sb.append(str2);
        C652010Pb2.LJI(StringBuilderCache.release(sb));
    }

    public KtvMvViewModel(InterfaceC657690PkC mvRunContext) {
        Intrinsics.checkNotNullParameter(mvRunContext, "mvRunContext");
        this.d = mvRunContext;
        new LinkedHashMap();
        this.i = new NextLiveData<>();
        this.j = new NextLiveData<>();
        this.k = new NextLiveData<>();
        Context applicationContext = this.c.get();
        applicationContext = applicationContext == null ? C442650HHg.LIZ().getApplicationContext() : applicationContext;
        Intrinsics.checkNotNull(applicationContext);
        KtvMvPlayer ktvMvPlayer = new KtvMvPlayer(applicationContext, null);
        this.f6779m = ktvMvPlayer;
        KtvMvModel ktvMvModel = new KtvMvModel(Long.valueOf(this.d.getRoomId()), this.d.getDataCenter());
        this.n = ktvMvModel;
        MvPlayController mvPlayController = new MvPlayController(ktvMvPlayer, ktvMvModel, new C657660Pk9(this.d.LIZJ()), 0, new ALambdaS846S0100000_15(this, 482));
        this.o = mvPlayController;
        ktvMvModel.f.add(new C268860AYv(null, new ALambdaS899S0100000_15(this, 637)));
        mvPlayController.LJIIIIZZ = new ALambdaS899S0100000_15(this, 638);
        mvPlayController.LJIIIZ = new ALambdaS899S0100000_15(this, 639);
        mvPlayController.LJIIL = new ALambdaS1002S0100000_15(this, 13);
        mvPlayController.LJIIJJI = new Function5<String, Long, String, String, Integer, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.KtvMvViewModel.5
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(String str, Long l, String str2, String str3, Integer num) {
                String str4;
                C0PW9 c0pw9;
                MusicPanel musicPanel;
                KtvMusic music;
                String str5 = str;
                Long l2 = l;
                String str6 = str2;
                String str7 = str3;
                Integer num2 = num;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play controller error,currentMusic:");
                sb.append(l2);
                sb.append("--");
                sb.append(str7);
                C652010Pb2.LJ(StringBuilderCache.release(sb));
                KtvMvViewModel.this.getClass();
                InterfaceC657690PkC interfaceC657690PkC = KtvMvViewModel.this.d;
                if (str5 == null) {
                    str4 = "";
                } else {
                    str4 = str5;
                }
                C0PX6 c0px6 = new C0PX6(str4);
                c0px6.LIZIZ = 2;
                c0px6.LJ = str7;
                c0px6.LJFF = num2;
                interfaceC657690PkC.onReportEvent(c0px6);
                if (Intrinsics.areEqual(str5, KtvMvViewModel.this.n.g)) {
                    KtvMvViewModel.this.i.postValue(0);
                } else {
                    C0PVZ c0pvz = KtvMvViewModel.this.r;
                    if ((c0pvz instanceof C0PW9) && (c0pw9 = (C0PW9) c0pvz) != null && (musicPanel = c0pw9.LIZIZ) != null && (music = musicPanel.getMusic()) != null) {
                        KtvMvViewModel ktvMvViewModel = KtvMvViewModel.this;
                        long jLJIILIIL = music.LJIILIIL();
                        if (l2 != null && jLJIILIIL == l2.longValue() && Intrinsics.areEqual(str6, music.LJJIFFI())) {
                            ktvMvViewModel.o.LIZLLL();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("play controller error,currentMusic:");
                        sb2.append(music);
                        sb2.append("--");
                        sb2.append(str7);
                        C652010Pb2.LJ(StringBuilderCache.release(sb2));
                    }
                }
                return Unit.INSTANCE;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PX7
    public final void Hb1(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> transition) {
        long j;
        String strLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(transition, "transition");
        this.r = (C0PVZ) transition.LIZJ;
        KtvRoomLyricsStateMachineConfig.LIZ.getClass();
        if (!Intrinsics.areEqual(transition.LIZ.getClass(), transition.LIZJ.getClass())) {
            C0PVZ c0pvz = (C0PVZ) transition.LIZJ;
            STATE state = transition.LIZ;
            Integer numValueOf = null;
            if (c0pvz instanceof C0PW9) {
                KtvMusic music = ((C0PW9) c0pvz).LIZIZ.getMusic();
                if ((c0pvz instanceof C0PWE) || (c0pvz instanceof C0PWA)) {
                    if (state instanceof C0PWB) {
                        MvPlayController mvPlayController = this.o;
                        if (mvPlayController.LJFF) {
                            mvPlayController.LIZ.LJIJI();
                            mvPlayController.LJI = 1;
                        }
                    }
                    if (this.d.currentUserIsSinger()) {
                        MvPlayController mvPlayController2 = this.o;
                        mvPlayController2.getClass();
                        Intrinsics.checkNotNullParameter(music, "music");
                        C268820AYr c268820AYr = new C268820AYr(music, mvPlayController2.LIZLLL);
                        if (c268820AYr.LJ == null) {
                            c268820AYr.LJ = mvPlayController2.LIZLLL;
                        }
                        mvPlayController2.LIZIZ.LIZJ(c268820AYr, new ALambdaS1002S0100000_15(mvPlayController2, 16));
                    } else {
                        if (c0pvz instanceof C0PWA) {
                            j = ((C0PWA) c0pvz).LIZLLL.LIZ;
                        } else {
                            j = 0;
                        }
                        MvPlayController mvPlayController3 = this.o;
                        C0PV8 c0pv8LIZJ = c0pvz.LIZJ();
                        if (c0pv8LIZJ != null) {
                            strLJJIIJZLJL = c0pv8LIZJ.LJJIIJZLJL();
                        } else {
                            strLJJIIJZLJL = null;
                        }
                        mvPlayController3.getClass();
                        Intrinsics.checkNotNullParameter(music, "music");
                        C268820AYr c268820AYr2 = new C268820AYr(music, null);
                        KtvMvModel ktvMvModel = mvPlayController3.LIZIZ;
                        ALambdaS43S0100100_15 aLambdaS43S0100100_15 = new ALambdaS43S0100100_15(j, mvPlayController3, 22);
                        ktvMvModel.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getMvInfoByVid songParam: ");
                        sb.append(c268820AYr2);
                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                        C268840AYt c268840AYtLIZIZ = ktvMvModel.LIZIZ(c268820AYr2);
                        if (c268840AYtLIZIZ != null && (Intrinsics.areEqual(strLJJIIJZLJL, c268840AYtLIZIZ.LIZ) || strLJJIIJZLJL == null)) {
                            aLambdaS43S0100100_15.invoke(c268840AYtLIZIZ);
                        } else {
                            ktvMvModel.f.add(new C268860AYv(c268820AYr2, new ALambdaS478S0200000_5(c268820AYr2, (C268820AYr) aLambdaS43S0100100_15, (Function1<? super C268840AYt, Unit>) 40)));
                        }
                    }
                }
                this.e = null;
            }
            if (c0pvz instanceof C0PWB) {
                this.o.LIZJ();
            }
            if (c0pvz instanceof C650160PVj) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("in idle state, size:");
                List<MusicPanel> listLIZLLL = this.d.LIZLLL();
                if (listLIZLLL != null) {
                    numValueOf = Integer.valueOf(listLIZLLL.size());
                }
                sb2.append(numValueOf);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
                if ((this.d.LIZLLL() != null && (!r0.isEmpty())) || this.e != null) {
                    return;
                }
                this.o.LIZLLL();
            }
        }
    }

    @Override // X.InterfaceC658790Ply
    public final void s91(int i, int i2) {
        this.q = true;
        this.j.setValue(Boolean.FALSE);
    }
}
