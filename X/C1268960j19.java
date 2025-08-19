package X;

import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.service.MLVideoChannelImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268960j19 {
    public static final /* synthetic */ C1268960j19 LIZ = new C1268960j19();

    @JvmStatic
    public static IMLVideoChannelService LIZ() {
        IMLVideoChannelService iMLVideoChannelServiceLJJIL = MLVideoChannelImpl.LJJIL();
        Intrinsics.checkNotNullExpressionValue(iMLVideoChannelServiceLJJIL, "getService(...)");
        return iMLVideoChannelServiceLJJIL;
    }
}
