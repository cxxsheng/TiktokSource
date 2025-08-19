package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.09Ha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2387509Ha extends JSONObject implements InterfaceC2383809Fp {
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2387509Ha) && Intrinsics.areEqual(this.a, ((C2387509Ha) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @Override // org.json.JSONObject
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendTitleBeanV2(_title=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2387509Ha(String str) {
        this.a = str;
    }
}
