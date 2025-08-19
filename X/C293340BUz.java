package X;

import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0BUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293340BUz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DataCenter dataCenter) {
        return ((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).isPaidLive(dataCenter);
    }
}
