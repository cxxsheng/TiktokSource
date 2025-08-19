package X;

import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;

/* renamed from: X.0wiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1795490wiO implements InterfaceC1795540wiT {
    public final /* synthetic */ AudioService.ResultLessCallback LIZ;

    @Override // X.InterfaceC1795540wiT
    public final void onSuccess() {
        this.LIZ.onSucceed();
    }

    public C1795490wiO(AudioService.ResultLessCallback resultLessCallback) {
        this.LIZ = resultLessCallback;
    }

    public final void LIZ(int i, String str) {
        AudioService.ResultLessCallback resultLessCallback = this.LIZ;
        if (str == null) {
            str = "";
        }
        resultLessCallback.onFailed(i, str);
    }
}
