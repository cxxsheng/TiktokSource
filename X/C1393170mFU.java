package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyExclusiveFlag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0mFU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393170mFU {
    public static final int LJIIJJI(String str) {
        Integer intOrNull;
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return -1;
    }

    public static final boolean LJFF(ComposerBeauty composerBeauty) {
        boolean z;
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        String parentId = composerBeauty.getParentId();
        if (parentId != null && parentId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final boolean LJII(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (!LJFF(composerBeauty) && composerBeauty.getCategoryExclusive()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIIZZ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (1 == composerBeauty.getEffect().getEffectType()) {
            return true;
        }
        return false;
    }

    public static final boolean LJIIIZ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (!LJFF(composerBeauty) && !LJII(composerBeauty) && !composerBeauty.isBeautyMode()) {
            return false;
        }
        return true;
    }

    public static final boolean LJIIJ(ComposerBeauty composerBeauty) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (!LJFF(composerBeauty) && !composerBeauty.getCategoryExclusive() && composerBeauty.getExtra().isNone()) {
            return true;
        }
        return false;
    }

    public static final boolean LJI(ComposerBeauty composerBeauty) {
        String unzipPath;
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
        if (((items == null || items.isEmpty()) && !composerBeauty.getExtra().isNone()) || (unzipPath = composerBeauty.getEffect().getUnzipPath()) == null || unzipPath.length() == 0 || !composerBeauty.getEnable()) {
            return false;
        }
        return true;
    }

    public static final List<ComposerBeauty> LIZJ(List<BeautyCategory> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            for (ComposerBeauty composerBeauty : ((BeautyCategory) it.next()).getBeautyList()) {
                if (composerBeauty.isCollectionType()) {
                    List<ComposerBeauty> childList = composerBeauty.getChildList();
                    if (childList != null && !childList.isEmpty()) {
                        arrayList.addAll(childList);
                    }
                } else {
                    arrayList.add(composerBeauty);
                }
            }
        }
        return arrayList;
    }

    public static final List<ComposerBeauty> LIZLLL(List<BeautyCategory> list, Function1<? super ComposerBeauty, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        List<ComposerBeauty> listLIZJ = LIZJ(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listLIZJ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004c, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00b3, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.beauty.ComposerBeauty LIZIZ(com.ss.android.ugc.aweme.beauty.ComposerBeauty r8, java.util.List<com.ss.android.ugc.aweme.tools.beauty.BeautyCategory> r9) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7 = 0
            if (r9 == 0) goto Le2
            java.lang.String r0 = r8.getParentId()
            if (r0 == 0) goto Le2
            int r0 = r0.length()
            if (r0 == 0) goto Le2
            java.util.Iterator r6 = r9.iterator()
        L18:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r5 = r6.next()
            com.ss.android.ugc.aweme.tools.beauty.BeautyCategory r5 = (com.ss.android.ugc.aweme.tools.beauty.BeautyCategory) r5
            java.util.List r0 = r5.getBeautyList()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L31:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L48
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            boolean r0 = r0.isCollectionType()
            if (r0 == 0) goto L31
            r3.add(r1)
            goto L31
        L48:
            java.util.Iterator r4 = r3.iterator()
        L4c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r3 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r3
            java.util.List r0 = r3.getChildList()
            if (r0 == 0) goto L4c
            java.util.Iterator r2 = r0.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r0 == 0) goto L62
            if (r1 == 0) goto L4c
            return r3
        L75:
            java.util.List r0 = r5.getBeautyList()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L82:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L99
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            boolean r0 = r0.isBeautyMode()
            if (r0 == 0) goto L82
            r3.add(r1)
            goto L82
        L99:
            java.util.Iterator r5 = r3.iterator()
        L9d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r5.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r0 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r0
            java.util.List r0 = r0.getChildList()
            if (r0 == 0) goto L9d
            java.util.Iterator r4 = r0.iterator()
        Lb3:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r3 = r4.next()
            com.ss.android.ugc.aweme.beauty.ComposerBeauty r3 = (com.ss.android.ugc.aweme.beauty.ComposerBeauty) r3
            boolean r0 = r3.isCollectionType()
            if (r0 == 0) goto Lb3
            java.util.List r0 = r3.getChildList()
            if (r0 == 0) goto Lb3
            java.util.Iterator r2 = r0.iterator()
        Lcf:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r0 == 0) goto Lcf
            if (r1 == 0) goto Lb3
            return r3
        Le2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1393170mFU.LIZIZ(com.ss.android.ugc.aweme.beauty.ComposerBeauty, java.util.List):com.ss.android.ugc.aweme.beauty.ComposerBeauty");
    }

    public static final List<ComposerBeauty> LJ(ComposerBeauty composerBeauty, List<BeautyCategory> list) {
        ComposerBeauty composerBeautyLIZIZ;
        List<ComposerBeauty> childList;
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        if (!LJIIIZ(composerBeauty)) {
            return new ArrayList();
        }
        Object obj = null;
        if (composerBeauty.isBeautyMode()) {
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                for (BeautyCategory beautyCategory : list) {
                    Iterator<T> it = beautyCategory.getBeautyList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(next, composerBeauty)) {
                                if (next != null) {
                                    arrayList.addAll(beautyCategory.getBeautyList());
                                }
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
        if (LJFF(composerBeauty)) {
            ArrayList arrayList2 = new ArrayList();
            if (LJFF(composerBeauty) && (composerBeautyLIZIZ = LIZIZ(composerBeauty, list)) != null && (childList = composerBeautyLIZIZ.getChildList()) != null && (!childList.isEmpty())) {
                arrayList2.addAll(childList);
            }
            return arrayList2;
        }
        if (LJII(composerBeauty)) {
            ArrayList arrayList3 = new ArrayList();
            if (LJII(composerBeauty) && list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((BeautyCategory) next2).getCategoryResponse().getId(), composerBeauty.getCategoryId())) {
                        obj = next2;
                        break;
                    }
                }
                BeautyCategory beautyCategory2 = (BeautyCategory) obj;
                if (beautyCategory2 != null) {
                    arrayList3.addAll(beautyCategory2.getBeautyList());
                }
            }
            return arrayList3;
        }
        return new ArrayList();
    }

    public static final void LIZ(ComposerBeauty composerBeauty, Function1<? super ComposerBeauty, Boolean> isDownloadedChecker, Function2<? super String, ? super String, int[]> composerNodeExclusionChecker) {
        Intrinsics.checkNotNullParameter(composerBeauty, "<this>");
        Intrinsics.checkNotNullParameter(isDownloadedChecker, "isDownloadedChecker");
        Intrinsics.checkNotNullParameter(composerNodeExclusionChecker, "composerNodeExclusionChecker");
        if (isDownloadedChecker.invoke(composerBeauty).booleanValue() && LJI(composerBeauty)) {
            if (composerBeauty.getExtra().isNone()) {
                int[] iArrInvoke = composerNodeExclusionChecker.invoke(composerBeauty.getEffect().getUnzipPath(), "");
                if (iArrInvoke != null && iArrInvoke.length == 2 && iArrInvoke[0] == 0 && iArrInvoke[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                    composerBeauty.setEnable(false);
                    return;
                }
                return;
            }
            List<ComposerBeautyExtraBeautify.ItemsBean> items = composerBeauty.getBeautifyExtra().getItems();
            if (items == null) {
                return;
            }
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                int[] iArrInvoke2 = composerNodeExclusionChecker.invoke(composerBeauty.getEffect().getUnzipPath(), ((ComposerBeautyExtraBeautify.ItemsBean) it.next()).getTag());
                if (iArrInvoke2 != null && iArrInvoke2.length == 2 && iArrInvoke2[0] == 0 && iArrInvoke2[1] == BeautyExclusiveFlag.EXCLUDE.getFlag()) {
                    composerBeauty.setEnable(false);
                }
            }
        }
    }
}
