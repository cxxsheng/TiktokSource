package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mIw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1395310mIw {

    @SerializedName("config_data_list")
    public List<QueueConfig> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1395310mIw) && Intrinsics.areEqual(this.LIZ, ((C1395310mIw) obj).LIZ);
    }

    public final int hashCode() {
        List<QueueConfig> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigDataList(dataList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<QueueConfig> LIZ() {
        return this.LIZ;
    }

    public C1395310mIw() {
        this(null);
    }

    public final void LIZIZ(List<QueueConfig> list) {
        this.LIZ = list;
    }

    public C1395310mIw(List<QueueConfig> list) {
        this.LIZ = list;
    }
}
