package X;

import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.17Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21066117Pc {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("step_list")
    public List<String> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C21066117Pc() {
        RechargeTraceStep[] rechargeTraceStepArrValues = RechargeTraceStep.values();
        ArrayList arrayList = new ArrayList(rechargeTraceStepArrValues.length);
        for (RechargeTraceStep rechargeTraceStep : rechargeTraceStepArrValues) {
            arrayList.add(rechargeTraceStep.getValue());
        }
        this.LIZIZ = CollectionsKt___CollectionsKt.toList(arrayList);
    }
}
