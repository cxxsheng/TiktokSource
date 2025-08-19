package X;

import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHF extends AbstractC570130MHo {
    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.SHARE_SEND_ST_MSG_TOAST;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(C0MHC flowContext, Object obj) {
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, validTopActivity, "已发送", null, null, 0, false, null, false, 252, null);
        InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
        if (interfaceC570160MHr != null) {
            interfaceC570160MHr.LIZ(this, obj);
        }
    }
}
