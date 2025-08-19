package X;

import androidx.lifecycle.ViewModelProvider;
import java.util.LinkedHashMap;
import kotlin.reflect.KClass;

/* renamed from: X.0F6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388810F6e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.lifecycle.ViewModelProvider$Factory] */
    public static final ViewModelProvider.Factory LIZIZ(AbstractC388800F6d abstractC388800F6d, KClass kClass, C0F6W c0f6w) {
        AbstractC388800F6d abstractC388800F6d2;
        if (abstractC388800F6d != null) {
            c0f6w.e.put(kClass, abstractC388800F6d);
            abstractC388800F6d2 = abstractC388800F6d;
        } else {
            ?? r1 = (ViewModelProvider.Factory) ((LinkedHashMap) c0f6w.e).get(kClass);
            abstractC388800F6d2 = r1;
            if (r1 == 0) {
                "Klay internal error, factory is null".toString();
                throw new IllegalStateException("Klay internal error, factory is null");
            }
        }
        return abstractC388800F6d2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, X.0F6W] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Lazy LIZ(final kotlin.reflect.KClass r7, X.C0F7I r8, X.AbstractC388800F6d r9, X.C0F5S r10) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C388810F6e.LIZ(kotlin.reflect.KClass, X.0F7I, X.0F6d, X.0F5S):kotlin.Lazy");
    }
}
