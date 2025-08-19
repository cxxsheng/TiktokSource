package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0My1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589820My1 implements Cloneable {
    public final int a;
    public final int b;
    public final int c;
    public String d;
    public final Map<String, ? extends Object> e;
    public Map<String, ? extends Object> f;
    public final String g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C589820My1)) {
            return false;
        }
        C589820My1 c589820My1 = (C589820My1) obj;
        return this.a == c589820My1.a && this.b == c589820My1.b && this.c == c589820My1.c && Intrinsics.areEqual(this.d, c589820My1.d) && Intrinsics.areEqual(this.e, c589820My1.e) && Intrinsics.areEqual(this.f, c589820My1.f) && Intrinsics.areEqual(this.g, c589820My1.g);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d.hashCode()) * 31;
        Map<String, ? extends Object> map = this.e;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends Object> map2 = this.f;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.g;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECHybridCommonData(pageNum=");
        sb.append(this.a);
        sb.append(", indexInPage=");
        sb.append(this.b);
        sb.append(", curPageCardNum=");
        sb.append(this.c);
        sb.append(", sessionId=");
        sb.append(this.d);
        sb.append(", abValues=");
        sb.append(this.e);
        sb.append(", logCommonData=");
        sb.append(this.f);
        sb.append(", ecomSceneId=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C589820My1 clone() {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridCommonData");
        return (C589820My1) objClone;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C589820My1(int i, String str, int i2) {
        int i3;
        int i4;
        String str2;
        String str3 = str;
        if ((i2 & 2) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        if ((i2 & 4) != 0) {
            i4 = -1;
        } else {
            i4 = 0;
        }
        if ((i2 & 8) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        this(i, i3, i4, str2, null, null, (i2 & 64) != 0 ? null : str3);
    }

    public C589820My1(int i, int i2, int i3, String sessionId, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = sessionId;
        this.e = map;
        this.f = map2;
        this.g = str;
    }
}
