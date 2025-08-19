package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970370bFY implements State {
    public final boolean a;
    public final C970360bFX b;

    public C970370bFY() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970370bFY)) {
            return false;
        }
        C970370bFY c970370bFY = (C970370bFY) obj;
        return this.a == c970370bFY.a && Intrinsics.areEqual(this.b, c970370bFY.b);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        C970360bFX c970360bFX = this.b;
        return i + (c970360bFX == null ? 0 : c970360bFX.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBanTipsState(visible=");
        sb.append(this.a);
        sb.append(", tips=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C970370bFY(int i) {
        this(false, null);
    }

    public C970370bFY(boolean z, C970360bFX c970360bFX) {
        this.a = z;
        this.b = c970360bFX;
    }
}
