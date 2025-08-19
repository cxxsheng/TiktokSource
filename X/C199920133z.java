package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.133z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199920133z {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public C136T LIZIZ;
    public final C136R LIZJ;
    public final C136R LIZLLL;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.136R] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.136R] */
    public C199920133z() {
        final String str = "cpu";
        this.LIZJ = new C136P(this, str) { // from class: X.136R
            public WeakReference<C19958512wG> LIZLLL;
            public final String LJ;
            public final /* synthetic */ C199920133z LJFF;

            @Override // X.C136P
            public final String LIZIZ() {
                return this.LJ;
            }

            @Override // X.C136P
            public final List<String> LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("on_predict");
            }

            @Override // X.C136P
            public final void LIZLLL(C501140JeH c501140JeH) {
                if (this.LJFF.LIZIZ == null) {
                    C136W c136w = C136W.LIZIZ;
                    C136T c136t = null;
                    if (c501140JeH != null) {
                        c501140JeH.toString();
                        C136V c136v = new C136V();
                        try {
                            Object objLIZ = c501140JeH.LIZ("period");
                            if (!(objLIZ instanceof Double)) {
                                objLIZ = null;
                            }
                            Double d = (Double) objLIZ;
                            if (d != null) {
                                c136v.LIZ = Integer.valueOf((int) d.doubleValue()).intValue();
                            }
                            Object objLIZ2 = c501140JeH.LIZ("proc_usage");
                            if (!(objLIZ2 instanceof Boolean)) {
                                objLIZ2 = null;
                            }
                            Boolean bool = (Boolean) objLIZ2;
                            if (bool != null) {
                                c136v.LIZIZ = bool.booleanValue();
                            }
                            Object objLIZ3 = c501140JeH.LIZ("proc_speed");
                            if (!(objLIZ3 instanceof Boolean)) {
                                objLIZ3 = null;
                            }
                            Boolean bool2 = (Boolean) objLIZ3;
                            if (bool2 != null) {
                                c136v.LIZJ = bool2.booleanValue();
                            }
                            Object objLIZ4 = c501140JeH.LIZ("battery_level");
                            if (!(objLIZ4 instanceof Boolean)) {
                                objLIZ4 = null;
                            }
                            Boolean bool3 = (Boolean) objLIZ4;
                            if (bool3 != null) {
                                c136v.LIZLLL = bool3.booleanValue();
                            }
                            Object objLIZ5 = c501140JeH.LIZ("battery_temp");
                            if (!(objLIZ5 instanceof Boolean)) {
                                objLIZ5 = null;
                            }
                            Boolean bool4 = (Boolean) objLIZ5;
                            if (bool4 != null) {
                                c136v.LJ = bool4.booleanValue();
                            }
                            Object objLIZ6 = c501140JeH.LIZ("power_save");
                            if (!(objLIZ6 instanceof Boolean)) {
                                objLIZ6 = null;
                            }
                            Boolean bool5 = (Boolean) objLIZ6;
                            if (bool5 != null) {
                                c136v.LJFF = bool5.booleanValue();
                            }
                            Object objLIZ7 = c501140JeH.LIZ("thermal_status");
                            if (!(objLIZ7 instanceof Boolean)) {
                                objLIZ7 = null;
                            }
                            Boolean bool6 = (Boolean) objLIZ7;
                            if (bool6 != null) {
                                c136v.LJI = bool6.booleanValue();
                            }
                            c136w = new C136W(c136v);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.pyt.col.CpuPowerSharedCollector$SharedCollector", "oatt", "java/lang/Exception", ProfileManager.VERSION);
                            e.getMessage();
                        }
                    }
                    C199920133z c199920133z = this.LJFF;
                    Context context = this.LIZ.getContext();
                    if (context != null) {
                        c136t = new C136T(context, c136w);
                    }
                    c199920133z.LIZIZ = c136t;
                }
            }

            @Override // X.C136P
            public final void LJ(C19958512wG event) {
                C136S c136s;
                Intrinsics.checkNotNullParameter(event, "event");
                if (!Intrinsics.areEqual(event, this.LIZLLL.get())) {
                    this.LIZLLL = new WeakReference<>(event);
                    long j = event.LIZ;
                    C136T c136t = this.LJFF.LIZIZ;
                    if (c136t != null && (c136s = (C136S) c136t.LIZIZ(j)) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CpuPowerSharedCollector.updateAllValues: stat=");
                        sb.append(c136s);
                        StringBuilderCache.release(sb);
                        this.LJFF.LIZ.put("cpu_proc_usage", Float.valueOf(c136s.LIZJ.LIZJ));
                        this.LJFF.LIZ.put("cpu_proc_speed", Float.valueOf(c136s.LIZJ.LIZLLL));
                        this.LJFF.LIZ.put("power_battery_level", Integer.valueOf(c136s.LIZJ.LJI));
                        this.LJFF.LIZ.put("power_battery_temp", Float.valueOf(c136s.LIZJ.LJII));
                        this.LJFF.LIZ.put("power_power_save", Integer.valueOf(c136s.LIZJ.LJ));
                        this.LJFF.LIZ.put("power_thermal_status", Integer.valueOf(c136s.LIZJ.LJFF));
                        this.LJFF.LIZ.put("power_charging", Boolean.valueOf(c136s.LIZJ.LJIIIIZZ));
                    }
                }
                if (Intrinsics.areEqual(this.LJ, "cpu")) {
                    Object obj = ((LinkedHashMap) this.LJFF.LIZ).get("cpu_proc_usage");
                    if (obj != null) {
                        LJFF(obj, "proc_usage");
                    }
                    Object obj2 = ((LinkedHashMap) this.LJFF.LIZ).get("cpu_proc_speed");
                    if (obj2 != null) {
                        LJFF(obj2, "proc_speed");
                    }
                }
                if (Intrinsics.areEqual(this.LJ, "power")) {
                    Object obj3 = ((LinkedHashMap) this.LJFF.LIZ).get("power_battery_level");
                    if (obj3 != null) {
                        LJFF(obj3, "battery_level");
                    }
                    Object obj4 = ((LinkedHashMap) this.LJFF.LIZ).get("power_battery_temp");
                    if (obj4 != null) {
                        LJFF(obj4, "battery_temp");
                    }
                    Object obj5 = ((LinkedHashMap) this.LJFF.LIZ).get("power_power_save");
                    if (obj5 != null) {
                        LJFF(obj5, "power_save");
                    }
                    Object obj6 = ((LinkedHashMap) this.LJFF.LIZ).get("power_thermal_status");
                    if (obj6 != null) {
                        LJFF(obj6, "thermal_status");
                    }
                    Object obj7 = ((LinkedHashMap) this.LJFF.LIZ).get("power_charging");
                    if (obj7 != null) {
                        LJFF(obj7, "charging");
                    }
                }
                LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("----[");
                sb2.append(this.LJ);
                sb2.append("][");
                sb2.append(event.LIZIZ);
                sb2.append("][");
                sb2.append(event.LIZ);
                sb2.append("]: ");
                sb2.append(this.LIZIZ);
                StringBuilderCache.release(sb2);
            }

            {
                Intrinsics.checkNotNullParameter(str, "category");
                this.LJFF = this;
                this.LJ = str;
                this.LIZLLL = new WeakReference<>(null);
            }
        };
        final String str2 = "power";
        this.LIZLLL = new C136P(this, str2) { // from class: X.136R
            public WeakReference<C19958512wG> LIZLLL;
            public final String LJ;
            public final /* synthetic */ C199920133z LJFF;

            @Override // X.C136P
            public final String LIZIZ() {
                return this.LJ;
            }

            @Override // X.C136P
            public final List<String> LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("on_predict");
            }

            @Override // X.C136P
            public final void LIZLLL(C501140JeH c501140JeH) {
                if (this.LJFF.LIZIZ == null) {
                    C136W c136w = C136W.LIZIZ;
                    C136T c136t = null;
                    if (c501140JeH != null) {
                        c501140JeH.toString();
                        C136V c136v = new C136V();
                        try {
                            Object objLIZ = c501140JeH.LIZ("period");
                            if (!(objLIZ instanceof Double)) {
                                objLIZ = null;
                            }
                            Double d = (Double) objLIZ;
                            if (d != null) {
                                c136v.LIZ = Integer.valueOf((int) d.doubleValue()).intValue();
                            }
                            Object objLIZ2 = c501140JeH.LIZ("proc_usage");
                            if (!(objLIZ2 instanceof Boolean)) {
                                objLIZ2 = null;
                            }
                            Boolean bool = (Boolean) objLIZ2;
                            if (bool != null) {
                                c136v.LIZIZ = bool.booleanValue();
                            }
                            Object objLIZ3 = c501140JeH.LIZ("proc_speed");
                            if (!(objLIZ3 instanceof Boolean)) {
                                objLIZ3 = null;
                            }
                            Boolean bool2 = (Boolean) objLIZ3;
                            if (bool2 != null) {
                                c136v.LIZJ = bool2.booleanValue();
                            }
                            Object objLIZ4 = c501140JeH.LIZ("battery_level");
                            if (!(objLIZ4 instanceof Boolean)) {
                                objLIZ4 = null;
                            }
                            Boolean bool3 = (Boolean) objLIZ4;
                            if (bool3 != null) {
                                c136v.LIZLLL = bool3.booleanValue();
                            }
                            Object objLIZ5 = c501140JeH.LIZ("battery_temp");
                            if (!(objLIZ5 instanceof Boolean)) {
                                objLIZ5 = null;
                            }
                            Boolean bool4 = (Boolean) objLIZ5;
                            if (bool4 != null) {
                                c136v.LJ = bool4.booleanValue();
                            }
                            Object objLIZ6 = c501140JeH.LIZ("power_save");
                            if (!(objLIZ6 instanceof Boolean)) {
                                objLIZ6 = null;
                            }
                            Boolean bool5 = (Boolean) objLIZ6;
                            if (bool5 != null) {
                                c136v.LJFF = bool5.booleanValue();
                            }
                            Object objLIZ7 = c501140JeH.LIZ("thermal_status");
                            if (!(objLIZ7 instanceof Boolean)) {
                                objLIZ7 = null;
                            }
                            Boolean bool6 = (Boolean) objLIZ7;
                            if (bool6 != null) {
                                c136v.LJI = bool6.booleanValue();
                            }
                            c136w = new C136W(c136v);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.pyt.col.CpuPowerSharedCollector$SharedCollector", "oatt", "java/lang/Exception", ProfileManager.VERSION);
                            e.getMessage();
                        }
                    }
                    C199920133z c199920133z = this.LJFF;
                    Context context = this.LIZ.getContext();
                    if (context != null) {
                        c136t = new C136T(context, c136w);
                    }
                    c199920133z.LIZIZ = c136t;
                }
            }

            @Override // X.C136P
            public final void LJ(C19958512wG event) {
                C136S c136s;
                Intrinsics.checkNotNullParameter(event, "event");
                if (!Intrinsics.areEqual(event, this.LIZLLL.get())) {
                    this.LIZLLL = new WeakReference<>(event);
                    long j = event.LIZ;
                    C136T c136t = this.LJFF.LIZIZ;
                    if (c136t != null && (c136s = (C136S) c136t.LIZIZ(j)) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CpuPowerSharedCollector.updateAllValues: stat=");
                        sb.append(c136s);
                        StringBuilderCache.release(sb);
                        this.LJFF.LIZ.put("cpu_proc_usage", Float.valueOf(c136s.LIZJ.LIZJ));
                        this.LJFF.LIZ.put("cpu_proc_speed", Float.valueOf(c136s.LIZJ.LIZLLL));
                        this.LJFF.LIZ.put("power_battery_level", Integer.valueOf(c136s.LIZJ.LJI));
                        this.LJFF.LIZ.put("power_battery_temp", Float.valueOf(c136s.LIZJ.LJII));
                        this.LJFF.LIZ.put("power_power_save", Integer.valueOf(c136s.LIZJ.LJ));
                        this.LJFF.LIZ.put("power_thermal_status", Integer.valueOf(c136s.LIZJ.LJFF));
                        this.LJFF.LIZ.put("power_charging", Boolean.valueOf(c136s.LIZJ.LJIIIIZZ));
                    }
                }
                if (Intrinsics.areEqual(this.LJ, "cpu")) {
                    Object obj = ((LinkedHashMap) this.LJFF.LIZ).get("cpu_proc_usage");
                    if (obj != null) {
                        LJFF(obj, "proc_usage");
                    }
                    Object obj2 = ((LinkedHashMap) this.LJFF.LIZ).get("cpu_proc_speed");
                    if (obj2 != null) {
                        LJFF(obj2, "proc_speed");
                    }
                }
                if (Intrinsics.areEqual(this.LJ, "power")) {
                    Object obj3 = ((LinkedHashMap) this.LJFF.LIZ).get("power_battery_level");
                    if (obj3 != null) {
                        LJFF(obj3, "battery_level");
                    }
                    Object obj4 = ((LinkedHashMap) this.LJFF.LIZ).get("power_battery_temp");
                    if (obj4 != null) {
                        LJFF(obj4, "battery_temp");
                    }
                    Object obj5 = ((LinkedHashMap) this.LJFF.LIZ).get("power_power_save");
                    if (obj5 != null) {
                        LJFF(obj5, "power_save");
                    }
                    Object obj6 = ((LinkedHashMap) this.LJFF.LIZ).get("power_thermal_status");
                    if (obj6 != null) {
                        LJFF(obj6, "thermal_status");
                    }
                    Object obj7 = ((LinkedHashMap) this.LJFF.LIZ).get("power_charging");
                    if (obj7 != null) {
                        LJFF(obj7, "charging");
                    }
                }
                LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("----[");
                sb2.append(this.LJ);
                sb2.append("][");
                sb2.append(event.LIZIZ);
                sb2.append("][");
                sb2.append(event.LIZ);
                sb2.append("]: ");
                sb2.append(this.LIZIZ);
                StringBuilderCache.release(sb2);
            }

            {
                Intrinsics.checkNotNullParameter(str2, "category");
                this.LJFF = this;
                this.LJ = str2;
                this.LIZLLL = new WeakReference<>(null);
            }
        };
    }
}
