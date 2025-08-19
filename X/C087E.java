package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087E {

    @SerializedName("im_been_ban")
    public final boolean LIZ;

    @SerializedName("template")
    public final SystemContent.Key[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087E)) {
            return false;
        }
        C087E c087e = (C087E) obj;
        return this.LIZ == c087e.LIZ && Intrinsics.areEqual(this.LIZIZ, c087e.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        SystemContent.Key[] keyArr = this.LIZIZ;
        return i + (keyArr == null ? 0 : Arrays.hashCode(keyArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMsgFailMsgContet(imBeenBan=");
        sb.append(this.LIZ);
        sb.append(", templates=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final SystemContent.Key[] LIZIZ() {
        return this.LIZIZ;
    }

    public C087E() {
        this(false, null);
    }

    public C087E(boolean z, SystemContent.Key[] keyArr) {
        this.LIZ = z;
        this.LIZIZ = keyArr;
    }
}
