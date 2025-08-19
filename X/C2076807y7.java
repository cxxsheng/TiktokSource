package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07y7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2076807y7 {
    public static final C2076807y7 LJFF = new C2076807y7();

    @SerializedName("ml_open")
    public boolean LIZ;

    @SerializedName("ml_trigger_power_save")
    public float LIZIZ = 0.8f;

    @SerializedName("ml_trigger_super_power_save")
    public float LIZJ = 1.0f;

    @SerializedName("trigger_power_save_level")
    public int LIZLLL = 30;

    @SerializedName("trigger_super_power_save_level")
    public int LJ = 20;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerSaveLevelConfig{ml_open=");
        sb.append(this.LIZ);
        sb.append(", ml_trigger_power_save=");
        sb.append(this.LIZIZ);
        sb.append(", ml_trigger_super_power_save=");
        sb.append(this.LIZJ);
        sb.append(", trigger_power_save_level=");
        sb.append(this.LIZLLL);
        sb.append(", trigger_super_power_save_level=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
