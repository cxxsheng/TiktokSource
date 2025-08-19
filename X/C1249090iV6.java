package X;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.timon.douyin.reasonable_permission.manager.ReasonablePermissionManager;
import com.bytedance.timon.douyin.reasonable_permission.util.ReasonablePermissionUtil;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249090iV6 {
    public static final C1249090iV6 LIZJ = new C1249090iV6();
    public static final CopyOnWriteArrayList<C1249160iVD> LIZ = new CopyOnWriteArrayList<>();
    public static final C1249180iVF LIZIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0iVF
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            C1249090iV6.LIZJ.LIZ(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            C1249090iV6.LIZJ.LIZ(activity);
        }
    };

    public final synchronized C1249160iVD LIZIZ() {
        CopyOnWriteArrayList<C1249160iVD> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.size() > 0) {
            return copyOnWriteArrayList.get(0);
        }
        return null;
    }

    public final void LIZ(Activity activity) {
        String strLIZ;
        String strLIZ2;
        String string;
        int i;
        C1249140iVB[] c1249140iVBArrLJFF;
        String[] strArrLIZ;
        String string2;
        int i2;
        int i3;
        C1249140iVB[] c1249140iVBArrLJFF2;
        String[] strArrLIZ2;
        String string3;
        String strValueOf = String.valueOf(System.identityHashCode(activity));
        C1249160iVD c1249160iVDLIZIZ = LIZIZ();
        if (c1249160iVDLIZIZ != null && Intrinsics.areEqual(c1249160iVDLIZIZ.LIZ, strValueOf)) {
            return;
        }
        String activityName = activity.getClass().getName();
        C1249100iV7 c1249100iV7 = ReasonablePermissionManager.LIZIZ;
        if (c1249100iV7 == null || (c1249140iVBArrLJFF2 = c1249100iV7.LJFF()) == null) {
            strLIZ = "";
        } else {
            strLIZ = "";
            for (C1249140iVB c1249140iVB : c1249140iVBArrLJFF2) {
                if (Intrinsics.areEqual(c1249140iVB.LIZIZ(), activity.getClass().getName()) && (strArrLIZ2 = c1249140iVB.LIZ()) != null) {
                    for (String str : strArrLIZ2) {
                        Intent intent = activity.getIntent();
                        Intrinsics.checkExpressionValueIsNotNull(intent, "activity.intent");
                        Bundle extras = intent.getExtras();
                        if (extras != null && (string3 = extras.getString(str)) != null) {
                            strLIZ = ReasonablePermissionUtil.LIZ(string3);
                        }
                    }
                }
            }
        }
        if (Intrinsics.areEqual(strLIZ, "")) {
            Lazy lazy = ReasonablePermissionUtil.LIZ;
            Intent intent2 = activity.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent2, "activity.intent");
            strLIZ = ReasonablePermissionUtil.LIZ(String.valueOf(intent2.getData()));
        }
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, "surl=", 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, "template.js", iIndexOf$default, false, 4, (Object) null);
        if (iIndexOf$default == -1 || iIndexOf$default2 == -1 || (i2 = iIndexOf$default + 5) > strLIZ.length() - 1 || (i3 = iIndexOf$default2 + 11) > strLIZ.length() - 1 || (string = strLIZ.subSequence(i2, i3).toString()) == null) {
            C1249100iV7 c1249100iV72 = ReasonablePermissionManager.LIZIZ;
            if (c1249100iV72 == null || (c1249140iVBArrLJFF = c1249100iV72.LJFF()) == null) {
                strLIZ2 = "";
            } else {
                strLIZ2 = "";
                for (C1249140iVB c1249140iVB2 : c1249140iVBArrLJFF) {
                    if (Intrinsics.areEqual(c1249140iVB2.LIZIZ(), activity.getClass().getName()) && (strArrLIZ = c1249140iVB2.LIZ()) != null) {
                        for (String str2 : strArrLIZ) {
                            Intent intent3 = activity.getIntent();
                            Intrinsics.checkExpressionValueIsNotNull(intent3, "activity.intent");
                            Bundle extras2 = intent3.getExtras();
                            if (extras2 != null && (string2 = extras2.getString(str2)) != null) {
                                strLIZ2 = ReasonablePermissionUtil.LIZ(string2);
                            }
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(strLIZ2, "")) {
                Lazy lazy2 = ReasonablePermissionUtil.LIZ;
                Intent intent4 = activity.getIntent();
                Intrinsics.checkExpressionValueIsNotNull(intent4, "activity.intent");
                strLIZ2 = ReasonablePermissionUtil.LIZ(String.valueOf(intent4.getData()));
            }
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ2, "url=", 0, false, 6, (Object) null);
            int iIndexOf$default4 = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ2, "?", iIndexOf$default3, false, 4, (Object) null);
            if (iIndexOf$default3 == -1 || iIndexOf$default4 == -1 || (i = iIndexOf$default3 + 4) > strLIZ2.length() - 1 || iIndexOf$default4 > strLIZ2.length() - 1 || (string = strLIZ2.subSequence(i, iIndexOf$default4).toString()) == null) {
                string = "";
            }
        }
        Intrinsics.checkExpressionValueIsNotNull(activityName, "activityName");
        C1249160iVD c1249160iVD = new C1249160iVD(strValueOf, activityName, string);
        synchronized (this) {
            CopyOnWriteArrayList<C1249160iVD> copyOnWriteArrayList = LIZ;
            if (copyOnWriteArrayList.size() > 0) {
                copyOnWriteArrayList.clear();
            }
            copyOnWriteArrayList.add(c1249160iVD);
        }
    }
}
