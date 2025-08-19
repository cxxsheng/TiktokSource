package X;

import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;

/* renamed from: X.0sx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650860sx7 implements C07VH, InterfaceC20902116k4 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20902116k4
    public final boolean z11() {
        return CleanScreenABUtils.canHideMoreInMuitlCase();
    }

    @Override // X.InterfaceC20902116k4
    public final boolean QD0(Boolean bool) {
        return CleanScreenABUtils.enableOptimize(bool);
    }
}
