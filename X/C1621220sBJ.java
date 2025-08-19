package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621220sBJ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(InterfaceC1621200sBH panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        DataCenter dataCenter = panelContext.getDataCenter();
        if (dataCenter != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            return true;
        }
        return false;
    }
}
