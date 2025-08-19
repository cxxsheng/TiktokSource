package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204020hKP {

    @SerializedName("ai_entrance_card")
    public final String LIZ;

    @SerializedName("ai_popup_waring")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1204020hKP)) {
            return false;
        }
        C1204020hKP c1204020hKP = (C1204020hKP) obj;
        return Intrinsics.areEqual(this.LIZ, c1204020hKP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1204020hKP.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(aiEntranceCard=");
        sb.append(this.LIZ);
        sb.append(", aiPopupWaring=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1204020hKP() {
        this("aweme://lynxview/?channel=morphling_normal&bundle=search_ai_entrance%2Findex%2Ftemplate.js&group=morphling_normal&dynamic=1&enable_code_cache=1&loader_name=forest&enable_prefetch=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fsearch%2Ffe%2Fdouyin%2Fmorphling_normal%2Fsearch_ai_entrance%2Findex%2Ftemplate.js", "aweme://lynxview_popup/?channel=search_reactlynx_mono&bundle=search_ai_popup_warning%2Findex%2Ftemplate.js&group=search_reactlynx_mono&gravity=center&height=112&width=280&container_bg_color=fff&mask_bg_color=00000099&radius=20&radius_use_dp=1&surl=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2F1325%2Fgecko%2Fresource%2Fsearch_reactlynx_mono%2Fsearch_ai_popup_warning%2Findex%2Ftemplate.js");
    }

    public C1204020hKP(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
