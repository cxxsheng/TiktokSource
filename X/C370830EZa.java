package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenLynxMonitor$monitorIllegalLynxLoad$2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0EZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370830EZa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        String localClassName;
        ArrayList arrayList = new ArrayList();
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        for (Activity activity : activityStack) {
            String name = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(name);
        }
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || (localClassName = topActivity.getLocalClassName()) == null) {
            localClassName = "";
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new TeenLynxMonitor$monitorIllegalLynxLoad$2(str, str2, new Throwable(), arrayList, localClassName, null), 2, null);
    }
}
