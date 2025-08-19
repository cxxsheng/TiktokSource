package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272111Dpm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IHunterAbility iHunterAbility = (IHunterAbility) it.next();
            try {
                action.invoke(iHunterAbility);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.hu.abi.HunterAbilityDispatcher", "dis2", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, O.C("hunter ", iHunterAbility.getAbilityId(), " dispatch fail"));
            }
        }
    }
}
