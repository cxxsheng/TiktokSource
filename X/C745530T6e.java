package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745530T6e {
    public final List<C0T5U> LIZ;
    public final List<InterfaceC620502Nk> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Function1<? super C0T5U, Unit> invoker) {
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            invoker.invoke(it.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C745530T6e(List<? extends C0T5U> resolvers, List<? extends InterfaceC620502Nk> reporters) {
        Intrinsics.checkNotNullParameter(resolvers, "resolvers");
        Intrinsics.checkNotNullParameter(reporters, "reporters");
        this.LIZ = resolvers;
        this.LIZIZ = reporters;
    }

    public final void LIZ(Object nodeTag, Map<String, String> commonFields, String spaceName, Map<Object, Object> focusResults, Function2<? super C0T5U, ? super C0T4Y, Unit> invoker) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(commonFields, "commonFields");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(focusResults, "focusResults");
        Intrinsics.checkNotNullParameter(invoker, "invoker");
        C0T4Y c0t4y = new C0T4Y();
        c0t4y.LIZ.putAll(commonFields);
        for (C0T5U c0t5u : this.LIZ) {
            Object obj = c0t5u.LIZIZ;
            if (obj == null || Intrinsics.areEqual(obj, nodeTag)) {
                try {
                    ((LinkedHashMap) c0t5u.LIZ).clear();
                    c0t5u.LIZ.putAll(focusResults);
                    invoker.invoke(c0t5u, c0t4y);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.wave.ki.MonitorProcess", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    String message = th.getMessage();
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "this.stackTrace");
                    if (stackTrace.length != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" at ");
                        sb.append(th.getStackTrace()[0]);
                        message = Intrinsics.stringPlus(message, StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Throwable:");
                    sb2.append(message);
                    c0t4y.LIZLLL("resolve_error_msg", StringBuilderCache.release(sb2));
                }
                c0t5u.LIZ(c0t4y);
            }
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC620502Nk) it.next()).report(spaceName, c0t4y.LIZ);
        }
    }
}
