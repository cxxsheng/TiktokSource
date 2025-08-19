package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722640uot implements State {
    public final boolean a;
    public final DynamicAreaInfoResponse b;

    public C1722640uot() {
        this(false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1722640uot)) {
            return false;
        }
        C1722640uot c1722640uot = (C1722640uot) obj;
        return this.a == c1722640uot.a && Intrinsics.areEqual(this.b, c1722640uot.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        DynamicAreaInfoResponse dynamicAreaInfoResponse = this.b;
        return i + (dynamicAreaInfoResponse == null ? 0 : dynamicAreaInfoResponse.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicAreaState(visible=");
        sb.append(this.a);
        sb.append(", response=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1722640uot(boolean z, int i) {
        this((i & 1) != 0 ? false : z, (DynamicAreaInfoResponse) null);
    }

    public C1722640uot(boolean z, DynamicAreaInfoResponse dynamicAreaInfoResponse) {
        this.a = z;
        this.b = dynamicAreaInfoResponse;
    }
}
