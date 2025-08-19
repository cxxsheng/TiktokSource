package X;

import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdkapi.depend.model.Sticker;

/* renamed from: X.0nIJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433360nIJ implements InterfaceC1438780nR3 {
    public final /* synthetic */ EffectLiveBroadcastActivityProxy LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ Sticker LIZJ;
    public final /* synthetic */ ChangeStickerListener LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ Sticker LJFF;

    @Override // X.InterfaceC1438780nR3
    public final void onCancel() {
        ChangeStickerListener changeStickerListener = this.LIZLLL;
        if (changeStickerListener != null) {
            changeStickerListener.onResult(false, "");
        }
    }

    @Override // X.InterfaceC1438780nR3
    public final void onConfirm() {
        this.LIZ.LJIIIZ(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }

    public C1433360nIJ(EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy, String str, Sticker sticker, ChangeStickerListener changeStickerListener, String str2, Sticker sticker2) {
        this.LIZ = effectLiveBroadcastActivityProxy;
        this.LIZIZ = str;
        this.LIZJ = sticker;
        this.LIZLLL = changeStickerListener;
        this.LJ = str2;
        this.LJFF = sticker2;
    }
}
