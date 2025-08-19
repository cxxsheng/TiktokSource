package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.gifsearch.EmojisResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735380v9R {
    public final EmojisResponse LIZ;
    public final AbstractC1735650v9s LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735380v9R)) {
            return false;
        }
        C1735380v9R c1735380v9R = (C1735380v9R) obj;
        return Intrinsics.areEqual(this.LIZ, c1735380v9R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1735380v9R.LIZIZ);
    }

    public final int hashCode() {
        EmojisResponse emojisResponse = this.LIZ;
        return ((emojisResponse == null ? 0 : emojisResponse.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoEmojiRespWithSource(response=");
        sb.append(this.LIZ);
        sb.append(", dataSource=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1735380v9R(EmojisResponse emojisResponse, AbstractC1735650v9s dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.LIZ = emojisResponse;
        this.LIZIZ = dataSource;
    }
}
