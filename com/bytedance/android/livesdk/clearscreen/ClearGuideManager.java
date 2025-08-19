package com.bytedance.android.livesdk.clearscreen;

import X.C1683106bi;
import X.InterfaceC1682806bf;
import X.InterfaceC1683406bl;
import com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.condition.base.Condition;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ClearGuideManager {
    public static InterfaceC1683406bl LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(256));
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;

    public static InterfaceC1683406bl LIZJ() {
        InterfaceC1683406bl interfaceC1683406bl = LIZ;
        if (interfaceC1683406bl != null) {
            return interfaceC1683406bl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("interceptr");
        return null;
    }

    public static ArrayList LIZLLL() {
        return (ArrayList) LIZIZ.getValue();
    }

    static {
        String str;
        if (ClearScreenHelper.LJ(null)) {
            str = "live.pref.PREF_CLEARSCREEN_ENTRANCE_GUIDE_V2";
        } else {
            str = "live.pref.PREF_CLEARSCREEN_ENTRANCE_GUIDE";
        }
        LIZJ = str;
        LIZLLL = "live.pref.PREF_CLEARSCREEN_PERFORMANCE_POWER_GUIDE";
        LJ = "live.pref.PREF_CLEARSCREEN_PERFORMANCE_STALL_GUIDE";
        LJFF = "live.pref.PREF_CLEARSCREEN_PERFORMANCE_TIMESTAMP";
    }

    public static void LIZ() {
        Iterator it = LIZLLL().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C1683106bi c1683106bi = (C1683106bi) it.next();
            if (c1683106bi != null) {
                for (Object obj : ((HashMap) c1683106bi.LIZ.getValue()).values()) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    ((Condition) obj).LIZIZ();
                }
            }
        }
    }

    public static Condition LIZIZ(InterfaceC1683406bl interfaceC1683406bl, ConditionConstant$ConditionType conditionConstant$ConditionType, final ConditionConstant$ConditionType conditionConstant$ConditionType2) {
        return new Condition(conditionConstant$ConditionType, interfaceC1683406bl, new InterfaceC1682806bf() { // from class: X.06be
            public final /* synthetic */ long LIZ = 5;

            @Override // X.InterfaceC1682806bf
            public final long LIZJ(C1683206bj event, long j) {
                Intrinsics.checkNotNullParameter(event, "event");
                return j + 1;
            }

            @Override // X.InterfaceC1682806bf
            public final void reset() {
            }

            @Override // X.InterfaceC1682806bf
            public final void LIZIZ() {
                RxBus.LIZJ().LIZ(new C1683206bj(conditionConstant$ConditionType2));
            }

            @Override // X.InterfaceC1682806bf
            public final boolean LIZLLL(long j, HashMap childConditions) {
                Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                if (j > this.LIZ) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1682806bf
            public final long LIZ(C1683206bj event, long j, HashMap<ConditionConstant$ConditionType, Condition> childConditions) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(childConditions, "childConditions");
                return 0L;
            }
        });
    }
}
