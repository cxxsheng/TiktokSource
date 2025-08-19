package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19636511lQ implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C19659011p3<DetailPageViewItemProps> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19636511lQ) && Intrinsics.areEqual(this.LIZ, ((C19636511lQ) obj).LIZ);
    }

    public final int hashCode() {
        C19659011p3<DetailPageViewItemProps> c19659011p3 = this.LIZ;
        if (c19659011p3 == null) {
            return 0;
        }
        return c19659011p3.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoLComponentDataState(items=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19636511lQ() {
        this(null);
    }

    public C19636511lQ(C19659011p3<DetailPageViewItemProps> c19659011p3) {
        this.LIZ = c19659011p3;
    }
}
