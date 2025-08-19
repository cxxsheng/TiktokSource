package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.google.common.base.Preconditions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.sticker.service.IStickerNavigatorProviderService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1FDU, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FDU {
    public static C1FD5 LIZ;

    public static C1FD5 LIZ() {
        C690340Qvl c690340QvlLIZ;
        if (LIZ == null) {
            synchronized (C1FD5.class) {
                if (LIZ == null) {
                    ServiceManager serviceManager = ServiceManager.get();
                    Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                    IStickerNavigatorProviderService iStickerNavigatorProviderService = (IStickerNavigatorProviderService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IStickerNavigatorProviderService.class));
                    if (iStickerNavigatorProviderService != null) {
                        c690340QvlLIZ = iStickerNavigatorProviderService.LIZ();
                    } else {
                        c690340QvlLIZ = null;
                    }
                    LIZ = c690340QvlLIZ;
                }
            }
        }
        Preconditions.checkNotNull(LIZ, "call initNavigation first", new Object[0]);
        C1FD5 c1fd5 = LIZ;
        Intrinsics.checkNotNull(c1fd5);
        return c1fd5;
    }
}
