package X;

import android.content.Context;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.castscreen.views.bytecast.GameCastScreenEntryWidgetForByteCast;
import com.bytedance.android.livesdk.castscreen.views.bytecast.MultiDeviceEntryWidget;
import com.bytedance.android.livesdk.chatroom.model.BlankEvent;
import com.bytedance.android.livesdk.lottie.CommonLottieAnimationWidget;
import com.bytedance.android.livesdk.widget.CountdownTaskWidget;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1615606Ed implements C06JR, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C06JR
    public final void LIZIZ(DataCenter dataCenter) {
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_widget_loaded", new BlankEvent());
        }
    }

    @Override // X.C06JR
    public final Class<? extends Widget> getWidgetClass(int i) {
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        if (i == 7) {
                            InterfaceC1613306Dg interfaceC1613306DgLJIILIIL = C1756906nc.LJIILIIL();
                            if (interfaceC1613306DgLJIILIIL == null) {
                                return null;
                            }
                            return interfaceC1613306DgLJIILIIL.getReplayElementClass();
                        }
                        switch (i) {
                            case 100:
                                return C079L.class;
                            case 101:
                                return GameCastScreenEntryWidgetForByteCast.class;
                            case 102:
                                return C06JX.class;
                            case 103:
                                return MultiDeviceEntryWidget.class;
                            default:
                                return null;
                        }
                    }
                    return C913330ZlY.class;
                }
                return CountdownTaskWidget.class;
            }
            return C07J9.class;
        }
        return CommonLottieAnimationWidget.class;
    }

    @Override // X.C06JR
    public final C078W LIZ(Context context, Episode episode) {
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null) {
            return iBroadcastService.createReplayVisibilityBehavior(context, episode);
        }
        return null;
    }
}
