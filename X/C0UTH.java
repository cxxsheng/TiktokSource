package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTH {
    public final UgAwemeActivitySetting LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0UTH) && Intrinsics.areEqual(this.LIZ, ((C0UTH) obj).LIZ);
    }

    public final int hashCode() {
        UgAwemeActivitySetting ugAwemeActivitySetting = this.LIZ;
        if (ugAwemeActivitySetting == null) {
            return 0;
        }
        return ugAwemeActivitySetting.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantEvent(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTH() {
        this(null);
    }

    public C0UTH(UgAwemeActivitySetting ugAwemeActivitySetting) {
        this.LIZ = ugAwemeActivitySetting;
    }
}
