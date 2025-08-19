package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1DDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256361DDb {

    @SerializedName("task_id")
    public final String LIZ;

    @SerializedName("task_status")
    public final Integer LIZIZ;

    @SerializedName("task_description")
    public final String LIZJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C2256361DDb() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(this.LIZ);
        sb.append(", taskStatus=");
        sb.append(this.LIZIZ);
        sb.append(", taskDesc=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C2256361DDb(String str, Integer num, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
    }
}
