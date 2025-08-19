package X;

import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXH, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXH {
    public static final C324500Ch3 LIZLLL = new C324500Ch3();
    public final String LIZ;
    public final Map<String, Object> LIZIZ;
    public final List<ISlcAdapterItem> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXH)) {
            return false;
        }
        C0CXH c0cxh = (C0CXH) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cxh.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<ISlcAdapterItem> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPSliceUpdateAction(sliceId=");
        sb.append(this.LIZ);
        sb.append(", incomingData=");
        sb.append(this.LIZIZ);
        sb.append(", componentVOS=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CXH() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0CXH(String str, Map<String, ? extends Object> map, List<? extends ISlcAdapterItem> list) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = list;
    }
}
