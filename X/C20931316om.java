package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS133S0000000_42;
import Y.AObjectS180S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAdvanceManager$1;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAdvanceManager$2;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkLinkBizDataContext;
import com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20931316om {
    public final IRoom LIZ;
    public final PkLinkBizDataContext LIZIZ;
    public final InterfaceC20896516jA LIZJ;
    public final InterfaceC1487320ohL LIZLLL;
    public final InterfaceC20901816k1 LJ;
    public final InterfaceC1641590siA LJFF;
    public final InterfaceC20897816jN LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public InterfaceC20938716py LJIIIZ;
    public final Lazy LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public Disposable LJIILJJIL;
    public int LJIILL;
    public final CompositeDisposable LJIILLIIL;
    public Disposable LJIIZILJ;
    public Disposable LJIJ;
    public Disposable LJIJI;
    public final AObjectS180S0100000_43 LJIJJ;
    public final AObjectS180S0100000_43 LJIJJLI;
    public final C20940716qI LJIL;
    public final C20931216ol LJJ;

    public final InterfaceC20938316pu LIZIZ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLILIL();
        }
        return null;
    }

    public final InterfaceC20887716hk LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.O();
        }
        return null;
    }

    public final C20924616nh LIZLLL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    public final InterfaceC20923716nY LJ() {
        InterfaceC20862716di interfaceC20862716diLJJZZIII;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 == null || (interfaceC20862716diLJJZZIII = interfaceC20901816k1.LJJZZIII()) == null) {
            return null;
        }
        return interfaceC20862716diLJJZZIII.LJLJLJ();
    }

    public final IPKLinkBizDataService LJFF() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.m();
        }
        return null;
    }

    public final C20903316kG LJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLIIII();
        }
        return null;
    }

    public static boolean LJIIIZ() {
        C210137174y c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj();
        if (c210137174yNj == null || c210137174yNj.LJIILLIIL() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIZILJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LJIJI;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        C210138174z radioLinkService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getRadioLinkService();
        if (radioLinkService != null) {
            radioLinkService.LJIIJ();
        }
    }

    public final boolean LJIIIIZZ() {
        C20903316kG c20903316kGLJI = LJI();
        if (c20903316kGLJI != null && c20903316kGLJI.LJFF() && this.LJIIL) {
            return true;
        }
        C20903316kG c20903316kGLJI2 = LJI();
        if ((c20903316kGLJI2 == null || !c20903316kGLJI2.LJFF()) && this.LJIIJJI) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI() {
        InterfaceC20932416ox interfaceC20932416ox;
        InterfaceC20923716nY interfaceC20923716nYLJ = LJ();
        if (interfaceC20923716nYLJ != null) {
            interfaceC20923716nYLJ.LJLILLLLZI(this.LJJ);
        }
        C20903316kG c20903316kGLJI = LJI();
        if (c20903316kGLJI != null && c20903316kGLJI.LJFF() && (interfaceC20932416ox = this.LIZIZ.h) != null) {
            interfaceC20932416ox.LJIILJJIL();
        }
    }

    public final void LJIILIIL() {
        Disposable disposable;
        C21223317um.LIZJ(4, "PkAdvanceManager", "resetTimerWhenPK", null);
        Disposable disposable2 = this.LJIJI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LJIILJJIL;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        Disposable disposable4 = this.LJIIZILJ;
        if ((disposable4 == null || disposable4.isDisposed()) && ((disposable = this.LJIJ) == null || disposable.isDisposed())) {
            this.LJIILL = 0;
        }
        Disposable disposable5 = this.LJIIZILJ;
        if (disposable5 != null && !disposable5.isDisposed()) {
            return;
        }
        LJIIJJI();
    }

    public final void LJIILL() {
        Disposable disposable = this.LJIIZILJ;
        if (disposable != null) {
            disposable.dispose();
        }
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        long jIntValue = ((Number) C20940816qJ.LJI.getValue(c20940816qJ, C20940816qJ.LIZIZ[4])).intValue() * 1000;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(jIntValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIIZILJ = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 489), 840), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 492), 844));
    }

    public final void LJIILLIIL() {
        Disposable disposable = this.LJIJI;
        if (disposable != null) {
            disposable.dispose();
        }
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        long jLongValue = ((Number) C20940816qJ.LJII.getValue(c20940816qJ, C20940816qJ.LIZIZ[5])).longValue() * 1000;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(jLongValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIJI = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 474), 815), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 475), 818));
    }

    public final void LJIILJJIL() {
        Long lValueOf;
        PkLinkBizDataContext pkLinkBizDataContext = this.LIZIZ;
        pkLinkBizDataContext.getClass();
        if (!pkLinkBizDataContext.y) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ts", System.currentTimeMillis());
        InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
        if (interfaceC20938316puLIZIZ != null) {
            lValueOf = Long.valueOf(interfaceC20938316puLIZIZ.getChannelId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("channel_id", lValueOf);
        jSONObject.put("status", 1);
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        long jIntValue = ((Number) C20951916s6.LJIILLIIL.getValue(c20951916s6, C20951916s6.LIZIZ[14])).intValue();
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableInterval = Observable.interval(0, jIntValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJIILJJIL = observableInterval.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(jSONObject, this, 84), 812));
    }

    public final void LJIIJ(InterfaceC1638720sdX interfaceC1638720sdX) {
        if (interfaceC1638720sdX == null) {
            return;
        }
        C20940816qJ c20940816qJ = C20940816qJ.LIZ;
        c20940816qJ.getClass();
        ReadOnlyProperty readOnlyProperty = C20940816qJ.LJ;
        KProperty<?>[] kPropertyArr = C20940816qJ.LIZIZ;
        if (((Boolean) readOnlyProperty.getValue(c20940816qJ, kPropertyArr[2])).booleanValue() && (interfaceC1638720sdX instanceof ILinkMicBattleMessageBridge)) {
            LJIILIIL();
        }
        if (((Boolean) readOnlyProperty.getValue(c20940816qJ, kPropertyArr[2])).booleanValue() && (interfaceC1638720sdX instanceof IProfitGameStatusMessageBridget) && ((IProfitGameStatusMessage) ((FlexModel) interfaceC1638720sdX).castTo(IProfitGameStatusMessage.class)).getGameStatus() == IProfitGameStatusMessage.GameStatus.BizStart.ordinal()) {
            LJIILIIL();
        }
    }

    public final void LJIIL(String reason) {
        C20901116ju c20901116juR2;
        C20899316jc c20899316jcA0;
        this.LJIILL++;
        LJIJI(reason);
        C20924616nh c20924616nhLIZLLL = LIZLLL();
        if (c20924616nhLIZLLL != null) {
            HashMap map = new HashMap();
            map.put("continuous_timeout_times", String.valueOf(this.LJIILL));
            map.put("send_ack_msg_result", String.valueOf(this.LJIILIIL));
            c20924616nhLIZLLL.LJIJJ("live_pk_connect_timeout", reason, map);
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        if (interfaceC20901816k1 != null && (c20901116juR2 = interfaceC20901816k1.r2()) != null) {
            int i = this.LJIILL;
            Intrinsics.checkNotNullParameter(reason, "reason");
            InterfaceC20901816k1 interfaceC20901816k12 = c20901116juR2.LIZ;
            if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("status", reason);
                linkedHashMap.put("count", String.valueOf(i));
                c20899316jcA0.LJII("live_pk_connect_timeout", linkedHashMap);
            }
        }
        Disposable disposable = this.LJIJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIZILJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.LJIJ;
        if (disposable3 != null) {
            disposable3.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(X.InterfaceC20938716py r14) {
        /*
            r13 = this;
            X.16nY r1 = r13.LJ()
            if (r1 == 0) goto Lb
            X.16ol r0 = r13.LJJ
            r1.LLIZ(r0)
        Lb:
            X.16nY r0 = r13.LJ()
            if (r0 == 0) goto L1f
            boolean r0 = r0.isEngineOn()
            if (r0 == 0) goto L1f
            java.lang.String r1 = "PkAdvanceManager"
            java.lang.String r0 = "startRtcAdvance isEngineOn = true"
            X.C21223317um.LIZLLL(r1, r0)
            return
        L1f:
            if (r14 == 0) goto L2a
            X.16yk r0 = r14.getLiveStream()
            if (r0 == 0) goto L2a
            r0.LJIILJJIL()
        L2a:
            X.16nY r1 = r13.LJ()
            if (r1 == 0) goto L35
            X.16ol r0 = r13.LJJ
            r1.LLIZ(r0)
        L35:
            r13.LJIIIZ = r14
            boolean r4 = r13.LJIIIIZZ()
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = r13.LJFF()
            r2 = 1
            r3 = 0
            if (r0 == 0) goto Lee
            X.16qx r0 = r0.A71()
            if (r0 == 0) goto Lee
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto Lee
            com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService r0 = r13.LJFF()
            if (r0 == 0) goto Lee
            X.16qx r0 = r0.A71()
            if (r0 == 0) goto Lee
            boolean r0 = r0.LIZJ
            if (r0 != 0) goto Lee
            r1 = 1
        L5e:
            X.16kG r0 = r13.LJI()
            if (r0 == 0) goto Lec
            X.16rA r0 = r0.LJJ()
            if (r0 == 0) goto Lec
            boolean r0 = r0.LIZ
            if (r0 != r2) goto Lec
            X.16kG r0 = r13.LJI()
            if (r0 == 0) goto Lec
            X.16rA r0 = r0.LJJ()
            if (r0 == 0) goto Lec
            boolean r0 = r0.LIZIZ
            if (r0 != 0) goto Lec
        L7e:
            r8 = 0
            if (r2 != 0) goto Lea
            X.16k1 r0 = r13.LJ
            if (r0 == 0) goto Lea
            com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext r0 = r0.k2()
            if (r0 == 0) goto Lea
            androidx.lifecycle.MutableLiveData r0 = r0.e
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IMultiChannelInfoBridge) r0
        L95:
            X.16nY r7 = r13.LJ()
            java.lang.String r2 = ""
            if (r7 == 0) goto Lcb
            if (r14 == 0) goto La4
            X.16yq r8 = new X.16yq
            r8.<init>(r14)
        La4:
            X.16qI r9 = r13.LJIL
            X.16pu r5 = r13.LIZIZ()
            if (r5 == 0) goto Lc1
            java.lang.String r6 = r5.getRtcInfo()
            if (r6 == 0) goto Lc1
            kotlin.Lazy r5 = r13.LJIIJ
            java.lang.Object r5 = r5.getValue()
            r5.getClass()
            java.lang.String r10 = X.C20997716zU.LJ(r6)
            if (r10 != 0) goto Lc2
        Lc1:
            r10 = r2
        Lc2:
            r11 = 1
            X.16p6 r12 = new X.16p6
            r12.<init>(r3, r4, r1, r0)
            r7.LLJJIII(r8, r9, r10, r11, r12)
        Lcb:
            X.16qJ r0 = X.C20940816qJ.LIZ
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto Le9
            X.16nY r1 = r13.LJ()
            if (r1 == 0) goto Le9
            X.16pu r0 = r13.LIZIZ()
            if (r0 == 0) goto Le6
            java.lang.String r0 = r0.getRtcInfo()
            if (r0 == 0) goto Le6
            r2 = r0
        Le6:
            r1.LJJIJ(r2)
        Le9:
            return
        Lea:
            r0 = r8
            goto L95
        Lec:
            r2 = 0
            goto L7e
        Lee:
            r1 = 0
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20931316om.LJIIZILJ(X.16py):void");
    }

    public final void LJIJI(String str) {
        C20902716kA c20902716kAM1;
        InterfaceC20920216mz interfaceC20920216mzLJZ;
        C20962216tl c20962216tlEm0;
        long channelId;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
        InterfaceC20887716hk interfaceC20887716hkLIZJ = LIZJ();
        if (interfaceC20887716hkLIZJ != null) {
            if (interfaceC20887716hkLIZJ.LJLJJLL(4)) {
                C21198317qk.LIZ(R.string.__res_0x7f119b2d, 1);
                InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
                if (interfaceC20901816k1 != null && (interfaceC20932116ouLJLLLLLL = interfaceC20901816k1.LJLLLLLL()) != null) {
                    interfaceC20932116ouLJLLLLLL.LLL(str);
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unload");
            sb.append(str);
            LJIJ(StringBuilderCache.release(sb));
            InterfaceC20901816k1 interfaceC20901816k12 = this.LJ;
            if (interfaceC20901816k12 != null && (interfaceC20920216mzLJZ = interfaceC20901816k12.LJZ()) != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
                InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
                if (interfaceC20938316puLIZIZ != null) {
                    channelId = interfaceC20938316puLIZIZ.getChannelId();
                } else {
                    channelId = 0;
                }
                c20962216tlEm0.LIZJ(new C20931516oo(1, 0, channelId, "unusual_close", str));
            }
            InterfaceC20901816k1 interfaceC20901816k13 = this.LJ;
            if (interfaceC20901816k13 != null && (c20902716kAM1 = interfaceC20901816k13.M1()) != null) {
                c20902716kAM1.LIZ("pkAdvance");
            }
            PkLinkBizDataContext pkLinkBizDataContext = this.LIZIZ;
            KProperty<Object>[] kPropertyArr = C20940316qE.U;
            pkLinkBizDataContext.il1("pkAdvanceManager clearStatusAndReset", false);
            Disposable disposable = this.LJIILJJIL;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.LJIIZILJ;
            if (disposable2 == null) {
                return;
            }
            disposable2.dispose();
        }
    }

    public final void LJIJ(String type) {
        InterfaceC20923716nY interfaceC20923716nYLJ;
        C316830CNi c316830CNiCreateRtcData;
        IRoomSpecificSceneTypeInfo sceneTypeInfo;
        C17G4 roomContext;
        C20902716kA c20902716kAM1;
        C20902216k5 c20902216k5A2;
        InterfaceC20923716nY interfaceC20923716nYLJ2;
        C317130COm c317130COmUQ0 = ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).UQ0();
        if (c317130COmUQ0 != null && c317130COmUQ0.LIZ() && LJIIIZ()) {
            LJIIJJI();
            InterfaceC20923716nY interfaceC20923716nYLJ3 = LJ();
            if (interfaceC20923716nYLJ3 != null) {
                interfaceC20923716nYLJ3.LLILZ();
            }
            if (C21000516zw.LIZ.LIZ() && (interfaceC20923716nYLJ2 = LJ()) != null) {
                interfaceC20923716nYLJ2.LJLLLLLL(false, null, null);
                return;
            }
            return;
        }
        InterfaceC20923716nY interfaceC20923716nYLJ4 = LJ();
        if (interfaceC20923716nYLJ4 == null || !interfaceC20923716nYLJ4.isEngineOn()) {
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
        IRoomBase iRoomBaseSF0 = null;
        if (interfaceC20901816k1 != null && (c20902716kAM1 = interfaceC20901816k1.M1()) != null) {
            Intrinsics.checkNotNullParameter(type, "type");
            InterfaceC20901816k1 interfaceC20901816k12 = c20902716kAM1.LIZIZ;
            if (interfaceC20901816k12 != null && (c20902216k5A2 = interfaceC20901816k12.A2()) != null && c20902216k5A2.LJ() && !Intrinsics.areEqual(type, "Destroy")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("error_msg", type);
                c20902716kAM1.LIZJ("abnormal_stop_rtc", linkedHashMap);
            }
        }
        boolean zR71 = ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).r71();
        InterfaceC20923716nY interfaceC20923716nYLJ5 = LJ();
        if (interfaceC20923716nYLJ5 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pkAdvance");
            sb.append(type);
            interfaceC20923716nYLJ5.LJZL(StringBuilderCache.release(sb), zR71);
        }
        InterfaceC1487320ohL interfaceC1487320ohL = this.LIZLLL;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        if (iRoom != null && (sceneTypeInfo = iRoom.getSceneTypeInfo()) != null && sceneTypeInfo.isLandscapeVerticalRoom() == 1) {
            ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).vZ();
        }
        if (C21000516zw.LIZ.LIZ() && (interfaceC20923716nYLJ = LJ()) != null && (c316830CNiCreateRtcData = interfaceC20923716nYLJ.createRtcData()) != null) {
            c316830CNiCreateRtcData.LJ = false;
            InterfaceC20923716nY interfaceC20923716nYLJ6 = LJ();
            if (interfaceC20923716nYLJ6 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pkAdvance_");
                sb2.append(type);
                interfaceC20923716nYLJ6.LLIIZ(c316830CNiCreateRtcData, StringBuilderCache.release(sb2));
            }
        }
        if (!C20887916hm.LIZ.LIZIZ()) {
            return;
        }
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).pkInviteFailLoadWidget();
    }

    public final void LJII(String str, JSONObject jSONObject) {
        Long lValueOf;
        JSONObject jSONObject2;
        long j;
        InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
        InterfaceC20923716nY interfaceC20923716nYLJ;
        InterfaceC20905016kX interfaceC20905016kXLLJILLL;
        C20903316kG c20903316kGLJI = LJI();
        if (c20903316kGLJI != null && c20903316kGLJI.LJFF()) {
            return;
        }
        C20951916s6 c20951916s6 = C20951916s6.LIZ;
        c20951916s6.getClass();
        if ((((Boolean) C20951916s6.LJIILL.getValue(c20951916s6, C20951916s6.LIZIZ[13])).booleanValue() && !this.LJIIJJI) || this.LJII) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive ");
        sb.append(str);
        sb.append(jSONObject);
        sb.append(',');
        InterfaceC20938316pu interfaceC20938316puLIZIZ = LIZIZ();
        if (interfaceC20938316puLIZIZ != null) {
            lValueOf = Long.valueOf(interfaceC20938316puLIZIZ.getChannelId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb), null);
        if (jSONObject.has("pk_rts_key") || jSONObject.has("pk_rtc_sei_key")) {
            if (jSONObject.has("pk_rts_key")) {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "pk_rts_key");
                Intrinsics.checkNotNull(jSONObject2);
            } else {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "pk_rtc_sei_key");
                Intrinsics.checkNotNull(jSONObject2);
            }
            long j2 = JSONObjectProtectorUtils.getLong(jSONObject2, "channel_id");
            int i = JSONObjectProtectorUtils.getInt(jSONObject2, "status");
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = LIZIZ();
            if (interfaceC20938316puLIZIZ2 != null && interfaceC20938316puLIZIZ2.getChannelId() == j2 && i == 1) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reply ack duration: ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C20924616nh c20924616nhLIZLLL = LIZLLL();
                if (c20924616nhLIZLLL != null) {
                    j = c20924616nhLIZLLL.f;
                } else {
                    j = 0;
                }
                sb2.append(jCurrentTimeMillis - j);
                C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb2), null);
                this.LJII = true;
                Disposable disposable = this.LJIJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                C20924616nh c20924616nhLIZLLL2 = LIZLLL();
                if (c20924616nhLIZLLL2 != null) {
                    c20924616nhLIZLLL2.j = true;
                }
                InterfaceC20887716hk interfaceC20887716hkLIZJ = LIZJ();
                if (interfaceC20887716hkLIZJ == null) {
                    C21223317um.LIZJ(4, "PkAdvanceManager", "service is null", null);
                    return;
                }
                C20924616nh c20924616nhLIZLLL3 = LIZLLL();
                if (c20924616nhLIZLLL3 != null) {
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    c20924616nhLIZLLL3.k = str;
                }
                if (!interfaceC20887716hkLIZJ.LJLJJLL(4)) {
                    this.LIZIZ.b2 = true;
                    C21223317um.LIZJ(4, "PkAdvanceManager", "not in link_mode", null);
                } else {
                    if (!LJIIIZ() && (interfaceC20923716nYLJ = LJ()) != null && (interfaceC20905016kXLLJILLL = interfaceC20923716nYLJ.LLJILLL()) != null) {
                        interfaceC20905016kXLLJILLL.LIZ("join_channel");
                    }
                    InterfaceC20901816k1 interfaceC20901816k1 = this.LJ;
                    if (interfaceC20901816k1 != null && (interfaceC20932116ouLJLLLLLL = interfaceC20901816k1.LJLLLLLL()) != null) {
                        interfaceC20932116ouLJLLLLLL.HS0();
                    }
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pkBizOptOpenBattle by ");
                sb3.append(str);
                C21223317um.LIZLLL("PkAdvanceManager", StringBuilderCache.release(sb3));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.16qI] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.16ol] */
    public C20931316om(IRoom mRoom, PkLinkBizDataContext pkLinkDataContext, InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN) {
        NextLiveData<String> nextLiveDataLJ;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        C20905716ke pkService;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(pkLinkDataContext, "pkLinkDataContext");
        this.LIZ = mRoom;
        this.LIZIZ = pkLinkDataContext;
        this.LIZJ = interfaceC20896516jA;
        this.LIZLLL = interfaceC1487320ohL;
        this.LJ = interfaceC20901816k1;
        this.LJFF = interfaceC1641590siA;
        this.LJI = interfaceC20897816jN;
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 225));
        this.LJIILIIL = -3L;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIILLIIL = compositeDisposable;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 13);
        this.LJIJJ = aObjectS180S0100000_43;
        AObjectS180S0100000_43 aObjectS180S0100000_432 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 141);
        this.LJIJJLI = aObjectS180S0100000_432;
        if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null) {
            pkService.LJI(aObjectS180S0100000_432);
        }
        if (interfaceC1641590siA != null) {
            Observable observableI91 = interfaceC1641590siA.i91(C2482809hP.LIZJ(C2482709hO.LJFF), false, null);
            if (observableI91 != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new PkAdvanceManager$1(this), 854))) != null) {
                DisposableKt.bind(disposableSubscribe3, compositeDisposable);
            }
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIII.getValue(), false, null);
            if (observableI912 != null && (disposableSubscribe2 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new PkAdvanceManager$2(this), 819))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
        }
        Disposable disposableSubscribe4 = pkLinkDataContext.gl1().onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 478), 823));
        if (disposableSubscribe4 != null) {
            DisposableKt.bind(disposableSubscribe4, compositeDisposable);
        }
        pkLinkDataContext.I.observeForever(aObjectS180S0100000_43);
        C951570alE c951570alE = pkLinkDataContext.H;
        KProperty<?>[] kPropertyArr = C20940316qE.U;
        Disposable disposableSubscribe5 = ((InterfaceC1616790s4A) c951570alE.LIZ(pkLinkDataContext, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 480), 826));
        if (disposableSubscribe5 != null) {
            DisposableKt.bind(disposableSubscribe5, compositeDisposable);
        }
        Disposable disposableSubscribe6 = ((InterfaceC1616790s4A) pkLinkDataContext.f4325J.LIZ(pkLinkDataContext, kPropertyArr[2])).onEvent().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 483), 829));
        if (disposableSubscribe6 != null) {
            DisposableKt.bind(disposableSubscribe6, compositeDisposable);
        }
        C21223317um.LIZLLL("PkAdvanceManager", "observeInviterReceiveReplySEI");
        if (interfaceC20896516jA != null && (nextLiveDataLJ = interfaceC20896516jA.LJ()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataLJ)) != null) {
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
            Observable observableObserveOn = observableLIZ.observeOn(schedulerMainThread);
            if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 486), 834), new AConsumerS129S0100000_42((Object) new AObjectS133S0000000_42(11), 119))) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
        this.LJIL = new InterfaceC20948916rc() { // from class: X.16qI
            /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
            @Override // X.InterfaceC20948916rc
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C20993716yq r8) {
                /*
                    Method dump skipped, instructions count: 347
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20940716qI.LIZ(X.16yq):void");
            }
        };
        this.LJJ = new C20914716m6() { // from class: X.16ol
            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJFF() {
                InterfaceC20923716nY interfaceC20923716nYLJ = this.a.LJ();
                if (interfaceC20923716nYLJ != null) {
                    interfaceC20923716nYLJ.LJFF();
                }
                C20903316kG c20903316kGLJI = this.a.LJI();
                if (c20903316kGLJI != null && c20903316kGLJI.LJFF()) {
                    C20931316om c20931316om = this.a;
                    if (c20931316om.LJIIIIZZ) {
                        c20931316om.LJIILJJIL();
                    }
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void onUserJoined(String interactId) throws JSONException {
                C20903316kG c20903316kGLJI;
                String strLIZJ;
                InterfaceC20923716nY interfaceC20923716nYLJ;
                InterfaceC20945216r1 interfaceC20945216r1LLFII;
                C20902216k5 c20902216k5A2;
                InterfaceC20941316qO interfaceC20941316qOLIZ;
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                String strLIZJ2 = null;
                if (StringsKt__StringsJVMKt.startsWith$default(interactId, "1_", false, 2, null) && (c20903316kGLJI = this.a.LJI()) != null && (strLIZJ = c20903316kGLJI.LIZJ()) != null && strLIZJ.length() > 0) {
                    C20903316kG c20903316kGLJI2 = this.a.LJI();
                    if (c20903316kGLJI2 != null) {
                        strLIZJ2 = c20903316kGLJI2.LIZJ();
                    }
                    if (!Intrinsics.areEqual(interactId, strLIZJ2)) {
                        InterfaceC20901816k1 interfaceC20901816k12 = this.a.LJ;
                        if (interfaceC20901816k12 == null || (c20902216k5A2 = interfaceC20901816k12.A2()) == null || (interfaceC20941316qOLIZ = c20902216k5A2.LIZ()) == null || interfaceC20941316qOLIZ.LLILLL(interactId, false) == null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("interact_id", interactId);
                            InterfaceC20901816k1 interfaceC20901816k13 = this.a.LJ;
                            if (interfaceC20901816k13 != null && (interfaceC20945216r1LLFII = interfaceC20901816k13.LLFII()) != null) {
                                interfaceC20945216r1LLFII.LJFF(LiveTracingMonitorKt.EventModule.PK, "crosstalk", jSONObject);
                            }
                            if (C21000716zy.LIZ.LJIILL() && (interfaceC20923716nYLJ = this.a.LJ()) != null) {
                                interfaceC20923716nYLJ.LJIIIZ(interactId, true, "rtc_user_join_crosstalk_backup");
                            }
                        }
                    }
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJII(long j, Exception exc) {
                this.a.LJIJI("rtc_start_error");
                Disposable disposable = this.a.LJIJI;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = this.a.LJIIZILJ;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                Disposable disposable3 = this.a.LJIJ;
                if (disposable3 != null) {
                    disposable3.dispose();
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJJIL(String str, long j) {
                InterfaceC20887716hk interfaceC20887716hkLIZJ;
                C20946116rA c20946116rA;
                if ((Intrinsics.areEqual(str, this.a.LIZIZ.f4328t) || Intrinsics.areEqual(str, this.a.LIZIZ.u)) && (interfaceC20887716hkLIZJ = this.a.LIZJ()) != null) {
                    C20931316om c20931316om = this.a;
                    if (!interfaceC20887716hkLIZJ.LJLJJLL(4) && (c20946116rA = c20931316om.LIZIZ.C) != null && !c20946116rA.LIZ) {
                        c20931316om.LJIJ("OnUserLeave");
                        c20931316om.LIZ();
                    }
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LLIIIILZ(String str, String message) {
                C20924616nh c20924616nhLIZLLL;
                String str2;
                Intrinsics.checkNotNullParameter(message, "message");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserMessageReceivedOutsideRoom isBizOptLink:");
                PkLinkBizDataContext pkLinkBizDataContext = this.a.LIZIZ;
                pkLinkBizDataContext.getClass();
                sb.append(pkLinkBizDataContext.y);
                C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb), null);
                PkLinkBizDataContext pkLinkBizDataContext2 = this.a.LIZIZ;
                pkLinkBizDataContext2.getClass();
                if (pkLinkBizDataContext2.y) {
                    try {
                        C20931316om c20931316om = this.a;
                        if (!c20931316om.LJII && (c20924616nhLIZLLL = c20931316om.LIZLLL()) != null) {
                            HashMap map = new HashMap();
                            C20931316om c20931316om2 = this.a;
                            map.put("ack_msg", message);
                            C20903316kG c20903316kGLJI = c20931316om2.LJI();
                            if (c20903316kGLJI != null && c20903316kGLJI.LJFF()) {
                                str2 = ProfileManager.VERSION;
                            } else {
                                str2 = "0";
                            }
                            map.put("is_starter", str2);
                            c20924616nhLIZLLL.LJIJJ("live_pk_link_receive_ack", "rts", map);
                        }
                        this.a.LJII(IPKLinkBizDataService.OpenBattleSource.RTSAck.getSource(), new JSONObject(message));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.pk.vm.linkout.PkAdvanceManager$mRtcListener$1", "onUserMessageReceivedOutsideRoom", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("rts message json error ");
                        sb2.append(th.getMessage());
                        C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb2), null);
                    }
                    Disposable disposable = this.a.LJIIZILJ;
                    if (disposable != null && disposable.isDisposed()) {
                        C20931316om c20931316om3 = this.a;
                        if (c20931316om3.LJII) {
                            c20931316om3.LJIIJJI();
                        }
                    }
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr) {
                int length;
                String strLJ;
                String str;
                InterfaceC20938716py interfaceC20938716py;
                C20903816kL c20903816kLN;
                if (strArr != null) {
                    length = strArr.length;
                } else {
                    length = 0;
                }
                InterfaceC20901816k1 interfaceC20901816k12 = this.a.LJ;
                if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                    strLJ = c20903816kLN.LJ();
                } else {
                    strLJ = null;
                }
                for (int i = 0; i < length; i++) {
                    if (strArr != null) {
                        str = strArr[i];
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, strLJ) && zArr != null && zArr[i] && (interfaceC20938716py = this.a.LJIIIZ) != null) {
                        interfaceC20938716py.F();
                    }
                }
            }

            @Override // X.C20914716m6, X.InterfaceC20991816yX
            public final void LLLZL(int i, int i2, String str, Object obj) {
                String strLIZJ;
                String strLIZJ2;
                InterfaceC20923716nY interfaceC20923716nYLJ;
                InterfaceC20932116ou interfaceC20932116ouLJLLLLLL;
                C20903816kL c20903816kLN;
                InterfaceC20887716hk interfaceC20887716hkLIZJ = this.a.LIZJ();
                if (interfaceC20887716hkLIZJ != null && C20863616dr.LIZ(interfaceC20887716hkLIZJ.LIZJ(), 64)) {
                    return;
                }
                if (this.a.LJIIIIZZ()) {
                    Disposable disposable = this.a.LJIIZILJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C20903316kG c20903316kGLJI = this.a.LJI();
                    String strLJ = null;
                    if (c20903316kGLJI != null) {
                        strLIZJ = c20903316kGLJI.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(str, strLIZJ)) {
                        this.a.getClass();
                    }
                    C20903316kG c20903316kGLJI2 = this.a.LJI();
                    if (c20903316kGLJI2 != null) {
                        strLIZJ2 = c20903316kGLJI2.LIZJ();
                    } else {
                        strLIZJ2 = null;
                    }
                    InterfaceC20901816k1 interfaceC20901816k12 = this.a.LJ;
                    if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
                        strLJ = c20903816kLN.LJ();
                    }
                    if (!Intrinsics.areEqual(str, strLIZJ2) && !Intrinsics.areEqual(str, strLJ)) {
                        return;
                    }
                    InterfaceC20923716nY interfaceC20923716nYLJ2 = this.a.LJ();
                    if ((interfaceC20923716nYLJ2 == null || !interfaceC20923716nYLJ2.LLILII()) && (interfaceC20923716nYLJ = this.a.LJ()) != null) {
                        interfaceC20923716nYLJ.LJJJJZI("firstFrameRender");
                    }
                    InterfaceC20901816k1 interfaceC20901816k13 = this.a.LJ;
                    if (interfaceC20901816k13 != null && (interfaceC20932116ouLJLLLLLL = interfaceC20901816k13.LJLLLLLL()) != null) {
                        interfaceC20932116ouLJLLLLLL.mG();
                    }
                }
                Disposable disposable2 = this.a.LJIJI;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    return;
                }
                this.a.LJIIJJI();
            }
        };
    }
}
