package X;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS181S0400000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807830x2I implements InterfaceC1808200x2t<VideoMountInfo, Unit> {
    public final BdpAppContext LIZ;

    public C1807830x2I(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC1808200x2t
    public final Chain LIZ(Activity activity, Object obj, C1808170x2q callback) {
        VideoMountInfo params = (VideoMountInfo) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnMain();
        return chainCreate.map(new ALambdaS181S0400000_35(this, (C1807830x2I) activity, (Activity) params, (VideoMountInfo) callback, (InterfaceC1807920x2R<Unit>) 0));
    }
}
