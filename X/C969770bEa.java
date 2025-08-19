package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969770bEa implements State {
    public List<C1449205f5> a;
    public String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969770bEa)) {
            return false;
        }
        C969770bEa c969770bEa = (C969770bEa) obj;
        return Intrinsics.areEqual(this.a, c969770bEa.a) && Intrinsics.areEqual(this.b, c969770bEa.b);
    }

    public final int hashCode() {
        List<C1449205f5> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeBottomTabState(tabStructList=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C969770bEa() {
        this(null, null);
    }

    public C969770bEa(List<C1449205f5> list, String str) {
        this.a = list;
        this.b = str;
    }
}
