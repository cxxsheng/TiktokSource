package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.SchemaQueryValue;

/* renamed from: X.0bt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994850bt2 {

    @SerializedName("enable_post_opt")
    public final Integer LIZ;

    @SerializedName("append_queries")
    public final SchemaQueryValue[] LIZIZ;

    public final SchemaQueryValue[] LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C994850bt2() {
        this(null, null);
    }

    public C994850bt2(Integer num, SchemaQueryValue[] schemaQueryValueArr) {
        this.LIZ = num;
        this.LIZIZ = schemaQueryValueArr;
    }
}
