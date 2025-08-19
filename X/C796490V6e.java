package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountHandleActivity;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796490V6e {
    public static AbstractC794300Uz3<?> LIZ;
    public static C0V34 LIZIZ;
    public static Function1<? super C305120Bqt, Unit> LIZJ;

    public static void LIZIZ() {
        Activity activity;
        TwiceAccountHandleActivity twiceAccountHandleActivity;
        Context contextLIZIZ = C800090VKa.LIZIZ();
        if (contextLIZIZ == null) {
            contextLIZIZ = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (contextLIZIZ instanceof TwiceAccountHandleActivity) {
            twiceAccountHandleActivity = (TwiceAccountHandleActivity) contextLIZIZ;
        } else {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            int length = activityStack.length;
            int i = 0;
            while (true) {
                activity = null;
                if (i >= length) {
                    break;
                }
                activity = activityStack[i];
                if (activity instanceof TwiceAccountHandleActivity) {
                    break;
                } else {
                    i++;
                }
            }
            if (activity instanceof TwiceAccountHandleActivity) {
                twiceAccountHandleActivity = (TwiceAccountHandleActivity) activity;
            } else {
                return;
            }
        }
        if (twiceAccountHandleActivity != null && !twiceAccountHandleActivity.isFinishing()) {
            twiceAccountHandleActivity.finish();
        }
    }

    public static void LIZ(C305120Bqt c305120Bqt) {
        BaseAccountFlowFragment baseAccountFlowFragment;
        Function1<? super C305120Bqt, Unit> function1 = LIZJ;
        if (function1 != null) {
            function1.invoke(c305120Bqt);
        } else {
            LIZIZ();
            AbstractC794300Uz3<?> abstractC794300Uz3 = LIZ;
            if (abstractC794300Uz3 != null && (baseAccountFlowFragment = abstractC794300Uz3.LIZ) != null) {
                baseAccountFlowFragment.showErrorToast("操作失败");
            }
        }
        LIZJ = null;
    }
}
