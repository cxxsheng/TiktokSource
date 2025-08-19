package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.session.virtual.business;

import X.AbstractC274680Ait;
import X.C04Q7;
import X.C04QA;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C271890AeO;
import X.C273970Ahk;
import X.C274030Ahq;
import X.C274040Ahr;
import X.C274670Ais;
import X.C274690Aiu;
import X.InterfaceC272480AfL;
import X.InterfaceC272500AfN;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SessionRoomConnectionBusiness extends C04Q7<C274040Ahr> {
    public final FragmentManager b;
    public C274670Ais c;
    public C274690Aiu d;

    @Override // X.C04Q5
    public final String LIZ() {
        return "RoomSessionTaskConst_live_session_room_connection";
    }

    @Override // X.C04Q5
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return new C274040Ahr();
    }

    public SessionRoomConnectionBusiness(FragmentManager fragmentManager) {
        this.b = fragmentManager;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r0v5, types: [R extends com.bytedance.android.livesdk.room.data.LiveContext, T extends com.bytedance.android.livesdk.room.data.LiveContext] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Ais, X.0BC0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Aiu, X.0BC0] */
    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJII(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C271890AeO c271890AeO = (C271890AeO) context.LIZIZ("RoomSessionTaskConst_live_room_container_data");
        ?? r1 = new AbstractC274680Ait(c271890AeO, this.b) { // from class: X.0Ais
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SingleRoomLoadTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.MAIN;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                FrameLayout frameLayout;
                Bundle bundle;
                String string;
                String string2;
                Bundle bundle2;
                InterfaceC272480AfL interfaceC272480AfL;
                String string3;
                String str;
                Bundle bundle3;
                long j;
                Bundle bundle4;
                FragmentTransaction fragmentTransactionBeginTransaction;
                Bundle bundle5;
                int i;
                boolean z;
                Bundle bundle6;
                Bundle bundle7;
                Bundle arguments;
                String str2;
                String str3;
                Bundle bundle8;
                Bundle bundle9;
                InterfaceC1117404In interfaceC1117404In;
                String str4 = this.LJIIIIZZ;
                if (str4 != null) {
                    int iHashCode = str4.hashCode();
                    C272950Ag6 c272950Ag6 = null;
                    C04JT c04jt = null;
                    if (iHashCode != 1077239648) {
                        if (iHashCode != 1079760677) {
                            if (iHashCode == 1526033189 && str4.equals("action_select")) {
                                InterfaceC275220Ajl interfaceC275220AjlLJII = LJII();
                                if (interfaceC275220AjlLJII != null) {
                                    interfaceC275220AjlLJII.onSelected(true);
                                }
                                Fragment fragmentLJIIIIZZ = LJIIIIZZ();
                                if (fragmentLJIIIIZZ != null) {
                                    fragmentLJIIIIZZ.setUserVisibleHint(true);
                                }
                                InterfaceC275220Ajl interfaceC275220AjlLJII2 = LJII();
                                if (interfaceC275220AjlLJII2 != null) {
                                    interfaceC275220AjlLJII2.updateCurrentController();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (!str4.equals("action_create")) {
                            return;
                        }
                        C274040Ahr c274040AhrLJ = LJ();
                        if (c274040AhrLJ != null && c274040AhrLJ.LIZJ != null) {
                            return;
                        }
                        C1161304Zk c1161304ZkLJI = LJI();
                        if (c1161304ZkLJI != null) {
                            c04jt = (C04JT) c1161304ZkLJI.LIZ(C04JT.class);
                        }
                        C274040Ahr c274040AhrLJ2 = LJ();
                        if (c274040AhrLJ2 == null) {
                            return;
                        }
                        c274040AhrLJ2.LIZJ = new C1116904Ii(c04jt);
                        return;
                    }
                    if (!str4.equals("action_commit")) {
                        return;
                    }
                    Fragment fragmentLJIIIIZZ2 = LJIIIIZZ();
                    if (fragmentLJIIIIZZ2 != null && fragmentLJIIIIZZ2.isAdded()) {
                        return;
                    }
                    C271890AeO c271890AeO2 = this.LJI;
                    if (c271890AeO2 != null) {
                        frameLayout = c271890AeO2.LJIIIZ;
                    } else {
                        frameLayout = null;
                    }
                    Fragment fragmentLJIIIIZZ3 = LJIIIIZZ();
                    if (frameLayout == null || fragmentLJIIIIZZ3 == null) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1161304Zk c1161304ZkLJI2 = LJI();
                    if (c1161304ZkLJI2 != null) {
                        bundle = c1161304ZkLJI2.LJIILJJIL;
                    } else {
                        bundle = null;
                    }
                    fragmentLJIIIIZZ3.setArguments(bundle);
                    InterfaceC275220Ajl interfaceC275220AjlLJII3 = LJII();
                    if (interfaceC275220AjlLJII3 != null) {
                        C271890AeO c271890AeO3 = this.LJI;
                        if (c271890AeO3 != null) {
                            interfaceC1117404In = c271890AeO3.LJJIIJZLJL;
                        } else {
                            interfaceC1117404In = null;
                        }
                        interfaceC275220AjlLJII3.setLiveRoomListener(interfaceC1117404In);
                    }
                    Bundle arguments2 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments2 != null) {
                        arguments2.putInt("rts_preload_state", 0);
                    }
                    C1161304Zk c1161304ZkLJI3 = LJI();
                    String str5 = "";
                    if (c1161304ZkLJI3 == null || (bundle9 = c1161304ZkLJI3.LJIILJJIL) == null || (string = bundle9.getString("live.intent.extra.ENTER_LIVE_SOURCE")) == null) {
                        string = "";
                    }
                    Bundle arguments3 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments3 != null) {
                        arguments3.putString("live.intent.extra.ENTER_LIVE_SOURCE", string);
                    }
                    C1161304Zk c1161304ZkLJI4 = LJI();
                    if (c1161304ZkLJI4 == null || (bundle8 = c1161304ZkLJI4.LJIILJJIL) == null || (string2 = bundle8.getString("extra_room_business_extra", "")) == null) {
                        string2 = "";
                    }
                    Bundle arguments4 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments4 != null) {
                        C1161304Zk c1161304ZkLJI5 = LJI();
                        if (c1161304ZkLJI5 == null || (str3 = c1161304ZkLJI5.LJ) == null) {
                            str3 = "";
                        }
                        arguments4.putString("enter_from_merge", str3);
                    }
                    Bundle arguments5 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments5 != null) {
                        C1161304Zk c1161304ZkLJI6 = LJI();
                        if (c1161304ZkLJI6 != null && (str2 = c1161304ZkLJI6.LJFF) != null) {
                            str5 = str2;
                        }
                        arguments5.putString("enter_method", str5);
                    }
                    Bundle arguments6 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments6 != null) {
                        arguments6.putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", jCurrentTimeMillis);
                    }
                    Bundle arguments7 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments7 != null) {
                        arguments7.putString("extra_room_business_extra", string2);
                    }
                    Bundle arguments8 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments8 != null) {
                        arguments8.putLong("live.intent.extra.EXTRA_LIVE_PLAY_FRAGMENT_CREATE", jCurrentTimeMillis);
                    }
                    Bundle arguments9 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments9 != null) {
                        arguments9.putBoolean("first_enter_room", true);
                    }
                    Bundle arguments10 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments10 != null) {
                        arguments10.putBoolean("first_enter_for_radio", true);
                    }
                    C271890AeO c271890AeO4 = this.LJI;
                    if (c271890AeO4 != null && (bundle7 = c271890AeO4.LIZJ) != null && (arguments = fragmentLJIIIIZZ3.getArguments()) != null) {
                        RoomBundleUtilsKt.putEnterLiveExtra(arguments, bundle7);
                    }
                    Bundle arguments11 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments11 != null) {
                        C1161304Zk c1161304ZkLJI7 = LJI();
                        if (c1161304ZkLJI7 != null && (bundle6 = c1161304ZkLJI7.LJIILJJIL) != null) {
                            z = bundle6.getBoolean("adapting_bottom", false);
                        } else {
                            z = false;
                        }
                        arguments11.putBoolean("adapting_bottom", z);
                    }
                    Bundle arguments12 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments12 != null) {
                        arguments12.putInt("extra_live_room_draw_index", 0);
                    }
                    C1161304Zk c1161304ZkLJI8 = LJI();
                    if (c1161304ZkLJI8 != null && (bundle5 = c1161304ZkLJI8.LJIILJJIL) != null && (i = bundle5.getInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", -1)) != -1) {
                        C1503405np.LIZJ = true;
                        Bundle arguments13 = fragmentLJIIIIZZ3.getArguments();
                        if (arguments13 != null) {
                            arguments13.putInt("live.intent.extra.DESIRED_TOP_SPACE_HEIGHT", i);
                        }
                    } else {
                        C1503405np.LIZJ = false;
                    }
                    Bundle arguments14 = fragmentLJIIIIZZ3.getArguments();
                    if (arguments14 != null) {
                        arguments14.putBoolean("extra_from_live_room_fragment", true);
                    }
                    C1161304Zk c1161304ZkLJI9 = LJI();
                    if (c1161304ZkLJI9 != null) {
                        bundle2 = c1161304ZkLJI9.LJIILJJIL;
                    } else {
                        bundle2 = null;
                    }
                    C271460Adh.LJII(bundle2, LJII());
                    Fragment fragmentLJIIIIZZ4 = LJIIIIZZ();
                    if (fragmentLJIIIIZZ4 != null) {
                        fragmentLJIIIIZZ4.setUserVisibleHint(false);
                    }
                    FragmentManager fragmentManager = this.LJII;
                    if (fragmentManager != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                        fragmentTransactionBeginTransaction.add(frameLayout.getId(), fragmentLJIIIIZZ3);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                    C1161304Zk c1161304ZkLJI10 = LJI();
                    if (c1161304ZkLJI10 == null || (interfaceC272480AfL = (InterfaceC272480AfL) c1161304ZkLJI10.LIZ(InterfaceC272480AfL.class)) == null) {
                        return;
                    }
                    C1161304Zk c1161304ZkLJI11 = LJI();
                    if (c1161304ZkLJI11 != null && (bundle4 = c1161304ZkLJI11.LJIILJJIL) != null) {
                        string3 = bundle4.getString("live.intent.extra.ENTER_LIVE_SOURCE");
                    } else {
                        string3 = null;
                    }
                    C271890AeO c271890AeO5 = this.LJI;
                    if (c271890AeO5 != null) {
                        str = c271890AeO5.LJIJJ;
                        bundle3 = c271890AeO5.LIZJ;
                    } else {
                        str = null;
                        bundle3 = null;
                    }
                    C1161304Zk c1161304ZkLJI12 = LJI();
                    if (c1161304ZkLJI12 != null) {
                        j = c1161304ZkLJI12.LIZLLL;
                    } else {
                        j = 0;
                    }
                    C271890AeO c271890AeO6 = this.LJI;
                    if (c271890AeO6 != null) {
                        c272950Ag6 = c271890AeO6.LJJIIJ;
                    }
                    interfaceC272480AfL.Mj1(j, bundle3, c272950Ag6, string3, str);
                }
            }
        };
        ?? r0 = this.a;
        if (r0 != 0) {
            r1.LJFF = r0;
        }
        this.c = r1;
        ?? r12 = new AbstractC274680Ait(c271890AeO, this.b) { // from class: X.0Aiu
            @Override // X.InterfaceC2270431Dn4
            public final String taskID() {
                return "SingleRoomReleaseTask";
            }

            @Override // X.InterfaceC2270431Dn4
            public final LiveTaskType taskType() {
                return LiveTaskType.BOOT;
            }

            @Override // X.InterfaceC2270431Dn4
            public final void run() {
                Fragment fragmentLJIIIIZZ;
                FragmentTransaction fragmentTransactionBeginTransaction;
                String str = this.LJIIIIZZ;
                if (str != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -358338831) {
                        if (iHashCode != 1583723627) {
                            if (iHashCode == 1847461549 && str.equals("action_pause")) {
                                LJIIIZ(Lifecycle.State.STARTED);
                                return;
                            }
                            return;
                        }
                        if (!str.equals("action_stop")) {
                            return;
                        }
                        LJIIIZ(Lifecycle.State.CREATED);
                        return;
                    }
                    if (!str.equals("action_destroy") || (fragmentLJIIIIZZ = LJIIIIZZ()) == null) {
                        return;
                    }
                    fragmentLJIIIIZZ.setUserVisibleHint(false);
                    FragmentManager fragmentManager = this.LJII;
                    if (fragmentManager == null || (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) == null) {
                        return;
                    }
                    fragmentTransactionBeginTransaction.remove(fragmentLJIIIIZZ);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            }
        };
        ?? r02 = this.a;
        if (r02 != 0) {
            r12.LJFF = r02;
        }
        this.d = r12;
        C274030Ahq c274030Ahq = new C274030Ahq((C274040Ahr) r02, c271890AeO, context);
        final C274040Ahr c274040Ahr = (C274040Ahr) this.a;
        C273970Ahk c273970Ahk = new C273970Ahk(c274040Ahr) { // from class: X.0Ahs
            public final C274040Ahr a;

            @Override // X.InterfaceC272500AfN
            public final InterfaceC275220Ajl getCurrentFragment() {
                C274040Ahr c274040Ahr2 = this.a;
                if (c274040Ahr2 != null) {
                    return c274040Ahr2.LIZJ;
                }
                return null;
            }

            {
                this.a = c274040Ahr;
            }
        };
        context.LIZJ(InterfaceC272480AfL.class, c274030Ahq);
        context.LIZJ(InterfaceC272500AfN.class, c273970Ahk);
        ArrayList arrayList = new ArrayList();
        C274670Ais c274670Ais = this.c;
        if (c274670Ais != null) {
            c274670Ais.LJIIIIZZ = "action_create";
            arrayList.add(c274670Ais);
        }
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LIZLLL(C1161304Zk context, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerScrollLifecycle != null) {
            C04QA.LJFF(containerScrollLifecycle, new ALambdaS531S0200000_6(this, (SessionRoomConnectionBusiness) arrayList, (List<C0BC0<C1161304Zk, ?>>) 33));
        }
        return arrayList;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle != null) {
            C04QA.LJII(containerLifecycle, new ALambdaS531S0200000_6(this, (SessionRoomConnectionBusiness) arrayList, (List<C0BC0<C1161304Zk, ?>>) 34));
            C04QA.LJI(containerLifecycle, new ALambdaS531S0200000_6(this, (SessionRoomConnectionBusiness) arrayList, (List<C0BC0<C1161304Zk, ?>>) 35));
            C04QA.LJIIIZ(containerLifecycle, new ALambdaS531S0200000_6(this, (SessionRoomConnectionBusiness) arrayList, (List<C0BC0<C1161304Zk, ?>>) 36));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS531S0200000_6(this, (SessionRoomConnectionBusiness) arrayList, (List<C0BC0<C1161304Zk, ?>>) 37));
        }
        return arrayList;
    }
}
