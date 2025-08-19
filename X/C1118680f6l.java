package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118680f6l {

    @SerializedName("authority")
    public final String LIZ;

    @SerializedName("query")
    public final String LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        String json = GsonProtectorUtils.toJson(new GsonBuilder().create(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
