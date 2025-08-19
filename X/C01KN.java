package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01KN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KN {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("tips_config")
    public Map<Integer, String> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(10, "因抖音被关闭，直播意外中断。如需关播建议使用平台关播功能，避免意外中断，导致观众流失"), TuplesKt.to(3, "因手机资源有限，直播意外中断。建议关闭其他后台应用，避免意外中断，导致观众流失"), TuplesKt.to(6, "因手机资源有限，直播意外中断。建议关闭其他后台应用，避免意外中断，导致观众流失"), TuplesKt.to(9, "因手机资源有限，直播意外中断。建议关闭其他后台应用，避免意外中断，导致观众流失"));

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<Integer, String> LIZIZ() {
        return this.LIZIZ;
    }
}
