package X;

import X.InterfaceC527890KgK;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0KgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527870KgI<Material extends InterfaceC527890KgK> {
    public final C527810KgC LIZ;
    public final List<C527880KgJ<Material>> LIZIZ;

    public final C527880KgJ<Material> LIZIZ() {
        Object objRandom;
        List<C527880KgJ<Material>> list = this.LIZIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((C527880KgJ) it.next()).getWeight()));
            }
            if (!arrayList.isEmpty()) {
                AhaUtil.Companion.getClass();
                Lazy lazy = C527900KgL.LIZ;
                List<C527880KgJ<Material>> list2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(list2, "list");
                if (!list2.isEmpty()) {
                    int i = 0;
                    if (list2.size() == arrayList.size()) {
                        if (CollectionsKt___CollectionsKt.sumOfInt(arrayList) <= 0) {
                            objRandom = CollectionsKt___CollectionsKt.random(list2, Random.Default);
                        } else {
                            int iNextInt = ((java.util.Random) C527900KgL.LIZ.getValue()).nextInt(CollectionsKt___CollectionsKt.sumOfInt(arrayList));
                            Iterator<T> it2 = list2.iterator();
                            int iIntValue = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    objRandom = it2.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    iIntValue += ((Number) arrayList.get(i)).intValue();
                                    if (iIntValue > iNextInt) {
                                        break;
                                    }
                                    i = i2;
                                } else {
                                    objRandom = CollectionsKt___CollectionsKt.random(list2, Random.Default);
                                    break;
                                }
                            }
                        }
                        return (C527880KgJ) objRandom;
                    }
                    "Failed requirement.".toString();
                    throw new IllegalArgumentException("Failed requirement.");
                }
                "Failed requirement.".toString();
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "content"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0KgC r2 = r6.LIZ
            r4 = 0
            if (r2 == 0) goto L36
            boolean r0 = r2.LIZ
            if (r0 != 0) goto L35
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r7)
            java.lang.String r5 = r0.toString()
            java.util.List<java.lang.String> r1 = r2.LIZIZ
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            r3 = 0
            if (r0 == 0) goto L37
            java.util.Iterator r1 = r1.iterator()
        L25:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r1.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L25
        L35:
            r4 = 1
        L36:
            return r4
        L37:
            java.util.List<java.lang.String> r1 = r2.LIZJ
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L36
            java.util.Iterator r2 = r1.iterator()
        L45:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L36
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r5, r1, r4, r0, r3)
            if (r0 == 0) goto L45
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C527870KgI.LIZ(java.lang.String):boolean");
    }

    public C527870KgI(C527810KgC c527810KgC, List<C527880KgJ<Material>> list) {
        this.LIZ = c527810KgC;
        this.LIZIZ = list;
    }
}
