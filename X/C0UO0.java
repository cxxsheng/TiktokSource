package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.ruyi.AiChatRuyiPlayerStateValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UO0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UO0 {
    public AiChatRuyiPlayerStateValue LIZ;
    public Aweme LIZIZ;

    public final int hashCode() {
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            return aweme.hashCode();
        }
        return super.hashCode();
    }

    public final String toString() {
        String strName;
        AiChatRuyiPlayerStateValue aiChatRuyiPlayerStateValue = this.LIZ;
        if (aiChatRuyiPlayerStateValue == null || (strName = aiChatRuyiPlayerStateValue.name()) == null) {
            return String.valueOf(hashCode());
        }
        return strName;
    }

    public final boolean equals(Object obj) {
        Integer numValueOf;
        if (!(obj instanceof C0UO0)) {
            return false;
        }
        C0UO0 c0uo0 = (C0UO0) obj;
        Aweme aweme = c0uo0.LIZIZ;
        Integer numValueOf2 = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.hashCode());
        } else {
            numValueOf = null;
        }
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null) {
            numValueOf2 = Integer.valueOf(aweme2.hashCode());
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2) || c0uo0.LIZ != this.LIZ) {
            return false;
        }
        return true;
    }
}
