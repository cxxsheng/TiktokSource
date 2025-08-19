package X;

import Y.ACListenerS554S0100000_30;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414030mn8 extends AbstractC1410780mht<C075O, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        LiveDialog.Builder builder = new LiveDialog.Builder(context.getContext(), 7);
        builder.LJI(R.string.__res_0x7f11a944);
        builder.LIZJ(1, C1621630sBy.LJJIII(R.string.__res_0x7f11a869), new ACListenerS554S0100000_30(this, 47));
        builder.LIZJ(0, C1621630sBy.LJJIII(R.string.__res_0x7f11a87b), new ACListenerS554S0100000_30(this, 39));
        builder.LIZLLL(0, true);
        builder.LJ(16.0f);
        builder.LJII();
    }
}
