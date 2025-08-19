package X;

import com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService;

/* renamed from: X.11Fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512911Fs implements BdpAutoTestService {
    public boolean a;

    @Override // com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService
    public final boolean getIsAppAutoTest() {
        return this.a;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.autotest.BdpAutoTestService
    public final void setIsAppAutoTest(boolean z) {
        this.a = z;
    }
}
