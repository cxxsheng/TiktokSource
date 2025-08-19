package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793360UxX {
    public final QUIManager LIZ;
    public final QUIModule LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C793360UxX)) {
            return false;
        }
        C793360UxX c793360UxX = (C793360UxX) obj;
        return Intrinsics.areEqual(this.LIZ, c793360UxX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c793360UxX.LIZIZ);
    }

    public final int hashCode() {
        QUIManager qUIManager = this.LIZ;
        int iHashCode = (qUIManager == null ? 0 : qUIManager.hashCode()) * 31;
        QUIModule qUIModule = this.LIZIZ;
        return iHashCode + (qUIModule != null ? qUIModule.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayablePreRenderedInfo(manager=");
        sb.append(this.LIZ);
        sb.append(", module=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C793360UxX() {
        this(null, null);
    }

    public C793360UxX(QUIManager qUIManager, QUIModule qUIModule) {
        this.LIZ = qUIManager;
        this.LIZIZ = qUIModule;
    }
}
