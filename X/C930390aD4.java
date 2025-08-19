package X;

import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aD4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930390aD4 {
    public static final /* synthetic */ C930390aD4 LIZ = new C930390aD4();

    @JvmStatic
    public static ISendTrackService LIZ() {
        ISendTrackService iSendTrackServiceLIZJ = SendTrackServiceImpl.LIZJ();
        Intrinsics.checkNotNullExpressionValue(iSendTrackServiceLIZJ, "getService(...)");
        return iSendTrackServiceLIZJ;
    }
}
