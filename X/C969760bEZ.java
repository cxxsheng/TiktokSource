package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969760bEZ implements State {
    public final boolean a;
    public final List<Object> b;
    public final int c;

    public C969760bEZ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969760bEZ)) {
            return false;
        }
        C969760bEZ c969760bEZ = (C969760bEZ) obj;
        return this.a == c969760bEZ.a && Intrinsics.areEqual(this.b, c969760bEZ.b) && this.c == c969760bEZ.c;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        List<Object> list = this.b;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputExchangeImageState(isSelectImage=");
        sb.append(this.a);
        sb.append(", image=");
        sb.append(this.b);
        sb.append(", imageSendMode=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C969760bEZ(int i) {
        this(false, null, 0);
    }

    public C969760bEZ(boolean z, List<? extends Object> list, int i) {
        this.a = z;
        this.b = list;
        this.c = i;
    }

    public static C969760bEZ LIZ(C969760bEZ c969760bEZ, boolean z, int i, int i2) {
        List<Object> list;
        if ((i2 & 1) != 0) {
            z = c969760bEZ.a;
        }
        if ((i2 & 2) != 0) {
            list = c969760bEZ.b;
        } else {
            list = null;
        }
        if ((i2 & 4) != 0) {
            i = c969760bEZ.c;
        }
        c969760bEZ.getClass();
        return new C969760bEZ(z, list, i);
    }
}
