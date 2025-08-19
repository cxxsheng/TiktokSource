package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.02QA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02QA {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("duration_ms")
    public final Long LIZIZ;

    public C02QA() {
        this("", Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT));
    }

    public C02QA(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
