package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21722819t9 {
    public static final ConcurrentHashMap<Class<?>, InterfaceC1255730ifo> LIZ = new ConcurrentHashMap<>();

    public static InterfaceC1255730ifo LIZIZ(Class cls) {
        InterfaceC21728619u5 interfaceC21728619u5LJ;
        C21725319tY c21725319tYLJII;
        if (Intrinsics.areEqual(cls, InterfaceC21723119tC.class)) {
            InterfaceC1256060igL interfaceC1256060igL = (InterfaceC1256060igL) LIZ(InterfaceC1256060igL.class, false);
            if (interfaceC1256060igL != null) {
                c21725319tYLJII = interfaceC1256060igL.LJII();
            } else {
                c21725319tYLJII = null;
            }
            if (!(c21725319tYLJII instanceof InterfaceC1255730ifo)) {
                return null;
            }
            return c21725319tYLJII;
        }
        if (Intrinsics.areEqual(cls, InterfaceC21728619u5.class)) {
            InterfaceC21729519uE interfaceC21729519uE = (InterfaceC21729519uE) LIZ(InterfaceC21729519uE.class, false);
            if (interfaceC21729519uE != null) {
                interfaceC21728619u5LJ = interfaceC21729519uE.LJ();
            } else {
                interfaceC21728619u5LJ = null;
            }
            if (interfaceC21728619u5LJ instanceof InterfaceC1255730ifo) {
                return interfaceC21728619u5LJ;
            }
        }
        return null;
    }

    public static InterfaceC1255730ifo LIZ(Class cls, boolean z) {
        InterfaceC1255730ifo interfaceC1255730ifo = LIZ.get(cls);
        if (interfaceC1255730ifo != null) {
            return interfaceC1255730ifo;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The implementation of '");
            sb.append(cls.getSimpleName());
            sb.append("' not found, do you add the right dependency?");
            C462740HyX.LIZIZ("UgServiceManager", StringBuilderCache.release(sb));
            return null;
        }
        return null;
    }
}
