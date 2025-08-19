package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_REPLAY_CLEAR_BACK_STACK;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdkapi.depend.event.LiveRoomHostEvent;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.ExternalRoomExitReason;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282520AvX extends C04YA implements InterfaceC282640Avj, C04ZY {
    public static final /* synthetic */ int d = 0;
    public InterfaceC282530AvY c;

    @Override // X.InterfaceC282640Avj
    public final void G6(Bundle bundle, Bundle bundle2) {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void H8(long j, ExternalRoomExitReason externalRoomExitReason) {
    }

    @Override // X.InterfaceC282640Avj
    public final String JU() {
        return "";
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ boolean LJJJJL() {
        return false;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ C078C LLJLIL() {
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void Pn() {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void Td() {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final boolean bM() {
        return false;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void d7(C776450URc c776450URc, String str) {
    }

    @Override // X.InterfaceC282640Avj
    public final void forceSmoothExit() {
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC275220Ajl getCurrentFragment() {
        return null;
    }

    @Override // X.InterfaceC282640Avj
    public final int getCurrentPosition() {
        return -1;
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC282640Avj getRealAction() {
        return this;
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/vs_host/ReplayDelegateFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplayDelegateFragment";
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void gi(String str) {
    }

    @Override // X.InterfaceC282640Avj
    public final void h7() {
    }

    @Override // X.InterfaceC282640Avj
    public final void onUserLeaveHint() {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void prePrepare(String str) {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void prePullStream(boolean z, String str) {
        throw null;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void rw(C273730AhM c273730AhM) {
    }

    @Override // X.InterfaceC282640Avj
    public final Fragment self() {
        return this;
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void tN(Room room) {
    }

    @Override // X.InterfaceC282640Avj
    public final /* synthetic */ void updateStartTimeForLog(long j) {
        throw null;
    }

    @Override // X.C04ZY
    public final void D0() {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != null) {
            interfaceC282530AvY.D0();
        }
    }

    @Override // X.InterfaceC282640Avj
    public final InterfaceC1121404Kb QG() {
        return new C04ZW(this);
    }

    @Override // X.InterfaceC282640Avj
    public final boolean isNestedOutside() {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY == null || !interfaceC282530AvY.isNestedOutside()) {
            return false;
        }
        return true;
    }

    @Override // X.C04ZY
    public final boolean onBackPressed() {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY == null || !interfaceC282530AvY.onBackPressed()) {
            return false;
        }
        return true;
    }

    public C282520AvX() {
        if (getArguments() == null) {
            setArguments(new Bundle());
        }
    }

    @Override // X.InterfaceC282640Avj
    public final C04OO f7() {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        final C071D c071dF7 = null;
        if (interfaceC282530AvY == null || interfaceC282530AvY.f7() == null) {
            return null;
        }
        InterfaceC282530AvY interfaceC282530AvY2 = this.c;
        if (interfaceC282530AvY2 != null) {
            c071dF7 = interfaceC282530AvY2.f7();
        }
        return new C04OO(c071dF7) { // from class: X.071E
            public final C071D LIZ;

            @Override // X.C04OO
            public final /* synthetic */ boolean LIZIZ(long j) {
                return false;
            }

            @Override // X.C04OO
            public final /* synthetic */ boolean LIZJ(String str, boolean z) {
                return false;
            }

            @Override // X.C04OO
            public final boolean LIZ() {
                return this.LIZ.LIZ();
            }

            @Override // X.C04OO
            public final void exitRoom() {
                this.LIZ.exitRoom();
            }

            {
                this.LIZ = c071dF7;
            }
        };
    }

    @Override // X.InterfaceC282640Avj
    public final C04K2 g7() {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        final IReplayRoomEventListener iReplayRoomEventListenerG7 = null;
        if (interfaceC282530AvY == null || interfaceC282530AvY.g7() == null) {
            return null;
        }
        InterfaceC282530AvY interfaceC282530AvY2 = this.c;
        if (interfaceC282530AvY2 != null) {
            iReplayRoomEventListenerG7 = interfaceC282530AvY2.g7();
        }
        return new C04K2(iReplayRoomEventListenerG7) { // from class: X.0Awd
            public final IReplayRoomEventListener LIZ;

            @Override // X.C04K2
            public final /* synthetic */ void LIZIZ(int i, String str) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LIZJ(int i, String str) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJ(int i, String str) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJI() {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIIJ(String str, String str2) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIIJJI() {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIILIIL() {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIILJJIL(long j, EndReason endReason) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIILL(long j) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIILLIIL(Boolean bool) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIIZILJ(String str) {
            }

            @Override // X.C04K2
            public final void LJIJ(Room room) {
            }

            @Override // X.C04K2
            public final /* synthetic */ void LJIJJ(long j, EndReason endReason) {
            }

            @Override // X.C04K2
            public /* bridge */ /* synthetic */ void onDispatchLiveRoomHostEvent(LiveRoomHostEvent liveRoomHostEvent) {
                C282610Avg.LIZ(this, liveRoomHostEvent);
            }

            @Override // X.C04K2
            public final void LJFF() {
                this.LIZ.LJFF();
            }

            @Override // X.C04K2
            public final void LJII() {
                this.LIZ.LJII();
            }

            @Override // X.C04K2
            public final void LJIIIIZZ() {
                this.LIZ.LJIIIIZZ();
            }

            {
                this.LIZ = iReplayRoomEventListenerG7;
            }

            @Override // X.C04K2
            public final void LIZ(long j) {
                this.LIZ.LIZ(j);
            }

            @Override // X.C04K2
            public final void LIZLLL(boolean z) {
                this.LIZ.LIZLLL(z);
            }

            @Override // X.C04K2
            public final void LJIJI(Room room) {
                this.LIZ.onEnterRoom(room);
            }

            @Override // X.C04K2
            public final void onConfigurationChanged(Configuration configuration) {
                this.LIZ.onConfigurationChanged(configuration);
            }

            @Override // X.C04K2
            public final void LJIIIZ(View view, View view2) {
                this.LIZ.LJIIIZ(view, view2);
            }

            @Override // X.C04K2
            public final void LJIIL(boolean z, View view, View view2, View view3) {
                this.LIZ.LJIIL(z, view, view2, view3);
            }
        };
    }

    @Override // X.InterfaceC282640Avj
    public final void e7(String str) {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != null) {
            interfaceC282530AvY.e7(str);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void setNestedOutside(boolean z) {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != null) {
            interfaceC282530AvY.setNestedOutside(z);
        }
    }

    @Override // X.InterfaceC282640Avj
    public final void stopRoom(String str) {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != null) {
            interfaceC282530AvY.n1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0751] */
    @Override // X.InterfaceC282640Avj
    public final void jA(final C04OO c04oo) {
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != 0) {
            interfaceC282530AvY.cp(new C071D() { // from class: X.0751
                @Override // X.C071D
                public final boolean LIZ() {
                    return c04oo.LIZ();
                }

                @Override // X.C071D
                public final void exitRoom() {
                    c04oo.exitRoom();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.04K6] */
    @Override // X.InterfaceC282640Avj
    public final void nc(final C04K2 c04k2) {
        InterfaceC282530AvY interfaceC282530AvY;
        if (c04k2 != null && (interfaceC282530AvY = this.c) != 0) {
            interfaceC282530AvY.Hf(new IReplayRoomEventListener() { // from class: X.04K6
                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LJFF() {
                    c04k2.LJFF();
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LJII() {
                    c04k2.LJII();
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LJIIIIZZ() {
                    c04k2.LJIIIIZZ();
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LIZ(long j) {
                    c04k2.LIZ(j);
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LIZLLL(boolean z) {
                    c04k2.LIZLLL(z);
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void onConfigurationChanged(Configuration configuration) {
                    c04k2.onConfigurationChanged(configuration);
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void onEnterRoom(IRoom iRoom) {
                    Room room;
                    C04K2 c04k22 = c04k2;
                    if (iRoom instanceof Room) {
                        room = (Room) iRoom;
                    } else {
                        room = null;
                    }
                    c04k22.LJIJI(room);
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LJIIIZ(View view, View view2) {
                    c04k2.LJIIIZ(view, view2);
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.api.IReplayRoomEventListener
                public final void LJIIL(boolean z, View view, View view2, View view3) {
                    c04k2.LJIIL(z, view, view2, view3);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Fragment fragmentSelf;
        Bundle arguments;
        super.onActivityCreated(bundle);
        InterfaceC282530AvY interfaceC282530AvY = this.c;
        if (interfaceC282530AvY != null && (fragmentSelf = interfaceC282530AvY.self()) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (arguments = fragmentSelf.getArguments()) != null) {
                arguments.putAll(arguments2);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.tib, fragmentSelf, "ReplayPlayFragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (LIVE_REPLAY_CLEAR_BACK_STACK.INSTANCE.getValue().booleanValue()) {
            LiveBackRoomStackManager.LJ().clear();
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be0, viewGroup, false);
    }
}
