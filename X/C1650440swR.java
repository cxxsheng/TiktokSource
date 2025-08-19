package X;

import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0swR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650440swR implements C07VH, InterfaceC1650970sxI {
    public ILiveShareService a;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
    }
}
