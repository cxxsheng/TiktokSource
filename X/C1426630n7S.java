package X;

import Y.ACListenerS554S0100000_30;
import Y.ADListenerS434S0200000_30;
import android.content.Context;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n7S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426630n7S extends BaseStatefulMethod<JSONObject, Object> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        this.a.clear();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject params, CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = new JSONObject();
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context2 = context.getContext();
        c0bvdLIZ.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context2, 4);
        builder.LIZ.LIZLLL = "确认前往其他直播间吗？";
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS554S0100000_30(jSONObject, 40));
        builder.LIZIZ(0, R.string.__res_0x7f119982, new ACListenerS554S0100000_30(jSONObject, 41));
        builder.LIZ.LJIIIIZZ = new ADListenerS434S0200000_30(this, jSONObject, 7);
        builder.LJII();
    }
}
