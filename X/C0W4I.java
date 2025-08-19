package X;

import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W4I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W4I {
    public final CommonItemView LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0W4I)) {
            return false;
        }
        C0W4I c0w4i = (C0W4I) obj;
        return Intrinsics.areEqual(this.LIZ, c0w4i.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0w4i.LIZIZ) && this.LIZJ == c0w4i.LIZJ;
    }

    public final int hashCode() {
        CommonItemView commonItemView = this.LIZ;
        return ((((commonItemView == null ? 0 : commonItemView.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushSettingItem(view=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", value=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0W4I(int i, CommonItemView commonItemView, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = commonItemView;
        this.LIZIZ = key;
        this.LIZJ = i;
    }
}
