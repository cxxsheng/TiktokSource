package X;

import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577180r2H<T> implements Comparator {
    public static final C1577180r2H<T> a = new C1577180r2H<>();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long forceInsertionPriority;
        long jLongValue;
        Long forceInsertionPriority2;
        Long forceInsertionPriority3;
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) obj;
        AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) obj2;
        if (abstractC1587520rIx == null) {
            return 1;
        }
        if (abstractC1587520rIx2 == null) {
            return -1;
        }
        IPublicAreaCommon iPublicAreaCommonLJJ = abstractC1587520rIx2.LJJ();
        Long forceInsertionPriority4 = null;
        if (iPublicAreaCommonLJJ != null) {
            forceInsertionPriority = iPublicAreaCommonLJJ.getForceInsertionPriority();
        } else {
            forceInsertionPriority = null;
        }
        IPublicAreaCommon iPublicAreaCommonLJJ2 = abstractC1587520rIx.LJJ();
        if (iPublicAreaCommonLJJ2 != null) {
            forceInsertionPriority4 = iPublicAreaCommonLJJ2.getForceInsertionPriority();
        }
        if (Intrinsics.areEqual(forceInsertionPriority, forceInsertionPriority4)) {
            long jLongValue2 = abstractC1587520rIx.LJIIZILJ().longValue();
            Long lLJIIZILJ = abstractC1587520rIx2.LJIIZILJ();
            Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
            return (int) (jLongValue2 - lLJIIZILJ.longValue());
        }
        IPublicAreaCommon iPublicAreaCommonLJJ3 = abstractC1587520rIx2.LJJ();
        long jLongValue3 = 0;
        if (iPublicAreaCommonLJJ3 != null && (forceInsertionPriority3 = iPublicAreaCommonLJJ3.getForceInsertionPriority()) != null) {
            jLongValue = forceInsertionPriority3.longValue();
        } else {
            jLongValue = 0;
        }
        IPublicAreaCommon iPublicAreaCommonLJJ4 = abstractC1587520rIx.LJJ();
        if (iPublicAreaCommonLJJ4 != null && (forceInsertionPriority2 = iPublicAreaCommonLJJ4.getForceInsertionPriority()) != null) {
            jLongValue3 = forceInsertionPriority2.longValue();
        }
        return (int) (jLongValue - jLongValue3);
    }
}
