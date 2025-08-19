package X;

import android.app.Activity;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.ALambdaS181S0400000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x2J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807840x2J implements InterfaceC1808200x2t<VideoPublishInfo, VideoPublishCallbackData> {
    public final BdpAppContext LIZ;

    public C1807840x2J(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC1808200x2t
    public final Chain LIZ(Activity activity, Object obj, C1808170x2q callback) {
        VideoPublishInfo params = (VideoPublishInfo) obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return Chain.Companion.create().join(new ALambdaS181S0400000_35(this, (C1807840x2J) activity, (Activity) params, (VideoPublishInfo) callback, (InterfaceC1807920x2R<VideoPublishCallbackData>) 1));
    }
}
