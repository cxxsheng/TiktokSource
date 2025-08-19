package X;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0Vj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809890Vj6 {
    public static Bundle LIZ;
    public static boolean LIZIZ;
    public static Boolean LIZJ;
    public static Boolean LIZLLL;
    public static ArrayList<String> LJ;
    public static Drawable LJFF;
    public static long LJI;

    public static void LIZ() {
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        Activity activityLIZJ = LIZJ(activityStack);
        Iterator it = ArrayIteratorKt.iterator(activityStack);
        while (it.hasNext()) {
            Activity activity = (Activity) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish other activity: ");
            sb.append(activity);
            LIZIZ(null, StringBuilderCache.release(sb), null, null);
            Boolean bool = LIZJ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual("com.ss.android.ugc.aweme.account.business.login.DYLoginActivity", activity.getClass().getName())) {
                LIZJ = null;
            } else if (Intrinsics.areEqual(LIZLLL, bool2) && Intrinsics.areEqual(activity, activityLIZJ)) {
                LIZLLL = null;
            } else if (!(activity instanceof IMainActivity) && !activity.isFinishing()) {
                ArrayList<String> arrayList = LJ;
                if (arrayList == null || !arrayList.contains(activity.getClass().getName())) {
                    Intrinsics.checkNotNull(activity);
                    for (String str : new String[]{"show_quick_switch_account"}) {
                        activity.getIntent().removeExtra(str);
                    }
                    activity.finish();
                }
            }
        }
        LJ = null;
    }

    public static Activity LIZJ(Activity[] activityArr) {
        if (activityArr.length <= 1) {
            Activity activity = (Activity) ArraysKt___ArraysKt.getOrNull(activityArr, 0);
            if (activity == null || (activity instanceof IMainActivity) || activity.isFinishing()) {
                return null;
            }
            return activity;
        }
        int length = activityArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                Activity activity2 = activityArr[length];
                if (!(activity2 instanceof IMainActivity) && !activity2.isFinishing()) {
                    return activity2;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
        }
        Activity activity3 = (Activity) ArraysKt___ArraysKt.getOrNull(activityArr, 0);
        if (activity3 == null || (activity3 instanceof IMainActivity) || activity3.isFinishing()) {
            return null;
        }
        return activity3;
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                全路径节点：");
        sb.append(str2);
        sb.append("\n                来自页面：");
        sb.append(str);
        sb.append("\n                切换前uid: ");
        sb.append(str3);
        sb.append("\n                切换后uid: ");
        sb.append(str4);
        sb.append("\n            ");
        RelationLog.i("切换账号优化", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }
}
