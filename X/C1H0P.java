package X;

import com.bef.effectsdk.message.MessageCenter;
import com.ss.android.ugc.aweme.services.external.legacy.IMessageCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H0P, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H0P implements MessageCenter.Listener {
    public final IMessageCenter.Listener a;

    public final int hashCode() {
        return this.a.hashCode();
    }

    public C1H0P(IMessageCenter.Listener delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.a = delegate;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1H0P)) {
            return false;
        }
        return Intrinsics.areEqual(this.a, ((C1H0P) obj).a);
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        this.a.onMessageReceived(i, i2, i3, str);
    }
}
