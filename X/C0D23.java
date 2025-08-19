package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0D23, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D23 {
    public static final C0D23 LIZ = new C0D23();

    public static C0D24 LIZ() {
        C0D24 c0d24 = new C0D24();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            C0D24 c0d242 = (C0D24) iAdapterService.getLiveSettingsValue("live_ecom_base_optv2", c0d24);
            if (c0d242 == null) {
                return new C0D24();
            }
            return c0d242;
        }
        return c0d24;
    }
}
