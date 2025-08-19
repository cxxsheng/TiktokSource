package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0flT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143920flT {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("task_info_need_show")
    public final Boolean LIZ;

    @SerializedName("next_request_time")
    public final Long LIZIZ;

    @SerializedName("need_do_task")
    public final C1143910flS LIZJ;

    public final C1143910flS LIZ() {
        return this.LIZJ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C1143920flT() {
        this(null, 0L, null);
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_info_need_show:");
        sb.append(this.LIZ);
        sb.append(", next_request_time:");
        sb.append(this.LIZIZ);
        sb.append(", need_do_task:");
        C1143910flS c1143910flS = this.LIZJ;
        if (c1143910flS != null) {
            string = c1143910flS.toString();
        } else {
            string = null;
        }
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public C1143920flT(Boolean bool, Long l, C1143910flS c1143910flS) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = c1143910flS;
    }
}
