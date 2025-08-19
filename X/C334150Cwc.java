package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;

/* renamed from: X.0Cwc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334150Cwc {
    public static C334140Cwb LIZ() {
        C334140Cwb c334140Cwb = new C334140Cwb();
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            C334140Cwb c334140Cwb2 = (C334140Cwb) iAdapterService.getLiveSettingsValue("ecom_block_jit_compile", c334140Cwb);
            if (c334140Cwb2 == null) {
                return new C334140Cwb();
            }
            return c334140Cwb2;
        }
        return c334140Cwb;
    }
}
