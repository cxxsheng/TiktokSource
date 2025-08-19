package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973990bLO implements State {
    public final Bitmap a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C973990bLO) && Intrinsics.areEqual(this.a, ((C973990bLO) obj).a);
    }

    public final int hashCode() {
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            return 0;
        }
        return bitmap.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideUIState(bitmap=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C973990bLO() {
        this(null);
    }

    public C973990bLO(Bitmap bitmap) {
        this.a = bitmap;
    }
}
