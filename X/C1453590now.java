package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0now, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453590now implements C07VH, InterfaceC638270Oty, InterfaceC1453070no6 {
    public final InterfaceC1453780npF a;
    public final C1453840npL b;
    public final C1453630np0 c;
    public final C1453620noz d;
    public final String e;
    public InterfaceC1454110npm f;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.LJII(Reflection.getOrCreateKotlinClass(InterfaceC1453070no6.class), this.a.getScope());
    }

    public C1453590now(InterfaceC1453780npF inst, C1453840npL envInitService, C1453630np0 roomStatusService, C1453620noz pusherFragmentService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        Intrinsics.checkNotNullParameter(roomStatusService, "roomStatusService");
        Intrinsics.checkNotNullParameter(pusherFragmentService, "pusherFragmentService");
        this.a = inst;
        this.b = envInitService;
        this.c = roomStatusService;
        this.d = pusherFragmentService;
        this.e = "BroadcastEndFragmentService";
    }

    @Override // X.InterfaceC1453070no6
    public final void e2(Bundle bundle, String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn1;
        Bundle bundle2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn12;
        View viewFindViewById;
        InterfaceC1453740npB interfaceC1453740npB;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoFn13;
        Bundle arguments = null;
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setCurrentRoom(null);
        ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).setStreamerRoom(null);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        if (ServiceManager.getService(IHostGameCP.class) != null) {
            ((IHostGameCP) ServiceManager.LJIIJ(IHostGameCP.class)).LLZIL();
        }
        DataCenter dataCenter = this.a.getDataCenter();
        if (i == 112) {
            if (C1433410nIO.LIZ.getValue().booleanValue()) {
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1702306eoFn13 = roomContextLIZLLL.Fn1()) != null) {
                    interfaceC1702306eoFn13.LIZLLL(Boolean.TRUE);
                }
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("key_live_broadcast_hot_restart_state", 3);
                    return;
                }
                return;
            }
        } else if (i == 113) {
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL2 != null && (interfaceC1702306eoFn1 = roomContextLIZLLL2.Fn1()) != null) {
                interfaceC1702306eoFn1.LIZLLL(Boolean.TRUE);
            }
            if (dataCenter != null) {
                dataCenter.lambda$put$1("key_vip_broadcast_restart_state", 6);
                return;
            }
            return;
        }
        InterfaceC1454110npm interfaceC1454110npm = this.f;
        if (interfaceC1454110npm == null || (bundle2 = interfaceC1454110npm.getArguments()) == null) {
            bundle2 = new Bundle();
        }
        if (this.f == null) {
            ALogger.d(this.e, "room close new LiveBroadcastEndFragment");
            InterfaceC1454110npm interfaceC1454110npmCreateLiveBroadcastEndFragment = ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).createLiveBroadcastEndFragment();
            this.f = interfaceC1454110npmCreateLiveBroadcastEndFragment;
            if (interfaceC1454110npmCreateLiveBroadcastEndFragment != null) {
                interfaceC1454110npmCreateLiveBroadcastEndFragment.setArguments(bundle2);
            }
        }
        InterfaceC1454110npm interfaceC1454110npm2 = this.f;
        if (interfaceC1454110npm2 != null) {
            arguments = interfaceC1454110npm2.getArguments();
        }
        if (!Intrinsics.areEqual(bundle2, arguments)) {
            ALogger.e(this.e, "fragment args bundle set, and still get null");
        }
        bundle2.putString("live_end_banned_url", str);
        bundle2.putCharSequence("live_end_banned_title", charSequence);
        bundle2.putCharSequence("live_end_banned_reason", charSequence2);
        bundle2.putCharSequence("live_end_banned_content", charSequence3);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        FragmentActivity activity = this.a.getActivity();
        InterfaceC1454110npm interfaceC1454110npm3 = this.f;
        if (interfaceC1454110npm3 != null) {
            C1453620noz c1453620noz = this.d;
            if (c1453620noz != null && (interfaceC1453740npB = c1453620noz.d) != null) {
                interfaceC1453740npB.jd();
            }
            ((C1450030njC) interfaceC1454110npm3).BV(activity, this.c.d);
        }
        C1453030no2 c1453030no2LJFF = this.a.LJFF();
        if (c1453030no2LJFF != null && (viewFindViewById = c1453030no2LJFF.findViewById(R.id.hp1)) != null) {
            viewFindViewById.setVisibility(0);
        }
        Intrinsics.checkNotNull(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentById(R.id.hp1) == null) {
            try {
                Field declaredField = supportFragmentManager.getClass().getDeclaredField("mAdded");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(supportFragmentManager);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<androidx.fragment.app.Fragment>");
                Iterator it = ((ArrayList) obj).iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (((Fragment) next) instanceof InterfaceC1454110npm) {
                        ALogger.e(this.e, "multiple LiveBroadcastEndFragment found.");
                        return;
                    }
                }
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.v2.se.BroadcastEndFragmentService", "slivenddi", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NoSuchFieldException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.bro.v2.se.BroadcastEndFragmentService", "slivenddi", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.bro.v2.se.BroadcastEndFragmentService", "slivenddi", "java/lang/Exception", ProfileManager.VERSION);
                String str2 = this.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showLiveEndDialog:");
                sb.append(e3);
                ALogger.e(str2, StringBuilderCache.release(sb));
            }
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                Fragment fragment = (Fragment) this.f;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.add(R.id.hp1, fragment);
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.bro.v2.se.BroadcastEndFragmentService", "slivenddi", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.e);
                sb2.append("add LiveBroadcastEndFragment");
                ALogger.e(StringBuilderCache.release(sb2), th.toString());
            }
        }
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL3 != null && (interfaceC1702306eoFn12 = roomContextLIZLLL3.Fn1()) != null) {
            interfaceC1702306eoFn12.LIZLLL(Boolean.TRUE);
        }
    }
}
