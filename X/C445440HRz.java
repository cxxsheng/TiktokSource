package X;

import com.monitor.cloudmessage.entity.ConsumerResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445440HRz implements C0HSA {
    public ConsumerResult LIZ;

    @Override // com.monitor.cloudmessage.callback.IConsumerResultCallback
    public final ConsumerResult getConsumerResult() {
        ConsumerResult consumerResult = this.LIZ;
        if (consumerResult == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumerResult");
            return null;
        }
        return consumerResult;
    }
}
