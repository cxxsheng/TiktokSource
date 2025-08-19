package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ipN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1261660ipN implements InterfaceC1261860iph {
    @Override // X.InterfaceC1261860iph
    public final String LIZ() {
        C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL);
        if (c1261580ipFLIZ == null || !(c1261580ipFLIZ.LIZIZ() instanceof C1267690iz6)) {
            return "";
        }
        Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
        Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.FragmentItem");
        String str = ((AbstractC1267670iz4) objLIZIZ).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getName(...)");
        return str;
    }

    @Override // X.InterfaceC1261860iph
    public final String getActivityName() {
        String name;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            name = topActivity.getClass().getName();
        } else {
            name = null;
        }
        C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIIL);
        if (c1261580ipFLIZ != null && (c1261580ipFLIZ.LIZIZ() instanceof C1267680iz5)) {
            Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
            Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.ActivityItem");
            return ((AbstractC1267670iz4) objLIZIZ).LIZIZ;
        }
        return name;
    }
}
