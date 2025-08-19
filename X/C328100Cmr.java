package X;

import com.bytedance.android.shopping.api.IPDPExpandedService;

/* renamed from: X.0Cmr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328100Cmr implements IPDPExpandedService {
    public static final C328100Cmr LIZIZ = new C328100Cmr();
    public boolean LIZ;

    @Override // com.bytedance.android.shopping.api.IPDPExpandedService
    public final boolean getPDPExpanded() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.IPDPExpandedService
    public final void setExpanded(boolean z) {
        this.LIZ = z;
    }
}
