package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.dpf.scenario.AnrNitaBlockPreCreate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* renamed from: X.0j6u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272530j6u extends AbstractC1268480j0N implements AnrListener {
    public final Context a;

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return "AnrScenario";
    }

    public C1272530j6u(Context context) {
        this.a = context;
    }

    @Override // com.bytedance.sysoptimizer.anr.AnrListener
    public final void onAnrChange(boolean z, int i, AnrManager.AnrReason anrReason) {
        Context context;
        String str;
        Object objCreateFailure;
        Context context2;
        if (z) {
            onEvent("AnrScenario", 0, "anr", MapsKt__MapsJVMKt.mapOf(new Pair("anr_level", String.valueOf(i))));
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList = new ArrayList();
            Lazy lazy = AnrNitaBlockPreCreate.LIZIZ;
            if (((C1272540j6v) lazy.getValue()).LIZIZ()) {
                arrayList.add(new C1277410jEm(((C1272540j6v) lazy.getValue()).LIZ(), ((C1272540j6v) lazy.getValue()).LIZJ()));
            }
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ddpf_anr_disable_heap_adjust", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dp.sce5.anr10", "isena", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue() && (context2 = this.a) != null) {
                arrayList.add(new C1272550j6w(context2, 100, 0, 0));
            }
            if (C3220016p.LIZ() > 0 && this.a != null) {
                long jFreeMemory = Runtime.getRuntime().freeMemory();
                if (jFreeMemory > C3220016p.LIZ() * 1024 * 1024) {
                    arrayList.add(new C1272300j6X(this.a, -19));
                }
                if (jFreeMemory < C3220016p.LIZ() * 1024 * 1024 * 0.6d) {
                    arrayList.add(new C1272300j6X(this.a, 19));
                }
            }
        } else if (C3220016p.LIZ() > 0 && (context = this.a) != null) {
            arrayList.add(new C1272300j6X(context, 0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (anrReason != null) {
            linkedHashMap.put("anr_reason", Integer.valueOf(anrReason.getReason()));
        }
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "on_anr_on_";
        } else {
            str = "on_anr_off_";
        }
        sb.append(str);
        sb.append(i);
        LJJJIL().LJ(StringBuilderCache.release(sb), linkedHashMap);
        LJJJIL().LJFF(Boolean.valueOf(z), "during_anr");
        LJJJI(arrayList);
    }
}
