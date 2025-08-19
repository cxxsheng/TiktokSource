package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

@ProtoMessage("webcast.data.KaraokeAwemeStruct")
/* renamed from: X.0kf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332140kf3 {

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1332140kf3) && Intrinsics.areEqual(this.LIZ, ((C1332140kf3) obj).LIZ);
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
        sb.append("KaraokeAwemeStruct(video=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1332140kf3() {
        this(null);
    }

    public C1332140kf3(String str) {
        this.LIZ = str;
    }
}
