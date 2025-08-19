package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07XB, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07XB {
    public final List<C07X1> LIZ;

    public C07XB() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C07XB) && Intrinsics.areEqual(this.LIZ, ((C07XB) obj).LIZ);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("接下来输出端上解析到的tab内容\n");
        List<C07X1> list = this.LIZ;
        if (list != null) {
            for (C07X1 c07x1 : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c07x1);
                sb.append('\n');
                stringBuffer.append(StringBuilderCache.release(sb));
            }
        }
        String string = stringBuffer.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C07XB(List<C07X1> localTabs) {
        Intrinsics.checkNotNullParameter(localTabs, "localTabs");
        this.LIZ = localTabs;
    }

    public /* synthetic */ C07XB(int i) {
        this(new ArrayList());
    }
}
