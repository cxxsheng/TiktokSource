package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0PTU, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0PTU extends ViewModel {
    public final KtvContext a;
    public final KtvRoomViewModel b;
    public final NextLiveData<Long> c;
    public final NextLiveData<Pair<C0PVZ, C0PVV>> d;
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> e;
    public BaseCoreViewModel f;
    public final C0PTT g;

    public void Yk1() {
    }

    public void Zk1(C0PVV ktvCoreDataModel) {
        Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
    }

    public void bl1(C0PVV ktvCoreDataModel) {
        Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        BaseCoreViewModel baseCoreViewModel = this.f;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.M61(this.g);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0PTT] */
    public C0PTU(KtvContext ktvContext, KtvRoomViewModel vm) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.a = ktvContext;
        this.b = vm;
        this.c = new NextLiveData<>();
        this.d = new NextLiveData<>();
        this.e = new NextLiveData<>();
        this.g = new C649690PTo() { // from class: X.0PTT
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LJ(long j) {
                C0PTU c0ptu = this.LIZ;
                Long lValueOf = Long.valueOf(j);
                if (c0ptu.a.Fl1()) {
                    c0ptu.c.setValue(lValueOf);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) throws JSONException {
                String idString;
                InteractiveSongUserInfo interactiveSongUserInfo;
                InteractiveSongUserInfo interactiveSongUserInfo2;
                String idString2;
                String strLJJII;
                InteractiveSongUserInfo interactiveSongUserInfo3;
                OrderInfo orderInfo;
                InteractiveSongUserInfo interactiveSongUserInfo4;
                MusicPanel musicPanelLIZIZ;
                String idString3;
                String strLJJII2;
                InteractiveSongUserInfo interactiveSongUserInfo5;
                OrderInfo orderInfo2;
                InteractiveSongUserInfo interactiveSongUserInfo6;
                MusicPanel musicPanelLIZIZ2;
                Intrinsics.checkNotNullParameter(valid, "valid");
                C0PTU c0ptu = this.LIZ;
                c0ptu.getClass();
                C0PVZ c0pvz = (C0PVZ) valid.LIZJ;
                String idString4 = null;
                if (c0pvz instanceof C650160PVj) {
                    c0ptu.e.setValue(valid);
                    C0PVZ c0pvz2 = (C0PVZ) valid.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onIdle: from is singing? : ");
                    boolean z = c0pvz2 instanceof C0PWA;
                    sb.append(z);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("KtvStageViewModel");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(C0PTU.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg = C0PRG.LIZIZ;
                        if (c0pvz2 != null) {
                            musicPanelLIZIZ2 = c0pvz2.LIZIZ();
                        } else {
                            musicPanelLIZIZ2 = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Ktv  onIdle: from is singing? : ");
                        sb3.append(z);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        c0prg.getClass();
                        C0PRG.LJJJIL(musicPanelLIZIZ2, strRelease2);
                    }
                    if (z) {
                        C0PWA c0pwa = (C0PWA) c0pvz2;
                        MusicPanel musicPanelLIZJ = C269900AbB.LIZJ(c0pwa);
                        if (C270760AcZ.LJIIIIZZ()) {
                            C0PRG c0prg2 = C0PRG.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Ktv  onIdle: cur musicPanel singerId: ");
                            MusicPanel musicPanelLIZIZ3 = c0pwa.LIZIZ();
                            if (musicPanelLIZIZ3 != null && (orderInfo2 = musicPanelLIZIZ3.getOrderInfo()) != null && (interactiveSongUserInfo6 = orderInfo2.topUser) != null) {
                                idString3 = interactiveSongUserInfo6.getIdString();
                            } else {
                                idString3 = null;
                            }
                            sb4.append(idString3);
                            sb4.append("   sei senderId: ");
                            C0PV8 c0pv8 = c0pwa.LIZJ;
                            if (c0pv8 != null) {
                                strLJJII2 = c0pv8.LJJII();
                            } else {
                                strLJJII2 = null;
                            }
                            sb4.append(strLJJII2);
                            sb4.append("    getMidiScoreSeiRealMusicPanel musicSingerid: ");
                            OrderInfo orderInfo3 = musicPanelLIZJ.getOrderInfo();
                            if (orderInfo3 != null && (interactiveSongUserInfo5 = orderInfo3.topUser) != null) {
                                idString4 = interactiveSongUserInfo5.getIdString();
                            }
                            sb4.append(idString4);
                            String strRelease3 = StringBuilderCache.release(sb4);
                            c0prg2.getClass();
                            C0PRG.LJJJIL(musicPanelLIZJ, strRelease3);
                        }
                        c0ptu.al1(musicPanelLIZJ, KtvUtilsKt.LJJI(musicPanelLIZJ.getMusic()));
                        return;
                    }
                    return;
                }
                if (c0pvz instanceof C0PWE) {
                    c0ptu.e.setValue(valid);
                    C0PVZ c0pvz3 = (C0PVZ) valid.LIZ;
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg3 = C0PRG.LIZIZ;
                        if (c0pvz3 != null) {
                            musicPanelLIZIZ = c0pvz3.LIZIZ();
                        } else {
                            musicPanelLIZIZ = null;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Ktv onPreparing: from is singing? : ");
                        sb5.append(c0pvz3 instanceof C0PWA);
                        String strRelease4 = StringBuilderCache.release(sb5);
                        c0prg3.getClass();
                        C0PRG.LJJJIL(musicPanelLIZIZ, strRelease4);
                    }
                    if (!(c0pvz3 instanceof C0PWA)) {
                        return;
                    }
                    C0PWA c0pwa2 = (C0PWA) c0pvz3;
                    MusicPanel musicPanelLIZJ2 = C269900AbB.LIZJ(c0pwa2);
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg4 = C0PRG.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("Ktv onPreparing: cur musicPancel singerId: ");
                        MusicPanel musicPanelLIZIZ4 = c0pwa2.LIZIZ();
                        if (musicPanelLIZIZ4 != null && (orderInfo = musicPanelLIZIZ4.getOrderInfo()) != null && (interactiveSongUserInfo4 = orderInfo.topUser) != null) {
                            idString2 = interactiveSongUserInfo4.getIdString();
                        } else {
                            idString2 = null;
                        }
                        sb6.append(idString2);
                        sb6.append("   sei senderId: ");
                        C0PV8 c0pv82 = c0pwa2.LIZJ;
                        if (c0pv82 != null) {
                            strLJJII = c0pv82.LJJII();
                        } else {
                            strLJJII = null;
                        }
                        sb6.append(strLJJII);
                        sb6.append("   getMidiScoreSeiRealMusicPanel musicSingerid: ");
                        OrderInfo orderInfo4 = musicPanelLIZJ2.getOrderInfo();
                        if (orderInfo4 != null && (interactiveSongUserInfo3 = orderInfo4.topUser) != null) {
                            idString4 = interactiveSongUserInfo3.getIdString();
                        }
                        sb6.append(idString4);
                        String strRelease5 = StringBuilderCache.release(sb6);
                        c0prg4.getClass();
                        C0PRG.LJJJIL(musicPanelLIZJ2, strRelease5);
                    }
                    c0ptu.al1(musicPanelLIZJ2, KtvUtilsKt.LJJI(musicPanelLIZJ2.getMusic()));
                    return;
                }
                if (c0pvz instanceof C0PWB) {
                    c0ptu.e.setValue(valid);
                    c0ptu.Yk1();
                    return;
                }
                if (c0pvz instanceof C0PWA) {
                    STATE state = valid.LIZ;
                    if (state instanceof C0PWA) {
                        Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                        OrderInfo orderInfoLJJ = ((C0PW9) state).LIZIZ.getMusic().LJJ();
                        if (orderInfoLJJ != null && (interactiveSongUserInfo2 = orderInfoLJJ.topUser) != null) {
                            idString = interactiveSongUserInfo2.getIdString();
                        } else {
                            idString = null;
                        }
                        OrderInfo orderInfoLJJ2 = ((C0PW9) c0pvz).LIZIZ.getMusic().LJJ();
                        if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
                            idString4 = interactiveSongUserInfo.getIdString();
                        }
                        if (Intrinsics.areEqual(idString, idString4)) {
                            return;
                        }
                    }
                    c0ptu.e.setValue(valid);
                    STATE from = valid.LIZ;
                    STATE to = valid.LIZJ;
                    Intrinsics.checkNotNull(to, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                    Intrinsics.checkNotNullParameter(from, "from");
                    Intrinsics.checkNotNullParameter(to, "to");
                    return;
                }
                if (!(c0pvz instanceof C0PWC)) {
                    return;
                }
                c0ptu.e.setValue(valid);
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZLLL(C0PVZ curstate, C0PVV ktvCoreDataModel) {
                Intrinsics.checkNotNullParameter(curstate, "curstate");
                Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
                C0PTU c0ptu = this.LIZ;
                c0ptu.getClass();
                if (curstate instanceof C0PWE) {
                    c0ptu.Zk1(ktvCoreDataModel);
                } else if (curstate instanceof C0PWA) {
                    c0ptu.bl1(ktvCoreDataModel);
                }
                c0ptu.d.setValue(new Pair<>(curstate, ktvCoreDataModel));
            }
        };
    }

    public void al1(MusicPanel musicPanel, boolean z) {
        long jLJIILJJIL;
        String strLJJJZ;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        C0PQY c0pqy;
        C0PQY c0pqy2;
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        if ((interfaceC650530PWuLIZLLL instanceof C0PQY) && (c0pqy2 = (C0PQY) interfaceC650530PWuLIZLLL) != null) {
            jLJIILJJIL = c0pqy2.LJIILJJIL();
        } else {
            jLJIILJJIL = 0;
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL2 = KSongTuningPanelHelperKt.LIZLLL();
        if (!(interfaceC650530PWuLIZLLL2 instanceof C0PQY) || (c0pqy = (C0PQY) interfaceC650530PWuLIZLLL2) == null || (strLJJJZ = c0pqy.LJJJZ()) == null) {
            strLJJJZ = "";
        }
        KtvContext ktvContext = this.a;
        if (ktvContext != null && (interfaceC1162704ZyNl1 = ktvContext.nl1()) != null && interfaceC1162704ZyNl1.getValue() != null) {
            KtvLoggerHelper.LJJLIIIJ(System.currentTimeMillis() - jLJIILJJIL, strLJJJZ, "ktv");
        }
    }
}
