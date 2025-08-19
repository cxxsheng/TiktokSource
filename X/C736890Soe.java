package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Soe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736890Soe {
    public final InterfaceC734820SlJ LIZ;
    public final InterfaceC734820SlJ LIZIZ;
    public final Pair<Integer, Integer> LIZJ;
    public final Triple<Float, Float, Float> LIZLLL;
    public final C732860Si9 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C736890Soe)) {
            return false;
        }
        C736890Soe c736890Soe = (C736890Soe) obj;
        return Intrinsics.areEqual(this.LIZ, c736890Soe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c736890Soe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c736890Soe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c736890Soe.LIZLLL) && Intrinsics.areEqual(this.LJ, c736890Soe.LJ);
    }

    public final int hashCode() {
        InterfaceC734820SlJ interfaceC734820SlJ = this.LIZ;
        int iHashCode = (interfaceC734820SlJ == null ? 0 : interfaceC734820SlJ.hashCode()) * 31;
        InterfaceC734820SlJ interfaceC734820SlJ2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC734820SlJ2 == null ? 0 : interfaceC734820SlJ2.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (pair == null ? 0 : pair.hashCode())) * 31;
        Triple<Float, Float, Float> triple = this.LIZLLL;
        return ((iHashCode3 + (triple != null ? triple.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerGestureInterceptorState(addStickerGestureInterceptor=");
        sb.append(this.LIZ);
        sb.append(", removeStickerGestureInterceptor=");
        sb.append(this.LIZIZ);
        sb.append(", canvasSize=");
        sb.append(this.LIZJ);
        sb.append(", scaleAnimLayouts=");
        sb.append(this.LIZLLL);
        sb.append(", componentConfig=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C736890Soe LIZ(C736890Soe c736890Soe, Pair pair, Triple triple, int i) {
        InterfaceC734820SlJ interfaceC734820SlJ;
        InterfaceC734820SlJ interfaceC734820SlJ2;
        Triple triple2 = triple;
        Pair pair2 = pair;
        C732860Si9 componentConfig = null;
        if ((i & 1) != 0) {
            interfaceC734820SlJ = c736890Soe.LIZ;
        } else {
            interfaceC734820SlJ = null;
        }
        if ((i & 2) != 0) {
            interfaceC734820SlJ2 = c736890Soe.LIZIZ;
        } else {
            interfaceC734820SlJ2 = null;
        }
        if ((i & 4) != 0) {
            pair2 = c736890Soe.LIZJ;
        }
        if ((i & 8) != 0) {
            triple2 = c736890Soe.LIZLLL;
        }
        if ((i & 16) != 0) {
            componentConfig = c736890Soe.LJ;
        }
        c736890Soe.getClass();
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        return new C736890Soe(interfaceC734820SlJ, interfaceC734820SlJ2, pair2, triple2, componentConfig);
    }

    public C736890Soe(InterfaceC734820SlJ interfaceC734820SlJ, InterfaceC734820SlJ interfaceC734820SlJ2, Pair<Integer, Integer> pair, Triple<Float, Float, Float> triple, C732860Si9 componentConfig) {
        Intrinsics.checkNotNullParameter(componentConfig, "componentConfig");
        this.LIZ = interfaceC734820SlJ;
        this.LIZIZ = interfaceC734820SlJ2;
        this.LIZJ = pair;
        this.LIZLLL = triple;
        this.LJ = componentConfig;
    }
}
