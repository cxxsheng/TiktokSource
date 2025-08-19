package X;

import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1715106gs implements IProgressCastService {
    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void liveGoRealTime() {
        AnonymousClass0701.LIZIZ().liveClarityStrategy();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void pause() {
        AnonymousClass0701.LIZIZ().LJIILJJIL();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void resume() {
        AnonymousClass0701.LIZIZ().LJIIZILJ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final InterfaceC1715406gv getProgressCastStreamShiftService() {
        return AnonymousClass0701.LIZIZ().LJIILL();
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final void seekTo(long j) {
        AnonymousClass0701.LIZIZ().LIZLLL(j);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final InterfaceC1162204Zt<Boolean> castScreenMode(DataCenter dataCenter) {
        return AnonymousClass0701.LIZIZ().castScreenMode(dataCenter);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService
    public final boolean isByteMatchCasting(DataCenter dataCenter) {
        return AnonymousClass0701.LIZIZ().isByteMatchCasting(dataCenter);
    }
}
