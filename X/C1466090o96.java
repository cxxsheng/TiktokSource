package X;

import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0o96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466090o96 implements InterfaceC1466170o9E<InterfaceC1390105Pk>, OnMessageListener {
    public final IMessageManager a;
    public final long b;
    public final boolean c;
    public final DataCenter d;
    public Disposable e;

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.a.addMessageListener(MessageType.INTERACT_OPEN_APP_STATE_MESSAGE.getIntType(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        RoomMessage roomMessageLIZIZ;
        InterfaceC1162704Zy<C1460750o0U> interfaceC1162704ZyBl1;
        C1460750o0U value;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyDl1;
        if (iMessage instanceof C2471809fd) {
            if (LiveFlavorUtils.isDouyinOrHuoshan || LiveFlavorUtils.isHuoshan) {
                boolean z = this.c;
                C2471809fd c2471809fd = (C2471809fd) iMessage;
                if (c2471809fd.b == 1) {
                    InteractID interactID = null;
                    disposableLIZIZ = null;
                    Disposable disposableLIZIZ = null;
                    interactID = null;
                    interactID = null;
                    if (!z) {
                        RoomMessage roomMessageLIZIZ2 = LIZIZ(z, c2471809fd);
                        if (roomMessageLIZIZ2 != null) {
                            Disposable disposable = this.e;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            C1929207aJ.w.getClass();
                            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
                            if (c1929207aJLIZ != null && (interfaceC1162704ZyDl1 = c1929207aJLIZ.dl1()) != null) {
                                disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704ZyDl1, new ALambdaS503S0200000_30(this, roomMessageLIZIZ2, 64));
                            }
                            this.e = disposableLIZIZ;
                            return;
                        }
                        return;
                    }
                    C1462970o44.P.getClass();
                    C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                    if (c1462970o44LIZ != null && (interfaceC1162704ZyBl1 = c1462970o44LIZ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                        interactID = value.LIZJ;
                    }
                    if (interactID == InteractID.OpenMicroApp || (roomMessageLIZIZ = LIZIZ(z, c2471809fd)) == null) {
                        return;
                    }
                    this.d.lambda$put$1("data_push_2_public_screen_message", roomMessageLIZIZ);
                }
            }
        }
    }

    public final RoomMessage LIZIZ(boolean z, C2471809fd c2471809fd) {
        if (z) {
            String anchorText = c2471809fd.d;
            Intrinsics.checkNotNullExpressionValue(anchorText, "anchorText");
            if (!StringsKt__StringsKt.isBlank(anchorText)) {
                return C2572909vw.LIZJ(this.b, c2471809fd.d);
            }
            return null;
        }
        String displayText = c2471809fd.c;
        Intrinsics.checkNotNullExpressionValue(displayText, "displayText");
        if (!StringsKt__StringsKt.isBlank(displayText)) {
            return C2572909vw.LIZJ(this.b, c2471809fd.c);
        }
        return null;
    }

    public C1466090o96(IMessageManager messageManager, long j, boolean z, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = messageManager;
        this.b = j;
        this.c = z;
        this.d = dataCenter;
    }
}
