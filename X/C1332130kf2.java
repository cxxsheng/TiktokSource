package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

@ProtoMessage("webcast.data.KaraokeFeedItem")
/* renamed from: X.0kf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332130kf2 {

    @SerializedName("aweme_struct")
    public final C1332140kf3 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1332130kf2) && Intrinsics.areEqual(this.LIZ, ((C1332130kf2) obj).LIZ);
    }

    public final int hashCode() {
        C1332140kf3 c1332140kf3 = this.LIZ;
        if (c1332140kf3 == null) {
            return 0;
        }
        return c1332140kf3.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KaraokeFeedItem(awemeStruct=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1332140kf3 LIZ() {
        return this.LIZ;
    }

    public C1332130kf2() {
        this(null);
    }

    public C1332130kf2(C1332140kf3 c1332140kf3) {
        this.LIZ = c1332140kf3;
    }
}
