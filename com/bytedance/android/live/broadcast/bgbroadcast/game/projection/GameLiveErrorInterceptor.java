package com.bytedance.android.live.broadcast.bgbroadcast.game.projection;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1451310nlG;
import X.AbstractC1451370nlM;
import X.C1450730nkK;
import X.C1451390nlO;
import X.C1451400nlP;
import X.C1451450nlU;
import X.C1451480nlX;
import X.C1452010nmO;
import X.C1454530nqS;
import X.C279740Ar3;
import X.C631520Oj5;
import X.C783030Ugs;
import X.C963120b3r;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.Build;
import com.bytedance.android.live.broadcast.api.monitor.game.LiveRetryTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.FuncTag;
import com.bytedance.android.live.broadcast.bgbroadcast.game.projection.InterceptState;
import com.bytedance.android.live.broadcast.bgbroadcast.game.volume.VolumeDetector;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdkapi.broadcastgame.AnchorAction;
import com.bytedance.android.livesdkapi.broadcastgame.Interceptor;
import com.bytedance.android.livesdkapi.broadcastgame.ScreenState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class GameLiveErrorInterceptor implements Observer<KVData>, Interceptor {
    public final C1450730nkK a;
    public final DataCenter b;
    public final List<AbstractC1451310nlG> c;
    public AbstractC1451310nlG d;
    public InterceptState e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public AnchorAction j;
    public ScreenState k;
    public C1452010nmO l;

    /* renamed from: m, reason: collision with root package name */
    public Source f5589m;
    public Disposable n;

    public final boolean LIZJ() {
        if (!C279740Ar3.LIZ(this.e, InterceptState.INTERCEPTED_STOP, InterceptState.INTERCEPTED_WAIT, InterceptState.REQUEST_PERMISSION, InterceptState.REQUEST_ERROR) || this.d == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.broadcastgame.Interceptor
    public final void onStreamStart() {
        if (!this.h && (this.g || this.f)) {
            this.h = true;
            this.g = false;
            this.f = false;
            LJI(this, 700);
            LIZLLL(0, "game_live_retry_push_success");
            AbstractC1451370nlM.LIZLLL.LIZLLL = 0;
        }
        VolumeDetector.LJIIIZ = false;
    }

    @Override // com.bytedance.android.livesdkapi.broadcastgame.Interceptor
    public final void onStreamEnd(int i) {
        if (!this.i) {
            if ((this.g || this.f) && i != 0) {
                this.i = true;
                LJI(this, 400);
                LIZLLL(i, "game_live_retry_push_error");
            }
        }
    }

    public final void LJ(InterceptState interceptState) {
        AbstractBinderC1450780nkP abstractBinderC1450780nkP;
        this.e = interceptState;
        int i = C1451390nlO.LIZ[interceptState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.f = true;
                            C1450730nkK c1450730nkK = this.a;
                            if (c1450730nkK != null && (abstractBinderC1450780nkP = c1450730nkK.K) != null && c1450730nkK.W != null) {
                                ((BgBroadcastServiceImpl) abstractBinderC1450780nkP).resetLiveStatus();
                                c1450730nkK.K.startStream(c1450730nkK.W.LIZLLL());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    C1450730nkK c1450730nkK2 = this.a;
                    if (c1450730nkK2 != null) {
                        c1450730nkK2.SV("InterceptorTimeOut");
                    }
                    C1450730nkK c1450730nkK3 = this.a;
                    if (c1450730nkK3 == null) {
                        return;
                    }
                    c1450730nkK3.OV(false);
                    return;
                }
                C1450730nkK c1450730nkK4 = this.a;
                if (c1450730nkK4 == null) {
                    return;
                }
                c1450730nkK4.NV(null);
                return;
            }
            ToastUtil.centerToast("获取录制屏幕权限失败");
            C1450730nkK c1450730nkK5 = this.a;
            if (c1450730nkK5 == null) {
                return;
            }
            c1450730nkK5.OV(false);
            return;
        }
        C1450730nkK c1450730nkK6 = this.a;
        if (c1450730nkK6 == null) {
            return;
        }
        c1450730nkK6.SV("Interceptor");
    }

    public final void LJFF(Source fromSource) {
        String strLJFF;
        C1450730nkK c1450730nkK;
        Context context;
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        this.f5589m = fromSource;
        if (fromSource == Source.OUT) {
            if (!C631520Oj5.LIZ.getValue().booleanValue() && (c1450730nkK = this.a) != null && (context = c1450730nkK.getContext()) != null) {
                C1454530nqS.LIZ(context, new ALambdaS861S0100000_30(this, 90));
            }
            Disposable disposable = this.n;
            if (disposable != null) {
                disposable.dispose();
            }
            this.n = Observable.timer(2000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 84), 51));
            return;
        }
        String str = fromSource.getStr();
        AbstractC1451310nlG abstractC1451310nlG = this.d;
        if (abstractC1451310nlG != null) {
            strLJFF = abstractC1451310nlG.LJFF();
        } else {
            strLJFF = null;
        }
        C783030Ugs.LIZ(str, strLJFF);
        AbstractC1451310nlG abstractC1451310nlG2 = this.d;
        if (abstractC1451310nlG2 == null) {
            return;
        }
        abstractC1451310nlG2.LJIIIZ();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        BroadcastPauseEvent broadcastPauseEvent;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            if (iHashCode != -2135400523) {
                if (iHashCode == -1019776124 && key.equals("cmd_broadcast_game_live_recover_error") && Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                    LJFF(Source.IN);
                    return;
                }
                return;
            }
            if (!key.equals("data_broadcast_pause_state") || (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) == null || broadcastPauseEvent.LIZ != 4 || !LIZJ()) {
                return;
            }
            LJI(this, 800);
            LIZLLL(0, "game_live_retry_wait_time_out");
            LJ(InterceptState.TIME_OUT);
            LJ(InterceptState.NONE);
        }
    }

    @Override // com.bytedance.android.livesdkapi.broadcastgame.Interceptor
    public final void LIZ(AnchorAction action, ScreenState state) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(state, "state");
        this.j = action;
        this.k = state;
    }

    public static void LJI(GameLiveErrorInterceptor gameLiveErrorInterceptor, int i) {
        String strLJFF;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        gameLiveErrorInterceptor.getClass();
        BaseMonitor.LJIILLIIL(jSONObject3, "is_resume_action", false);
        BaseMonitor.LJIILJJIL(jSONObject3, "screen_state", gameLiveErrorInterceptor.k.name());
        BaseMonitor.LJIIL(jSONObject, "status", i);
        AbstractC1451310nlG abstractC1451310nlG = gameLiveErrorInterceptor.d;
        if (abstractC1451310nlG == null || (strLJFF = abstractC1451310nlG.LJFF()) == null) {
            strLJFF = "";
        }
        BaseMonitor.LJIILJJIL(jSONObject, "handler", strLJFF);
        BaseMonitor.LJIILJJIL(jSONObject, "source", gameLiveErrorInterceptor.f5589m.getStr());
        LiveTracingMonitor.LJ("ttlive_screenshot_retry_interceptor", LiveTracingMonitor.EventModule.GAME_LIVE, jSONObject, jSONObject2, jSONObject3);
    }

    @Override // com.bytedance.android.livesdkapi.broadcastgame.Interceptor
    public final boolean LIZIZ(int i, int i2) {
        InterceptState interceptStateLJI;
        this.g = false;
        this.f = false;
        this.h = false;
        this.i = false;
        this.f5589m = Source.UNKNOW;
        Object obj = null;
        this.d = null;
        VolumeDetector.LJIIIZ = false;
        C1451480nlX c1451480nlX = new C1451480nlX(i, i2);
        Iterator<T> it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((AbstractC1451310nlG) next).LJ(c1451480nlX, this.j, this.k)) {
                obj = next;
                break;
            }
        }
        AbstractC1451310nlG abstractC1451310nlG = (AbstractC1451310nlG) obj;
        this.d = abstractC1451310nlG;
        if (abstractC1451310nlG != null) {
            C963120b3r c963120b3r = AbstractC1451370nlM.LIZ;
            AbstractC1451370nlM.LIZLLL.LIZLLL = abstractC1451310nlG.LJIIJJI();
            LJI(this, CameraPositionSearchWaitTime.DEFAULT);
            LIZLLL(0, "game_live_retry_intercept");
        }
        AbstractC1451310nlG abstractC1451310nlG2 = this.d;
        if (abstractC1451310nlG2 == null || (interceptStateLJI = abstractC1451310nlG2.LJI()) == null) {
            interceptStateLJI = InterceptState.NONE;
        }
        LJ(interceptStateLJI);
        AbstractC1451310nlG abstractC1451310nlG3 = this.d;
        if (abstractC1451310nlG3 != null) {
            abstractC1451310nlG3.LIZ();
        }
        if (this.d == null) {
            return false;
        }
        return true;
    }

    public GameLiveErrorInterceptor(C1450730nkK c1450730nkK, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = c1450730nkK;
        this.b = dataCenter;
        List<AbstractC1451310nlG> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1451310nlG[]{new AbstractC1451310nlG() { // from class: X.0nlJ
            public final C1451480nlX LIZJ = new C1451480nlX(2, -201);
            public final C1451410nlQ LIZLLL;

            @Override // X.AbstractC1451310nlG
            public final String LJFF() {
                return "201";
            }

            @Override // X.AbstractC1451310nlG
            public final void LJII() {
            }

            @Override // X.AbstractC1451310nlG
            public final int LJIIJJI() {
                return 1;
            }

            @Override // X.AbstractC1451310nlG
            public final C1451470nlW LIZJ() {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac34);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return new C1451470nlW(strLJJIII, 1006);
            }

            @Override // X.AbstractC1451310nlG
            public final C1451420nlR LIZLLL() {
                MessageSource messageSource = MessageSource.SCREEN_CAPTURE_PERMISSION_ERROR;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac31);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1190b2);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                return new C1451420nlR(messageSource, strLJJIII, strLJJIII2, 1);
            }

            @Override // X.AbstractC1451310nlG
            public final InterceptState LJI() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_PAUSE_LIVE);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_SHOW_FLOAT_TIPS);
                if (function02 != null) {
                    function02.invoke();
                }
                return InterceptState.INTERCEPTED_WAIT;
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIIZZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_HIDE_FLOAT_TIPS);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_RESUME_LIVE);
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_STOP_SERVICE);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_REQUEST_PERMISSION);
                if (function02 != null) {
                    function02.invoke();
                }
            }

            {
                Object next;
                Iterator<T> it = AnonymousClass0682.LIZ.getValue().LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1451410nlQ c1451410nlQ = (C1451410nlQ) next;
                        if (c1451410nlQ.LIZ() == this.LIZJ.LIZ && c1451410nlQ.LIZJ() == this.LIZJ.LIZIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                this.LIZLLL = (C1451410nlQ) next;
            }

            @Override // X.AbstractC1451310nlG
            public final boolean LJ(C1451480nlX error, AnchorAction action, ScreenState state) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(state, "state");
                C1451410nlQ c1451410nlQ = this.LIZLLL;
                if (c1451410nlQ != null && c1451410nlQ.LIZIZ() && Intrinsics.areEqual(this.LIZJ, error)) {
                    return true;
                }
                return false;
            }
        }, new AbstractC1451310nlG() { // from class: X.0nlK
            public final C1451480nlX LIZJ = new C1451480nlX(2, -202);
            public int LIZLLL;
            public final C1451410nlQ LJ;

            @Override // X.AbstractC1451310nlG
            public final String LJFF() {
                return "202";
            }

            @Override // X.AbstractC1451310nlG
            public final int LJIIJJI() {
                return 2;
            }

            @Override // X.AbstractC1451310nlG
            public final InterceptState LJI() {
                return InterceptState.INTERCEPTED_STOP;
            }

            @Override // X.AbstractC1451310nlG
            public final C1451470nlW LIZJ() {
                return new C1451470nlW("", 0);
            }

            @Override // X.AbstractC1451310nlG
            public final C1451420nlR LIZLLL() {
                return new C1451420nlR(MessageSource.UNKNOWN, "%s", "", 0);
            }

            @Override // X.AbstractC1451310nlG
            public final void LIZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_REQUEST_PERMISSION);
                if (function0 != null) {
                    function0.invoke();
                }
            }

            {
                Object next;
                Iterator<T> it = AnonymousClass0682.LIZ.getValue().LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1451410nlQ c1451410nlQ = (C1451410nlQ) next;
                        if (c1451410nlQ.LIZ() == this.LIZJ.LIZ && c1451410nlQ.LIZJ() == this.LIZJ.LIZIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                this.LJ = (C1451410nlQ) next;
            }

            @Override // X.AbstractC1451310nlG
            public final boolean LJ(C1451480nlX error, AnchorAction action, ScreenState state) {
                C1451410nlQ c1451410nlQ;
                int iLIZLLL;
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(state, "state");
                if (Intrinsics.areEqual(error, this.LIZJ) && (c1451410nlQ = this.LJ) != null && c1451410nlQ.LIZIZ()) {
                    int i = this.LIZLLL;
                    C1451410nlQ c1451410nlQ2 = this.LJ;
                    if (c1451410nlQ2 != null) {
                        iLIZLLL = c1451410nlQ2.LIZLLL();
                    } else {
                        iLIZLLL = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (i < iLIZLLL && action == AnchorAction.RESUME && state == ScreenState.STOP) {
                        this.LIZLLL++;
                        return true;
                    }
                }
                return false;
            }
        }, new AbstractC1451310nlG() { // from class: X.0nlH
            public final List<C1451410nlQ> LIZJ = AnonymousClass0682.LIZ.getValue().LIZIZ();
            public int LIZLLL;
            public C1451480nlX LJ;
            public final boolean LJFF;
            public final boolean LJI;

            @Override // X.AbstractC1451310nlG
            public final void LJII() {
            }

            @Override // X.AbstractC1451310nlG
            public final int LJIIJJI() {
                return 3;
            }

            @Override // X.AbstractC1451310nlG
            public final C1451470nlW LIZJ() {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a77e);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return new C1451470nlW(strLJJIII, 1006);
            }

            @Override // X.AbstractC1451310nlG
            public final C1451420nlR LIZLLL() {
                MessageSource messageSource = MessageSource.NET_WORK_ERROR;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a77f);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1197c1);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                return new C1451420nlR(messageSource, strLJJIII, strLJJIII2, 0);
            }

            @Override // X.AbstractC1451310nlG
            public final String LJFF() {
                String string;
                C1451480nlX c1451480nlX = this.LJ;
                if (c1451480nlX == null || (string = Integer.valueOf(c1451480nlX.LIZIZ).toString()) == null) {
                    return "net";
                }
                return string;
            }

            @Override // X.AbstractC1451310nlG
            public final InterceptState LJI() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_PAUSE_LIVE);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_SHOW_FLOAT_TIPS);
                if (function02 != null) {
                    function02.invoke();
                }
                return InterceptState.INTERCEPTED_WAIT;
            }

            {
                boolean z;
                IPushStreamService iPushStreamService;
                InterfaceC639450Ovs pushLiveStream;
                LiveCore liveCore;
                LiveCore.Builder builder;
                C0QIS c0qis = C0QIS.LIZ;
                if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                this.LJFF = z;
                this.LJI = (!C0PLY.LIZ.getValue().booleanValue() || (iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class)) == null || (pushLiveStream = iPushStreamService.getPushLiveStream()) == null || (liveCore = pushLiveStream.getLiveCore()) == null || (builder = liveCore.getBuilder()) == null || builder.getVideoCaptureDevice() != 4) ? false : true;
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIIZZ() {
                if (C631520Oj5.LIZ.getValue().booleanValue() && this.LJFF && !this.LJI) {
                    Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_HIDE_FLOAT_TIPS);
                    if (function0 != null) {
                        function0.invoke();
                    }
                    Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_RESUME_LIVE);
                    if (function02 != null) {
                        function02.invoke();
                    }
                    Function0 function03 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_PUSH_STREAM);
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_TO_FOREGROUND);
                if (function0 != null) {
                    function0.invoke();
                }
                if (!NetworkUtils.LJ(C1621630sBy.LJI())) {
                    C1478810oTc.LIZIZ(C1621630sBy.LJI(), "网络不可用，请连接网络后重试");
                    return;
                }
                if (C631520Oj5.LIZ.getValue().booleanValue() && this.LJFF && !this.LJI) {
                    Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_STOP_SERVICE);
                    if (function02 != null) {
                        function02.invoke();
                    }
                    Function0 function03 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_REQUEST_PERMISSION);
                    if (function03 == null) {
                        return;
                    }
                    function03.invoke();
                    return;
                }
                Function0 function04 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_PUSH_STREAM);
                if (function04 != null) {
                    function04.invoke();
                }
                Function0 function05 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_HIDE_FLOAT_TIPS);
                if (function05 != null) {
                    function05.invoke();
                }
                Function0 function06 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_RESUME_LIVE);
                if (function06 == null) {
                    return;
                }
                function06.invoke();
            }

            @Override // X.AbstractC1451310nlG
            public final boolean LJ(C1451480nlX error, AnchorAction action, ScreenState state) {
                Object next;
                int iLIZLLL;
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(state, "state");
                Iterator<T> it = this.LIZJ.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1451410nlQ c1451410nlQ = (C1451410nlQ) next;
                        if (c1451410nlQ.LIZ() == error.LIZ && c1451410nlQ.LIZJ() == error.LIZIZ) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1451410nlQ c1451410nlQ2 = (C1451410nlQ) next;
                if (c1451410nlQ2 != null && c1451410nlQ2.LIZIZ()) {
                    int i = this.LIZLLL;
                    if (c1451410nlQ2 != null) {
                        iLIZLLL = c1451410nlQ2.LIZLLL();
                    } else {
                        iLIZLLL = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (i < iLIZLLL) {
                        this.LJ = error;
                        this.LIZLLL++;
                        return true;
                    }
                }
                return false;
            }
        }, new AbstractC1451310nlG() { // from class: X.0nlI
            public final C1451480nlX LIZJ = new C1451480nlX(2, 100);
            public final boolean LIZLLL;
            public final boolean LJ;

            @Override // X.AbstractC1451310nlG
            public final String LJFF() {
                return "pause";
            }

            @Override // X.AbstractC1451310nlG
            public final void LJII() {
            }

            @Override // X.AbstractC1451310nlG
            public final int LJIIJJI() {
                return 4;
            }

            @Override // X.AbstractC1451310nlG
            public final C1451470nlW LIZJ() {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac35);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return new C1451470nlW(strLJJIII, 1006);
            }

            @Override // X.AbstractC1451310nlG
            public final C1451420nlR LIZLLL() {
                MessageSource messageSource = MessageSource.SCREEN_CAPTURE_PERMISSION_ERROR;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac35);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a9a7);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                return new C1451420nlR(messageSource, strLJJIII, strLJJIII2, 1);
            }

            @Override // X.AbstractC1451310nlG
            public final InterceptState LJI() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_PAUSE_LIVE);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_SHOW_FLOAT_TIPS);
                if (function02 != null) {
                    function02.invoke();
                }
                return InterceptState.INTERCEPTED_WAIT;
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIIZZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_HIDE_FLOAT_TIPS);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_RESUME_LIVE);
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // X.AbstractC1451310nlG
            public final void LJIIIZ() {
                Function0 function0 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_STOP_SERVICE);
                if (function0 != null) {
                    function0.invoke();
                }
                Function0 function02 = (Function0) ((LinkedHashMap) this.LIZ).get(FuncTag.FUNC_REQUEST_PERMISSION);
                if (function02 != null) {
                    function02.invoke();
                }
            }

            {
                boolean z;
                IPushStreamService iPushStreamService;
                InterfaceC639450Ovs pushLiveStream;
                LiveCore liveCore;
                LiveCore.Builder builder;
                C0QIS c0qis = C0QIS.LIZ;
                if (c0qis.getValue().LIZIZ() && Build.VERSION.SDK_INT >= c0qis.getValue().LIZ()) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZLLL = z;
                this.LJ = (!C0PLY.LIZ.getValue().booleanValue() || (iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class)) == null || (pushLiveStream = iPushStreamService.getPushLiveStream()) == null || (liveCore = pushLiveStream.getLiveCore()) == null || (builder = liveCore.getBuilder()) == null || builder.getVideoCaptureDevice() != 4) ? false : true;
            }

            @Override // X.AbstractC1451310nlG
            public final boolean LJ(C1451480nlX error, AnchorAction action, ScreenState state) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(state, "state");
                if (this.LIZLLL && Intrinsics.areEqual(this.LIZJ, error) && !this.LJ) {
                    return true;
                }
                return false;
            }
        }});
        this.c = listListOf;
        this.e = InterceptState.NONE;
        this.j = AnchorAction.NONE;
        this.k = ScreenState.NONE;
        this.f5589m = Source.UNKNOW;
        for (AbstractC1451310nlG abstractC1451310nlG : listListOf) {
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_PAUSE_LIVE, new ALambdaS861S0100000_30(this, 83));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_RESUME_LIVE, new ALambdaS861S0100000_30(this, 84));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_REQUEST_PERMISSION, new Function0<Unit>() { // from class: com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor$1$3
                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x013b  */
                @Override // kotlin.jvm.functions.Function0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                    /*
                        Method dump skipped, instructions count: 323
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.projection.GameLiveErrorInterceptor$1$3.invoke():java.lang.Object");
                }
            });
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_SHOW_FLOAT_TIPS, new ALambdaS861S0100000_30(this, 85));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_HIDE_FLOAT_TIPS, new ALambdaS861S0100000_30(this, 86));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_STOP_SERVICE, new ALambdaS861S0100000_30(this, 87));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_PUSH_STREAM, new ALambdaS861S0100000_30(this, 88));
            abstractC1451310nlG.LJIIJ(FuncTag.FUNC_TO_FOREGROUND, new ALambdaS861S0100000_30(this, 89));
        }
        this.b.observeForever("cmd_broadcast_game_live_recover_error", this);
        this.b.observeForever("data_broadcast_pause_state", this);
    }

    public final void LIZLLL(int i, String step) {
        String strLJFF;
        AbstractC1451310nlG abstractC1451310nlG = this.d;
        if (abstractC1451310nlG == null || (strLJFF = abstractC1451310nlG.LJFF()) == null) {
            strLJFF = "";
        }
        String source = this.f5589m.getStr();
        String screenState = this.k.name();
        LiveRetryTrace liveRetryTrace = LiveRetryTrace.LJII;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        LiveRetryTrace liveRetryTrace2 = LiveRetryTrace.LJII;
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        liveRetryTrace2.getClass();
        if (AbstractC1451370nlM.LIZIZ(liveMode)) {
            C1451400nlP c1451400nlP = new C1451400nlP(step, i, strLJFF, source, screenState);
            liveRetryTrace2.LJI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("trace_step", c1451400nlP.LIZ), TuplesKt.to("trace_code", String.valueOf(c1451400nlP.LIZIZ)), TuplesKt.to("trace_msg", c1451400nlP.LIZJ), TuplesKt.to("retry_handler", c1451400nlP.LIZLLL), TuplesKt.to("retry_source", c1451400nlP.LJ), TuplesKt.to("retry_resume_action", String.valueOf(false)), TuplesKt.to("retry_screen_state", c1451400nlP.LJI)));
            C1451450nlU c1451450nlULIZJ = AbstractC1451370nlM.LIZJ();
            JSONObject jSONObject = c1451450nlULIZJ.LIZ;
            BaseMonitor.LJIILJJIL(jSONObject, "trace_step", c1451400nlP.LIZ);
            BaseMonitor.LJIIL(jSONObject, "trace_code", c1451400nlP.LIZIZ);
            BaseMonitor.LJIILJJIL(jSONObject, "retry_trace_msg", c1451400nlP.LIZJ);
            BaseMonitor.LJIILJJIL(jSONObject, "retry_handler", c1451400nlP.LIZLLL);
            BaseMonitor.LJIILJJIL(jSONObject, "retry_source", c1451400nlP.LJ);
            JSONObject jSONObject2 = c1451450nlULIZJ.LIZJ;
            BaseMonitor.LJIILLIIL(jSONObject2, "retry_resume_action", false);
            BaseMonitor.LJIILJJIL(jSONObject2, "retry_screen_state", c1451400nlP.LJI);
            AbstractC1451370nlM.LJFF(liveRetryTrace2, jSONObject, jSONObject2);
            C1451450nlU c1451450nlULIZJ2 = AbstractC1451370nlM.LIZJ();
            JSONObject jSONObject3 = c1451450nlULIZJ2.LIZ;
            BaseMonitor.LJIILJJIL(jSONObject3, "retry_handler", c1451400nlP.LIZLLL);
            BaseMonitor.LJIILJJIL(jSONObject3, "retry_source", c1451400nlP.LJ);
            JSONObject jSONObject4 = c1451450nlULIZJ2.LIZJ;
            BaseMonitor.LJIILLIIL(jSONObject4, "retry_resume_action", false);
            BaseMonitor.LJIILJJIL(jSONObject4, "retry_screen_state", c1451400nlP.LJI);
            liveRetryTrace2.LJ(c1451400nlP.LIZIZ, c1451400nlP.LIZ, c1451400nlP.LIZJ, c1451450nlULIZJ2.LIZ, c1451450nlULIZJ2.LIZIZ, c1451450nlULIZJ2.LIZJ);
        }
    }
}
