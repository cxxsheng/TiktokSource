package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.time.Duration;

/* renamed from: X.0EWQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EWQ {
    public static Object LIZIZ(Object obj, float f, float f2, int i, float f3, C0EV2 c0ev2, Map map, Map map2, Map map3) {
        float fPow;
        float fPow2;
        long jLongValue;
        long j;
        C0EYM c0eym;
        float fFloatValue;
        Float f4;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                fPow = 1.0f;
            } else {
                fPow = (float) Math.pow(f3, i2);
            }
            float f5 = f2 / fPow;
            if (i2 == 0) {
                fPow2 = 1.0f;
            } else {
                fPow2 = (float) Math.pow(f3, i2);
            }
            Long l = (Long) map.get(Integer.valueOf(i2));
            float f6 = 1000.0f / (fPow2 * f);
            long jM3359getInWholeMillisecondsimpl = Duration.m3359getInWholeMillisecondsimpl(c0ev2.LIZLLL());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            float fAbs = Math.abs(jM3359getInWholeMillisecondsimpl - jLongValue);
            float fCoerceIn = 0.0f;
            if (l != null && fAbs <= f6) {
                fCoerceIn = RangesKt___RangesKt.coerceIn(fAbs / f6, 0.0f, 1.0f);
            } else {
                map.put(Integer.valueOf(i2), Long.valueOf(Duration.m3359getInWholeMillisecondsimpl(c0ev2.LIZLLL())));
                if (obj instanceof Float) {
                    Integer numValueOf = Integer.valueOf(i2);
                    Object obj2 = map2.get(Integer.valueOf(i2));
                    if ((obj2 instanceof Float) && (f4 = (Float) obj2) != null) {
                        fFloatValue = f4.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    map3.put(numValueOf, Float.valueOf(fFloatValue));
                    map2.put(Integer.valueOf(i2), Float.valueOf((-f5) + (Random.Default.nextFloat() * 2 * f5)));
                } else if (obj instanceof C0EYM) {
                    Integer numValueOf2 = Integer.valueOf(i2);
                    Object obj3 = map2.get(Integer.valueOf(i2));
                    if ((obj3 instanceof C0EYM) && (c0eym = (C0EYM) obj3) != null) {
                        j = c0eym.LIZ;
                    } else {
                        j = C0EYM.LIZIZ;
                    }
                    map3.put(numValueOf2, new C0EYM(j));
                    Integer numValueOf3 = Integer.valueOf(i2);
                    float f7 = -f5;
                    Random.Default r0 = Random.Default;
                    float f8 = 2;
                    map2.put(numValueOf3, new C0EYM(C0EX3.LIZ((r0.nextFloat() * f8 * f5) + f7, f7 + (r0.nextFloat() * f8 * f5))));
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(Reflection.getOrCreateKotlinClass(obj.getClass()));
                    sb.append(" can't be wiggled");
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            Object obj4 = map3.get(Integer.valueOf(i2));
            Object obj5 = map2.get(Integer.valueOf(i2));
            if ((obj instanceof Float) && (obj4 instanceof Float) && (obj5 instanceof Float)) {
                obj = Float.valueOf(((Number) obj).floatValue() + C0ESY.LIZ(((Number) obj4).floatValue(), ((Number) obj5).floatValue(), fCoerceIn));
            } else if ((obj instanceof C0EYM) && (obj4 instanceof C0EYM) && (obj5 instanceof C0EYM)) {
                obj = new C0EYM(C0EYM.LJII(((C0EYM) obj).LIZ, C0EX3.LIZJ(fCoerceIn, ((C0EYM) obj4).LIZ, ((C0EYM) obj5).LIZ)));
            } else {
                String str = Reflection.getOrCreateKotlinClass(obj.getClass()) + " can't be wiggled";
                str.toString();
                throw new IllegalStateException(str);
            }
        }
        return obj;
    }

    public static Object LIZ(final Function1 property, final float f, final float f2, final Integer num, final Float f3, Float f4, C0EV2 state, final Map lastChange, final Map wiggle, final Map prevWigle) {
        int iIntValue;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(lastChange, "lastChange");
        Intrinsics.checkNotNullParameter(wiggle, "wiggle");
        Intrinsics.checkNotNullParameter(prevWigle, "prevWigle");
        if (f4 == null) {
            Object objInvoke = property.invoke(state);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 1;
            }
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 0.5f;
            }
            return LIZIZ(objInvoke, f, f2, iIntValue, fFloatValue, state, lastChange, wiggle, prevWigle);
        }
        return state.LJ(f4.floatValue(), new Function1() { // from class: X.0EWR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int iIntValue2;
                float fFloatValue2;
                Function1 function1 = property;
                float f5 = f;
                float f6 = f2;
                Integer num2 = num;
                Float f7 = f3;
                Map map = lastChange;
                Map map2 = wiggle;
                Map map3 = prevWigle;
                C0EV2 it = (C0EV2) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                Object objInvoke2 = function1.invoke(it);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 1;
                }
                if (f7 != null) {
                    fFloatValue2 = f7.floatValue();
                } else {
                    fFloatValue2 = 0.5f;
                }
                return C0EWQ.LIZIZ(objInvoke2, f5, f6, iIntValue2, fFloatValue2, it, map, map2, map3);
            }
        });
    }
}
