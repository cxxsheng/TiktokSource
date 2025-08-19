package X;

import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0NjA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606090NjA {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        ILiveCommerceService iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class);
        if (iLiveCommerceService != null) {
            return iLiveCommerceService.isEnterLiveRoom();
        }
        return false;
    }
}
