package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02u5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C777802u5 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C777802u5) && Intrinsics.areEqual(this.LIZ, ((C777802u5) obj).LIZ);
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
        sb.append("ClickToLoadMoreCardModel(title=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C777802u5() {
        this("");
    }

    public C777802u5(String str) {
        this.LIZ = str;
    }
}
