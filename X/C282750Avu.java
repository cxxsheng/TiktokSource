package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livepullstream.api.IPullStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.android.livesdkapi.distribution.ORIENTATION;
import com.bytedance.android.livesdkapi.distribution.RoomExitAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282750Avu implements InterfaceC927350a8A {
    public final C282550Ava LIZ;
    public InterfaceC282640Avj LIZIZ;
    public InterfaceC282570Avc LIZJ;
    public FragmentManager LIZLLL;
    public FrameLayout LJ;
    public final TransmitHandler LJFF;
    public final C776450URc LJI;
    public Context LJII;
    public C078C LJIIIIZZ;
    public String LJIIIZ;
    public Disposable LJIIJ;
    public final String LJIIJJI;
    public final C309270Bxa LJIIL;
    public final RunnableC282790Avy LJIILIIL;
    public final C282600Avf LJIILJJIL;

    @Override // X.InterfaceC927350a8A
    public final void LJJJJZI(String uniqueKey, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.InterfaceC927350a8A
    public final void init() {
    }

    @Override // X.InterfaceC927350a8A
    public final void release() {
    }

    @Override // X.InterfaceC927350a8A
    public final String LIZIZ() {
        C078C c078c = this.LJIIIIZZ;
        if (c078c != null) {
            return c078c.ec();
        }
        return null;
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLIIL() {
        RxBus.LIZJ().LIZ(new LiveEvent(47));
    }

    @Override // X.InterfaceC927350a8A
    public final boolean LJJJJL() {
        InterfaceC282640Avj realAction;
        InterfaceC282640Avj interfaceC282640Avj = this.LIZIZ;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
            return realAction.LJJJJL();
        }
        return false;
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLL(C281670AuA enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJLZIJ(C281670AuA enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJZ(C281670AuA enterParams) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
    }

    @Override // X.InterfaceC927350a8A
    public final boolean LJJJJLI(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    public final void LIZ(Long l) {
        this.LIZ.getClass();
        if (l != null) {
            l.longValue();
            IPreEnterRoomManager preEnterRoomManager = ((IRoomModuleService) ServiceManager.LJIIJ(IRoomModuleService.class)).getPreEnterRoomManager();
            if (preEnterRoomManager != null) {
                preEnterRoomManager.removeSplitEnterData(l.longValue());
            }
            Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
            C04KM.LIZ().LIZLLL(l.longValue());
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Avy] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Avf] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Avh] */
    public C282750Avu(C282550Ava initParams) {
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZ = initParams;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveMultiDistributionController_<init>_mHandler");
        this.LJFF = transmitHandler;
        this.LJI = initParams.LIZJ;
        this.LJIIIZ = "";
        this.LJIIJJI = "LiveDistributionController";
        this.LJIIL = new C309270Bxa(new InterfaceC2398771Ioa() { // from class: X.0Avh
            @Override // X.InterfaceC2398771Ioa
            public final void LIZ() {
                RxBus.LIZJ().LIZ(new LiveEvent(33));
            }

            @Override // X.InterfaceC2398771Ioa
            public final void pauseLive() {
                RxBus.LIZJ().LIZ(new LiveEvent(32));
            }

            @Override // X.InterfaceC2398771Ioa
            public final void LIZJ() {
                InterfaceC282640Avj realAction;
                InterfaceC282640Avj realAction2;
                ALogger.i(this.LIZ.LJIIJJI, "call full stop");
                InterfaceC282640Avj interfaceC282640Avj = this.LIZ.LIZIZ;
                if (interfaceC282640Avj != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
                    realAction2.stopRoom("splitStopPart");
                }
                InterfaceC282640Avj interfaceC282640Avj2 = this.LIZ.LIZIZ;
                if (interfaceC282640Avj2 != null && (realAction = interfaceC282640Avj2.getRealAction()) != null) {
                    realAction.stopRoom("splitStopContinue");
                }
                ALogger.i(this.LIZ.LJIIJJI, "full stop finish");
            }

            @Override // X.InterfaceC2398771Ioa
            public final void LIZLLL() {
                InterfaceC282640Avj realAction;
                ALogger.i(this.LIZ.LJIIJJI, "call continue stop");
                QmiHandler.removeCallbacksAndMessages2(this.LIZ.LJFF, null);
                InterfaceC282640Avj interfaceC282640Avj = this.LIZ.LIZIZ;
                if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                    realAction.stopRoom("splitStopContinue");
                }
                ALogger.i(this.LIZ.LJIIJJI, "continue stop finish");
            }

            @Override // X.InterfaceC2398771Ioa
            public final void LJ() {
                InterfaceC282640Avj realAction;
                ALogger.i(this.LIZ.LJIIJJI, "call part stop");
                InterfaceC282640Avj interfaceC282640Avj = this.LIZ.LIZIZ;
                if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                    realAction.stopRoom("splitStopPart");
                }
                ALogger.i(this.LIZ.LJIIJJI, "part stop finish");
            }

            @Override // X.InterfaceC2398771Ioa
            public final void LIZIZ(EndReason endReason, String str) {
                Long lValueOf;
                InterfaceC282570Avc interfaceC282570Avc;
                C282960AwF c282960AwFLc;
                RoomExitAction roomExitActionLIZ;
                InterfaceC282640Avj realAction;
                Object objValueOf;
                long jLongValue;
                String strMc;
                InterfaceC282640Avj interfaceC282640Avj;
                InterfaceC282640Avj realAction2;
                FragmentManager fragmentManager;
                FragmentTransaction fragmentTransactionBeginTransaction;
                Fragment fragmentSelf;
                C282750Avu c282750Avu = this.LIZ;
                Object obj = null;
                if (str != null) {
                    lValueOf = Long.valueOf(Long.parseLong(str));
                } else {
                    lValueOf = null;
                }
                c282750Avu.LIZ(lValueOf);
                C282750Avu c282750Avu2 = this.LIZ;
                InterfaceC282640Avj interfaceC282640Avj2 = c282750Avu2.LIZIZ;
                if (interfaceC282640Avj2 != null && !Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
                    C078C c078c = c282750Avu2.LJIIIIZZ;
                    if (c078c != null && (c282960AwFLc = c078c.lc()) != null && (roomExitActionLIZ = c282960AwFLc.LIZ(C282750Avu.LIZJ(endReason))) != null) {
                        int i = C282980AwH.LIZ[roomExitActionLIZ.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    Disposable disposable = c282750Avu2.LJIIJ;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    c282750Avu2.LJIIJ = null;
                                    InterfaceC282640Avj realAction3 = interfaceC282640Avj2.getRealAction();
                                    if (realAction3 != null && realAction3.self() != null && (fragmentManager = c282750Avu2.LIZLLL) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                                        InterfaceC282640Avj realAction4 = interfaceC282640Avj2.getRealAction();
                                        if (realAction4 != null) {
                                            fragmentSelf = realAction4.self();
                                        } else {
                                            fragmentSelf = null;
                                        }
                                        Intrinsics.checkNotNull(fragmentSelf);
                                        fragmentTransactionBeginTransaction.remove(fragmentSelf);
                                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                                    }
                                    c282750Avu2.LIZIZ = null;
                                }
                            } else {
                                C078C c078c2 = c282750Avu2.LJIIIIZZ;
                                if (c078c2 != null && (strMc = c078c2.mc()) != null && (interfaceC282640Avj = c282750Avu2.LIZIZ) != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
                                    C282750Avu.LIZJ(endReason);
                                    realAction2.gi(strMc);
                                }
                            }
                        } else {
                            InterfaceC282640Avj interfaceC282640Avj3 = c282750Avu2.LIZIZ;
                            if (interfaceC282640Avj3 != null && (realAction = interfaceC282640Avj3.getRealAction()) != null) {
                                if (str == null) {
                                    objValueOf = null;
                                } else {
                                    try {
                                        objValueOf = Long.valueOf(Long.parseLong(str));
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.LiveMultiDistributionController$flowAction$1", "onRoomExit", "java/lang/Throwable", ProfileManager.VERSION);
                                        objValueOf = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objValueOf);
                                    }
                                }
                                Result.m1866constructorimpl(objValueOf);
                                if (!Result.m1872isFailureimpl(objValueOf)) {
                                    obj = objValueOf;
                                }
                                Long l = (Long) obj;
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                realAction.H8(jLongValue, C282750Avu.LIZJ(endReason));
                            }
                        }
                    }
                    ExternalRoomExitReason externalRoomExitReasonLIZJ = C282750Avu.LIZJ(endReason);
                    if (!Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE) && (interfaceC282570Avc = c282750Avu2.LIZJ) != null) {
                        interfaceC282570Avc.LJFF(str, externalRoomExitReasonLIZJ);
                    }
                }
            }

            @Override // X.InterfaceC2398771Ioa
            public final void LJFF(Bundle bundle, final String roomId) throws NumberFormatException {
                int id;
                InterfaceC282640Avj interfaceC282640AvjXV;
                C078C c078cLLJLIL;
                FrameLayout frameLayout;
                FragmentManager fragmentManager;
                FragmentTransaction fragmentTransactionBeginTransaction;
                IPreEnterRoomManager preEnterRoomManager;
                IPullStreamService iPullStreamService;
                C04NF livePlayerOptimizer;
                InterfaceC282640Avj realAction;
                InterfaceC282640Avj interfaceC282640Avj;
                InterfaceC282640Avj realAction2;
                InterfaceC282640Avj realAction3;
                InterfaceC282640Avj realAction4;
                InterfaceC282640Avj realAction5;
                Intrinsics.checkNotNullParameter(roomId, "roomId");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                C282750Avu c282750Avu = this.LIZ;
                c282750Avu.LJIIIZ = roomId;
                c282750Avu.LIZ(Long.valueOf(Long.parseLong(roomId)));
                final C282750Avu c282750Avu2 = this.LIZ;
                c282750Avu2.getClass();
                boolean z = C282650Avk.LIZ;
                Context context = c282750Avu2.LJII;
                FrameLayout frameLayout2 = c282750Avu2.LJ;
                if (frameLayout2 != null) {
                    id = frameLayout2.getId();
                } else {
                    id = 0;
                }
                boolean zLIZ = C282650Avk.LIZ(id, context, false);
                Fragment fragmentSelf = null;
                InterfaceC282640Avj interfaceC282640Avj2 = null;
                if (!zLIZ) {
                    c282750Avu2.LIZIZ = null;
                } else {
                    InterfaceC282640Avj interfaceC282640Avj3 = c282750Avu2.LIZIZ;
                    if (interfaceC282640Avj3 != null) {
                        interfaceC282640Avj2 = interfaceC282640Avj3;
                    } else {
                        final WeakReference weakReference = new WeakReference(c282750Avu2.LJII);
                        Consumer consumer = new Consumer() { // from class: X.0Avt
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Object obj) {
                                Activity activity;
                                C04S5 c04s5 = (C04S5) obj;
                                InterfaceC282640Avj interfaceC282640Avj4 = c282750Avu2.LIZIZ;
                                if (interfaceC282640Avj4 != null) {
                                    interfaceC282640Avj4.hashCode();
                                    c04s5.getClass();
                                    if (!Intrinsics.areEqual(c282750Avu2.LJIIL.LIZJ.LIZIZ(), C2398641IoN.LIZ)) {
                                        c282750Avu2.LJIIL.LIZJ(new C282870Aw6(true, roomId, EndReason.NEW_ROOM_CREATE.INSTANCE));
                                        WeakReference<Context> weakReference2 = weakReference;
                                        try {
                                            if (Intrinsics.areEqual(c04s5.LIZIZ, Boolean.TRUE)) {
                                                Context context2 = weakReference2.get();
                                                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                                                    activity.finish();
                                                }
                                            }
                                            Result.m1866constructorimpl(Unit.INSTANCE);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.LiveMultiDistributionController$createOrGetFragment$1", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        }
                                    }
                                }
                            }
                        };
                        Disposable disposable = c282750Avu2.LJIIJ;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        c282750Avu2.LJIIJ = null;
                        c282750Avu2.LJIIJ = RxBus.LIZJ().registerCurrently(C04S5.class).subscribe(consumer);
                        long j = Long.parseLong(roomId);
                        bundle.putBoolean("IS_LIVE_EXTERNAL_MODE", true);
                        if (C1409160mfH.LIZIZ()) {
                            interfaceC282640AvjXV = C04ZT.uV(j, bundle);
                        } else {
                            interfaceC282640AvjXV = C271440Adf.XV(j, bundle);
                        }
                        c282750Avu2.LIZIZ = interfaceC282640AvjXV;
                        InterfaceC282640Avj realAction6 = interfaceC282640AvjXV.getRealAction();
                        if (realAction6 != null) {
                            realAction6.d7(c282750Avu2.LJI, roomId);
                        }
                        InterfaceC282640Avj interfaceC282640Avj4 = c282750Avu2.LIZIZ;
                        if (interfaceC282640Avj4 != null && (realAction4 = interfaceC282640Avj4.getRealAction()) != null) {
                            c078cLLJLIL = realAction4.LLJLIL();
                        } else {
                            c078cLLJLIL = null;
                        }
                        c282750Avu2.LJIIIIZZ = c078cLLJLIL;
                        if (c078cLLJLIL != null) {
                            c078cLLJLIL.jc(roomId);
                        }
                        InterfaceC282640Avj interfaceC282640Avj5 = c282750Avu2.LIZIZ;
                        if (interfaceC282640Avj5 != null && (realAction3 = interfaceC282640Avj5.getRealAction()) != null) {
                            realAction3.nc(c282750Avu2.LJIILJJIL);
                        }
                        if (c282750Avu2.LIZ.LIZ == LiveExternalScene.SCENE_PREVIEW_DETAIL && (interfaceC282640Avj = c282750Avu2.LIZIZ) != null && (realAction2 = interfaceC282640Avj.getRealAction()) != null) {
                            realAction2.setNestedOutside(true);
                        }
                        InterfaceC282640Avj interfaceC282640Avj6 = c282750Avu2.LIZIZ;
                        if (interfaceC282640Avj6 != null && (realAction = interfaceC282640Avj6.getRealAction()) != null) {
                            realAction.jA(new C04OO() { // from class: X.0Avi
                                @Override // X.C04OO
                                public final boolean LIZ() {
                                    return false;
                                }

                                @Override // X.C04OO
                                public final void exitRoom() {
                                }

                                @Override // X.C04OO
                                public final boolean LIZIZ(long j2) {
                                    int i;
                                    InterfaceC282640Avj realAction7;
                                    String strMc;
                                    InterfaceC282640Avj interfaceC282640Avj7;
                                    InterfaceC282640Avj realAction8;
                                    C282960AwF c282960AwFLc;
                                    RoomExitAction roomExitActionLIZ;
                                    C282750Avu c282750Avu3 = c282750Avu2;
                                    C078C c078c = c282750Avu3.LJIIIIZZ;
                                    if (c078c != null && (c282960AwFLc = c078c.lc()) != null && (roomExitActionLIZ = c282960AwFLc.LIZ(ExternalRoomExitReason.USER_PROACTIVE_LEAVE)) != null) {
                                        i = C282970AwG.LIZ[roomExitActionLIZ.ordinal()];
                                    } else {
                                        i = -1;
                                    }
                                    if (i != 1) {
                                        if (i != 2) {
                                            if (i == 3) {
                                                c282750Avu3.LJIIL.LIZJ(new C282870Aw6(true, String.valueOf(j2), EndReason.DISLILE.INSTANCE));
                                            }
                                        } else {
                                            C078C c078c2 = c282750Avu3.LJIIIIZZ;
                                            if (c078c2 != null && (strMc = c078c2.mc()) != null && (interfaceC282640Avj7 = c282750Avu3.LIZIZ) != null && (realAction8 = interfaceC282640Avj7.getRealAction()) != null) {
                                                ExternalRoomExitReason externalRoomExitReason = ExternalRoomExitReason.LIVE_DISTRIBUTION_EXIT;
                                                realAction8.gi(strMc);
                                                return true;
                                            }
                                        }
                                    } else {
                                        InterfaceC282640Avj interfaceC282640Avj8 = c282750Avu3.LIZIZ;
                                        if (interfaceC282640Avj8 != null && (realAction7 = interfaceC282640Avj8.getRealAction()) != null) {
                                            realAction7.H8(j2, ExternalRoomExitReason.USER_PROACTIVE_LEAVE);
                                            return true;
                                        }
                                    }
                                    return true;
                                }

                                @Override // X.C04OO
                                public final boolean LIZJ(String str, boolean z2) {
                                    C282960AwF c282960AwFLc;
                                    RoomExitAction roomExitActionLIZ;
                                    InterfaceC282640Avj realAction7;
                                    Object objValueOf;
                                    long jLongValue;
                                    String strMc;
                                    InterfaceC282640Avj interfaceC282640Avj7;
                                    InterfaceC282640Avj realAction8;
                                    C282750Avu c282750Avu3 = c282750Avu2;
                                    C078C c078c = c282750Avu3.LJIIIIZZ;
                                    Object obj = null;
                                    if (c078c != null) {
                                        c282960AwFLc = c078c.lc();
                                    } else {
                                        c282960AwFLc = null;
                                    }
                                    if (c282960AwFLc == null || c282960AwFLc.LIZ) {
                                        ExternalRoomExitReason externalRoomExitReason = ExternalRoomExitReason.NORMAL;
                                        if (z2) {
                                            externalRoomExitReason = ExternalRoomExitReason.LIVE_END;
                                            if (c282960AwFLc != null) {
                                                roomExitActionLIZ = c282960AwFLc.LIZJ;
                                            } else {
                                                return false;
                                            }
                                        } else if (c282960AwFLc != null) {
                                            roomExitActionLIZ = c282960AwFLc.LIZ(externalRoomExitReason);
                                        } else {
                                            return false;
                                        }
                                        if (roomExitActionLIZ != null) {
                                            int i = C282970AwG.LIZ[roomExitActionLIZ.ordinal()];
                                            if (i != 1) {
                                                if (i == 2) {
                                                    C078C c078c2 = c282750Avu3.LJIIIIZZ;
                                                    if (c078c2 != null && (strMc = c078c2.mc()) != null && (interfaceC282640Avj7 = c282750Avu3.LIZIZ) != null && (realAction8 = interfaceC282640Avj7.getRealAction()) != null) {
                                                        realAction8.gi(strMc);
                                                        return true;
                                                    }
                                                } else {
                                                    return false;
                                                }
                                            } else {
                                                InterfaceC282640Avj interfaceC282640Avj8 = c282750Avu3.LIZIZ;
                                                if (interfaceC282640Avj8 != null && (realAction7 = interfaceC282640Avj8.getRealAction()) != null) {
                                                    if (str == null) {
                                                        objValueOf = null;
                                                    } else {
                                                        try {
                                                            objValueOf = Long.valueOf(Long.parseLong(str));
                                                        } catch (Throwable th) {
                                                            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.LiveMultiDistributionController", "needel2usclo", "java/lang/Throwable", ProfileManager.VERSION);
                                                            objValueOf = ResultKt.createFailure(th);
                                                            Result.m1866constructorimpl(objValueOf);
                                                        }
                                                    }
                                                    Result.m1866constructorimpl(objValueOf);
                                                    if (!Result.m1872isFailureimpl(objValueOf)) {
                                                        obj = objValueOf;
                                                    }
                                                    Long l = (Long) obj;
                                                    if (l != null) {
                                                        jLongValue = l.longValue();
                                                    } else {
                                                        jLongValue = 0;
                                                    }
                                                    realAction7.H8(jLongValue, externalRoomExitReason);
                                                    return true;
                                                }
                                            }
                                        } else {
                                            return false;
                                        }
                                    }
                                    return true;
                                }
                            });
                        }
                        Context context2 = c282750Avu2.LJII;
                        if (context2 != null && (iPullStreamService = (IPullStreamService) ServiceManager.getService(IPullStreamService.class)) != null && (livePlayerOptimizer = iPullStreamService.getLivePlayerOptimizer()) != null) {
                            ((C04T5) livePlayerOptimizer).LIZIZ(context2, Long.parseLong(roomId), bundle);
                        }
                        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                        if (iRoomModuleService != null && (preEnterRoomManager = iRoomModuleService.getPreEnterRoomManager()) != null) {
                            preEnterRoomManager.preEnterRoom(Long.parseLong(roomId), bundle);
                        }
                        InterfaceC282640Avj interfaceC282640Avj7 = c282750Avu2.LIZIZ;
                        if (interfaceC282640Avj7 != null && (frameLayout = c282750Avu2.LJ) != null) {
                            int id2 = frameLayout.getId();
                            FrameLayout frameLayout3 = c282750Avu2.LJ;
                            if ((frameLayout3 == null || frameLayout3.getId() >= 0) && (fragmentManager = c282750Avu2.LIZLLL) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                                InterfaceC282640Avj realAction7 = interfaceC282640Avj7.getRealAction();
                                if (realAction7 != null) {
                                    fragmentSelf = realAction7.self();
                                }
                                Intrinsics.checkNotNull(fragmentSelf);
                                fragmentTransactionBeginTransaction.replace(id2, fragmentSelf, InterfaceC282640Avj.class.getSimpleName());
                                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                            }
                        }
                        interfaceC282640Avj2 = c282750Avu2.LIZIZ;
                    }
                }
                c282750Avu2.LIZIZ = interfaceC282640Avj2;
                ALogger.i(this.LIZ.LJIIJJI, "create fragment finish");
                InterfaceC282640Avj interfaceC282640Avj8 = this.LIZ.LIZIZ;
                if (interfaceC282640Avj8 != null && (realAction5 = interfaceC282640Avj8.getRealAction()) != null) {
                    realAction5.e7("click");
                }
                ALogger.i(this.LIZ.LJIIJJI, "start room finish");
            }
        });
        this.LJIILIIL = new Runnable() { // from class: X.0Avy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i(this.a.LJIIJJI, "continueRunnable run()");
                C282750Avu c282750Avu = this.a;
                c282750Avu.LJIIL.LIZJ(new C282850Aw4(c282750Avu.LJIIIZ, new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopContinue")));
            }
        };
        this.LJIILJJIL = new C282580Avd() { // from class: X.0Avf
            @Override // X.C282580Avd, X.C04K2
            public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                C282610Avg.LIZ(this, liveRoomHostEvent);
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJI() {
                ALogger.i(this.LIZ.LJIIJJI, "onEndPageShow");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJI();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIIIZZ() {
                ALogger.i(this.LIZ.LJIIJJI, "onFirstFrame");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.onFirstFrame();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIJJI() {
                ALogger.i(this.LIZ.LJIIJJI, "onEndPageExit");
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIJJI();
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LIZLLL(boolean z) {
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIILJJIL("media_introduction_view", z);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILLIIL(Boolean bool) {
                ORIENTATION orientation;
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    orientation = ORIENTATION.PORTRAIT;
                } else {
                    orientation = ORIENTATION.LANDSCAPE;
                }
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIILIIL(orientation);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIZILJ(String str) {
                long jLongValue;
                Long lSafeToLong;
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    if (str != null && (lSafeToLong = ExtKt.safeToLong(str)) != null) {
                        jLongValue = lSafeToLong.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    interfaceC282570Avc.LIZ(jLongValue);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIJI(Room room) {
                String idStr;
                C282750Avu c282750Avu = this.LIZ;
                if (room == null || (idStr = room.getIdStr()) == null) {
                    idStr = "";
                }
                c282750Avu.LJIIIZ = idStr;
                String str = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on enter room , roomId = ");
                sb.append(this.LIZ.LJIIIZ);
                ALogger.i(str, StringBuilderCache.release(sb));
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIIIZZ(room);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILL(long j) {
                String str = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on start room, roomId = ");
                sb.append(j);
                ALogger.i(str, StringBuilderCache.release(sb));
                C078C c078c = this.LIZ.LJIIIIZZ;
                if (c078c != null) {
                    c078c.jc(String.valueOf(j));
                }
                C309270Bxa c309270Bxa = this.LIZ.LJIIL;
                String strValueOf = String.valueOf(j);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                c309270Bxa.LIZJ(new C282860Aw5(new Bundle(), strValueOf, false));
                this.LIZ.LJIIIZ = String.valueOf(j);
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LIZIZ(int i, String str) {
                String str2 = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageSelected , roomId = ");
                sb.append(str);
                sb.append(", position = ");
                sb.append(i);
                ALogger.i(str2, StringBuilderCache.release(sb));
                C078C c078c = this.LIZ.LJIIIIZZ;
                if (c078c != null) {
                    c078c.Zb(i);
                }
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LIZIZ(i, str);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LIZJ(int i, String str) {
                String str2 = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageScrollStart , roomId = ");
                sb.append(str);
                sb.append(", position = ");
                sb.append(i);
                ALogger.i(str2, StringBuilderCache.release(sb));
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LIZJ(i, str);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJ(int i, String str) {
                String str2 = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageScrollEnd , roomId = ");
                sb.append(str);
                sb.append(", position = ");
                sb.append(i);
                ALogger.i(str2, StringBuilderCache.release(sb));
                C078C c078c = this.LIZ.LJIIIIZZ;
                if (c078c != null) {
                    c078c.Zb(i);
                }
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJ(i, str);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIJ(String str, String str2) {
                InterfaceC282570Avc interfaceC282570Avc;
                String str3 = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onWidgetLoaded: stage:");
                sb.append(str2);
                sb.append(" roomId: ");
                sb.append(str);
                ALogger.i(str3, StringBuilderCache.release(sb));
                if ("all".equals(str2) && (interfaceC282570Avc = this.LIZ.LIZJ) != null) {
                    interfaceC282570Avc.LJII(str);
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIILJJIL(long j, EndReason endReason) {
                String str = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on start exit room , roomId = ");
                sb.append(j);
                ALogger.i(str, StringBuilderCache.release(sb));
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    String.valueOf(j);
                    this.LIZ.getClass();
                    interfaceC282570Avc.LIZLLL(C282750Avu.LIZJ(endReason));
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIJJ(long j, EndReason endReason) {
                String str = this.LIZ.LJIIJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on room exit , roomId = ");
                sb.append(j);
                ALogger.i(str, StringBuilderCache.release(sb));
                if (!Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
                    this.LIZ.LJIIL.LIZJ(new C282870Aw6(false, String.valueOf(j), endReason));
                }
            }

            @Override // X.C282580Avd, X.C04K2
            public final void LJIIL(boolean z, View view, View view2, View view3) {
                InterfaceC282570Avc interfaceC282570Avc = this.LIZ.LIZJ;
                if (interfaceC282570Avc != null) {
                    interfaceC282570Avc.LJIIL(z, view2, view3);
                }
            }
        };
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJJLL(C281670AuA enterParams) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        this.LJ = enterParams.LIZJ;
        this.LIZLLL = enterParams.LIZIZ;
        this.LJII = enterParams.LIZ;
        C282760Avv.LIZIZ(enterParams.LJFF, this.LIZ.LIZ.getScene());
        this.LIZJ = enterParams.LJI;
        Context context = enterParams.LIZ;
        long j = Long.parseLong(enterParams.LIZLLL);
        Bundle bundle = enterParams.LJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && !iHostBusiness.preEnterRoomCheck(context, j, bundle)) {
            InterfaceC282570Avc interfaceC282570Avc = this.LIZJ;
            if (interfaceC282570Avc != null) {
                interfaceC282570Avc.LJFF(enterParams.LIZLLL, ExternalRoomExitReason.ROOM_ERROR);
                return;
            }
            return;
        }
        this.LJIIL.LIZJ(new C282860Aw5(enterParams.LJFF, enterParams.LIZLLL, true));
    }

    public static ExternalRoomExitReason LIZJ(EndReason endReason) {
        if (!Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.PAD_SPLIT_REPEAT.INSTANCE)) {
            if (!(endReason instanceof EndReason.FETCH_FAILED) && !Intrinsics.areEqual(endReason, EndReason.AUDIENCE_BAN.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.FORCE_LOGIN_CANCEL.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.KICK_OUT_AFTER_LOGIN.INSTANCE)) {
                if (!Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.SECRET_KICK_OUT.INSTANCE)) {
                    if (Intrinsics.areEqual(endReason, EndReason.MEDIA_END.INSTANCE)) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (endReason instanceof EndReason.LIVE_END) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (endReason instanceof EndReason.LIVE_END_NO_INTERCEPT) {
                        return ExternalRoomExitReason.LIVE_END;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
                        return ExternalRoomExitReason.NORMAL;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
                        return ExternalRoomExitReason.FINAL_CLEANUP;
                    }
                    if (Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
                        return ExternalRoomExitReason.SLIDE;
                    }
                    if (!Intrinsics.areEqual(endReason, EndReason.NEW_ROOM_CREATE.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
                        if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
                            return ExternalRoomExitReason.REPEAT_ENTER;
                        }
                        if (endReason instanceof EndReason.LIVE_DISTRIBUTION_EXIT) {
                            return ExternalRoomExitReason.LIVE_DISTRIBUTION_EXIT;
                        }
                        if (Intrinsics.areEqual(endReason, EndReason.DISLILE.INSTANCE)) {
                            return ExternalRoomExitReason.USER_PROACTIVE_LEAVE;
                        }
                        return ExternalRoomExitReason.ROOM_ERROR;
                    }
                    return ExternalRoomExitReason.NEW_ROOM_CREATE;
                }
                return ExternalRoomExitReason.USER_PASSIVE_KICTOUT;
            }
            return ExternalRoomExitReason.ROOM_ERROR;
        }
        return ExternalRoomExitReason.ROOM_ERROR;
    }

    @Override // X.InterfaceC927350a8A
    public final void LJJJJZ(boolean z) {
        InterfaceC282640Avj realAction;
        Fragment fragmentSelf;
        Object objCreateFailure;
        FragmentTransaction fragmentTransactionBeginTransaction;
        if (new SSettingKey<Boolean>() { // from class: X.0Aw1
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue() && Intrinsics.areEqual(this.LJIIL.LIZJ.LIZIZ(), C2398641IoN.LIZ) && this.LIZIZ != null) {
            Disposable disposable = this.LJIIJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJIIJ = null;
            InterfaceC282640Avj interfaceC282640Avj = this.LIZIZ;
            if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null && (fragmentSelf = realAction.self()) != null) {
                try {
                    FragmentManager fragmentManager = this.LIZLLL;
                    if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                        fragmentTransactionBeginTransaction.remove(fragmentSelf);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        objCreateFailure = Unit.INSTANCE;
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.LiveMultiDistributionController", "defaultRemoveContainer", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
            this.LIZIZ = null;
        }
        if (z) {
            C309270Bxa c309270Bxa = this.LJIIL;
            new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopPart");
            c309270Bxa.LIZJ(new AbstractC283120AwV() { // from class: X.0Aw3
            });
            this.LJFF.post(this.LJIILIIL);
            return;
        }
        this.LJIIL.LIZJ(new C282870Aw6(true, this.LJIIIZ, new EndReason.LIVE_DISTRIBUTION_EXIT("splitStopContinue")));
    }
}
