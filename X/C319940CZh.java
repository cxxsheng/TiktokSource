package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319940CZh {

    @SerializedName("poi_template_code")
    public String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C319940CZh) && Intrinsics.areEqual(this.LIZ, ((C319940CZh) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeMessageExtraStruct(poiTemplateCode=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C319940CZh() {
        this(null);
    }

    public C319940CZh(String str) {
        this.LIZ = str;
    }
}
