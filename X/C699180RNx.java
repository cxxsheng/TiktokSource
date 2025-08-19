package X;

import android.os.Handler;
import com.ss.android.vesdk.VEConfigCenter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699180RNx implements C0RP1 {
    public final Handler LIZ;
    public final Function0<Boolean> LIZIZ;
    public C0RO5 LIZJ;

    @Override // X.C0RP1
    public final Handler LIZIZ() {
        return this.LIZ;
    }

    public static boolean LIZLLL() {
        VEConfigCenter.ValuePkt value = VEConfigCenter.getInstance().getValue("enable_build_in_sensor_service");
        if (value == null) {
            return false;
        }
        Object value2 = value.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        return ((Boolean) value2).booleanValue();
    }

    @Override // X.C0RP1
    public final void LIZ() {
        C0RO5 c0ro5;
        if (LIZLLL()) {
            return;
        }
        if ((!this.LIZIZ.invoke().booleanValue() || !(this.LIZJ instanceof C1HRO)) && (c0ro5 = this.LIZJ) != null && c0ro5.CT()) {
            c0ro5.unRegister();
        }
    }

    public C699180RNx(Handler handler, Function0 currentUseARSticker) {
        Intrinsics.checkNotNullParameter(currentUseARSticker, "currentUseARSticker");
        this.LIZ = handler;
        this.LIZIZ = currentUseARSticker;
    }

    @Override // X.C0RP1
    public final void LIZJ(C1HRN newSensor, boolean z) {
        C0RO5 c0ro5;
        C0RO5 c0ro52;
        Intrinsics.checkNotNullParameter(newSensor, "newSensor");
        C0RO5 c0ro53 = this.LIZJ;
        if (z || c0ro53 == null || !Intrinsics.areEqual(newSensor.getClass(), c0ro53.getClass()) || ((c0ro52 = this.LIZJ) != null && !c0ro52.CT())) {
            LIZ();
            this.LIZJ = newSensor;
            if (!LIZLLL() && (c0ro5 = this.LIZJ) != null && !c0ro5.CT()) {
                c0ro5.register();
            }
        }
    }
}
