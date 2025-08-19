package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public abstract class AbstractC2434109Yy extends BaseLiveMessage implements InterfaceC1638720sdX {
    @Override // X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return this.baseMessage;
    }

    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        Intrinsics.checkNotNull(iCommonMessageData, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.message.CommonMessageData");
        this.baseMessage = (CommonMessageData) iCommonMessageData;
    }
}
