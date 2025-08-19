package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208481BOx implements C1BP1 {
    @Override // X.C1BP1
    public final String tag() {
        return "ActivityTabPreHandler";
    }

    @Override // X.C1BP1
    public final void LIZ(C1BOO data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZJ(data, false, true);
    }

    @Override // X.C1BP1
    public final List<String> LIZIZ(C1BOO data) {
        C1BOD c1bodLJIILIIL;
        List<C2208231BNy> listLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        List<C1BNJ> listLJFF2 = data.LJFF();
        Object obj = null;
        if (listLJFF2 != null) {
            Iterator<T> it = listLJFF2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                    obj = next;
                    break;
                }
            }
            C1BNJ c1bnj = (C1BNJ) obj;
            if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listLJFF) {
                    if (CollectionsKt___CollectionsKt.contains(C776602tt.LIZ, ((C1BNK) obj2).LJFF())) {
                        arrayList.add(obj2);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((C1BNK) next2).LIZLLL() != null) {
                        arrayList2.add(next2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    String strLIZLLL = ((C1BNK) it3.next()).LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL);
                    arrayList3.add(strLIZLLL);
                }
                return arrayList3;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static void LIZJ(C1BOO data, boolean z, boolean z2) {
        Object next;
        ArrayList arrayList;
        ActivityTopicTabInfo activityTopicTabInfoLIZ;
        ActivityTopicTabInfo activityTopicTabInfoLIZ2;
        List<C2208231BNy> listLJFF;
        Intrinsics.checkNotNullParameter(data, "data");
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        List<C1BNJ> listLJFF2 = data.LJFF();
        if (listLJFF2 != null) {
            Iterator<T> it = listLJFF2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1BNK) next).LIZLLL(), "homepage_home")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1BNJ c1bnj = (C1BNJ) next;
            if (c1bnj != null) {
                C1BOD c1bodLJIILIIL = c1bnj.LJIILIIL();
                if (c1bodLJIILIIL != null && (listLJFF = c1bodLJIILIIL.LJFF()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : listLJFF) {
                        if (CollectionsKt___CollectionsKt.contains(C776602tt.LIZ, ((C1BNK) obj).LJFF())) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        C2208231BNy c2208231BNy = (C2208231BNy) it2.next();
                        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init activity tab ");
                        sb.append(c2208231BNy.LIZLLL());
                        sb.append(' ');
                        sb.append(c2208231BNy.LJ());
                        String strRelease = StringBuilderCache.release(sb);
                        if (!HpHomeLogPerformanceOptExp.LIZ()) {
                            c806920VeJ.getClass();
                            PLog.LJFF("HomeTabDataPreHandler", strRelease);
                        }
                        String str = "";
                        if (z) {
                            String strLIZLLL = c2208231BNy.LIZLLL();
                            Intrinsics.checkNotNull(strLIZLLL);
                            String strLJFF = c2208231BNy.LJFF();
                            if (strLJFF != null) {
                                str = strLJFF;
                            }
                            C1BNU c1bnuLJIILIIL = c2208231BNy.LJIILIIL();
                            if (c1bnuLJIILIIL != null) {
                                activityTopicTabInfoLIZ = c1bnuLJIILIIL.LIZ();
                            } else {
                                activityTopicTabInfoLIZ = null;
                            }
                            if (!iActivityTopicTabServiceLJJIII.LJIIL(strLIZLLL, str, activityTopicTabInfoLIZ)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("verify failed, remove ");
                                sb2.append(c2208231BNy.LIZLLL());
                                sb2.append(' ');
                                sb2.append(c2208231BNy.LJ());
                                c806920VeJ.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb2));
                                if (z2) {
                                    C1BOD c1bodLJIILIIL2 = c1bnj.LJIILIIL();
                                    Intrinsics.checkNotNull(c1bodLJIILIIL2);
                                    List<C2208231BNy> listLJFF3 = c1bodLJIILIIL2.LJFF();
                                    Intrinsics.checkNotNull(listLJFF3);
                                    listLJFF3.remove(c2208231BNy);
                                } else {
                                    c2208231BNy.LIZ = false;
                                }
                            }
                        } else {
                            String strLIZLLL2 = c2208231BNy.LIZLLL();
                            Intrinsics.checkNotNull(strLIZLLL2);
                            String strLJFF2 = c2208231BNy.LJFF();
                            if (strLJFF2 != null) {
                                str = strLJFF2;
                            }
                            C1BNU c1bnuLJIILIIL2 = c2208231BNy.LJIILIIL();
                            if (c1bnuLJIILIIL2 != null) {
                                activityTopicTabInfoLIZ2 = c1bnuLJIILIIL2.LIZ();
                            } else {
                                activityTopicTabInfoLIZ2 = null;
                            }
                            if (!iActivityTopicTabServiceLJJIII.LJI(strLIZLLL2, str, activityTopicTabInfoLIZ2)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("verify failed, remove ");
                                sb3.append(c2208231BNy.LIZLLL());
                                sb3.append(' ');
                                sb3.append(c2208231BNy.LJ());
                                c806920VeJ.LIZ("HomeTabDataPreHandler", StringBuilderCache.release(sb3));
                                if (z2) {
                                    C1BOD c1bodLJIILIIL3 = c1bnj.LJIILIIL();
                                    Intrinsics.checkNotNull(c1bodLJIILIIL3);
                                    List<C2208231BNy> listLJFF4 = c1bodLJIILIIL3.LJFF();
                                    Intrinsics.checkNotNull(listLJFF4);
                                    listLJFF4.remove(c2208231BNy);
                                } else {
                                    c2208231BNy.LIZ = false;
                                }
                            }
                        }
                    }
                    return;
                }
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c806920VeJ2.getClass();
                    PLog.LJFF("HomeTabDataPreHandler", "no activity tab.");
                }
            }
        }
    }
}
