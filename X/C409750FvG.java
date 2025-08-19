package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.property.AnnualActivityTemplateConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409750FvG {

    @SerializedName("template_list")
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C409750FvG) && Intrinsics.areEqual(this.LIZ, ((C409750FvG) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnualActivityTemplateListInfo(list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public C409750FvG() {
        this(AnnualActivityTemplateConfig.LIZIZ);
    }

    public C409750FvG(Map<String, String> map) {
        this.LIZ = map;
    }
}
