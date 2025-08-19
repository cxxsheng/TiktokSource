package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0noz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453620noz implements C07VH, InterfaceC1453990npa, InterfaceC1454200npv, InterfaceC638270Oty {
    public final C1453840npL a;
    public final InterfaceC1453780npF b;
    public final InterfaceC1450170njQ c;
    public InterfaceC1453740npB d;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1453990npa
    public final boolean LJJJIL() {
        InterfaceC1453740npB interfaceC1453740npB = this.d;
        if (interfaceC1453740npB != null) {
            return interfaceC1453740npB.LJJJIL();
        }
        return false;
    }

    @Override // X.InterfaceC1453990npa
    public final boolean dI() {
        if (this.d != null && !LJJJIL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1453990npa
    public final boolean LLJILJIL() {
        FragmentManager supportFragmentManager;
        FragmentActivity fragmentActivityLIZ = this.a.LIZ();
        if (fragmentActivityLIZ == null || (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) == null || supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment") == null) {
            return false;
        }
        return true;
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b.LJII(Reflection.getOrCreateKotlinClass(InterfaceC1453990npa.class), this.b.getScope());
        ALogger.i("BroadcastInLiveInstanceScope", "StreamPusherFragmentService start");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1453990npa
    public final void ll() {
        LiveMode streamType;
        FragmentManager supportFragmentManager;
        if (this.d == null) {
            ALogger.e("BroadcastInLiveInstanceScope", "shell showBroadcastCoreFragment");
            Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            if (currentRoom != null) {
                streamType = currentRoom.getStreamType();
            } else {
                streamType = null;
            }
            iPerformanceManager.setStreamType(streamType);
            FragmentActivity fragmentActivityLIZ = this.a.LIZ();
            if (fragmentActivityLIZ != null && (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) != null) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("IBroadcastCoreFragment");
                if (fragmentFindFragmentByTag != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                Bundle bundle = this.a.LIZIZ().LJIIJ;
                IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class);
                final InterfaceC1453780npF interfaceC1453780npF = this.b;
                final InterfaceC1450170njQ interfaceC1450170njQ = this.c;
                Fragment fragmentCreateLiveBroadcastFragment = iBroadcastService.createLiveBroadcastFragment(new C1453060no5(interfaceC1453780npF, interfaceC1450170njQ) { // from class: X.0no4
                    public final InterfaceC1453780npF a;
                    public final InterfaceC1450170njQ b;

                    @Override // X.C1453060no5, X.C0QK2
                    public final InterfaceC1450170njQ Fe() {
                        return this.b;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final InterfaceC639450Ovs vG() {
                        InterfaceC1450170njQ interfaceC1450170njQ2 = this.b;
                        if (interfaceC1450170njQ2 != null) {
                            return interfaceC1450170njQ2.getLiveStream();
                        }
                        return null;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void hideInteractionFragment() {
                        InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) this.a.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class));
                        if (interfaceC1452980nnx != null) {
                            interfaceC1452980nnx.hideInteractionFragment();
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void m0() {
                        InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) this.a.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class));
                        if (interfaceC1452980nnx != null) {
                            interfaceC1452980nnx.m0();
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void stopLive() {
                        InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) this.a.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class));
                        if (interfaceC1452980nnx != null) {
                            interfaceC1452980nnx.stopLive();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1453780npF, "inst");
                        this.a = interfaceC1453780npF;
                        this.b = interfaceC1450170njQ;
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void updateSmallIllegalDialog(boolean z, CharSequence charSequence, CharSequence charSequence2) {
                        InterfaceC1452980nnx interfaceC1452980nnx = (InterfaceC1452980nnx) this.a.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1452980nnx.class));
                        if (interfaceC1452980nnx != null) {
                            interfaceC1452980nnx.updateSmallIllegalDialog(z, charSequence, charSequence2);
                        }
                    }

                    @Override // X.C1453060no5, X.C0QK2
                    public final void e2(Bundle bundle2, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) {
                        InterfaceC1453070no6 interfaceC1453070no6 = (InterfaceC1453070no6) this.a.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC1453070no6.class));
                        if (interfaceC1453070no6 != null) {
                            interfaceC1453070no6.e2(bundle2, str, charSequence, charSequence2, charSequence3, i);
                        }
                    }
                }, this.a.LIZIZ().LJIIL, bundle);
                if (fragmentCreateLiveBroadcastFragment instanceof InterfaceC1453740npB) {
                    this.d = (InterfaceC1453740npB) fragmentCreateLiveBroadcastFragment;
                }
                FragmentTransaction fragmentTransactionBeginTransaction2 = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.e82, fragmentCreateLiveBroadcastFragment, "IBroadcastCoreFragment");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
        }
    }

    @Override // X.InterfaceC1453990npa
    public final void LJJIIZI(int i) {
        InterfaceC1453740npB interfaceC1453740npB = this.d;
        if (interfaceC1453740npB != null) {
            interfaceC1453740npB.LJJIIZI(i);
        }
    }

    @Override // X.InterfaceC1453990npa
    public final void LJJJJIZL(int i) {
        InterfaceC1453740npB interfaceC1453740npB = this.d;
        if (interfaceC1453740npB != null) {
            interfaceC1453740npB.LJJJJIZL(i);
        }
    }

    public C1453620noz(C1453840npL envInitService, InterfaceC1453780npF inst, InterfaceC1450170njQ streamFragmentManagerService, C1453630np0 roomService) {
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(streamFragmentManagerService, "streamFragmentManagerService");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = envInitService;
        this.b = inst;
        this.c = streamFragmentManagerService;
    }
}
