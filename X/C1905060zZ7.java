package X;

import android.content.Context;
import com.bytedance.bdp.service.plug.animation.lottie.BdpAnimationViewImpl;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zZ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905060zZ7 implements BdpAnimationService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService
    public final BdpAnimationView createBdpAnimationView(Context context, BdpAnimationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new BdpAnimationViewImpl(context, config);
    }
}
