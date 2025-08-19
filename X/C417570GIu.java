package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417570GIu extends C0GOK {
    public final AiPortraitModelListResponse LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public /* synthetic */ C417570GIu() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417570GIu)) {
            return false;
        }
        C417570GIu c417570GIu = (C417570GIu) obj;
        return Intrinsics.areEqual(this.LIZIZ, c417570GIu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417570GIu.LIZJ) && this.LIZLLL == c417570GIu.LIZLLL;
    }

    public final int hashCode() {
        AiPortraitModelListResponse aiPortraitModelListResponse = this.LIZIZ;
        return ((((aiPortraitModelListResponse == null ? 0 : aiPortraitModelListResponse.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitRefreshEvent(multiModelResp=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", isSetDefault=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C417570GIu(AiPortraitModelListResponse aiPortraitModelListResponse, String eventType, boolean z) {
        super(eventType);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZIZ = aiPortraitModelListResponse;
        this.LIZJ = eventType;
        this.LIZLLL = z;
    }
}
