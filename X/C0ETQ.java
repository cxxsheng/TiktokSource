package X;

import Y.AObjectS17S0000000_8;
import io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType;
import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETQ {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS17S0000000_8(18));
    public static final C0FJY LIZIZ = C0F8Z.LIZ();
    public static final C0FJY LIZJ = C0F8Z.LIZ();

    public static final C0ETO LIZ(List<? extends C0EUG> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        ArrayList arrayList = new ArrayList();
        for (C0EUG c0eug : contents) {
            if (c0eug instanceof TrimPathShape) {
                arrayList.add(c0eug);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            C0EUG c0eug2 = (C0EUG) obj;
            Intrinsics.checkNotNullParameter(c0eug2, "<this>");
            if (c0eug2 instanceof TrimPathShape) {
                byte b = ((TrimPathShape) c0eug2).LJI;
                TrimPathType.Companion.getClass();
                if (b == TrimPathType.LIZIZ) {
                    arrayList2.add(obj);
                }
            }
        }
        if (!(!arrayList2.isEmpty())) {
            return null;
        }
        return new C0ETO(arrayList2);
    }

    public static final void LIZIZ(C0F8Q c0f8q, float f, float f2, float f3) {
        boolean z;
        Intrinsics.checkNotNullParameter(c0f8q, "<this>");
        Lazy lazy = LIZ;
        ((InterfaceC369020ESb) lazy.getValue()).LIZIZ(c0f8q);
        float length = ((InterfaceC369020ESb) lazy.getValue()).getLength();
        if (f == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if ((!z || f2 != 0.0f) && length >= 1.0f && Math.abs((f2 - f) - 1) >= 0.01f) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float fMin = Math.min(f4, f5) + f6;
            float fMax = Math.max(f4, f5) + f6;
            if (fMin >= length && fMax >= length) {
                fMin = C369340ETh.LIZIZ(fMin, length);
                fMax = C369340ETh.LIZIZ(fMax, length);
            }
            if (fMin < 0.0f) {
                fMin = C369340ETh.LIZIZ(fMin, length);
            }
            if (fMax < 0.0f) {
                fMax = C369340ETh.LIZIZ(fMax, length);
            }
            if (fMin == fMax) {
                c0f8q.reset();
                return;
            }
            if (fMin >= fMax) {
                fMin -= length;
            }
            C0FJY c0fjy = LIZIZ;
            c0fjy.reset();
            ((InterfaceC369020ESb) lazy.getValue()).LIZ(fMin, fMax, c0fjy);
            if (fMax > length) {
                C0FJY c0fjy2 = LIZJ;
                c0fjy2.reset();
                ((InterfaceC369020ESb) lazy.getValue()).LIZ(0.0f, fMax % length, c0fjy2);
                C0ETS.LIZ(c0fjy, c0fjy2);
            } else if (fMin < 0.0f) {
                C0FJY c0fjy3 = LIZJ;
                c0fjy3.reset();
                ((InterfaceC369020ESb) lazy.getValue()).LIZ(fMin + length, length, c0fjy3);
                C0ETS.LIZ(c0fjy, c0fjy3);
            }
            C0ETR.LIZ(c0f8q, c0fjy);
        }
    }
}
