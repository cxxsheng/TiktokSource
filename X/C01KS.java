package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.video.preload.model.PreloadTask;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KS {

    @SerializedName("tasks")
    public final List<PreloadTask> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01KS) && Intrinsics.areEqual(this.LIZ, ((C01KS) obj).LIZ);
    }

    public final int hashCode() {
        List<PreloadTask> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickPreloadConfig(tasks=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PreloadTask> LIZ() {
        return this.LIZ;
    }

    public C01KS() {
        this(new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01KS(List<? extends PreloadTask> list) {
        this.LIZ = list;
    }
}
