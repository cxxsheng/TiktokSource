package X;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import com.bytedance.android.livehostapi.business.IHostMiniAppCard;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService;
import com.bytedance.bdp.serviceapi.hostimpl.card.IBdpCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11GT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11GT implements IHostMiniAppCard {
    @Override // com.bytedance.android.livehostapi.business.IHostMiniAppCard
    public final void getLiveCard(Context context, String appId, int i, int i2, final InterfaceC1459570nya callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((BdpMiniAppCardService) BdpManager.getInst().getService(BdpMiniAppCardService.class)).createCard(context, appId, i, i2, new BdpMiniAppCardService.BdpCanvasSetupCallback() { // from class: X.0nyq
            @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService.BdpCanvasSetupCallback
            public final void onFail(String str) {
                callback.onFail(str);
            }

            /* JADX WARN: Type inference failed for: r2v0, types: [X.1Isf] */
            @Override // com.bytedance.bdp.serviceapi.hostimpl.card.BdpMiniAppCardService.BdpCanvasSetupCallback
            public final void onSuccess(long j, final IBdpCard bdpCard) {
                Intrinsics.checkNotNullParameter(bdpCard, "bdpCard");
                ?? r2 = new InterfaceC1459550nyY() { // from class: X.1Isf
                    @Override // X.InterfaceC1459550nyY
                    public final void close() {
                        bdpCard.close();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void hide() {
                        bdpCard.hide();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void pauseCast() {
                        bdpCard.pauseCast();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void resumeCast() {
                        bdpCard.resumeCast();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void show() {
                        bdpCard.show();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void stopCast() {
                        bdpCard.stopCast();
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void LIZ(Surface surface) {
                        Intrinsics.checkNotNullParameter(surface, "surface");
                        bdpCard.startCast(surface, 15);
                    }

                    @Override // X.InterfaceC1459550nyY
                    public final void updateSize(int i3, int i4) {
                        bdpCard.updateSize(i3, i4);
                    }
                };
                View cardView = bdpCard.getCardView();
                bdpCard.getCardWidth();
                bdpCard.getCardHeight();
                callback.LIZ(j, new C1459560nyZ(cardView, r2));
            }
        });
    }
}
