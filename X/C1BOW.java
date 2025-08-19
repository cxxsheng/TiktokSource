package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1BOW, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOW implements InterfaceC2208311BOg {
    public static final C1BOW LIZ = new C1BOW();
    public static C1BOO LIZIZ;
    public static List<C2208231BNy> LIZJ;
    public static Map<String, C2208231BNy> LIZLLL;
    public static List<String> LJ;
    public static List<C1BOZ> LJFF;
    public static List<C1BNJ> LJI;
    public static Map<String, C1BNJ> LJII;
    public static List<String> LJIIIIZZ;
    public static List<C1BOY> LJIIIZ;
    public static List<String> LJIIJ;
    public static Map<String, C2208231BNy> LJIIJJI;
    public static Map<String, C1BNJ> LJIIL;

    @Override // X.InterfaceC2208311BOg
    public final /* synthetic */ void LJIIIIZZ() {
    }

    @Override // X.InterfaceC2208311BOg
    public final int getSourceType() {
        return 2;
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BNJ> LJ() {
        List<C1BNJ> list = LJI;
        if (list != null) {
            return list;
        }
        return LJIILJJIL();
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C2208231BNy> LJFF() {
        List<C2208231BNy> list = LIZJ;
        if (list != null) {
            return list;
        }
        return LJIILL();
    }

    @Override // X.InterfaceC2208311BOg
    public final String LJI() {
        C1BOE.LIZIZ.getDataSource().LJI();
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LJIILIIL() {
        List<String> list = LJIIJ;
        if (list != null) {
            return list;
        }
        LJIILJJIL();
        return LJIIJ;
    }

    @Override // X.InterfaceC2208311BOg
    public final synchronized void refresh() {
        LIZJ = null;
        LJ = null;
        LJFF = null;
        LIZLLL = null;
        LJI = null;
        LJIIIIZZ = null;
        LJIIIZ = null;
        LJII = null;
        LJIIJ = null;
        LJIIJJI = null;
        LJIIL = null;
    }

    @Override // X.InterfaceC2208311BOg
    public final String LIZIZ() {
        Object next;
        C1BOD c1bodLJIILIIL;
        C2208271BOc c2208271BOcLJ;
        Iterator<T> it = LJ().iterator();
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
        if (c1bnj == null || (c1bodLJIILIIL = c1bnj.LJIILIIL()) == null || (c2208271BOcLJ = c1bodLJIILIIL.LJ()) == null) {
            return null;
        }
        return c2208271BOcLJ.LIZ();
    }

    public final List<String> LJIJ() {
        String strLIZ;
        List<C1BOY> listLJIILLIIL = LJIILLIIL();
        if (listLJIILLIIL != null) {
            ArrayList arrayList = new ArrayList();
            for (C1BOY c1boy : listLJIILLIIL) {
                C1BOY c1boy2 = c1boy;
                if (Intrinsics.areEqual(c1boy2.LIZIZ(), Boolean.TRUE) && (strLIZ = c1boy2.LIZ()) != null && strLIZ.length() != 0) {
                    arrayList.add(c1boy);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZ2 = ((C2208251BOa) it.next()).LIZ();
                Intrinsics.checkNotNull(strLIZ2);
                arrayList2.add(strLIZ2);
            }
            return arrayList2;
        }
        return null;
    }

    public final List<String> LJIJI() {
        String strLIZ;
        List<C1BOZ> listLJIIZILJ = LJIIZILJ();
        if (listLJIIZILJ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIZILJ) {
                C2208251BOa c2208251BOa = (C2208251BOa) obj;
                if (Intrinsics.areEqual(c2208251BOa.LIZIZ(), Boolean.TRUE) && (strLIZ = c2208251BOa.LIZ()) != null && strLIZ.length() != 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZ2 = ((C2208251BOa) it.next()).LIZ();
                Intrinsics.checkNotNull(strLIZ2);
                arrayList2.add(strLIZ2);
            }
            return arrayList2;
        }
        return null;
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LIZJ() {
        boolean z;
        List<String> list;
        List<String> list2 = LJIIIIZZ;
        if (list2 != null) {
            return list2;
        }
        synchronized (this) {
            List<String> list3 = LJIIIIZZ;
            if (list3 != null) {
                return list3;
            }
            List<String> listLJIJ = LJIJ();
            if (listLJIJ != null) {
                LJIIIIZZ = listLJIJ;
                list = listLJIJ;
            } else {
                List<C1BNJ> listLJ = LJ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJ) {
                    C1BNJ c1bnj = (C1BNJ) obj;
                    String strLIZLLL = c1bnj.LIZLLL();
                    boolean z2 = false;
                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z && c1bnj.LIZ) {
                        z2 = true;
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strLIZLLL2 = ((C1BNJ) it.next()).LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL2);
                    arrayList2.add(strLIZLLL2);
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildShowingTopTabIds: ");
                sb.append(arrayList2);
                c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
                LJIIIIZZ = arrayList2;
                list = arrayList2;
            }
            return list;
        }
    }

    @Override // X.InterfaceC2208311BOg
    public final List<String> LIZLLL() {
        boolean z;
        List<String> list;
        List<String> list2 = LJ;
        if (list2 != null) {
            return list2;
        }
        synchronized (this) {
            List<String> list3 = LJ;
            if (list3 != null) {
                return list3;
            }
            List<String> listLJIJI = LJIJI();
            if (listLJIJI != null) {
                LJ = listLJIJI;
                list = listLJIJI;
            } else {
                List<C2208231BNy> listLJFF = LJFF();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJFF) {
                    C2208231BNy c2208231BNy = (C2208231BNy) obj;
                    boolean z2 = false;
                    if (c2208231BNy.LJIILL()) {
                        String strLIZLLL = c2208231BNy.LIZLLL();
                        if (strLIZLLL != null && strLIZLLL.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z && c2208231BNy.LIZ) {
                            z2 = true;
                        }
                    }
                    if (z2) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String strLIZLLL2 = ((C2208231BNy) it.next()).LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL2);
                    arrayList2.add(strLIZLLL2);
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildShowingTopTabIds: ");
                sb.append(arrayList2);
                c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
                LJ = arrayList2;
                list = arrayList2;
            }
            return list;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1BOZ> LJIIZILJ() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r6 = r0.getCurUserId()
            if (r6 != 0) goto Lc
            java.lang.String r6 = "0"
        Lc:
            java.util.List r0 = r8.LJIILLIIL()
            r7 = 0
            if (r0 == 0) goto L3b
            java.util.Iterator r3 = r0.iterator()
        L17:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.1BOa r0 = (X.C2208251BOa) r0
            java.lang.String r1 = r0.LIZ()
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L17
        L30:
            X.1BOY r2 = (X.C1BOY) r2
            if (r2 == 0) goto L3b
            java.util.List r5 = r2.LIZJ()
            goto L3c
        L39:
            r2 = r7
            goto L30
        L3b:
            r5 = r7
        L3c:
            com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil r0 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZ     // Catch: java.lang.Throwable -> L4f
            if (r5 != 0) goto L4d
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L4f
            r0.<init>()     // Catch: java.lang.Throwable -> L4f
        L45:
            java.lang.String r3 = com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil.LIZIZ(r0)     // Catch: java.lang.Throwable -> L4f
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L4f
            goto L62
        L4d:
            r0 = r5
            goto L45
        L4f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ho.tab.dat.hom27"
            java.lang.String r2 = "glocedtoptab3"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L62:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 == 0) goto L69
            r3 = r7
        L69:
            java.lang.String r3 = (java.lang.String) r3
            X.0VeJ r2 = X.C806920VeJ.LIZIZ
            java.lang.String r1 = "getLocalEditedTopTabs: "
            java.lang.String r0 = ", "
            java.lang.String r1 = O.O.C(r1, r6, r0, r3)
            java.lang.String r0 = "HomeTabDataSourceServer"
            r2.LIZLLL(r0, r1)
            if (r5 == 0) goto L86
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L86
            r0 = 0
        L83:
            if (r0 != 0) goto L88
            return r5
        L86:
            r0 = 1
            goto L83
        L88:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BOW.LJIIZILJ():java.util.List");
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BOY> LJIIIZ() {
        List<C2208231BNy> listLJFF;
        boolean z;
        List<C2208231BNy> listLJFF2;
        List<C2208231BNy> listLIZ;
        boolean z2;
        ArrayList arrayList;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ2;
        C1BNV c1bnvLIZJ2;
        boolean z3;
        List<C1BOY> list;
        List<C1BOY> list2 = LJIIIZ;
        if (list2 != null) {
            return list2;
        }
        synchronized (this) {
            List<C1BOY> list3 = LJIIIZ;
            if (list3 != null) {
                return list3;
            }
            List<C1BOY> listLJIILLIIL = LJIILLIIL();
            if (listLJIILLIIL != null) {
                LJIIIZ = listLJIILLIIL;
                list = listLJIILLIIL;
            } else {
                List<C1BNJ> listLJ = LJ();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it = listLJ.iterator();
                while (true) {
                    boolean z4 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C1BNJ c1bnj = (C1BNJ) next;
                    String strLIZLLL = c1bnj.LIZLLL();
                    if (strLIZLLL != null && strLIZLLL.length() != 0) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z3 && c1bnj.LIZ) {
                        z4 = true;
                    }
                    if (z4) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C1BNJ c1bnj2 = (C1BNJ) it2.next();
                    String strLIZLLL2 = c1bnj2.LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL2);
                    C1BOY c1boy = new C1BOY(strLIZLLL2, Boolean.TRUE, null);
                    if (Intrinsics.areEqual(c1bnj2.LIZLLL(), "homepage_home")) {
                        C1BOD c1bodLJIILIIL = c1bnj2.LJIILIIL();
                        List<C1BOZ> mutableList = null;
                        if (c1bodLJIILIIL != null) {
                            listLJFF = c1bodLJIILIIL.LJFF();
                        } else {
                            listLJFF = null;
                        }
                        if (listLJFF != null && !listLJFF.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            C1BOD c1bodLJIILIIL2 = c1bnj2.LJIILIIL();
                            if (c1bodLJIILIIL2 != null && (listLJFF2 = c1bodLJIILIIL2.LJFF()) != null) {
                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF2, 10));
                                for (C2208231BNy c2208231BNy : listLJFF2) {
                                    String strLIZLLL3 = c2208231BNy.LIZLLL();
                                    if (strLIZLLL3 == null) {
                                        strLIZLLL3 = "";
                                    }
                                    C1BOZ c1boz = new C1BOZ(strLIZLLL3, Boolean.valueOf(c2208231BNy.LIZ), null);
                                    C1BNU c1bnuLJIILIIL = c2208231BNy.LJIILIIL();
                                    if (c1bnuLJIILIIL != null && (c1bnvLIZJ2 = c1bnuLJIILIIL.LIZJ()) != null) {
                                        listLIZ = c1bnvLIZJ2.LIZ();
                                    } else {
                                        listLIZ = null;
                                    }
                                    if (listLIZ != null && !listLIZ.isEmpty()) {
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    if (!z2) {
                                        C1BNU c1bnuLJIILIIL2 = c2208231BNy.LJIILIIL();
                                        if (c1bnuLJIILIIL2 != null && (c1bnvLIZJ = c1bnuLJIILIIL2.LIZJ()) != null && (listLIZ2 = c1bnvLIZJ.LIZ()) != null) {
                                            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                                            for (C2208231BNy c2208231BNy2 : listLIZ2) {
                                                String strLIZLLL4 = c2208231BNy2.LIZLLL();
                                                if (strLIZLLL4 == null) {
                                                    strLIZLLL4 = "";
                                                }
                                                arrayList.add(new C2208251BOa(strLIZLLL4, Boolean.valueOf(c2208231BNy2.LIZ)));
                                            }
                                        } else {
                                            arrayList = null;
                                        }
                                        c1boz.LIZJ(arrayList);
                                    }
                                    arrayList4.add(c1boz);
                                }
                                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                            }
                            c1boy.LIZLLL(mutableList);
                        }
                    }
                    arrayList3.add(c1boy);
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildEditedBottomTabs: ");
                sb.append(arrayList3);
                c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
                LJIIIZ = arrayList3;
                list = arrayList3;
            }
            return list;
        }
    }

    @Override // X.InterfaceC2208311BOg
    public final List<C1BOZ> LJIIJ() {
        boolean z;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ;
        C1BNV c1bnvLIZJ2;
        boolean z2;
        List<C1BOZ> list;
        List<C1BOZ> list2 = LJFF;
        if (list2 != null) {
            return list2;
        }
        synchronized (this) {
            List<C1BOZ> list3 = LJFF;
            if (list3 != null) {
                return list3;
            }
            List<C1BOZ> listLJIIZILJ = LJIIZILJ();
            if (listLJIIZILJ != null) {
                LJFF = listLJIIZILJ;
                list = listLJIIZILJ;
            } else {
                List<C2208231BNy> listLJFF = LJFF();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listLJFF.iterator();
                while (true) {
                    boolean z3 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    C2208231BNy c2208231BNy = (C2208231BNy) next;
                    String strLIZLLL = c2208231BNy.LIZLLL();
                    if (strLIZLLL == null || strLIZLLL.length() == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2 && c2208231BNy.LIZ) {
                        z3 = true;
                    }
                    if (z3) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C2208231BNy c2208231BNy2 = (C2208231BNy) it2.next();
                    String strLIZLLL2 = c2208231BNy2.LIZLLL();
                    Intrinsics.checkNotNull(strLIZLLL2);
                    List<C2208231BNy> listLIZ2 = null;
                    C1BOZ c1boz = new C1BOZ(strLIZLLL2, Boolean.valueOf(c2208231BNy2.LJIILL()), null);
                    C1BNU c1bnuLJIILIIL = c2208231BNy2.LJIILIIL();
                    ArrayList arrayList3 = null;
                    if (c1bnuLJIILIIL != null && (c1bnvLIZJ2 = c1bnuLJIILIIL.LIZJ()) != null) {
                        listLIZ2 = c1bnvLIZJ2.LIZ();
                    }
                    if (listLIZ2 == null || listLIZ2.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        C1BNU c1bnuLJIILIIL2 = c2208231BNy2.LJIILIIL();
                        if (c1bnuLJIILIIL2 != null && (c1bnvLIZJ = c1bnuLJIILIIL2.LIZJ()) != null && (listLIZ = c1bnvLIZJ.LIZ()) != null) {
                            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                            for (C2208231BNy c2208231BNy3 : listLIZ) {
                                String strLIZLLL3 = c2208231BNy3.LIZLLL();
                                if (strLIZLLL3 == null) {
                                    strLIZLLL3 = "";
                                }
                                arrayList3.add(new C2208251BOa(strLIZLLL3, Boolean.valueOf(c2208231BNy3.LIZ)));
                            }
                        }
                        c1boz.LIZJ(arrayList3);
                    }
                    arrayList2.add(c1boz);
                }
                C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("buildEditedTopTabs: ");
                sb.append(arrayList2);
                c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
                LJFF = arrayList2;
                list = arrayList2;
            }
            return list;
        }
    }

    public final synchronized List<C1BNJ> LJIILJJIL() {
        List<String> listEmptyList;
        boolean z;
        List<C1BNJ> list = LJI;
        if (list != null) {
            return list;
        }
        C1BOO c1boo = LIZIZ;
        if (c1boo == null) {
            return new ArrayList();
        }
        C1918630zv0 c1918630zv0LIZLLL = c1boo.LIZLLL();
        if (c1918630zv0LIZLLL == null || (listEmptyList = c1918630zv0LIZLLL.LIZJ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJIIJ = listEmptyList;
        C1BOO c1boo2 = LIZIZ;
        C1BOO c1boo3 = null;
        if (c1boo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
            c1boo2 = null;
        }
        if (c1boo2.LJFF() == null) {
            ArrayList arrayList = new ArrayList();
            LJI = arrayList;
            LJII = new LinkedHashMap();
            return arrayList;
        }
        C1BOO c1boo4 = LIZIZ;
        if (c1boo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
            c1boo4 = null;
        }
        List<C1BNJ> listLJFF = c1boo4.LJFF();
        Intrinsics.checkNotNull(listLJFF);
        for (C1BNJ c1bnj : listLJFF) {
            String strLIZLLL = c1bnj.LIZLLL();
            boolean z2 = true;
            if (strLIZLLL != null && strLIZLLL.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                List<String> list2 = LJIIJ;
                if (list2 == null || CollectionsKt___CollectionsKt.contains(list2, c1bnj.LIZLLL())) {
                    z2 = false;
                }
                if (!z2) {
                    C2208231BNy c2208231BNyLIZIZ = C1BNL.LIZIZ(c1bnj);
                    if (LJIIJJI == null) {
                        LJIIJJI = new LinkedHashMap();
                    }
                    Map<String, C2208231BNy> map = LJIIJJI;
                    Intrinsics.checkNotNull(map);
                    String strLIZLLL2 = c1bnj.LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    map.put(strLIZLLL2, c2208231BNyLIZIZ);
                }
            }
        }
        C1BOO c1boo5 = LIZIZ;
        if (c1boo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
            c1boo5 = null;
        }
        List<C1BNJ> listLJFF2 = c1boo5.LJFF();
        Intrinsics.checkNotNull(listLJFF2);
        LJI = listLJFF2;
        C1BOO c1boo6 = LIZIZ;
        if (c1boo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
        } else {
            c1boo3 = c1boo6;
        }
        List<C1BNJ> listLJFF3 = c1boo3.LJFF();
        Intrinsics.checkNotNull(listLJFF3);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF3, 10)), 16));
        for (Object obj : listLJFF3) {
            String strLIZLLL3 = ((C1BNJ) obj).LIZLLL();
            Intrinsics.checkNotNull(strLIZLLL3);
            linkedHashMap.put(strLIZLLL3, obj);
        }
        LJII = linkedHashMap;
        return listLJFF2;
    }

    public final synchronized List<C2208231BNy> LJIILL() {
        Object next;
        C1BOD c1bodLJIILIIL;
        boolean z;
        List<C2208231BNy> list = LIZJ;
        if (list != null) {
            return list;
        }
        Iterator<T> it = LJ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1BNJ) next).LIZLLL(), "homepage_home")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1BNJ c1bnj = (C1BNJ) next;
        if (c1bnj != null && (c1bodLJIILIIL = c1bnj.LJIILIIL()) != null) {
            if (c1bodLJIILIIL.LJFF() == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            List<C2208231BNy> listLJFF = c1bodLJIILIIL.LJFF();
            Intrinsics.checkNotNull(listLJFF);
            for (C2208231BNy c2208231BNy : listLJFF) {
                String strLIZLLL = c2208231BNy.LIZLLL();
                boolean z2 = true;
                if (strLIZLLL != null && strLIZLLL.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    List<String> list2 = LJIIJ;
                    if (list2 == null || CollectionsKt___CollectionsKt.contains(list2, c2208231BNy.LIZLLL())) {
                        z2 = false;
                    }
                    if (!z2) {
                        C1BNJ c1bnjLIZ = C1BNL.LIZ(c2208231BNy);
                        if (LJIIL == null) {
                            LJIIL = new LinkedHashMap();
                        }
                        Map<String, C1BNJ> map = LJIIL;
                        Intrinsics.checkNotNull(map);
                        String strLIZLLL2 = c2208231BNy.LIZLLL();
                        Intrinsics.checkNotNull(strLIZLLL2);
                        map.put(strLIZLLL2, c1bnjLIZ);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            List<C2208231BNy> listLJFF2 = c1bodLJIILIIL.LJFF();
            Intrinsics.checkNotNull(listLJFF2);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLJFF2) {
                if (((C2208231BNy) obj).LIZ) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            LIZJ = arrayList;
            List<C2208231BNy> listLJFF3 = LIZ.LJFF();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF3, 10)), 16));
            for (Object obj2 : listLJFF3) {
                String strLIZLLL3 = ((C2208231BNy) obj2).LIZLLL();
                Intrinsics.checkNotNull(strLIZLLL3);
                linkedHashMap.put(strLIZLLL3, obj2);
            }
            LIZLLL = linkedHashMap;
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        LIZJ = arrayList3;
        LIZLLL = new LinkedHashMap();
        return arrayList3;
    }

    public final List<C1BOY> LJIILLIIL() {
        List<C1BOY> listLIZIZ;
        Object next;
        Object objCreateFailure;
        List<C1BOZ> listLIZJ;
        boolean z;
        C2208231BNy c2208231BNy;
        Object obj;
        List<C2208231BNy> listLIZ;
        boolean z2;
        ArrayList arrayList;
        C1BNV c1bnvLIZJ;
        List<C2208231BNy> listLIZ2;
        C1BNV c1bnvLIZJ2;
        boolean z3;
        C1BNK c1bnk;
        Object obj2;
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "0";
        }
        ArrayList arrayList2 = new ArrayList();
        if (LJII == null) {
            LJ();
        }
        if (LIZLLL == null) {
            LJFF();
        }
        C2208301BOf c2208301BOfLIZ = C2208331BOi.LIZ(curUserId);
        if (c2208301BOfLIZ == null || (listLIZIZ = c2208301BOfLIZ.LIZIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLIZIZ.iterator();
        int i = 0;
        while (true) {
            boolean z4 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2208251BOa c2208251BOa = (C2208251BOa) next2;
            String strLIZ = c2208251BOa.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3) {
                Map<String, C1BNJ> map = LJII;
                if (map != null) {
                    c1bnk = (C1BNK) ((LinkedHashMap) map).get(strLIZ);
                } else {
                    c1bnk = null;
                }
                if (c1bnk != null && c1bnk.LIZ) {
                    arrayList2.add(c2208251BOa);
                } else if (i == 1) {
                    List<String> list = LJIIJ;
                    if (list == null || !list.contains(strLIZ)) {
                        z4 = false;
                    }
                    if (z4) {
                        Map<String, C2208231BNy> map2 = LIZLLL;
                        if (map2 != null) {
                            obj2 = ((LinkedHashMap) map2).get(strLIZ);
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            arrayList2.add(c2208251BOa);
                        }
                    }
                }
            }
            i = i2;
        }
        Iterator<T> it2 = listLIZIZ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((C2208251BOa) next).LIZ(), "homepage_home")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1BOY c1boy = (C1BOY) next;
        ArrayList arrayList3 = new ArrayList();
        if (c1boy != null && (listLIZJ = c1boy.LIZJ()) != null) {
            for (C1BOZ c1boz : listLIZJ) {
                String strLIZ2 = c1boz.LIZ();
                if (strLIZ2 != null && strLIZ2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Map<String, C2208231BNy> map3 = LIZLLL;
                    if (map3 != null) {
                        c2208231BNy = (C2208231BNy) ((LinkedHashMap) map3).get(strLIZ2);
                    } else {
                        c2208231BNy = null;
                    }
                    if (c2208231BNy != null && c2208231BNy.LIZ) {
                        C1BNU c1bnuLJIILIIL = c2208231BNy.LJIILIIL();
                        if (c1bnuLJIILIIL != null && (c1bnvLIZJ2 = c1bnuLJIILIIL.LIZJ()) != null) {
                            listLIZ = c1bnvLIZJ2.LIZ();
                        } else {
                            listLIZ = null;
                        }
                        if (listLIZ != null && !listLIZ.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2) {
                            C1BNU c1bnuLJIILIIL2 = c2208231BNy.LJIILIIL();
                            if (c1bnuLJIILIIL2 != null && (c1bnvLIZJ = c1bnuLJIILIIL2.LIZJ()) != null && (listLIZ2 = c1bnvLIZJ.LIZ()) != null) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ2, 10));
                                for (C1BNK c1bnk2 : listLIZ2) {
                                    String strLIZLLL = c1bnk2.LIZLLL();
                                    if (strLIZLLL == null) {
                                        strLIZLLL = "";
                                    }
                                    arrayList.add(new C2208251BOa(strLIZLLL, Boolean.valueOf(c1bnk2.LIZ)));
                                }
                            } else {
                                arrayList = null;
                            }
                            c1boz.LIZJ(arrayList);
                            arrayList3.add(c1boz);
                        } else {
                            arrayList3.add(c1boz);
                        }
                    } else {
                        Map<String, C1BNJ> map4 = LJII;
                        if (map4 != null) {
                            obj = ((LinkedHashMap) map4).get(c1boz.LIZ());
                        } else {
                            obj = null;
                        }
                        if (obj != null) {
                            arrayList3.add(c1boz);
                        }
                    }
                }
            }
        }
        if (c1boy != null) {
            if (arrayList3.isEmpty()) {
                arrayList3 = null;
            }
            c1boy.LIZLLL(arrayList3);
        }
        try {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            objCreateFailure = GsonUtil.LIZIZ(arrayList2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.dat.hom27", "glocedbottab3", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C806920VeJ.LIZIZ.LIZLLL("HomeTabDataSourceServer", O.C("getLocalEditBottomTabs: ", curUserId, ", ", (String) objCreateFailure));
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    @Override // X.InterfaceC2208311BOg
    public final C2208231BNy LJIIJJI(String str) {
        C2208231BNy c2208231BNy;
        if (LIZLLL == null) {
            LJIILL();
        }
        Map<String, C2208231BNy> map = LIZLLL;
        if (map == null || (c2208231BNy = (C2208231BNy) ((LinkedHashMap) map).get(str)) == null) {
            Map<String, C2208231BNy> map2 = LJIIJJI;
            if (map2 != null) {
                return (C2208231BNy) ((LinkedHashMap) map2).get(str);
            }
            return null;
        }
        return c2208231BNy;
    }

    @Override // X.InterfaceC2208311BOg
    public final C1BNJ LJIIL(String str) {
        C1BNJ c1bnj;
        if (LJII == null) {
            LJIILJJIL();
        }
        Map<String, C1BNJ> map = LJII;
        if (map == null || (c1bnj = (C1BNJ) ((LinkedHashMap) map).get(str)) == null) {
            Map<String, C1BNJ> map2 = LJIIL;
            if (map2 != null) {
                return map2.get(str);
            }
            return null;
        }
        return c1bnj;
    }

    @Override // X.InterfaceC2208311BOg
    public final String LIZ(String parentTabId) {
        List<C1BNJ> listLJ;
        Object next;
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        C1BOO c1boo = null;
        if (Intrinsics.areEqual(parentTabId, "root")) {
            C1BOO c1boo2 = LIZIZ;
            if (c1boo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
                c1boo2 = null;
            }
            String strLIZIZ = c1boo2.LIZIZ();
            if (strLIZIZ == null) {
                C1BOO c1boo3 = LIZIZ;
                if (c1boo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
                } else {
                    c1boo = c1boo3;
                }
                return c1boo.LIZJ();
            }
            return strLIZIZ;
        }
        if (!Intrinsics.areEqual(parentTabId, "homepage_home") || (listLJ = LJ()) == null) {
            return null;
        }
        Iterator<T> it = listLJ.iterator();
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
        if (c1bnj == null) {
            return null;
        }
        String strLIZ = C1BOC.LIZ(c1bnj);
        if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
            return strLIZ;
        }
        return LJII("homepage_home", true);
    }

    public final synchronized void LJIJJ(List<String> list, List<C1BOY> list2) {
        LJIIIIZZ = list;
        LJIIIZ = list2;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetShowingBottomTabs: ");
        sb.append(list);
        c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
    }

    public final synchronized void LJIJJLI(List<String> list, List<C1BOZ> list2) {
        LJ = list;
        LJFF = list2;
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetShowingTopTabs: ");
        sb.append(list);
        c806920VeJ.LIZLLL("HomeTabDataSourceServer", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2208311BOg
    public final String LJII(String parentTabId, boolean z) {
        List<C1BNJ> listLJ;
        Object next;
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        C1BOO c1boo = null;
        if (Intrinsics.areEqual(parentTabId, "root")) {
            if (!z) {
                return "homepage_home";
            }
            C1BOO c1boo2 = LIZIZ;
            if (c1boo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeTabData");
            } else {
                c1boo = c1boo2;
            }
            return c1boo.LIZJ();
        }
        if (Intrinsics.areEqual(parentTabId, "homepage_home") && (listLJ = LJ()) != null) {
            Iterator<T> it = listLJ.iterator();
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
                return C1BOC.LIZIZ(c1bnj, z);
            }
        }
        return null;
    }
}
