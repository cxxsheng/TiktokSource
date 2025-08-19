package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355580Dq5 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(InterfaceC355980Dqj platformContainerDelegate, String btm, String str) {
        Intrinsics.checkNotNullParameter(platformContainerDelegate, "platformContainerDelegate");
        Intrinsics.checkNotNullParameter(btm, "btm");
        platformContainerDelegate.getPlatformContainer();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(platformContainerDelegate);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(btm, pageFinderVia, BcmParams.Companion.fromJSON(str));
    }
}
