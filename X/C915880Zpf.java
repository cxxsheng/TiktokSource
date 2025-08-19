package X;

import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewPaidLiveWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915880Zpf implements C07V1 {
    public final /* synthetic */ LivePreviewPaidLiveWidget LIZ;

    public C915880Zpf(LivePreviewPaidLiveWidget livePreviewPaidLiveWidget) {
        this.LIZ = livePreviewPaidLiveWidget;
    }

    @Override // X.C07V1
    public final void LIZ(IPaidLiveMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.Ig(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
        this.LIZ.Ig(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
    }

    @Override // X.C07V1
    public final void LIZIZ(IPaidLiveMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.oi(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
        this.LIZ.oi(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
    }
}
