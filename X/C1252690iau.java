package X;

import android.app.Activity;
import android.content.Intent;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252690iau implements InterfaceC1252720iax {
    public static final C1252690iau LIZ = new C1252690iau();

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final String getName() {
        return "MainLaunchBizLaunchModeInfoGetter";
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
        boolean z;
        String activityClassName = activity.getClass().getName();
        String str = c1251120iYN.LIZIZ;
        String strLIZ = C1251150iYQ.LIZ(null);
        if (!Intrinsics.areEqual(str, strLIZ)) {
            return null;
        }
        AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
        Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
        if (!abstractC1252760ib1LIZ.LJIJ(activityClassName)) {
            return null;
        }
        Intent intent = activity.getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "firstActivity.intent");
        if (C1250930iY4.LIZIZ(intent, "mSourceBounds") == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1148920ftX c1148920ftX = new C1148920ftX("os_suggest");
            c1148920ftX.LIZIZ = "os_suggest";
            ((ConcurrentHashMap) c1148920ftX.LIZJ).put("referrer", str);
            ((ConcurrentHashMap) c1148920ftX.LIZJ).put("launcher_package_name", strLIZ);
            return c1148920ftX;
        }
        C1148920ftX c1148920ftX2 = new C1148920ftX("enter_launch");
        c1148920ftX2.LIZIZ = "enter_launch";
        ((ConcurrentHashMap) c1148920ftX2.LIZJ).put("referrer", str);
        ((ConcurrentHashMap) c1148920ftX2.LIZJ).put("launcher_package_name", strLIZ);
        return c1148920ftX2;
    }
}
