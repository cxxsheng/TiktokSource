package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iAY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236350iAY {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(Throwable th) {
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTrace = th.getStackTrace();
        Intrinsics.checkExpressionValueIsNotNull(stackTrace, "throwable.stackTrace");
        for (StackTraceElement it : stackTrace) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String className = it.getClassName();
            if (className != null && className.length() != 0) {
                String className2 = it.getClassName();
                Intrinsics.checkExpressionValueIsNotNull(className2, "it.className");
                if (!StringsKt__StringsJVMKt.startsWith$default(className2, "com.bytedance.squirtle.security.jump.consumer.", false, 2, null)) {
                    String className3 = it.getClassName();
                    Intrinsics.checkExpressionValueIsNotNull(className3, "it.className");
                    if (!StringsKt__StringsJVMKt.startsWith$default(className3, "com.bytedance.helios.binder.", false, 2, null)) {
                        arrayList.add(it);
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(th.getClass().getName());
        sb.append(": JumpEventStackTrace\n");
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            StackTraceElement stackTraceElement = (StackTraceElement) it2.next();
            sb.append("at ");
            sb.append(stackTraceElement.toString());
            sb.append('\n');
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public static Object LIZIZ(final String str, C1236380iAb c1236380iAb, Function0 function0) {
        final String str2;
        Map<String, Long> map;
        long jNanoTime = System.nanoTime();
        Object objInvoke = function0.invoke();
        final long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000;
        if (c1236380iAb != null && (map = c1236380iAb.LJIJJLI) != null) {
            map.put(str, Long.valueOf(jNanoTime2));
        }
        if (C1235270i8o.LIZ(C1236480iAl.LIZIZ.LJI())) {
            if (c1236380iAb != null) {
                str2 = c1236380iAb.LJIL;
            } else {
                str2 = null;
            }
            AtomicInteger atomicInteger = ThreadUtils.LIZ;
            ThreadUtils.LIZLLL(new Runnable() { // from class: X.0iAZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean z;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("event_type", "perf_cost");
                    AtomicBoolean atomicBoolean = C1236480iAl.LIZ;
                    jSONObject.put("enable", C1236480iAl.LIZIZ.LIZJ());
                    C1236480iAl c1236480iAl = C1236620iAz.LIZ;
                    if (C1236620iAz.LIZJ != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jSONObject.put("is_abtest", z);
                    jSONObject.put("config_version", C1236480iAl.LIZIZ.LJIIZILJ());
                    jSONObject.put("jump_type", str2);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(str, jNanoTime2);
                    boolean z2 = C1236240iAN.LIZ;
                    ApmAgent.monitorEvent("squirtle_appjump_apm", jSONObject, jSONObject2, null);
                }
            });
        }
        return objInvoke;
    }
}
