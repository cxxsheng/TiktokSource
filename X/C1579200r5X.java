package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579200r5X implements IInterceptor {
    public final Function1<IMessage, Boolean> a;
    public final Function1<IMessage, Unit> b;
    public final LimitQueue c;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        if (iMessage == null || !this.a.invoke(iMessage).booleanValue()) {
            return false;
        }
        this.c.add(iMessage);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1579200r5X(Function1<? super IMessage, Boolean> needBufferCallback, Function1<? super IMessage, Unit> dispatchCallback) {
        Intrinsics.checkNotNullParameter(needBufferCallback, "needBufferCallback");
        Intrinsics.checkNotNullParameter(dispatchCallback, "dispatchCallback");
        this.a = needBufferCallback;
        this.b = dispatchCallback;
        Integer value = new SSettingKey<Integer>() { // from class: X.04UC
            {
                Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.c = new LimitQueue(value.intValue());
    }
}
