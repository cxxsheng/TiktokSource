package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.soloktv.controller.AbsSingActionHandler;
import com.bytedance.android.live.soloktv.controller.MultiActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pcr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC653140Pcr {
    public final ArrayList<InterfaceC653170Pcu> LIZ = new ArrayList<>();
    public final HashMap<Class<? extends AbstractC653120Pcp>, ArrayList<InterfaceC653150Pcs<? extends AbstractC653120Pcp>>> LIZIZ = new HashMap<>();
    public final HashSet<InterfaceC653150Pcs<?>> LIZJ = new HashSet<>();

    public final void LIZ(AbstractC653120Pcp action) throws NoSuchMethodException, SecurityException {
        boolean z;
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<InterfaceC653170Pcu> it = this.LIZ.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                if (it.next().LIZ(action) || z) {
                    z = true;
                }
            }
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept action :");
            sb.append(action);
            ALogger.i("BaseMusicActionController", StringBuilderCache.release(sb));
            return;
        }
        Class<?> cls = action.getClass();
        ArrayList<InterfaceC653150Pcs<? extends AbstractC653120Pcp>> arrayList = this.LIZIZ.get(cls);
        if (arrayList == null) {
            return;
        }
        Iterator<InterfaceC653150Pcs<? extends AbstractC653120Pcp>> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC653150Pcs<? extends AbstractC653120Pcp> next = it2.next();
            try {
                if (next instanceof AbsSingActionHandler) {
                    ((AbsSingActionHandler) next).transitionSingAction(action);
                } else if (next instanceof MultiActionHandler) {
                    ((MultiActionHandler) next).transitionSingAction(action);
                } else if (next instanceof MultiActionHandler) {
                    Method[] declaredMethods = next.getClass().getDeclaredMethods();
                    Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                    ArrayList arrayList2 = new ArrayList();
                    for (Method method : declaredMethods) {
                        if (Intrinsics.areEqual(method.getName(), "handle") && method.getGenericParameterTypes().length == 1) {
                            arrayList2.add(method);
                        }
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) it3.next(), next, new Object[]{action});
                    }
                } else {
                    Method declaredMethod = next.getClass().getDeclaredMethod("handle", cls);
                    if (declaredMethod != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, next, new Object[]{action});
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.con2.bas185", "senact", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
