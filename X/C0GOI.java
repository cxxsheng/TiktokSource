package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GOI extends C0GOK {
    public final AiPortraitModelStruct LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0GOI) && Intrinsics.areEqual(this.LIZIZ, ((C0GOI) obj).LIZIZ);
    }

    public final int hashCode() {
        AiPortraitModelStruct aiPortraitModelStruct = this.LIZIZ;
        if (aiPortraitModelStruct == null) {
            return 0;
        }
        return aiPortraitModelStruct.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortraitPublishEvent(publishModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GOI(AiPortraitModelStruct aiPortraitModelStruct) {
        super("publish");
        this.LIZIZ = aiPortraitModelStruct;
    }
}
