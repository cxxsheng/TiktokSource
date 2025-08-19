package X;

import com.bytedance.bdlocation.api.ILocate;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.service.BDLocationExtrasService;

/* renamed from: X.19zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21763219zf {
    public static C21763219zf LIZIZ;
    public final ILocate LIZ = BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 3);

    public final ILocate LIZ(int i) {
        ILocate iLocate;
        if (BDLocationConfig.isMockEnable()) {
            return BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), 4);
        }
        if (i != 3 || (iLocate = this.LIZ) == null) {
            return BDLocationExtrasService.getLocate(BDLocationConfig.getContext(), i);
        }
        return iLocate;
    }
}
