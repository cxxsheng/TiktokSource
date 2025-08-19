package X;

import X.C948920agx;
import com.relax.relaxframework.BuiltinModifierState;
import com.relax.relaxframework.InterpolationType;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxModifierType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0agm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C948810agm implements InterfaceC949340ahd {
    public final int LIZ;
    public BuiltinModifierState LIZIZ;

    @Override // X.InterfaceC949340ahd
    public final int id() {
        return this.LIZ;
    }

    @Override // X.InterfaceC949680aiB
    public final RxModifierType type() {
        return RxModifierType.Builtin;
    }

    public C948810agm() {
        ModifierEngine.LIZ.getClass();
        int i = ModifierEngine.LIZIZ + 1;
        ModifierEngine.LIZIZ = i;
        this.LIZ = i;
        LIZ(BuiltinModifierState.Init);
    }

    @Override // X.InterfaceC949340ahd
    public void apply() {
        BuiltinModifierState builtinModifierState = this.LIZIZ;
        if (builtinModifierState == null) {
            Intrinsics.throwUninitializedPropertyAccessException("state");
            builtinModifierState = null;
        }
        if (builtinModifierState == BuiltinModifierState.Locked) {
            return;
        }
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        final int i = this.LIZ;
        companion.getClass();
        Map<Integer, ArrayList<Object[]>> map = ModifierEngine.LIZJ;
        if (C950360ajH.LIZJ(Integer.valueOf(i), map)) {
            Object obj = ((LinkedHashMap) map).get(Integer.valueOf(i));
            Intrinsics.checkNotNull(obj);
            ArrayList arrayList = (ArrayList) obj;
            final ArrayList<Integer> arrayListLJIIJJI = C948920agx.LJIIJJI(new Integer[0]);
            final ArrayList<Double> arrayListLJIIJJI2 = C948920agx.LJIIJJI(new Double[0]);
            final ArrayList<Integer> arrayListLJIIJJI3 = C948920agx.LJIIJJI(new Integer[0]);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            char c = 1;
            booleanRef.element = true;
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(arrayList);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            int i2 = 0;
            while (i2 < iLJ) {
                Object obj2 = arrayList.get(i2);
                Intrinsics.checkNotNullExpressionValue(obj2, "nInterpolations[Int32.toInt(i)]");
                Object[] objArr = (Object[]) obj2;
                Object obj3 = objArr[0];
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.relax.relaxframework.InterpolationType");
                Object obj4 = objArr[c];
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                final int iIntValue = ((Integer) obj4).intValue();
                Object obj5 = objArr[2];
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Function0<kotlin.Double>{ com.relax.relaxframework.RelaxFrameworkKt.StateGetter<kotlin.Double> }");
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(obj5, 0);
                final Function0 function0 = (Function0) obj5;
                Object obj6 = objArr[3];
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type com.relax.relaxframework.ModifierValuePattern");
                final ModifierValuePattern modifierValuePattern = (ModifierValuePattern) obj6;
                if (obj3 == InterpolationType.Raw) {
                    C948920agx.LJIIJ(Integer.valueOf(iIntValue), arrayListLJIIJJI);
                    C948920agx.LJIIJ(function0.invoke(), arrayListLJIIJJI2);
                    C948920agx.LJIIJ(Integer.valueOf(modifierValuePattern.getValue()), arrayListLJIIJJI3);
                } else if (obj3 == InterpolationType.Signal || obj3 == InterpolationType.Reactive) {
                    RelaxFrameworkKt.LJIJI(new Function0<Unit>() { // from class: com.relax.relaxframework.ModifierEngine$Companion$applyModifier$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            double dDoubleValue = function0.invoke().doubleValue();
                            if (booleanRef.element) {
                                C948920agx.LJIIJ(Integer.valueOf(iIntValue), arrayListLJIIJJI);
                                C948920agx.LJIIJ(Double.valueOf(dDoubleValue), arrayListLJIIJJI2);
                                C948920agx.LJIIJ(Integer.valueOf(modifierValuePattern.getValue()), arrayListLJIIJJI3);
                            } else {
                                int i3 = i;
                                int i4 = iIntValue;
                                int value = modifierValuePattern.getValue();
                                RelaxInstance.Companion.getClass();
                                RelaxInstance.currentInstance.getRendererFunction().LJJJZ(i3, i4, dDoubleValue, value);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                i2++;
                c = 1;
            }
            RelaxInstance.Companion.getClass();
            RelaxInstance.currentInstance.getRendererFunction().LJFF(i, arrayListLJIIJJI, arrayListLJIIJJI2, arrayListLJIIJJI3);
            booleanRef.element = false;
        }
        LIZ(BuiltinModifierState.Locked);
    }

    public final void LIZ(BuiltinModifierState builtinModifierState) {
        Intrinsics.checkNotNullParameter(builtinModifierState, "<set-?>");
        this.LIZIZ = builtinModifierState;
    }
}
