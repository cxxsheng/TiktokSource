package com.bytedance.android.livesdk.chatroom.broadcast.v2.service;

import X.C04QX;
import X.C061U;
import X.C07VH;
import X.C1453030no2;
import X.C1453620noz;
import X.C1453630np0;
import X.C1453810npI;
import X.C1453840npL;
import X.C187O;
import X.InterfaceC1450140njN;
import X.InterfaceC1452980nnx;
import X.InterfaceC1453740npB;
import X.InterfaceC1453780npF;
import X.InterfaceC1453980npZ;
import X.InterfaceC1454100npl;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes25.dex */
public final class InteractionFragmentService implements C07VH, InterfaceC1452980nnx, InterfaceC1454100npl {
    public final C1453840npL a;
    public final InterfaceC1453780npF b;
    public final C1453630np0 c;
    public final C1453810npI d;
    public final StreamFragmentManagerService e;
    public final C1453620noz f;
    public C04QX g;
    public final CompositeDisposable h;

    @Override // X.InterfaceC1454100npl
    public final void onLiveStreamPushKbps(float f) {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC1450140njN LIZ() {
        InterfaceC1450140njN interfaceC1450140njNRL;
        StreamFragmentManagerService streamFragmentManagerService = this.e;
        InterfaceC1450140njN interfaceC1450140njNRL2 = null;
        if (streamFragmentManagerService != null) {
            interfaceC1450140njNRL = streamFragmentManagerService.rL();
        } else {
            interfaceC1450140njNRL = null;
        }
        if (interfaceC1450140njNRL instanceof InterfaceC1453980npZ) {
            StreamFragmentManagerService streamFragmentManagerService2 = this.e;
            if (streamFragmentManagerService2 != null) {
                interfaceC1450140njNRL2 = streamFragmentManagerService2.rL();
            }
            Intrinsics.checkNotNull(interfaceC1450140njNRL2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.api.IBroadcastStreamCapture");
        }
        return interfaceC1450140njNRL2;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b.LJII(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class), this.b.getScope());
        this.b.LJII(Reflection.getOrCreateKotlinClass(InterfaceC1454100npl.class), this.b.getScope());
        ALogger.i("BroadcastInLiveInstanceScope", "InteractionFragmentService start");
    }

    @Override // X.InterfaceC1452980nnx
    public final void stopLive() {
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.stopLive();
        }
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
    }

    @Override // X.InterfaceC1452980nnx
    public final void hideInteractionFragment() {
        FragmentManager supportFragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        InterfaceC1453740npB interfaceC1453740npB;
        C061U c061uJd;
        this.h.clear();
        final C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.setLiveBroadcastFragment(null);
            c04qx.hideFloatFragment();
            C1453620noz c1453620noz = this.f;
            if (c1453620noz != null && (interfaceC1453740npB = c1453620noz.d) != null && (c061uJd = interfaceC1453740npB.jd()) != null) {
                c04qx.removeOnTouchEventListener(c061uJd.Rg());
                c04qx.removeOnKeyEventListener(c061uJd.zb());
            }
            try {
                FragmentActivity fragmentActivityLIZ = this.a.LIZ();
                if (fragmentActivityLIZ != null && (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
                    fragmentTransactionBeginTransaction.remove(c04qx.self());
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.v2.se.InteractionFragmentService", "remint8fr", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveBroadcastFunctionBridge", th.toString());
                C1453030no2 c1453030no2LJFF = this.b.LJFF();
                if ((c1453030no2LJFF instanceof C1453030no2) && c1453030no2LJFF != null) {
                    c1453030no2LJFF.i.post(new Runnable() { // from class: X.0npG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentManager supportFragmentManager2;
                            FragmentTransaction fragmentTransactionBeginTransaction2;
                            FragmentActivity fragmentActivityLIZ2 = this.a.a.LIZ();
                            if (fragmentActivityLIZ2 != null && (supportFragmentManager2 = fragmentActivityLIZ2.getSupportFragmentManager()) != null && (fragmentTransactionBeginTransaction2 = supportFragmentManager2.beginTransaction()) != null) {
                                fragmentTransactionBeginTransaction2.remove(c04qx.self());
                                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                            }
                        }
                    });
                }
            }
            this.g = null;
            C187O.LIZJ().LIZIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fc  */
    /* JADX WARN: Type inference failed for: r0v61, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.04QX] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    @Override // X.InterfaceC1452980nnx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m0() {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.broadcast.v2.service.InteractionFragmentService.m0():void");
    }

    @Override // X.InterfaceC1452980nnx
    public final void onActivityResult(int i, int i2, Intent intent) {
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.onActivityResult(i, i2, intent);
        }
    }

    @Override // X.InterfaceC1452980nnx
    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
        C04QX c04qx = this.g;
        if (c04qx != null) {
            c04qx.updateSmallIllegalDialog(z, charSequence, charSequence2);
        }
    }

    public InteractionFragmentService(C1453840npL envInitService, InterfaceC1453780npF liveInst, C1453630np0 roomStatusService, C1453810npI roomDispatcher, StreamFragmentManagerService streamFragmentService, C1453620noz pushFragmentService) {
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        Intrinsics.checkNotNullParameter(liveInst, "liveInst");
        Intrinsics.checkNotNullParameter(roomStatusService, "roomStatusService");
        Intrinsics.checkNotNullParameter(roomDispatcher, "roomDispatcher");
        Intrinsics.checkNotNullParameter(streamFragmentService, "streamFragmentService");
        Intrinsics.checkNotNullParameter(pushFragmentService, "pushFragmentService");
        this.a = envInitService;
        this.b = liveInst;
        this.c = roomStatusService;
        this.d = roomDispatcher;
        this.e = streamFragmentService;
        this.f = pushFragmentService;
        this.h = new CompositeDisposable();
    }
}
