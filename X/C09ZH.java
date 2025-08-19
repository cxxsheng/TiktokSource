package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ZH, reason: invalid class name */
/* loaded from: classes51.dex */
public abstract class C09ZH extends AbstractC2572609vt implements InterfaceC1638720sdX {
    @Override // X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return this.baseMessage;
    }

    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        Intrinsics.checkNotNull(iCommonMessageData, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.message.CommonMessageData");
        this.baseMessage = (CommonMessageData) iCommonMessageData;
    }
}
