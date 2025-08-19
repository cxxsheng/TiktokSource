package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004020c7p {
    public static final CopyOnWriteArrayList<C1004030c7q> LIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<C1004030c7q> LIZIZ = new CopyOnWriteArrayList<>();
    public static boolean LIZJ = true;

    public static long LIZIZ(String str) {
        C1004030c7q c1004030c7q;
        int lastIndex;
        CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.size() < 2 || (c1004030c7q = (C1004030c7q) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayList)) == null || !Intrinsics.areEqual(c1004030c7q.LIZ, str) || CollectionsKt__CollectionsKt.getLastIndex(copyOnWriteArrayList) - 1 < 0) {
            return -1L;
        }
        return c1004030c7q.LIZIZ - copyOnWriteArrayList.get(lastIndex).LIZIZ;
    }

    public static int LIZLLL(String str) {
        C1004030c7q next;
        if (str == null || str.length() == 0) {
            return 0;
        }
        Iterator<C1004030c7q> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1004030c7q c1004030c7q = next;
        if (c1004030c7q != null && c1004030c7q.LIZLLL) {
            return 1;
        }
        return 0;
    }

    public static String LJ(String str) {
        if (str != null && str.length() != 0) {
            CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = LIZ;
            if ((copyOnWriteArrayList instanceof Collection) && copyOnWriteArrayList.isEmpty()) {
                return ProfileManager.VERSION;
            }
            Iterator<C1004030c7q> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZ, str)) {
                    return "0";
                }
            }
            return ProfileManager.VERSION;
        }
        return null;
    }

    public static long LIZ(String str) {
        boolean z;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1L;
        }
        Iterator<C1004030c7q> it = LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().LIZ, str)) {
                if (i >= 1) {
                    CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = LIZ;
                    return copyOnWriteArrayList.get(i).LIZIZ - copyOnWriteArrayList.get(i - 1).LIZIZ;
                }
            } else {
                i++;
            }
        }
        return -1L;
    }

    public static int LIZJ(String str) {
        boolean z;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1;
        }
        Iterator<C1004030c7q> it = LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(it.next().LIZ, str)) {
                if (i >= 1) {
                    CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = LIZ;
                    C1004030c7q c1004030c7q = copyOnWriteArrayList.get(i);
                    if (c1004030c7q.LIZLLL) {
                        return c1004030c7q.LIZJ;
                    }
                    return (c1004030c7q.LIZJ - copyOnWriteArrayList.get(i - 1).LIZJ) - 1;
                }
                if (i == 0) {
                    return LIZ.get(i).LIZJ;
                }
            } else {
                i++;
            }
        }
        return -1;
    }

    public static void LJFF(int i, String str) {
        String str2;
        if (str != null && str.length() != 0) {
            Iterator<C1004030c7q> it = LIZ.iterator();
            while (true) {
                str2 = null;
                if (!it.hasNext()) {
                    break;
                }
                C1004030c7q next = it.next();
                if (Intrinsics.areEqual(next.LIZ, str)) {
                    if (next == null) {
                        break;
                    }
                }
            }
            CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList = LIZ;
            C1004030c7q c1004030c7q = new C1004030c7q(str, SystemClock.elapsedRealtime());
            c1004030c7q.LIZJ = i;
            if (LIZJ) {
                c1004030c7q.LIZLLL = true;
                LIZJ = false;
            }
            copyOnWriteArrayList.add(c1004030c7q);
            if (copyOnWriteArrayList.size() > 100) {
                CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList);
            }
            CopyOnWriteArrayList<C1004030c7q> copyOnWriteArrayList2 = LIZIZ;
            C1004030c7q c1004030c7q2 = (C1004030c7q) CollectionsKt___CollectionsKt.lastOrNull((List) copyOnWriteArrayList2);
            if (c1004030c7q2 != null) {
                str2 = c1004030c7q2.LIZ;
            }
            if (Intrinsics.areEqual(str2, str)) {
                copyOnWriteArrayList2.set(CollectionsKt__CollectionsKt.getLastIndex(copyOnWriteArrayList2), new C1004030c7q(str, SystemClock.elapsedRealtime()));
            } else {
                copyOnWriteArrayList2.add(new C1004030c7q(str, SystemClock.elapsedRealtime()));
            }
            if (copyOnWriteArrayList2.size() > 2) {
                CollectionsKt__MutableCollectionsKt.removeFirst(copyOnWriteArrayList2);
            }
        }
    }
}
