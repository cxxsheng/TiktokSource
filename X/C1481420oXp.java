package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0oXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481420oXp {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        C0CMU pkService;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (pkService = iLinkServiceExternal.getPkService()) != null && pkService.Ec() > 0) {
            return R.drawable.__res_0x7f086a70;
        }
        return R.drawable.__res_0x7f0871eb;
    }
}
