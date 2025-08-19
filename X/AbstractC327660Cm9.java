package X;

import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cm9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC327660Cm9<ActionParams> extends CommonActionHandler<ActionParams> {
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public void onHandle(ActionContext actionContext, SlcCommonAction action, ActionParams actionparams, ActionUIContext actionUIContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public static void LIZIZ(ExecuteContext executeContext, Map map) {
        Intrinsics.checkNotNullParameter(executeContext, "<this>");
        executeContext.getNext().invoke("success", map);
    }

    public static void LIZ(AbstractC327660Cm9 abstractC327660Cm9, ExecuteContext executeContext) {
        abstractC327660Cm9.getClass();
        Intrinsics.checkNotNullParameter(executeContext, "<this>");
        executeContext.getNext().invoke("failed", null);
    }
}
