package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FqF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406640FqF {

    @SerializedName("pre_inflate_next")
    public boolean LIZ;

    @SerializedName("async_log_tray_show")
    public boolean LIZIZ;

    @SerializedName("enable_sort_unique_key")
    public boolean LIZJ;

    @SerializedName("enable_get_gift_opt")
    public boolean LIZLLL;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GiftTrayJankOptConfig{");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preInflateNext=");
        sb2.append(this.LIZ);
        sb2.append(',');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("asyncLogTrayShow=");
        sb3.append(this.LIZIZ);
        sb3.append(',');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sortUniqueKey=");
        sb4.append(this.LIZJ);
        sb4.append(',');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getGiftOpt=");
        sb5.append(this.LIZLLL);
        sb.append(StringBuilderCache.release(sb5));
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
