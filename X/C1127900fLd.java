package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.EcomData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCartV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.pendant.atom.impl.setting.PendantVideoInfoThreadPool;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0fLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127900fLd implements InterfaceC1127790fLS {
    public boolean LIZ;
    public final CopyOnWriteArrayList<InterfaceC1127810fLU> LIZIZ = new CopyOnWriteArrayList<>();
    public final ExecutorService LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public C1127910fLe LIZLLL;

    @Override // X.InterfaceC1127790fLS
    public final C1127910fLe LIZ() {
        C1127910fLe c1127910fLe = this.LIZLLL;
        if (c1127910fLe != null) {
            return new C1127910fLe(c1127910fLe.LIZ, c1127910fLe.LIZIZ, c1127910fLe.LIZJ);
        }
        return null;
    }

    public static String LIZJ(Room room) {
        RoomCartV2 roomCartV2;
        if (room == null) {
            return "";
        }
        EcomData ecomData = room.ecomData;
        if (ecomData != null && (roomCartV2 = ecomData.roomCartV2) != null && roomCartV2.showCart == 1) {
            return "shopping";
        }
        RoomCart roomCart = room.roomCart;
        if (roomCart != null && roomCart.showCart == 1) {
            return "shopping";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // X.InterfaceC1127790fLS
    public final void LIZIZ(C1127800fLT listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZ) {
            this.LIZ = true;
            if (!EventBusWrapper.isRegistered(this)) {
                C1102220egD.LIZJ("LiveRoomInfoAtomService", "eventbus register");
                EventBusWrapper.register(this);
            }
            Object obj = C1101980efp.LIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
            if (obj == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getService not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class).getQualifiedName());
                C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
            }
            if (!(obj instanceof InterfaceC1127930fLg)) {
                obj = null;
            }
            InterfaceC1127930fLg interfaceC1127930fLg = (InterfaceC1127930fLg) obj;
            if (interfaceC1127930fLg != null) {
                interfaceC1127930fLg.LIZ(new InterfaceC1102200egB() { // from class: X.0fLf
                    @Override // X.InterfaceC1102200egB
                    public final void LIZ(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1102200egB
                    public final void LIZIZ(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1102200egB
                    public final void LIZLLL(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1102200egB
                    public final void LJ(Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                    }

                    @Override // X.InterfaceC1102200egB
                    public final void LIZJ(Activity activity) {
                        Aweme awemeAl1;
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                            awemeAl1 = C2002107m4.al1(fragmentActivity);
                        } else {
                            awemeAl1 = null;
                        }
                        if (!(activity instanceof InterfaceC20520815Bj)) {
                            if (!(activity instanceof AnonymousClass1463)) {
                                this.LIZ.LIZLLL(null);
                            } else {
                                if (awemeAl1 != null && awemeAl1.isLive()) {
                                    return;
                                }
                                this.LIZ.LIZLLL(null);
                            }
                        }
                    }
                });
            }
            C1102220egD.LIZJ("LiveRoomInfoAtomService", "initService");
        } else {
            C1102220egD.LIZJ("LiveRoomInfoAtomService", "already init");
        }
        this.LIZIZ.add(listener);
    }

    public final void LIZLLL(C1127910fLe c1127910fLe) {
        final C1127910fLe c1127910fLe2;
        if (this.LIZLLL == null && c1127910fLe == null) {
            return;
        }
        this.LIZLLL = c1127910fLe;
        String str = null;
        if (c1127910fLe == null) {
            c1127910fLe2 = null;
        } else {
            c1127910fLe2 = new C1127910fLe(c1127910fLe.LIZ, c1127910fLe.LIZIZ, c1127910fLe.LIZJ);
        }
        boolean z = true;
        if (((Number) PendantVideoInfoThreadPool.LIZ.getValue()).intValue() != 1) {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLiveRoomInfoChangeInnerWithThreadPool：");
            if (c1127910fLe2 != null) {
                str = c1127910fLe2.LIZJ;
            }
            sb.append(str);
            C1102220egD.LIZJ("LiveRoomInfoAtomService", StringBuilderCache.release(sb));
            this.LIZJ.submit(new Runnable() { // from class: X.0fLW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC1127810fLU> it = this.a.LIZIZ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        try {
                            it.next().LIZ(c1127910fLe2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.LiveRoomInfoAtomService$onLiveRoomInfoChangeInnerWithThreadPool$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLiveRoomInfoChangeInner：");
        if (c1127910fLe2 != null) {
            str = c1127910fLe2.LIZJ;
        }
        sb2.append(str);
        C1102220egD.LIZJ("LiveRoomInfoAtomService", StringBuilderCache.release(sb2));
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0fLV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<InterfaceC1127810fLU> it = this.a.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    try {
                        it.next().LIZ(c1127910fLe2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.ato.im.LiveRoomInfoAtomService$onLiveRoomInfoChangeInner$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }));
    }

    @Subscribe
    public final void onReceiveLiveStartEvent(C779000UaN event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveLiveStartEvent: ");
        Room room = event.LIZ;
        Long lValueOf2 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1102220egD.LIZJ("LiveRoomInfoAtomService", StringBuilderCache.release(sb));
        Room room2 = event.LIZ;
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getRoomId());
        }
        LIZLLL(new C1127910fLe(true, String.valueOf(lValueOf2), LIZJ(event.LIZ)));
    }

    @Subscribe
    public final void onReceiveLiveRoomExitEvent(C986703mg event) {
        Long lValueOf;
        String str;
        String str2;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveLiveRoomExitEvent: ");
        Room room = event.LIZ;
        Long lValueOf3 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        C1127910fLe c1127910fLeLIZ = LIZ();
        if (c1127910fLeLIZ != null) {
            str = c1127910fLeLIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        C1102220egD.LIZJ("LiveRoomInfoAtomService", StringBuilderCache.release(sb));
        if (event.LIZ == null) {
            LIZLLL(null);
            return;
        }
        C1127910fLe c1127910fLeLIZ2 = LIZ();
        if (c1127910fLeLIZ2 != null) {
            str2 = c1127910fLeLIZ2.LIZIZ;
        } else {
            str2 = null;
        }
        Room room2 = event.LIZ;
        if (room2 != null) {
            lValueOf2 = Long.valueOf(room2.getRoomId());
        } else {
            lValueOf2 = null;
        }
        if (Intrinsics.areEqual(str2, String.valueOf(lValueOf2))) {
            Room room3 = event.LIZ;
            if (room3 != null) {
                lValueOf3 = Long.valueOf(room3.getRoomId());
            }
            LIZLLL(new C1127910fLe(false, String.valueOf(lValueOf3), LIZJ(event.LIZ)));
        }
    }
}
