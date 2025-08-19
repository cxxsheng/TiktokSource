package X;

import com.bytedance.android.live.broadcast.xplay.BaseMessageData;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477750oRu extends BaseMessageData {

    @SerializedName("is_open")
    public String LIZ = "false";

    @SerializedName("schema")
    public String LIZIZ = "";

    @SerializedName("is_done")
    public String LIZJ = "false";

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
