package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777050UTk {
    public final boolean LIZ;
    public final List<C1380200luZ> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777050UTk)) {
            return false;
        }
        C777050UTk c777050UTk = (C777050UTk) obj;
        return this.LIZ == c777050UTk.LIZ && Intrinsics.areEqual(this.LIZIZ, c777050UTk.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C1380200luZ> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchStickerUpdateModel(append=");
        sb.append(this.LIZ);
        sb.append(", searchList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777050UTk(boolean z, List<C1380200luZ> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
