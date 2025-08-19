package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748330TGy {
    public final Bundle LIZ;
    public final AwemeDraft LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C748330TGy)) {
            return false;
        }
        C748330TGy c748330TGy = (C748330TGy) obj;
        return Intrinsics.areEqual(this.LIZ, c748330TGy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c748330TGy.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        AwemeDraft awemeDraft = this.LIZIZ;
        return iHashCode + (awemeDraft == null ? 0 : awemeDraft.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BundleResult(bundle=");
        sb.append(this.LIZ);
        sb.append(", transferDraft=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C748330TGy(Bundle bundle, AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = bundle;
        this.LIZIZ = awemeDraft;
    }
}
