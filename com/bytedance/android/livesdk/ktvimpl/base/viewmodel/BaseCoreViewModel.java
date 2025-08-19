package com.bytedance.android.livesdk.ktvimpl.base.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.AnonymousClass0775;
import X.C0PRG;
import X.C0PS0;
import X.C0PV5;
import X.C0PV7;
import X.C0PV8;
import X.C0PV9;
import X.C0PVD;
import X.C0PVV;
import X.C0PVX;
import X.C0PVZ;
import X.C0PW2;
import X.C0PW9;
import X.C0PWA;
import X.C0PWB;
import X.C0PWP;
import X.C0PXP;
import X.C0PY2;
import X.C0PYK;
import X.C12M5;
import X.C1637570sbg;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C269910AbC;
import X.C269920AbD;
import X.C307620Buv;
import X.C315840CJn;
import X.C365301Ng;
import X.C648360POl;
import X.C648950PQs;
import X.C649690PTo;
import X.C650070PVa;
import X.C650080PVb;
import X.C650120PVf;
import X.C650140PVh;
import X.C650150PVi;
import X.C650180PVl;
import X.C650240PVr;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C909620ZfZ;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC650100PVd;
import X.InterfaceC650200PVn;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS149S0100000_9;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.UpdateSingerStateResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS0S0001200_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class BaseCoreViewModel extends ViewModel implements C0PVX, C0PXP, InterfaceC649360PSh {
    public final InterfaceC649050PRc a;
    public final C0PV5 b;
    public final KtvContext c;
    public InterfaceC650200PVn d;
    public final String e;
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> f;
    public StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> g;
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<InterfaceC650100PVd>> h;
    public C0PVV i;
    public AbstractC650250PVs j;
    public final C650080PVb k;
    public final C0PY2 l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6708m;
    public final AnonymousClass0775 n;
    public Function2<? super String, ? super MusicPanel, Unit> o;
    public KtvRoomAnchorController p;
    public final CopyOnWriteArrayList<C0PVD> q;
    public C650240PVr r;
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    public C909620ZfZ f6709t;
    public C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> u;
    public Boolean v;

    @Override // X.InterfaceC649360PSh
    public final void clearData() {
        onCleared();
    }

    @Override // X.InterfaceC649360PSh
    public final boolean T01() {
        return getCurState() instanceof C0PWA;
    }

    public final C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> Zk1() {
        return this.f.getValue();
    }

    @Override // X.InterfaceC649360PSh
    public final C0PVZ getCurState() {
        return this.g.LIZIZ();
    }

    @Override // X.InterfaceC649360PSh
    public final C0PVZ getState() {
        return this.g.LIZIZ();
    }

    @Override // X.InterfaceC649360PSh
    public final boolean isPaused() {
        return this.g.LIZIZ() instanceof C0PWB;
    }

    @Override // X.InterfaceC649360PSh
    public final long Vm() {
        Long value = this.l.LJFF.getValue();
        if (value != null) {
            return value.longValue();
        }
        return 0L;
    }

    public C0PV7 al1() {
        return new C0PV7(this.c, this, this.b, new ALambdaS952S0100000_15(this, 32));
    }

    public final KtvMusic Yk1() {
        MusicPanel musicPanel;
        KtvMusic music;
        C0PVV c0pvv = this.i;
        if (c0pvv == null || (musicPanel = c0pvv.LIZ) == null || (music = musicPanel.getMusic()) == null) {
            MusicPanel musicPanelLIZIZ = this.g.LIZIZ().LIZIZ();
            if (musicPanelLIZIZ != null) {
                return musicPanelLIZIZ.getMusic();
            }
            return null;
        }
        return music;
    }

    public KtvRoomAnchorController dl1() {
        C650120PVf c650120PVfLIZ = null;
        if (!this.b.getRoomEntity().isAnchor()) {
            return null;
        }
        KtvRoomAnchorController ktvRoomAnchorController = new KtvRoomAnchorController(this.a, this.b, this.g, new BaseCoreViewModel$initAnchorController$anchorController$1(this));
        StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine = this.g;
        Intrinsics.checkNotNullParameter(stateMachine, "<set-?>");
        ktvRoomAnchorController.LIZJ = stateMachine;
        InterfaceC639450Ovs interfaceC639450OvsLJII = this.a.LJII();
        if (interfaceC639450OvsLJII != null) {
            AnonymousClass0775 anonymousClass0775 = this.n;
            if (anonymousClass0775 != null) {
                KtvContext.L1.getClass();
                if (C0PWP.LJIIIZ()) {
                    c650120PVfLIZ = C650140PVh.LIZIZ(anonymousClass0775);
                } else {
                    c650120PVfLIZ = C650140PVh.LIZ(anonymousClass0775);
                }
            }
            ktvRoomAnchorController.LJ = new C650070PVa(interfaceC639450OvsLJII, c650120PVfLIZ);
        }
        return ktvRoomAnchorController;
    }

    public void kl1() {
        Object obj;
        C650240PVr c650240PVr;
        DataCenter dataCenter = this.b.getDataCenter();
        if (dataCenter != null) {
            obj = dataCenter.get("audio_ktv_sei_parse_result_data", (String) null);
        } else {
            obj = null;
        }
        if ((obj instanceof C650240PVr) && (c650240PVr = (C650240PVr) obj) != null) {
            C0PV9 c0pv9 = C0PV9.LIZ;
            AbstractC650230PVq abstractC650230PVq = c650240PVr.LIZIZ;
            c0pv9.getClass();
            C0PV9.LJIIJ(abstractC650230PVq);
            ad(c650240PVr);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("useSeiDataOfFeedForwardLoadLyric ;; result == ");
            sb.append(c650240PVr);
            ALogger.i("alog_ktv_smooth_enter_room", StringBuilderCache.release(sb));
            DataCenter dataCenter2 = this.b.getDataCenter();
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("audio_ktv_sei_parse_result_data", null);
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        AbstractC650230PVq abstractC650230PVq;
        Long lValueOf;
        C0PV8 c0pv8;
        this.o = null;
        RxBus rxBusLIZJ = RxBus.LIZJ();
        C650240PVr c650240PVr = this.r;
        if (c650240PVr != null) {
            abstractC650230PVq = c650240PVr.LIZIZ;
        } else {
            abstractC650230PVq = null;
        }
        if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null) {
            lValueOf = Long.valueOf(c0pv8.LJIIIZ());
        } else {
            lValueOf = null;
        }
        rxBusLIZJ.LIZ(new C365301Ng(lValueOf, "KtvCoreViewModel", this.r));
        C0PY2 c0py2 = this.l;
        c0py2.LJIIIIZZ.dispose();
        C0PY2.LIZ(c0py2);
        c0py2.LJIILLIIL.clear();
        Iterator<C0PVD> it = this.q.iterator();
        while (it.hasNext()) {
            it.next().LJIIIIZZ();
        }
        this.q.clear();
        this.f6708m.clear();
        this.c.Cl1().getValue().LJI(this);
        RxBus.LIZJ().LIZ(new C315840CJn(null, "KtvCoreViewModel"));
    }

    public static C0PS0 bl1(BaseCoreViewModel baseCoreViewModel) {
        boolean zGl1 = baseCoreViewModel.c.Gl1();
        baseCoreViewModel.getClass();
        if (zGl1) {
            int i = C648950PQs.g;
            return C269920AbD.LIZ();
        }
        int i2 = C648360POl.g;
        return C269790Ab0.LIZ();
    }

    @Override // X.InterfaceC649360PSh
    public final void M61(C649690PTo coreListener) {
        Intrinsics.checkNotNullParameter(coreListener, "coreListener");
        for (CopyOnWriteArrayList<InterfaceC650100PVd> copyOnWriteArrayList : this.h.values()) {
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(coreListener)) {
                copyOnWriteArrayList.remove(coreListener);
            }
        }
    }

    public final void fl1(C0PVV c0pvv) {
        this.i = c0pvv;
        CopyOnWriteArrayList<InterfaceC650100PVd> copyOnWriteArrayList = this.h.get("core_data_model");
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<InterfaceC650100PVd> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZLLL(getCurState(), c0pvv);
        }
    }

    public final void gl1(long j) {
        CopyOnWriteArrayList<InterfaceC650100PVd> copyOnWriteArrayList = this.h.get("sing_progress");
        if (copyOnWriteArrayList == null) {
            return;
        }
        Iterator<InterfaceC650100PVd> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC650100PVd next = it.next();
            if (next.LIZJ()) {
                next.LJ(j);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void il1(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        Intrinsics.checkNotNullParameter(valid, "valid");
        STATE state = valid.LIZJ;
        if (state instanceof C0PWA) {
            Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
            if (!((C0PW9) state).LIZIZ.getMusic().LJJIJL(this.s)) {
                C307620Buv.f.getClass();
                if (!C269530Aaa.LIZLLL() || !C269530Aaa.LJ()) {
                    return;
                }
            }
            STATE state2 = valid.LIZJ;
            Intrinsics.checkNotNull(state2, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
            gl1(((C0PWA) state2).LIZLLL.LIZ);
        }
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        C0PV8 c0pv8;
        Intrinsics.checkNotNullParameter(result, "result");
        if (((Boolean) C668970Q5s.Z1.getValue(null, C668970Q5s.LIZ[388])).booleanValue()) {
            AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
            if ((abstractC650230PVq instanceof C0PV8) && (c0pv8 = (C0PV8) abstractC650230PVq) != null && Intrinsics.areEqual(c0pv8.LJJII(), this.e)) {
                return false;
            }
        }
        return this.d.LIZ(result);
    }

    public final void hl1(C0PV8 sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (sei.LJJI() > 1.0E-6d) {
            if (sei.LIZLLL() == 0 || sei.LIZLLL() == 3) {
                C0PVZ c0pvzLIZIZ = this.g.LIZIZ();
                if (c0pvzLIZIZ instanceof C0PWB) {
                    InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl1 = this.c.ql1();
                    C0PWB c0pwb = (C0PWB) c0pvzLIZIZ;
                    final KtvMusic music = c0pwb.LIZIZ.getMusic();
                    KtvMusic.Companion companion = KtvMusic.I;
                    KtvMusic music2 = c0pwb.LIZIZ.getMusic();
                    companion.getClass();
                    final long jLIZIZ = (KtvMusic.Companion.LIZIZ(music2) * 1000) - companion.getRealProgress(c0pwb.LIZIZ.getMusic(), c0pwb.LIZJ.LIZ);
                    interfaceC1162204ZtQl1.setValue(new C0PW2(music, jLIZIZ) { // from class: X.0PVe
                        public final KtvMusic LIZ;
                        public final long LIZIZ;

                        public final Object[] LIZJ() {
                            return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C650110PVe) {
                                return CheckNpe.checkEqual(((C650110PVe) obj).LIZJ(), LIZJ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZJ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("KtvRoomInfo$Paused:%s,%s", LIZJ());
                        }

                        @Override // X.C0PW2
                        public final KtvMusic LIZIZ() {
                            return this.LIZ;
                        }

                        @Override // X.C0PW2
                        public final Long LIZ() {
                            return Long.valueOf(this.LIZIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(music, "music");
                            this.LIZ = music;
                            this.LIZIZ = jLIZIZ;
                        }
                    });
                    return;
                }
                if (!(c0pvzLIZIZ instanceof C0PWA)) {
                    return;
                }
                InterfaceC1162204Zt<C0PW2> interfaceC1162204ZtQl12 = this.c.ql1();
                C0PWA c0pwa = (C0PWA) c0pvzLIZIZ;
                KtvMusic music3 = c0pwa.LIZIZ.getMusic();
                KtvMusic.Companion companion2 = KtvMusic.I;
                KtvMusic music4 = c0pwa.LIZIZ.getMusic();
                companion2.getClass();
                interfaceC1162204ZtQl12.setValue(new C650150PVi(music3, (KtvMusic.Companion.LIZIZ(music4) * 1000) - companion2.getRealProgress(c0pwa.LIZIZ.getMusic(), c0pwa.LIZLLL.LIZ)));
            }
        }
    }

    public void ad(C650240PVr result) {
        String strLJIILL;
        String strLJII;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("core onSeiResult");
        sb.append(", invoke class :");
        sb.append(BaseCoreViewModel.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        if (abstractC650230PVq instanceof C0PV8) {
            C0PV8 model = (C0PV8) abstractC650230PVq;
            this.l.LIZLLL(model);
            C650080PVb c650080PVb = this.k;
            c650080PVb.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            C269910AbC c269910AbCLJIL = model.LJIL();
            if (c269910AbCLJIL != null && (strLJII = c269910AbCLJIL.LJII()) != null) {
                long jLJIIIZ = model.LJIIIZ();
                if (Intrinsics.areEqual(c650080PVb.LIZ, strLJII) && jLJIIIZ > 0) {
                    Long l = c650080PVb.LIZIZ;
                    if (l == null || l.longValue() != jLJIIIZ) {
                        C0PRG.LJJJJIZL(C0PRG.LIZIZ, jLJIIIZ, "be_singer");
                        c650080PVb.LIZIZ = Long.valueOf(jLJIIIZ);
                    }
                } else {
                    c650080PVb.LIZIZ = 0L;
                }
            }
            if (model.LJJIJ() && model.LIZLLL() != 1) {
                if (!Lists.isEmpty(model.LJIIJJI())) {
                    this.r = result;
                } else if (Lists.isEmpty(model.LJIIJJI()) && ((strLJIILL = model.LJIILL()) == null || strLJIILL.length() == 0)) {
                    this.r = null;
                }
                Iterator<C0PVD> it = this.q.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    C0PVD next = it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLyricsSeiModel:");
                    sb2.append(abstractC650230PVq);
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append(", invoke class :");
                    sb3.append(BaseCoreViewModel.class.getSimpleName());
                    ALogger.i("logKtvMainPath", StringBuilderCache.release(sb3));
                    next.LJI(model, new JSONObject(result.LIZ));
                }
            }
            if (model.LIZLLL() == 1) {
                Iterator<C0PVD> it2 = this.q.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    C0PVD next2 = it2.next();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onKtvRoomSeiModel");
                    sb4.append(", invoke class :");
                    sb4.append(BaseCoreViewModel.class.getSimpleName());
                    ALogger.i("logKtvMainPath", StringBuilderCache.release(sb4));
                    next2.LJFF(model);
                }
            }
            hl1(model);
        }
    }

    public final void cl1(boolean z) {
        String strLJIJJ;
        StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachineLIZ;
        KtvRoomAnchorController ktvRoomAnchorController;
        KtvMusic music;
        KtvMusic music2;
        if (KtvSettingHelper.LJIJ() && Intrinsics.areEqual(this.v, Boolean.valueOf(z))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCurrentUserSingerRoleChange ;; is same state ;; isSinger == ");
            sb.append(z);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(BaseCoreViewModel.class.getSimpleName());
            ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
            return;
        }
        this.v = Boolean.valueOf(z);
        C0PVZ c0pvzLIZIZ = this.g.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("preState tag: ");
        sb3.append(c0pvzLIZIZ.LIZ);
        sb3.append("  music: ");
        MusicPanel musicPanelLIZIZ = c0pvzLIZIZ.LIZIZ();
        String strLJIJJ2 = null;
        if (musicPanelLIZIZ != null && (music2 = musicPanelLIZIZ.getMusic()) != null) {
            strLJIJJ = music2.LJIJJ();
        } else {
            strLJIJJ = null;
        }
        sb3.append(strLJIJJ);
        sb3.append(" stateMachineFinishCB: ");
        sb3.append(this.o);
        String strRelease2 = StringBuilderCache.release(sb3);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append(", invoke class :");
        sb4.append(BaseCoreViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("isSinger：");
        sb5.append(z);
        sb5.append(",preState tag: ");
        sb5.append(c0pvzLIZIZ.LIZ);
        sb5.append("  music: ");
        MusicPanel musicPanelLIZIZ2 = c0pvzLIZIZ.LIZIZ();
        if (musicPanelLIZIZ2 != null && (music = musicPanelLIZIZ2.getMusic()) != null) {
            strLJIJJ2 = music.LJIJJ();
        }
        sb5.append(strLJIJJ2);
        sb5.append(" stateMachineFinishCB: ");
        sb5.append(this.o);
        String strRelease3 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease3);
        sb6.append(", invoke class :");
        sb6.append(BaseCoreViewModel.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb6));
        Function2<? super String, ? super MusicPanel, Unit> function2 = this.o;
        if (function2 != null) {
            function2.invoke(c0pvzLIZIZ.LIZ, c0pvzLIZIZ.LIZIZ());
        }
        if (z) {
            KtvRoomLyricsStateMachineConfig ktvRoomLyricsStateMachineConfig = KtvRoomLyricsStateMachineConfig.LIZ;
            BaseCoreViewModel$handleCurrentUserSingerRoleChange$1 baseCoreViewModel$handleCurrentUserSingerRoleChange$1 = new BaseCoreViewModel$handleCurrentUserSingerRoleChange$1(this);
            BaseCoreViewModel$handleCurrentUserSingerRoleChange$2 baseCoreViewModel$handleCurrentUserSingerRoleChange$2 = new BaseCoreViewModel$handleCurrentUserSingerRoleChange$2(this);
            ktvRoomLyricsStateMachineConfig.getClass();
            stateMachineLIZ = KtvRoomLyricsStateMachineConfig.LIZIZ(c0pvzLIZIZ, baseCoreViewModel$handleCurrentUserSingerRoleChange$1, baseCoreViewModel$handleCurrentUserSingerRoleChange$2);
        } else {
            KtvRoomLyricsStateMachineConfig ktvRoomLyricsStateMachineConfig2 = KtvRoomLyricsStateMachineConfig.LIZ;
            BaseCoreViewModel$handleCurrentUserSingerRoleChange$3 baseCoreViewModel$handleCurrentUserSingerRoleChange$3 = new BaseCoreViewModel$handleCurrentUserSingerRoleChange$3(this);
            BaseCoreViewModel$handleCurrentUserSingerRoleChange$4 baseCoreViewModel$handleCurrentUserSingerRoleChange$4 = new BaseCoreViewModel$handleCurrentUserSingerRoleChange$4(this);
            ktvRoomLyricsStateMachineConfig2.getClass();
            stateMachineLIZ = KtvRoomLyricsStateMachineConfig.LIZ(baseCoreViewModel$handleCurrentUserSingerRoleChange$3, baseCoreViewModel$handleCurrentUserSingerRoleChange$4);
        }
        this.g = stateMachineLIZ;
        Iterator<C0PVD> it = this.q.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C0PVD next = it.next();
            if (!(next instanceof KtvRoomAnchorController)) {
                next.LJIIIIZZ();
            }
        }
        this.q.clear();
        this.g.transition(C650180PVl.LIZJ, null);
        if (!z) {
            this.q.add(al1());
        }
        if (this.b.getRoomEntity().isAnchor() && (ktvRoomAnchorController = this.p) != null) {
            this.q.add(ktvRoomAnchorController);
            StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine = this.g;
            Intrinsics.checkNotNullParameter(stateMachine, "<set-?>");
            ktvRoomAnchorController.LIZJ = stateMachine;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void el1(X.AbstractC909630Zfa<? extends X.C0PVZ, ? extends X.AbstractC650090PVc, ? extends X.AbstractC650250PVs> r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 945
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel.el1(X.0Zfa):void");
    }

    @Override // X.InterfaceC649360PSh
    public final void Ip0(LifecycleOwner lifecycleOwner, Function1<? super C0PYK, Unit> handler) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(handler, "handler");
        C0PY2 c0py2 = this.l;
        c0py2.getClass();
        c0py2.LJI.observe(lifecycleOwner, new AObjectS149S0100000_9(handler, 0));
    }

    @Override // X.InterfaceC649360PSh
    public final void tl(LifecycleOwner lifecycleOwner, final Function1<? super Long, Unit> handler) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(handler, "handler");
        C0PY2 c0py2 = this.l;
        c0py2.getClass();
        c0py2.LJFF.observe(lifecycleOwner, new Observer() { // from class: X.01WQ
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (obj != null) {
                    handler.invoke(obj);
                }
            }
        });
    }

    @Override // X.InterfaceC649360PSh
    public final void aQ(AbstractC650090PVc event, String source) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event ");
        sb.append(event.LIZ);
        sb.append(" source: ");
        sb.append(source);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvCoreViewModel");
        sb2.append(" :");
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(BaseCoreViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        event.LIZIZ = source;
        this.g.transition(event, null);
    }

    public final void jl1(int i, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long roomId = this.b.getRoomEntity().getRoomId();
        CompositeDisposable compositeDisposable = this.f6708m;
        Observable<C12M5<UpdateSingerStateResponse>> observableUpdateSingerState = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).updateSingerState(roomId, roomId, j, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableUpdateSingerState.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS0S0001200_5(jCurrentTimeMillis, j, i, 0), 214), new AConsumerS102S0100000_15((Function1) new ALambdaS0S0001200_5(jCurrentTimeMillis, j, i, 1), 214)));
    }

    @Override // X.InterfaceC649360PSh
    public final void Yg0(LifecycleOwner owner, Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> observer, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f.observe(owner, observer, z);
    }

    public BaseCoreViewModel(InterfaceC649050PRc ktvRoomProvider, C0PV5 dataEntity, KtvContext ktvContext) {
        KtvRoomAnchorController ktvRoomAnchorController;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.a = ktvRoomProvider;
        this.b = dataEntity;
        this.c = ktvContext;
        this.d = new InterfaceC650200PVn() { // from class: X.0PVY
            @Override // X.InterfaceC650200PVn
            public final boolean LIZ(C650240PVr result) {
                C0PV8 c0pv8;
                Intrinsics.checkNotNullParameter(result, "result");
                AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
                if (abstractC650230PVq instanceof C0PV8) {
                    c0pv8 = (C0PV8) abstractC650230PVq;
                } else {
                    c0pv8 = null;
                }
                if (c0pv8 == null || Intrinsics.areEqual(c0pv8.LIZ(), this.LIZ.b.currentUidString()) || !c0pv8.LJJIJIL(this.LIZ.b.getRoomEntity().LIZ())) {
                    return false;
                }
                return true;
            }
        };
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        this.e = (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? null : currentUserIdStr;
        this.f = new NextLiveData<>();
        KtvRoomLyricsStateMachineConfig ktvRoomLyricsStateMachineConfig = KtvRoomLyricsStateMachineConfig.LIZ;
        BaseCoreViewModel$stateMachine$1 baseCoreViewModel$stateMachine$1 = new BaseCoreViewModel$stateMachine$1(this);
        BaseCoreViewModel$stateMachine$2 baseCoreViewModel$stateMachine$2 = new BaseCoreViewModel$stateMachine$2(this);
        ktvRoomLyricsStateMachineConfig.getClass();
        this.g = KtvRoomLyricsStateMachineConfig.LIZ(baseCoreViewModel$stateMachine$1, baseCoreViewModel$stateMachine$2);
        this.h = new ConcurrentHashMap<>();
        this.k = new C650080PVb(dataEntity.currentUidString());
        this.l = ktvContext.f;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f6708m = compositeDisposable;
        this.n = ktvContext.El1().getValue();
        this.p = dl1();
        CopyOnWriteArrayList<C0PVD> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        if (dataEntity.getRoomEntity().isAnchor() && (ktvRoomAnchorController = this.p) != null) {
            copyOnWriteArrayList.add(ktvRoomAnchorController);
            StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine = this.g;
            Intrinsics.checkNotNullParameter(stateMachine, "<set-?>");
            ktvRoomAnchorController.LIZJ = stateMachine;
        }
        copyOnWriteArrayList.add(al1());
        this.q = copyOnWriteArrayList;
        String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr2.toString();
        this.s = currentUserIdStr2;
        Lazy lazy = KtvCommonSettingHelper.LIZ;
        new ALambdaS846S0100000_15(this, 401).invoke();
        cl1(ktvContext.Fl1());
        Disposable disposableKl1 = ktvContext.Kl1(null, false, new AConsumerS102S0100000_15(this, 213));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, compositeDisposable);
        }
        ktvContext.Cl1().getValue().LIZJ(this, 5.0f);
        kl1();
    }

    @Override // X.InterfaceC649360PSh
    public final void oZ0(ArrayList tags, C649690PTo coreListener, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(coreListener, "coreListener");
        if (tags.isEmpty()) {
            return;
        }
        Iterator it = tags.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = (String) next;
            CopyOnWriteArrayList<InterfaceC650100PVd> copyOnWriteArrayList = this.h.get(str2);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (!copyOnWriteArrayList.contains(coreListener)) {
                copyOnWriteArrayList.add(coreListener);
                if (z) {
                    switch (str2.hashCode()) {
                        case -1887083788:
                            if (str2.equals("core_data_model")) {
                                C0PVV c0pvv = this.i;
                                if (c0pvv == null) {
                                    break;
                                } else {
                                    coreListener.LIZLLL(this.g.LIZIZ(), c0pvv);
                                    break;
                                }
                            } else {
                                continue;
                            }
                        case -1306084975:
                            str = "effect";
                            break;
                        case 109757585:
                            if (str2.equals("state")) {
                                C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> c909610ZfY = this.u;
                                if (c909610ZfY == null) {
                                    break;
                                } else {
                                    coreListener.LIZ(c909610ZfY);
                                    break;
                                }
                            } else {
                                continue;
                            }
                        case 1514407389:
                            str = "sing_progress";
                            break;
                    }
                    str2.equals(str);
                }
            }
            this.h.put(str2, copyOnWriteArrayList);
        }
    }
}
