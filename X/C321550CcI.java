package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CcI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321550CcI implements InterfaceC325100Ci1 {
    public static final C321550CcI b = new C321550CcI();
    public static final HashMap<String, List<Pair<C0CXC, Method>>> c = new HashMap<>();
    public static Function0<? extends List<C320660Car>> d;
    public final /* synthetic */ C328270Cn8 a = new C328270Cn8();

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    public static List LIZ() {
        List<C320660Car> listInvoke;
        Function0<? extends List<C320660Car>> function0 = d;
        if (function0 == null || (listInvoke = function0.invoke()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listInvoke;
    }

    public static void LIZIZ(C321920Cct event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<Pair<C0CXC, Method>> list = c.get(C321920Cct.class.getName());
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) pair.getSecond(), pair.getFirst(), new Object[]{event});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea5.ev.anc109", "pohea1ve", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
