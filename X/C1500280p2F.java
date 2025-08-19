package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0p2F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500280p2F {

    @SerializedName("timing")
    public final String LIZ;

    @SerializedName("block_channels")
    public final List<String> LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C1500280p2F() {
        this(null, null);
    }

    public final boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        List<String> list = this.LIZIZ;
        if (list == null || list.isEmpty()) {
            return true;
        }
        boolean zContains = this.LIZIZ.contains(str);
        if (zContains) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("channel: ");
            sb.append(str);
            sb.append(", timing: ");
            sb.append(this.LIZ);
            sb.append(", is not allowed to prefetch.");
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("channel: ");
            sb2.append(str);
            sb2.append(", timing: ");
            sb2.append(this.LIZ);
            sb2.append(", pass.");
            StringBuilderCache.release(sb2);
        }
        C1002310c54.LIZJ("life_service_gcm_filter", MapsKt__MapsKt.mapOf(TuplesKt.to("timing", this.LIZ), TuplesKt.to("channel", str), TuplesKt.to("blocked", String.valueOf(ObjectExtKt.toInt(zContains)))));
        return !zContains;
    }

    public C1500280p2F(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
