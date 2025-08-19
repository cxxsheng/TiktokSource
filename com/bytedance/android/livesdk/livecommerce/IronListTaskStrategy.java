package com.bytedance.android.livesdk.livecommerce;

import O.O;
import X.C0OP7;
import X.C0OWC;
import X.C2347141GnV;
import X.C2347151GnW;
import X.InterfaceC2344971Gk0;
import android.content.Context;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.livesdk.livecommerce.IronListTaskStrategy;
import com.bytedance.android.livesdk.livecommerce.model.ECV2BrowseInfo;
import com.bytedance.android.livesdk.livecommerce.model.ECV2TaskInfo;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class IronListTaskStrategy implements InterfaceC2344971Gk0 {
    public Context LIZ;
    public int LIZJ;
    public ECV2TaskInfo LIZLLL;
    public Function1<? super String, Unit> LJ;
    public Function0<Unit> LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public String LIZIZ = "";
    public String LJIIIIZZ = "";
    public final C2347151GnW LJIILIIL = new TickListener() { // from class: X.1GnW
        @Override // com.bytedance.android.shopping.api.common.TickListener
        public final boolean onTick(long j) {
            int iIntValue;
            ECV2BrowseInfo eCV2BrowseInfo;
            Integer num;
            ECV2TaskInfo eCV2TaskInfo = this.a.LIZLLL;
            if (eCV2TaskInfo != null && (eCV2BrowseInfo = eCV2TaskInfo.browseInfo) != null && (num = eCV2BrowseInfo.stopDuration) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 5;
            }
            IronListTaskStrategy ironListTaskStrategy = this.a;
            long j2 = ironListTaskStrategy.LJIIL + 1;
            ironListTaskStrategy.LJIIL = j2;
            if (j2 >= iIntValue) {
                ironListTaskStrategy.LIZJ = 2;
                C0OWC.LIZLLL.unRegisterTickListener(ironListTaskStrategy.LJIILJJIL);
                return false;
            }
            return true;
        }
    };
    public final C2347141GnV LJIILJJIL = new TickListener() { // from class: X.1GnV
        @Override // com.bytedance.android.shopping.api.common.TickListener
        public final boolean onTick(long j) {
            long cumulativeDuration;
            int iIntValue;
            ECV2BrowseInfo eCV2BrowseInfo;
            Integer num;
            ECV2TaskInfo eCV2TaskInfo = this.a.LIZLLL;
            if (eCV2TaskInfo != null) {
                cumulativeDuration = eCV2TaskInfo.getCumulativeDuration();
            } else {
                cumulativeDuration = 0;
            }
            ECV2TaskInfo eCV2TaskInfo2 = this.a.LIZLLL;
            if (eCV2TaskInfo2 != null && (eCV2BrowseInfo = eCV2TaskInfo2.browseInfo) != null && (num = eCV2BrowseInfo.duration) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            IronListTaskStrategy ironListTaskStrategy = this.a;
            long j2 = ironListTaskStrategy.LJIIJJI + 1;
            ironListTaskStrategy.LJIIJJI = j2;
            long j3 = iIntValue;
            if (j2 + cumulativeDuration >= j3) {
                ironListTaskStrategy.LJIILIIL(false);
                IronListTaskStrategy ironListTaskStrategy2 = this.a;
                Function1<? super String, Unit> function1 = ironListTaskStrategy2.LJ;
                if (function1 != null) {
                    function1.invoke(StringsKt__StringsJVMKt.replace$default(ironListTaskStrategy2.LJIIIIZZ, "#{left_time}", "0", false, 4, (Object) null));
                }
                return false;
            }
            long j4 = (j3 - j2) - cumulativeDuration;
            Function1<? super String, Unit> function12 = ironListTaskStrategy.LJ;
            if (function12 != null) {
                function12.invoke(StringsKt__StringsJVMKt.replace$default(ironListTaskStrategy.LJIIIIZZ, "#{left_time}", String.valueOf(j4), false, 4, (Object) null));
                return true;
            }
            return true;
        }
    };

    @Override // X.InterfaceC2344971Gk0
    public final void LJII() {
        C0OWC.LIZLLL.registerTickListener(this.LJIILIIL);
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LJ() {
        this.LJFF = null;
        this.LJI = null;
        this.LJ = null;
        this.LJIIJ = false;
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LJI() {
        this.LJIIL = 0L;
        C0OWC.LIZLLL.unRegisterTickListener(this.LJIILIIL);
        LJIIL();
    }

    public final boolean LJIIJ() {
        ECV2TaskInfo eCV2TaskInfo = this.LIZLLL;
        if (eCV2TaskInfo == null || eCV2TaskInfo.taskStatus != 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LIZ() {
        if (!this.LJIIIZ && !LJIIJ() && this.LIZLLL != null) {
            C0OP7.LJIILLIIL(this.LIZ, "各直播间均可累计浏览时长");
            this.LJIIIZ = true;
        }
    }

    public final void LJIIL() {
        int i;
        if (!LJIIJ() && this.LIZLLL != null && (i = this.LIZJ) != 1) {
            if (i == 0) {
                LJII();
            }
            this.LIZJ = 1;
            C0OWC.LIZLLL.registerTickListener(this.LJIILJJIL);
        }
    }

    @Override // X.InterfaceC2344971Gk0
    public final void stopTask() {
        ECV2TaskInfo eCV2TaskInfo = this.LIZLLL;
        if (eCV2TaskInfo != null) {
            eCV2TaskInfo.setCumulativeDuration(eCV2TaskInfo.getCumulativeDuration() + this.LJIIJJI);
        }
        LJIIJJI(this.LIZLLL);
        C0OWC c0owc = C0OWC.LIZLLL;
        c0owc.unRegisterTickListener(this.LJIILIIL);
        c0owc.unRegisterTickListener(this.LJIILJJIL);
        this.LJIIJJI = 0L;
        this.LJIIL = 0L;
        this.LIZJ = 0;
        this.LJFF = null;
        this.LJ = null;
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LIZJ(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (StringUtilKt.isNotNullOrEmpty(originText)) {
            this.LJIIIIZZ = originText;
        }
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LJFF(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LJIIJ()) {
            this.LJ = callback;
        }
    }

    public final void LJIIJJI(ECV2TaskInfo eCV2TaskInfo) {
        if (eCV2TaskInfo == null) {
            return;
        }
        ECSPService eCSPService = ECSPService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("coin_mission_");
        sb.append(this.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        String json = GsonProtectorUtils.toJson(new Gson(), eCV2TaskInfo);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        eCSPService.putString(strRelease, json);
    }

    public final void LJIILIIL(boolean z) {
        ECV2TaskInfo eCV2TaskInfo;
        String str;
        if ((!LJIIJ() || z) && (eCV2TaskInfo = this.LIZLLL) != null && (str = eCV2TaskInfo.reportEvent) != null && StringUtilKt.isNotNullOrEmpty(str)) {
            CoreRequests.LJIIJJI(str, new ALambdaS935S0100000_51(this, 50));
        }
    }

    @Override // X.InterfaceC2344971Gk0
    public final String LJIIIIZZ(int i) {
        Function0<Unit> function0;
        int iIntValue;
        long cumulativeDuration;
        Integer num;
        Function0<Unit> function02;
        if (!LJIIJ()) {
            ECV2TaskInfo eCV2TaskInfo = this.LIZLLL;
            if (eCV2TaskInfo == null) {
                if (i != -1 && (function02 = this.LJFF) != null) {
                    function02.invoke();
                }
            } else {
                ECV2BrowseInfo eCV2BrowseInfo = eCV2TaskInfo.browseInfo;
                if (eCV2BrowseInfo != null && (num = eCV2BrowseInfo.duration) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                ECV2TaskInfo eCV2TaskInfo2 = this.LIZLLL;
                if (eCV2TaskInfo2 != null) {
                    cumulativeDuration = eCV2TaskInfo2.getCumulativeDuration();
                } else {
                    cumulativeDuration = 0;
                }
                return StringsKt__StringsJVMKt.replace$default(this.LJIIIIZZ, "#{left_time}", String.valueOf((iIntValue - cumulativeDuration) - this.LJIIJJI), false, 4, (Object) null);
            }
        } else if (i != -1 && (function0 = this.LJFF) != null) {
            function0.invoke();
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LJIIIZ(ECV2TaskInfo eCV2TaskInfo) {
        String str;
        ECV2BrowseInfo eCV2BrowseInfo;
        ECV2BrowseInfo eCV2BrowseInfo2;
        Integer num;
        ECV2TaskInfo eCV2TaskInfo2 = this.LIZLLL;
        int iIntValue = 0;
        long cumulativeDuration = 0;
        if (eCV2TaskInfo2 == null) {
            this.LIZLLL = eCV2TaskInfo;
            LJIIJJI(eCV2TaskInfo);
        } else {
            String str2 = null;
            if (eCV2TaskInfo != null && (eCV2BrowseInfo = eCV2TaskInfo.browseInfo) != null) {
                str = eCV2BrowseInfo.taskIndex;
            } else {
                str = null;
            }
            ECV2BrowseInfo eCV2BrowseInfo3 = eCV2TaskInfo2.browseInfo;
            if (eCV2BrowseInfo3 != null) {
                str2 = eCV2BrowseInfo3.taskIndex;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                if (eCV2TaskInfo != null) {
                    C0OWC c0owc = C0OWC.LIZLLL;
                    c0owc.unRegisterTickListener(this.LJIILIIL);
                    c0owc.unRegisterTickListener(this.LJIILJJIL);
                    eCV2TaskInfo.setCumulativeDuration(0L);
                    this.LJIIJJI = 0L;
                    this.LIZLLL = eCV2TaskInfo;
                    this.LIZJ = 0;
                    LJIIL();
                    LJIIJJI(eCV2TaskInfo);
                    return;
                }
                return;
            }
        }
        ECV2TaskInfo eCV2TaskInfo3 = this.LIZLLL;
        if (eCV2TaskInfo3 != null) {
            cumulativeDuration = eCV2TaskInfo3.getCumulativeDuration();
        }
        if (eCV2TaskInfo != null && (eCV2BrowseInfo2 = eCV2TaskInfo.browseInfo) != null && (num = eCV2BrowseInfo2.duration) != null) {
            iIntValue = num.intValue();
        }
        if (cumulativeDuration >= iIntValue) {
            LJIILIIL(true);
            Function0<Unit> function0 = this.LJFF;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        LJIIL();
        Function0<Unit> function02 = this.LJI;
        if (function02 != null) {
            function02.invoke();
        }
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LIZIZ(Context context, String userId) {
        ECV2TaskInfo eCV2TaskInfo;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = context;
        this.LIZIZ = userId;
        if (this.LIZLLL == null) {
            try {
                string = ECSPService.INSTANCE.getString(O.C("coin_mission_", this.LIZIZ), "");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.iro", "gloctai", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            if (StringUtilKt.isNotNullOrEmpty(string)) {
                eCV2TaskInfo = (ECV2TaskInfo) new Gson().fromJson(string, ECV2TaskInfo.class);
            } else {
                eCV2TaskInfo = null;
            }
            this.LIZLLL = eCV2TaskInfo;
        }
        if (this.LIZLLL != null) {
            LJIIL();
        }
    }

    @Override // X.InterfaceC2344971Gk0
    public final void LIZLLL(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        this.LJIIJ = true;
        if (function0 != null) {
            this.LJII = function0;
        }
        if (function02 != null) {
            this.LJFF = function02;
        }
        if (function03 != null) {
            this.LJI = function03;
        }
    }
}
