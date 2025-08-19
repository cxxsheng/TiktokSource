package X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C438610H1s {
    public static Context LIZ;
    public static C438590H1q LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static final ArrayList<InterfaceC438620H1t> LJII = new ArrayList<>();

    public static void LIZ() {
        boolean z;
        boolean z2 = LJFF;
        if (!LIZLLL && !LJ) {
            z = false;
        } else {
            z = true;
        }
        LJFF = z;
        if (z) {
            if (!z2) {
                Iterator<InterfaceC438620H1t> it = LJII.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
                return;
            }
            return;
        }
        if (z2) {
            Iterator<InterfaceC438620H1t> it2 = LJII.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ();
            }
        }
    }

    public static void LIZIZ(InterfaceC438620H1t listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList<InterfaceC438620H1t> arrayList = LJII;
        if (!arrayList.contains(listener)) {
            if (LIZJ) {
                if (!LIZLLL && !LJ) {
                    listener.LIZ();
                } else {
                    listener.LIZIZ();
                }
            }
            arrayList.add(listener);
        }
    }
}
