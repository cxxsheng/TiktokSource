package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentSingleConf;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718730uia implements State {
    public final Boolean a;
    public final boolean b;
    public final List<ServiceComponentSingleConf> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1718730uia)) {
            return false;
        }
        C1718730uia c1718730uia = (C1718730uia) obj;
        return Intrinsics.areEqual(this.a, c1718730uia.a) && this.b == c1718730uia.b && Intrinsics.areEqual(this.c, c1718730uia.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (((bool == null ? 0 : bool.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31;
        List<ServiceComponentSingleConf> list = this.c;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InputMenuState(menuShow=");
        sb.append(this.a);
        sb.append(", firstFrame=");
        sb.append(this.b);
        sb.append(", menuData=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1718730uia(Boolean bool, boolean z, List<ServiceComponentSingleConf> list) {
        this.a = bool;
        this.b = z;
        this.c = list;
    }
}
