package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19459210xv {

    @SerializedName("active_fans_creator_schema")
    public final String LIZ;

    @SerializedName("active_fans_visitor_schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19459210xv)) {
            return false;
        }
        C19459210xv c19459210xv = (C19459210xv) obj;
        return Intrinsics.areEqual(this.LIZ, c19459210xv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19459210xv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActiveFansPageConfig(selfSchema=");
        sb.append(this.LIZ);
        sb.append(", otherSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C19459210xv() {
        this("aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fcreator%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1", "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fvisitor%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1");
    }

    public C19459210xv(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
