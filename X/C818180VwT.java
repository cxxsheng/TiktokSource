package X;

import O.O;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C818180VwT extends Toast implements IDuxToastOperation {
    @Override // com.bytedance.dux.toast.IDuxToastOperation
    public final void dismiss() {
        try {
            cancel();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux9", "dis", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C818180VwT(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.dux.toast.IDuxToastOperation
    public final void makeShow(int i, int i2) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.toa.dux9", "maks", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }
}
