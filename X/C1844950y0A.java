package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0y0A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844950y0A implements InterfaceC1846360y2R {
    @Override // X.InterfaceC1846360y2R
    public final void LIZ() {
    }

    @Override // X.InterfaceC1846360y2R
    public final void onDismiss() {
        EventBusWrapper.post(new C0USS(false));
    }

    @Override // X.InterfaceC1846360y2R
    public final void onShow() {
        EventBusWrapper.post(new C0USS(true));
    }
}
