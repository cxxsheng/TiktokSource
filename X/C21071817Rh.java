package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.commonui.LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.misc.KTExtendKt;
import com.bytedance.android.live.profit.lottery.Lottery;
import com.bytedance.android.live.profit.lottery.LotteryPluginStore;
import com.bytedance.android.live.profit.lottery.LotteryRepository;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.17Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21071817Rh implements C07VH {
    public final C21070117Qq a;
    public final LotteryPluginStore b;
    public final LotteryRepository c;
    public final InterfaceC1642330sjM d;
    public final CompositeDisposable e;
    public Disposable f;
    public InterfaceC1641950sik g;
    public final AObjectS180S0100000_43 h;

    public final LotteryState LIZIZ() {
        Lottery lottery = (Lottery) C0PBC.LIZ(this.c.h);
        if (lottery != null) {
            return lottery.getState();
        }
        return null;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.dispose();
        this.g = null;
        this.f.dispose();
        this.d.getDataCenter().removeObserver(this.h);
    }

    @Override // X.C07VH
    public final void onStart() {
        LotteryPluginStore lotteryPluginStore = this.b;
        lotteryPluginStore.LIZ(new InterfaceC21069517Qk() { // from class: X.17Ql
            public Disposable LIZ;

            {
                EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
                Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
                this.LIZ = emptyDisposable;
            }

            @Override // X.InterfaceC21069517Qk
            public final void onUnload() {
                this.LIZ.dispose();
                C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.ROOM);
                if (c17n9LJLJJLL != null) {
                    c17n9LJLJJLL.LIZJ();
                }
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZIZ(Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
            }

            @Override // X.InterfaceC21069517Qk
            public final boolean LIZJ(InterfaceC1476180oPN lottery) {
                Intrinsics.checkNotNullParameter(lottery, "lottery");
                return false;
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZ(C21070117Qq lotteryContext) {
                Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
                Disposable disposableSubscribe = lotteryContext.VH0().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 197), 126));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LIZ = disposableSubscribe;
            }
        });
        lotteryPluginStore.LIZ(new C21070017Qp(this.d.getContext()));
        lotteryPluginStore.LIZ(new C21069917Qo(this.d.getContext(), this.d));
        lotteryPluginStore.LIZ(new InterfaceC21069517Qk() { // from class: X.17Qn
            @Override // X.InterfaceC21069517Qk
            public final void onUnload() {
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZ(C21070117Qq lotteryContext) {
                Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
            }

            @Override // X.InterfaceC21069517Qk
            public final boolean LIZJ(InterfaceC1476180oPN lottery) {
                Intrinsics.checkNotNullParameter(lottery, "lottery");
                return false;
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZIZ(Map<String, String> extra) {
                String str;
                Intrinsics.checkNotNullParameter(extra, "extra");
                C1487810oi8 c1487810oi8L91 = ((C17PT) C658270Pl8.LIZ(C17PT.class)).L91();
                if (c1487810oi8L91 != null && c1487810oi8L91.LIZ()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                extra.put("hide_nickname", str);
            }
        });
        final InterfaceC1642330sjM interfaceC1642330sjM = this.d;
        lotteryPluginStore.LIZ(new InterfaceC21069517Qk(interfaceC1642330sjM) { // from class: X.17Qm
            public final InterfaceC1642330sjM LIZ;

            @Override // X.InterfaceC21069517Qk
            public final void onUnload() {
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZ(C21070117Qq lotteryContext) {
                Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
            }

            @Override // X.InterfaceC21069517Qk
            public final boolean LIZJ(InterfaceC1476180oPN lottery) {
                Intrinsics.checkNotNullParameter(lottery, "lottery");
                return false;
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1642330sjM, "roomDataService");
                this.LIZ = interfaceC1642330sjM;
            }

            @Override // X.InterfaceC21069517Qk
            public final void LIZIZ(Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                IRoom iRoomK6 = this.LIZ.k6();
                long id = iRoomK6.getId();
                if (id != 0) {
                    extra.put("room_id", String.valueOf(id));
                }
                extra.put("anchor_id", iRoomK6.getAnchorId());
            }
        });
        C21070117Qq c21070117Qq = this.a;
        C951570alE c951570alE = c21070117Qq.e;
        KProperty<?>[] kPropertyArr = C21070117Qq.o;
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c951570alE.LIZ(c21070117Qq, kPropertyArr[3])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 185), 122)), this.e);
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c21070117Qq.f.LIZ(c21070117Qq, kPropertyArr[4])).onEvent().subscribe(new AConsumerS130S0100000_43(this, 123)), this.e);
        RxUtilKt.LIZIZ(c21070117Qq.gj0().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 186), 122)), this.e);
        RxUtilKt.LIZIZ(c21070117Qq.al1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 187), 122)), this.e);
        RxUtilKt.LIZIZ(c21070117Qq.Zk1().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 188), 122)), this.e);
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c21070117Qq.c.LIZ(c21070117Qq, kPropertyArr[1])).onEvent().subscribe(new AConsumerS130S0100000_43(this, 124)), this.e);
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c21070117Qq.j.LIZ(c21070117Qq, kPropertyArr[8])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 189), 122)), this.e);
        RxUtilKt.LIZIZ(((InterfaceC1616790s4A) c21070117Qq.k.LIZ(c21070117Qq, kPropertyArr[9])).onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new Function1<C21073417Rx, Unit>() { // from class: com.bytedance.android.live.profit.lottery.LotteryService$subscribeLotteryContext$8
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:42:0x013e  */
            /* JADX WARN: Type inference failed for: r0v23, types: [T, kotlin.jvm.internal.AFLambdaS341S0000000_43] */
            /* JADX WARN: Type inference failed for: r1v19, types: [T, kotlin.jvm.internal.ALambdaS874S0100000_43] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C21073417Rx r14) {
                /*
                    Method dump skipped, instructions count: 332
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.lottery.LotteryService$subscribeLotteryContext$8.invoke(java.lang.Object):java.lang.Object");
            }
        }, 122)), this.e);
        RxUtilKt.LIZIZ(c21070117Qq.DA().onEvent().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, BuildConfig.VERSION_CODE), 122)), this.e);
        this.d.getDataCenter().observe("cmd_refetch_broadcast_game_list", this.h);
        InterfaceC21073017Rt interfaceC21073017Rt = (InterfaceC21073017Rt) C658270Pl8.LIZ(InterfaceC21073017Rt.class);
        if (interfaceC21073017Rt.hv0()) {
            interfaceC21073017Rt.fo0(this.d.getContext().getResources(), new int[]{R.drawable.__res_0x7f086ed7, R.drawable.__res_0x7f086ed6});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028 A[PHI: r2
      0x0028: PHI (r2v7 java.lang.String) = (r2v2 java.lang.String), (r2v8 java.lang.String) binds: [B:14:0x0026, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c A[PHI: r2
      0x002c: PHI (r2v6 java.lang.String) = (r2v2 java.lang.String), (r2v7 java.lang.String) binds: [B:14:0x0026, B:16:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f A[PHI: r2 r3
      0x002f: PHI (r2v3 java.lang.String) = (r2v6 java.lang.String), (r2v7 java.lang.String) binds: [B:18:0x002d, B:16:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r3v2 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:18:0x002d, B:16:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[PHI: r2 r3
      0x0033: PHI (r2v5 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:20:0x0031, B:18:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v5 java.lang.String) binds: [B:20:0x0031, B:18:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003e A[PHI: r6
      0x003e: PHI (r6v3 java.lang.String) = (r6v1 java.lang.String), (r6v4 java.lang.String) binds: [B:27:0x003c, B:25:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C21072117Rk LIZJ(X.C21072517Ro r15) {
        /*
            java.lang.String r1 = "ttlive_lottery"
            java.lang.String r0 = "getLotteryUriConfig"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            if (r15 == 0) goto L49
            int r0 = r15.LIZLLL
        Lb:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = X.C17RX.LIZIZ(r0)
            java.lang.String r7 = ""
            if (r0 == 0) goto L4b
            X.17Ra r0 = X.C17RX.LIZ
            if (r0 == 0) goto L4b
            X.17Rk r1 = new X.17Rk
            X.17Rr r0 = r0.LIZLLL
            if (r0 == 0) goto L25
            java.lang.String r2 = r0.LIZIZ
            if (r2 != 0) goto L28
        L25:
            r2 = r7
            if (r0 == 0) goto L2c
        L28:
            java.lang.String r3 = r0.LIZ
            if (r3 != 0) goto L2f
        L2c:
            r3 = r7
            if (r0 == 0) goto L33
        L2f:
            java.lang.String r4 = r0.LIZJ
            if (r4 != 0) goto L34
        L33:
            r4 = r7
        L34:
            r5 = 0
            if (r0 == 0) goto L3b
            java.lang.String r6 = r0.LIZLLL
            if (r6 != 0) goto L3e
        L3b:
            r6 = r7
            if (r0 == 0) goto L43
        L3e:
            java.lang.String r0 = r0.LJ
            if (r0 == 0) goto L43
            r7 = r0
        L43:
            r8 = 17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L49:
            r0 = 0
            goto Lb
        L4b:
            if (r15 == 0) goto L8b
            boolean r1 = X.C21072717Rq.LIZ(r15)
            r0 = 1
            if (r1 != r0) goto L8b
            X.17Rk r8 = new X.17Rk
            kotlin.properties.ReadOnlyProperty r3 = X.C21071917Ri.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C21071917Ri.LIZ
            r1 = 2
            r0 = r2[r1]
            r10 = 0
            java.lang.Object r0 = r3.getValue(r10, r0)
            X.17Rs r0 = (X.C21072917Rs) r0
            java.lang.String r9 = r0.LIZ
            if (r9 != 0) goto L69
            r9 = r7
        L69:
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r10, r0)
            X.17Rs r0 = (X.C21072917Rs) r0
            java.lang.String r11 = r0.LIZIZ
            if (r11 != 0) goto L76
            r11 = r7
        L76:
            r0 = r2[r1]
            java.lang.Object r0 = r3.getValue(r10, r0)
            X.17Rs r0 = (X.C21072917Rs) r0
            java.lang.String r12 = r0.LIZJ
            if (r12 != 0) goto L83
            r12 = r7
        L83:
            r15 = 101(0x65, float:1.42E-43)
            r13 = r10
            r14 = r10
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            return r8
        L8b:
            X.17Rk r1 = new X.17Rk
            X.17Rl r0 = X.C21071917Ri.LJ()
            java.lang.String r2 = r0.LIZJ
            java.lang.String r0 = "anchorLotteryDetailUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r3 = 0
            X.17Rl r0 = X.C21071917Ri.LJ()
            java.lang.String r4 = r0.LIZLLL
            java.lang.String r0 = "audienceLotteryWaitUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            X.17Rl r0 = X.C21071917Ri.LJ()
            java.lang.String r5 = r0.LJ
            java.lang.String r0 = "audienceLotteryResultUri"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r8 = 101(0x65, float:1.42E-43)
            r6 = r3
            r7 = r3
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21071817Rh.LIZJ(X.17Ro):X.17Rk");
    }

    public final void LIZLLL(Object obj) {
        Unit unit;
        C17NE<?> c17neM8;
        if (this.g != null && obj != null && (obj instanceof C21072017Rj)) {
            try {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lottery_id", ((C21072017Rj) obj).LIZ);
                jSONObject.put("lottery_type", ((C21072017Rj) obj).LIZIZ);
                jSONObject.put("lucky_count", ((C21072017Rj) obj).LIZJ);
                jSONObject.put("prize_count", ((C21072017Rj) obj).LIZLLL);
                jSONObject.put("candidate_total_count", ((C21072017Rj) obj).LJ);
                jSONObject.put("last_candidate_total_count_surge_timestamp", ((C21072017Rj) obj).LJFF);
                jSONObject.put("start_time", ((C21072017Rj) obj).LJI);
                jSONObject.put("draw_time", ((C21072017Rj) obj).LJII);
                jSONObject.put("enabled_dilatation", ((C21072017Rj) obj).LJIIIIZZ);
                jSONObject.put("dilatation_config_detail", ((C21072017Rj) obj).LJIIIZ);
                jSONObject.put("dilatation_now", ((C21072017Rj) obj).LJIIJ);
                jSONObject.put("prize_count_before_dilatation", ((C21072017Rj) obj).LJIIJJI);
                jSONObject.put("lucky_count_before_dilatation", ((C21072017Rj) obj).LJIIL);
                map.put("json_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                InterfaceC1641950sik interfaceC1641950sik = this.g;
                if (interfaceC1641950sik != null && (c17neM8 = interfaceC1641950sik.m8()) != null) {
                    c17neM8.sendJsEvent("lotterySyncData", map);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.lot1.lot4", "olot1isyd", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C17MJ LIZ(java.lang.String r16, com.bytedance.android.live.profit.lottery.LotteryState r17) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21071817Rh.LIZ(java.lang.String, com.bytedance.android.live.profit.lottery.LotteryState):X.17MJ");
    }

    public final void LJFF(String str, LotteryState lotteryState, int i) {
        LotteryState lotteryStateLIZIZ;
        C21072517Ro c21072517RoLIZ;
        LotteryState state;
        long j;
        if (lotteryState != null && (lotteryState instanceof C1485810oeu)) {
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            C21072517Ro c21072517Ro = ((C1485810oeu) lotteryState).LIZ;
            if (c21072517Ro != null) {
                j = c21072517Ro.LIZ;
            } else {
                j = 0;
            }
            c1148680ft9.LIZ("lottery_id", String.valueOf(j));
            c1148680ft9.LIZ("uri", str);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("lottery_open_lottery_panel", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uri = ");
        sb.append(str);
        LotteryTraceMonitor.LIZIZ("lottery_draw_finish_open_scheme", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openLotteryPanel uri=");
        sb2.append(str);
        sb2.append(" state=");
        sb2.append(lotteryState);
        C20878916gK.LIZ("ttlive_lottery", StringBuilderCache.release(sb2));
        if (LIVE_READ_PREVIEW_LOTTERY_PARAMS_IN_SCHEMA_ENABLE.INSTANCE.getValue().booleanValue()) {
            C17R1.LJJJJZ.getClass();
            if (i == 1 && (lotteryStateLIZIZ = LIZIZ()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(lotteryStateLIZIZ)) != null) {
                boolean zIsAnchor = this.d.isAnchor();
                ParticipateStatus value = this.a.fr0().getValue();
                Lottery value2 = this.a.VH0().getValue();
                if (value2 != null) {
                    state = value2.getState();
                } else {
                    state = null;
                }
                C21072417Rn.LIZLLL(zIsAnchor, c21072517RoLIZ, value, state, this.d, 1);
            }
        }
        LotteryTraceMonitor.LIZIZ("lottery_draw_open_cancel_last", "lastPanelDisposable");
        this.f.dispose();
        if (str.length() == 0) {
            LotteryTraceMonitor.LIZIZ("lottery_draw_open_error_1", "uri isEmpty");
            return;
        }
        try {
            this.g = LIZ(str, lotteryState);
            this.f = KTExtendKt.LIZ(this.g);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.lot1.lot4", "oplot1pan", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("fail = ");
            sb3.append(th);
            LotteryTraceMonitor.LIZIZ("lottery_draw_open_error_2", StringBuilderCache.release(sb3));
        }
    }

    public C21071817Rh(C21070117Qq lotteryContext, LotteryPluginStore lotteryPluginStore, LotteryRepository lotteryRepository, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        Intrinsics.checkNotNullParameter(lotteryPluginStore, "lotteryPluginStore");
        Intrinsics.checkNotNullParameter(lotteryRepository, "lotteryRepository");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = lotteryContext;
        this.b = lotteryPluginStore;
        this.c = lotteryRepository;
        this.d = roomDataService;
        this.e = new CompositeDisposable();
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.f = emptyDisposable;
        this.h = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 5);
    }
}
