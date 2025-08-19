package com.bytedance.android.ad.rifle.perf;

import X.C1544500qBZ;
import X.InterfaceC1548070qHK;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RifleAdPerfMonitor {
    public long LIZ;
    public long LIZIZ;
    public final HashMap<String, Long> LIZJ;
    public MonitorResourceType LIZLLL;
    public String LJ;
    public int LJFF;
    public final AtomicBoolean LJI;
    public final JSONObject LJII;
    public InterfaceC1548070qHK LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public final void LIZIZ() {
        LIZ(new ALambdaS915S0100000_31(this, 2));
    }

    public final void LJFF() {
        LIZ(new ALambdaS915S0100000_31(this, 5));
    }

    public final void LJII() {
        LIZ(new ALambdaS915S0100000_31(this, 6));
    }

    public final void LJIIIIZZ() {
        this.LIZIZ = SystemClock.elapsedRealtime();
        LIZ(new ALambdaS915S0100000_31(this, 7));
    }

    public final void LJIIIZ() {
        LIZ(new ALambdaS915S0100000_31(this, 8));
    }

    public final void LJIIJ() {
        InterfaceC1548070qHK interfaceC1548070qHK;
        if (this.LIZ != 0) {
            this.LJII.putOpt("url", this.LJIIJJI).putOpt("type", "lynx").putOpt("res_type", Integer.valueOf(this.LIZLLL.getType())).putOpt("thread_strategy", Integer.valueOf(this.LJFF)).putOpt("err_msg", this.LJ);
            Set<Map.Entry<String, Long>> setEntrySet = this.LIZJ.entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "durationOfState.entries");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                this.LJII.putOpt((String) entry.getKey(), entry.getValue());
            }
            JSONObject jSONObjectPutOpt = new JSONObject().putOpt("value", Long.valueOf(this.LJIIIZ)).putOpt("log_extra", this.LJIIJ).putOpt("category", "umeng").putOpt("tag", "rifle_ad").putOpt("is_ad_event", ProfileManager.VERSION).putOpt("ad_extra_data", this.LJII);
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Json("rifle_ad_monitor", jSONObjectPutOpt);
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && iHostContextDepend.isDebuggable() && (interfaceC1548070qHK = this.LJIIIIZZ) != null) {
                interfaceC1548070qHK.d(jSONObjectPutOpt.toString(2));
            }
            this.LIZJ.clear();
        }
    }

    public final void LIZJ(String str) {
        LIZ(new ALambdaS156S1100000_31(this, str, 0));
    }

    public final void LIZLLL(int i) {
        this.LJFF = i;
        LIZ(new ALambdaS915S0100000_31(this, 3));
    }

    public final void LJ(MonitorResourceType monitorResourceType) {
        this.LIZLLL = monitorResourceType;
        LIZ(new ALambdaS915S0100000_31(this, 4));
    }

    public final void LJI(Throwable th) {
        LIZ(new ALambdaS504S0200000_31(this, th, 0));
    }

    public final void LIZ(Function1<? super Long, Unit> function1) {
        if (this.LIZ != 0) {
            function1.invoke(Long.valueOf(SystemClock.elapsedRealtime() - this.LIZ));
        }
    }

    public RifleAdPerfMonitor(long j, String str, String str2, String str3) {
        this.LJIIIZ = j;
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIL = str3;
        SystemClock.elapsedRealtime();
        this.LIZJ = new HashMap<>();
        this.LIZLLL = MonitorResourceType.NONE_RES;
        this.LJI = new AtomicBoolean(false);
        this.LJII = new JSONObject();
    }
}
