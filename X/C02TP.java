package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.homepage.dialog.loccheck.PizzaLocCheckHandlerStore;
import com.ss.android.ugc.aweme.popview.pizza.IPizzaLocCheckHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02TP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TP {
    public static final C02TP LIZ = new C02TP();
    public static final PizzaLocCheckHandlerStore LIZIZ = new PizzaLocCheckHandlerStore();

    public static boolean LIZ(String str) throws IllegalAccessException, InstantiationException {
        String id;
        if (StringsKt__StringsJVMKt.startsWith$default(str, "top_bar_", false, 2, null)) {
            id = "top_bar";
        } else if (StringsKt__StringsJVMKt.startsWith$default(str, "bottom_bar_", false, 2, null)) {
            id = "bottom_bar";
        } else if (StringsKt__StringsJVMKt.startsWith$default(str, "all_page_from_", false, 2, null)) {
            id = "all_page_from_tab";
        } else {
            id = str;
        }
        PizzaLocCheckHandlerStore pizzaLocCheckHandlerStore = LIZIZ;
        pizzaLocCheckHandlerStore.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        IPizzaLocCheckHandler iPizzaLocCheckHandlerNewInstance = pizzaLocCheckHandlerStore.LIZ.get(id);
        if (iPizzaLocCheckHandlerNewInstance == null) {
            try {
                Class<IPizzaLocCheckHandler> cls = PizzaLocCheckHandlerStore.LIZIZ.getValue().get(id);
                if (cls != null) {
                    iPizzaLocCheckHandlerNewInstance = cls.newInstance();
                    if (iPizzaLocCheckHandlerNewInstance != null) {
                        pizzaLocCheckHandlerStore.LIZ.put(id, iPizzaLocCheckHandlerNewInstance);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.di.loc18.piz6", "neins1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            return false;
        }
        return iPizzaLocCheckHandlerNewInstance.LIZ(str);
    }

    public static String LIZIZ(List locs) {
        Object objCreateFailure;
        Object next;
        Intrinsics.checkNotNullParameter(locs, "locs");
        Object obj = null;
        try {
            Iterator it = locs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (LIZ((String) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            objCreateFailure = (String) next;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.di.loc18.piz9", "gmatloc7", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }
}
