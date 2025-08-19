package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319740CYn {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319740CYn)) {
            return false;
        }
        C319740CYn c319740CYn = (C319740CYn) obj;
        return this.LIZ == c319740CYn.LIZ && Intrinsics.areEqual(this.LIZIZ, c319740CYn.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTabNewFrameworkSettingConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C319740CYn() {
        this(true, "aweme://lynxview/?surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fsearch_reactlynx_mono%2Fsearch_ai_popup_warning%2Fsettings%2Ftemplate.js&channel=search_reactlynx_mono&bundle=search_ai_popup_warning%2Fsettings%2Ftemplate.js&dynamic=1&group=search_reactlynx_mono&should_full_screen=1");
    }

    public C319740CYn(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
