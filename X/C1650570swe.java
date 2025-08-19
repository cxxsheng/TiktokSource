package X;

import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;

/* renamed from: X.0swe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650570swe implements C07VH, InterfaceC1649470sus {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1649470sus
    public final long Ds() {
        return LiveNtpUtil.currentTimeMillis();
    }
}
