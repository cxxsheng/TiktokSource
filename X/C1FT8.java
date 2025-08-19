package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.publish.AwemePermissionManager;
import com.ss.android.ugc.aweme.privacy.publish.AwemePermissionMonitor;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FT8, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FT8 {
    public static final C1FT7 LIZ = new C1FT7(null);
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public static String LJFF(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        String strLJ = LIZ.LJ(creationId);
        if (strLJ == null) {
            return "";
        }
        return strLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.C502010Jfg r5) {
        /*
            java.lang.String r0 = "trackInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r4 = r5.LIZIZ
            X.1FT7 r3 = X.C1FT8.LIZ
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r0 = r3.LIZLLL(r4)
            if (r0 == 0) goto L26
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r0 != 0) goto L28
        L26:
            java.lang.String r0 = ""
        L28:
            r2.append(r0)
            java.lang.String r0 = r5.LIZIZ()
            r2.append(r0)
            java.lang.String r1 = r2.toString()
            java.lang.String r0 = "creationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "newRoute"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r3.LIZLLL
            r0.put(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FT8.LJIIJ(X.0Jfg):void");
    }

    public static boolean LJIIIZ(C1FT9 c1ft9, C1FT9 c1ft92) {
        C1FT9 c1ft93 = c1ft9;
        if (c1ft93 == null) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
            c1ft93 = new C1FT9(null, null, null, null, null, null, 63);
        }
        if (Intrinsics.areEqual(c1ft93.LIZIZ, c1ft92.LIZIZ) && LJI(c1ft93.LJ, c1ft92.LJ)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(java.util.List r3, java.util.List r4) {
        /*
            r2 = 0
            if (r3 == 0) goto L43
            int r0 = r3.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb:
            if (r4 == 0) goto L41
            int r0 = r4.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L15:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 1
            if (r0 == 0) goto L2e
            if (r3 == 0) goto L3f
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r3)
        L22:
            if (r4 == 0) goto L28
            java.util.Set r2 = kotlin.collections.CollectionsKt.toSet(r4)
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L3e
        L2e:
            if (r3 == 0) goto L36
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L45
        L36:
            if (r4 == 0) goto L3e
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L45
        L3e:
            return r1
        L3f:
            r0 = r2
            goto L22
        L41:
            r0 = r2
            goto L15
        L43:
            r1 = r2
            goto Lb
        L45:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FT8.LJI(java.util.List, java.util.List):boolean");
    }

    public static boolean LJII(C1FT9 c1ft9, C1FT9 c1ft92) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C1FT9 c1ft93 = c1ft9;
        if (c1ft93 == null) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
            c1ft93 = new C1FT9(null, null, null, null, null, null, 63);
        }
        if (Intrinsics.areEqual(c1ft93.LIZ, c1ft92.LIZ)) {
            List<User> list = c1ft93.LIZJ;
            ArrayList arrayList4 = null;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((User) it.next()).getUid());
                }
            } else {
                arrayList = null;
            }
            List<User> list2 = c1ft92.LIZJ;
            if (list2 != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((User) it2.next()).getUid());
                }
            } else {
                arrayList2 = null;
            }
            if (LJI(arrayList, arrayList2)) {
                List<User> list3 = c1ft93.LIZLLL;
                if (list3 != null) {
                    arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator<T> it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((User) it3.next()).getUid());
                    }
                } else {
                    arrayList3 = null;
                }
                List<User> list4 = c1ft92.LIZLLL;
                if (list4 != null) {
                    arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                    Iterator<T> it4 = list4.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(((User) it4.next()).getUid());
                    }
                }
                if (LJI(arrayList3, arrayList4) && LJI(c1ft93.LJFF, c1ft92.LJFF)) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public static List LIZLLL(C1FT9 c1ft9, C1FT9 after) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        C1FT9 c1ft92 = c1ft9;
        Intrinsics.checkNotNullParameter(after, "after");
        if (c1ft92 == null) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = AwemePermissionManager.LIZ;
            c1ft92 = new C1FT9(null, null, null, null, null, null, 63);
        }
        ArrayList arrayList8 = new ArrayList();
        if (!Intrinsics.areEqual(c1ft92.LIZ, after.LIZ)) {
            arrayList8.add(new C20463514vW("PERMISSION", c1ft92.LIZ, after.LIZ));
        }
        List<User> list = c1ft92.LIZJ;
        ArrayList arrayList9 = null;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((User) it.next()).getUid());
            }
        } else {
            arrayList = null;
        }
        List<User> list2 = after.LIZJ;
        if (list2 != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((User) it2.next()).getUid());
            }
        } else {
            arrayList2 = null;
        }
        if (!LJI(arrayList, arrayList2)) {
            List<User> list3 = c1ft92.LIZJ;
            if (list3 != null) {
                arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(((User) it3.next()).getUid());
                }
            } else {
                arrayList6 = null;
            }
            List<User> list4 = after.LIZJ;
            if (list4 != null) {
                arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it4 = list4.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(((User) it4.next()).getUid());
                }
            } else {
                arrayList7 = null;
            }
            arrayList8.add(new C20463514vW("EXCLUDE_USER_LIST", arrayList6, arrayList7));
        }
        List<User> list5 = c1ft92.LIZLLL;
        if (list5 != null) {
            arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
            Iterator<T> it5 = list5.iterator();
            while (it5.hasNext()) {
                arrayList3.add(((User) it5.next()).getUid());
            }
        } else {
            arrayList3 = null;
        }
        List<User> list6 = after.LIZLLL;
        if (list6 != null) {
            arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
            Iterator<T> it6 = list6.iterator();
            while (it6.hasNext()) {
                arrayList4.add(((User) it6.next()).getUid());
            }
        } else {
            arrayList4 = null;
        }
        if (!LJI(arrayList3, arrayList4)) {
            List<User> list7 = c1ft92.LIZLLL;
            if (list7 != null) {
                arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
                Iterator<T> it7 = list7.iterator();
                while (it7.hasNext()) {
                    arrayList5.add(((User) it7.next()).getUid());
                }
            } else {
                arrayList5 = null;
            }
            List<User> list8 = after.LIZLLL;
            if (list8 != null) {
                arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                Iterator<T> it8 = list8.iterator();
                while (it8.hasNext()) {
                    arrayList9.add(((User) it8.next()).getUid());
                }
            }
            arrayList8.add(new C20463514vW("PART_SEE_USER_LIST", arrayList5, arrayList9));
        }
        if (!Intrinsics.areEqual(c1ft92.LIZIZ, after.LIZIZ)) {
            arrayList8.add(new C20463514vW("STORY_PERMISSION", c1ft92.LIZIZ, after.LIZIZ));
        }
        if (!LJI(c1ft92.LJ, after.LJ)) {
            arrayList8.add(new C20463514vW("STORY_EXCLUDE_UID_LIST", c1ft92.LJ, after.LJ));
        }
        if (!LJI(c1ft92.LJFF, after.LJFF)) {
            arrayList8.add(new C20463514vW("DONT_SHARE_UID_LIST", c1ft92.LJFF, after.LJFF));
        }
        return arrayList8;
    }

    public static void LIZIZ(String creationId, C1FT9 model, boolean z) {
        boolean zLJII;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(model, "model");
        C1FT9 c1ft9LIZIZ = LIZ.LIZIZ(creationId);
        if (z) {
            zLJII = LJIIIZ(c1ft9LIZIZ, model);
        } else {
            zLJII = LJII(c1ft9LIZIZ, model);
        }
        if (zLJII) {
            String str = LIZIZ.format(Long.valueOf(System.currentTimeMillis()));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            AwemePermissionMonitor.LJI(creationId, str, "To publish model diff from internal");
        }
    }

    public static String LJ(C502010Jfg trackInfo, C1FT9 data, boolean z) {
        Object objRelease;
        String string;
        Intrinsics.checkNotNullParameter(trackInfo, "trackInfo");
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('$');
            sb.append(data.LIZIZ);
            objRelease = StringBuilderCache.release(sb);
        } else {
            objRelease = data.LIZ;
        }
        String str = "";
        if (objRelease == null || (string = objRelease.toString()) == null) {
            string = "";
        }
        StringBuilder sb2 = new StringBuilder();
        String strLJ = LIZ.LJ(trackInfo.LIZIZ);
        if (strLJ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strLJ);
            sb3.append(':');
            String strRelease = StringBuilderCache.release(sb3);
            if (strRelease != null) {
                str = strRelease;
            }
        }
        sb2.append(str);
        sb2.append(trackInfo.LIZIZ());
        sb2.append('@');
        sb2.append(string);
        return sb2.toString();
    }

    public static void LIZJ(String creationId, C1FT9 data, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            if (PrivacyPermissionService.LIZIZ.LJIJJ(data.LIZIZ)) {
                List<String> list = data.LJ;
                if (list == null || list.isEmpty()) {
                    String str = LIZIZ.format(Long.valueOf(System.currentTimeMillis()));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Quick story model ");
                    sb.append(data.LIZIZ);
                    sb.append(" no story exclude user");
                    AwemePermissionMonitor.LJI(creationId, str, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            return;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJIJJ(data.LIZ)) {
            List<User> list2 = data.LIZJ;
            if (list2 == null || list2.isEmpty()) {
                String str2 = LIZIZ.format(Long.valueOf(System.currentTimeMillis()));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Publish model ");
                sb2.append(data.LIZ);
                sb2.append(" no exclude user");
                AwemePermissionMonitor.LJI(creationId, str2, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (!privacyPermissionService.LJIILLIIL(data.LIZ)) {
            return;
        }
        List<User> list3 = data.LIZLLL;
        if (list3 != null && !list3.isEmpty()) {
            return;
        }
        String str3 = LIZIZ.format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Publish model ");
        sb3.append(data.LIZ);
        sb3.append(" no part see user");
        AwemePermissionMonitor.LJI(creationId, str3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(X.C502010Jfg r10, X.C1FT9 r11, boolean r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 681
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FT8.LJIIIIZZ(X.0Jfg, X.1FT9, boolean, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:226:0x01cc, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:155:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ac A[PHI: r13
      0x04ac: PHI (r13v7 boolean) = (r13v6 boolean), (r13v6 boolean), (r13v11 boolean), (r13v11 boolean) binds: [B:171:0x04a0, B:173:0x04a8, B:12:0x0047, B:14:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C388901Wi LIZ(X.C502010Jfg r30, X.C1FT9 r31, X.C1FT9 r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FT8.LIZ(X.0Jfg, X.1FT9, X.1FT9, boolean):X.01Wi");
    }
}
