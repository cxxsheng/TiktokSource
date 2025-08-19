package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.revenue.toolbar.RevRedDot;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07bC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1934707bC implements InterfaceC1933107aw {
    public final C1934807bD a = new C1934807bD();

    @Override // X.InterfaceC1933107aw
    public RevRedDot q() {
        return null;
    }

    @Override // X.InterfaceC1933107aw
    public boolean showRedDot() {
        return false;
    }

    @Override // X.InterfaceC1933107aw
    public void LIZIZ(AbstractC1934607bB command) {
        Intrinsics.checkNotNullParameter(command, "command");
    }

    @Override // X.InterfaceC1933107aw
    public void LJIIJJI(C1644060sm9 button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    @Override // X.InterfaceC1933107aw
    public ILiveEnterRoomCallback LJIILLIIL(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        return new ILiveEnterRoomCallback() { // from class: X.0s53
            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final void onBeforeEnterRoom(ILivePreviewBusinessSession iLivePreviewBusinessSession) {
                ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, iLivePreviewBusinessSession);
            }

            @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
            public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
                Intrinsics.checkNotNullParameter(session, "session");
                return new ILiveEnterRoomParams() { // from class: X.0r2e
                    public final EnterKey.PreviewToolbar.Revenue LIZ = EnterKey.PreviewToolbar.Revenue.INSTANCE;
                    public final Bundle LIZIZ = new Bundle();
                    public final String LIZJ = "";
                    public final Map<String, String> LIZLLL = MapsKt__MapsKt.emptyMap();

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Bundle getFirstRoomLogParams() {
                        return null;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Bundle getBusinessBundle() {
                        return this.LIZIZ;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final String getClickMethod() {
                        return this.LIZJ;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final Map<String, String> getCommonLogParams() {
                        return this.LIZLLL;
                    }

                    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                    public final EnterKey getEnterKey() {
                        return this.LIZ;
                    }
                };
            }
        };
    }
}
