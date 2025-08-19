package X;

import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEB {
    public static final void LIZJ(CachalotContext cachalotContext, C0ZFY observer) {
        C900530ZEi c900530ZEi;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object objLJFF = cachalotContext.LJFF("LifecycleDispatcher");
        if ((objLJFF instanceof C900530ZEi) && (c900530ZEi = (C900530ZEi) objLJFF) != null) {
            c900530ZEi.LIZ.remove(observer);
        }
    }

    public static final void LIZ(CachalotContext cachalotContext, C0ZF0 observer) {
        C900530ZEi c900530ZEi;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Object objLJFF = cachalotContext.LJFF("LifecycleDispatcher");
        if (!(objLJFF instanceof C900530ZEi) || (c900530ZEi = (C900530ZEi) objLJFF) == null) {
            c900530ZEi = new C900530ZEi();
            cachalotContext.LIZJ("LifecycleDispatcher", c900530ZEi);
        }
        c900530ZEi.LIZ.add(observer);
    }

    public static final <T extends C0ZFY> List<T> LIZIZ(CachalotContext cachalotContext, Class<T> clazz) {
        C900530ZEi c900530ZEi;
        Intrinsics.checkNotNullParameter(cachalotContext, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object objLJFF = cachalotContext.LJFF("LifecycleDispatcher");
        if ((objLJFF instanceof C900530ZEi) && (c900530ZEi = (C900530ZEi) objLJFF) != null) {
            HashSet<C0ZFY> hashSet = c900530ZEi.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<C0ZFY> it = hashSet.iterator();
            while (it.hasNext()) {
                C0ZFY next = it.next();
                if (clazz.isInstance(next)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if ((next2 instanceof C0ZFY) && next2 != null) {
                    arrayList2.add(next2);
                }
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
