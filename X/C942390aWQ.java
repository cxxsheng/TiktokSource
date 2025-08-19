package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942390aWQ {
    public final C10933049g LIZ;
    public final View LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C942390aWQ)) {
            return false;
        }
        C942390aWQ c942390aWQ = (C942390aWQ) obj;
        return Intrinsics.areEqual(this.LIZ, c942390aWQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c942390aWQ.LIZIZ);
    }

    public final int hashCode() {
        C10933049g c10933049g = this.LIZ;
        int iHashCode = (c10933049g == null ? 0 : c10933049g.hashCode()) * 31;
        View view = this.LIZIZ;
        return iHashCode + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveAnimViews(circleView=");
        sb.append(this.LIZ);
        sb.append(", avatarView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C942390aWQ(C10933049g c10933049g, View view) {
        this.LIZ = c10933049g;
        this.LIZIZ = view;
    }
}
