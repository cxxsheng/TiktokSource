package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668700Q4r {
    public static boolean LIZJ(C668750Q4w c668750Q4w) {
        List<Integer> listLIZJ;
        if (c668750Q4w.LIZ()) {
            List<Integer> listLJFF = c668750Q4w.LJFF();
            if (listLJFF != null && listLJFF.contains(4)) {
                return true;
            }
            return false;
        }
        if (c668750Q4w.LJI() == 21 && (listLIZJ = c668750Q4w.LIZJ()) != null && listLIZJ.contains(7)) {
            return true;
        }
        return false;
    }

    public final C408340Fsz LJ(C668750Q4w request) {
        Map<Integer, List<Integer>> mapRe;
        int i;
        IInteractService iInteractService;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        Intrinsics.checkNotNullParameter(request, "request");
        int iLJI = request.LJI();
        int iLIZIZ = request.LIZIZ();
        if (request.LIZ() && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            mapRe = interfaceC314510CEkDynamicService.Re();
        } else {
            mapRe = null;
        }
        if (LIZJ(request)) {
            StringBuilder sb = request.LJ().LIZ;
            sb.append("\n");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("content: call modifyUILayoutForRequestIfNeed, modifyUILayout from ");
            sb2.append(request.LJI());
            sb2.append(" to ");
            iLJI = 999;
            sb2.append(999);
            sb2.append(" for 语音团战特殊适配");
            sb.append(StringBuilderCache.release(sb2));
        } else if (request.LJI() == 28) {
            StringBuilder sb3 = request.LJ().LIZ;
            sb3.append("\n");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("content: call modifyUILayoutForRequestIfNeed, modifyUILayout from ");
            sb4.append(request.LJI());
            sb4.append(" to ");
            iLJI = 1000;
            sb4.append(1000);
            sb4.append(" for 语音avatar特殊适配");
            sb3.append(StringBuilderCache.release(sb4));
        } else if (request.LJI() == 2) {
            if (request instanceof C668760Q4x) {
                i = ((C668760Q4x) request).LJIIJ;
                switch (i) {
                    case 0:
                    case 1:
                    case 2:
                        iLJI = 102;
                        break;
                    case 3:
                        iLJI = 103;
                        break;
                    case 4:
                        iLJI = 104;
                        break;
                    case 5:
                        iLJI = 105;
                        break;
                    case 6:
                        iLJI = 106;
                        break;
                    case 7:
                        iLJI = 107;
                        break;
                    case 8:
                        iLJI = 108;
                        break;
                }
                StringBuilder sb5 = request.LJ().LIZ;
                sb5.append("\n");
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("content: call modifyUILayoutForRequestIfNeed, modifyUILayout from ");
                sb6.append(request.LJI());
                sb6.append(" to ");
                sb6.append(iLJI);
                sb6.append(", windowCount = ");
                sb6.append(i);
                sb6.append(", for 动态宫格特殊适配");
                sb5.append(StringBuilderCache.release(sb6));
            } else {
                i = 9;
            }
            iLJI = 5;
            StringBuilder sb52 = request.LJ().LIZ;
            sb52.append("\n");
            StringBuilder sb62 = StringBuilderCache.get();
            sb62.append("content: call modifyUILayoutForRequestIfNeed, modifyUILayout from ");
            sb62.append(request.LJI());
            sb62.append(" to ");
            sb62.append(iLJI);
            sb62.append(", windowCount = ");
            sb62.append(i);
            sb62.append(", for 动态宫格特殊适配");
            sb52.append(StringBuilderCache.release(sb62));
        }
        return new C408340Fsz(iLJI, iLIZIZ, mapRe);
    }

    public final String LIZ(C668750Q4w request, C408340Fsz modifiedRequestParams) {
        int i;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        List<Integer> listLIZJ = request.LIZJ();
        int i2 = 7;
        if (listLIZJ == null || !listLIZJ.contains(7)) {
            i2 = 0;
        }
        if (request instanceof C668760Q4x) {
            i = ((C668760Q4x) request).LJIIJ;
        } else {
            i = 9;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(modifiedRequestParams.LIZ);
        sb.append('-');
        sb.append(i2);
        sb.append('-');
        sb.append(i);
        sb.append('-');
        sb.append(request.LIZIZ());
        sb.append('-');
        sb.append(request.LJIIIIZZ());
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ(C668750Q4w request, C408340Fsz modifiedRequestParams) {
        int i;
        String strJoinToString$default;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        List<Integer> listLIZJ = request.LIZJ();
        int i2 = 7;
        boolean z = true;
        if (listLIZJ == null || !listLIZJ.contains(7)) {
            i2 = 0;
        }
        if (request instanceof C668760Q4x) {
            i = ((C668760Q4x) request).LJIIJ;
        } else {
            i = 9;
        }
        int iLJI = request.LJI();
        int i3 = modifiedRequestParams.LIZ;
        if (i3 != 0) {
            iLJI = i3;
        }
        List<Integer> listLJFF = request.LJFF();
        Map<Integer, List<Integer>> map = modifiedRequestParams.LIZJ;
        if (map != null && !map.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Map<Integer, List<Integer>> map2 = modifiedRequestParams.LIZJ;
            if (map2 != null) {
                list = map2.get(Integer.valueOf(iLJI));
            } else {
                list = null;
            }
            if (listLJFF != null) {
                arrayList.addAll(listLJFF);
            }
            if (list != null) {
                arrayList.addAll(list);
            }
            listLJFF = CollectionsKt___CollectionsKt.sorted(arrayList);
        }
        String strRelease = "";
        if (listLJFF == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJFF, "_", null, null, 0, null, null, 62, null)) == null) {
            strJoinToString$default = "";
        }
        if (strJoinToString$default.length() <= 0) {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('-');
            sb.append(strJoinToString$default);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(modifiedRequestParams.LIZ);
        sb2.append('-');
        sb2.append(i2);
        sb2.append('-');
        sb2.append(i);
        sb2.append('-');
        sb2.append(request.LIZIZ());
        sb2.append('-');
        sb2.append(request.LJIIIIZZ());
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public final LayoutConfigModel LJFF(C668750Q4w request, C408340Fsz modifiedRequestParams, LayoutConfigModel originLayoutConfigModel, LayoutConfigModel offsetLayoutConfigModel) {
        C0Q5B c0q5b;
        C668780Q4z c668780Q4zLIZIZ;
        C668780Q4z c668780Q4zLIZIZ2;
        Object next;
        double dLIZLLL;
        int iLIZJ;
        int iLIZIZ;
        int iLIZLLL;
        int iLIZJ2;
        C0Q5B c0q5b2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(modifiedRequestParams, "modifiedRequestParams");
        Intrinsics.checkNotNullParameter(originLayoutConfigModel, "originLayoutConfigModel");
        Intrinsics.checkNotNullParameter(offsetLayoutConfigModel, "offsetLayoutConfigModel");
        Map<String, C0Q5B> mapLIZJ = offsetLayoutConfigModel.LIZJ();
        if (mapLIZJ != null) {
            c0q5b = mapLIZJ.get("android");
        } else {
            c0q5b = null;
        }
        Map<String, C0Q5B> mapLIZJ2 = originLayoutConfigModel.LIZJ();
        if (mapLIZJ2 != null && (c0q5b2 = mapLIZJ2.get("android")) != null) {
            c668780Q4zLIZIZ = c0q5b2.LIZIZ();
        } else {
            c668780Q4zLIZIZ = null;
        }
        if (c0q5b != null) {
            c668780Q4zLIZIZ2 = c0q5b.LIZIZ();
        } else {
            c668780Q4zLIZIZ2 = null;
        }
        if (c668780Q4zLIZIZ != null && c668780Q4zLIZIZ2 != null) {
            c668780Q4zLIZIZ.LJIIIIZZ(c668780Q4zLIZIZ.LJ() + c668780Q4zLIZIZ2.LJ());
            c668780Q4zLIZIZ.LJI(c668780Q4zLIZIZ.LIZJ() + c668780Q4zLIZIZ2.LIZJ());
            c668780Q4zLIZIZ.LJFF(c668780Q4zLIZIZ.LIZIZ() + c668780Q4zLIZIZ2.LIZIZ());
            c668780Q4zLIZIZ.LJII(c668780Q4zLIZIZ.LIZLLL() + c668780Q4zLIZIZ2.LIZLLL());
        }
        C0Q51 c0q51LJ = offsetLayoutConfigModel.LJ();
        C0Q51 c0q51LJ2 = originLayoutConfigModel.LJ();
        if (c0q51LJ2 != null) {
            int iLIZLLL2 = c0q51LJ2.LIZLLL();
            if (c0q51LJ != null) {
                iLIZLLL = c0q51LJ.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            c0q51LJ2.LJI(iLIZLLL2 + iLIZLLL);
            int iLIZJ3 = c0q51LJ2.LIZJ();
            if (c0q51LJ != null) {
                iLIZJ2 = c0q51LJ.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            c0q51LJ2.LJFF(iLIZJ3 + iLIZJ2);
        }
        C0Q50 c0q50LJFF = offsetLayoutConfigModel.LJFF();
        C0Q50 c0q50LJFF2 = originLayoutConfigModel.LJFF();
        if (c0q50LJFF2 != null) {
            double dLIZLLL2 = c0q50LJFF2.LIZLLL();
            double dLJ = 0.0d;
            if (c0q50LJFF != null) {
                dLIZLLL = c0q50LJFF.LIZLLL();
            } else {
                dLIZLLL = 0.0d;
            }
            c0q50LJFF2.LJII(dLIZLLL2 + dLIZLLL);
            double dLJ2 = c0q50LJFF2.LJ();
            if (c0q50LJFF != null) {
                dLJ = c0q50LJFF.LJ();
            }
            c0q50LJFF2.LJIIIIZZ(dLJ2 + dLJ);
            int iLIZJ4 = c0q50LJFF2.LIZJ();
            if (c0q50LJFF != null) {
                iLIZJ = c0q50LJFF.LIZJ();
            } else {
                iLIZJ = 0;
            }
            c0q50LJFF2.LJI(iLIZJ4 + iLIZJ);
            int iLIZIZ2 = c0q50LJFF2.LIZIZ();
            if (c0q50LJFF != null) {
                iLIZIZ = c0q50LJFF.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            c0q50LJFF2.LJFF(iLIZIZ2 + iLIZIZ);
        }
        List<C668730Q4u> listLJIIIIZZ = originLayoutConfigModel.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (C668730Q4u c668730Q4u : listLJIIIIZZ) {
                List<C668730Q4u> listLJIIIIZZ2 = offsetLayoutConfigModel.LJIIIIZZ();
                if (listLJIIIIZZ2 != null) {
                    Iterator<T> it = listLJIIIIZZ2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C668730Q4u) next).LIZJ() == c668730Q4u.LIZJ()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C668730Q4u c668730Q4u2 = (C668730Q4u) next;
                    if (c668730Q4u2 != null) {
                        c668730Q4u.LJIIJ(c668730Q4u.LJ() + c668730Q4u2.LJ());
                        c668730Q4u.LJIIJJI(c668730Q4u.LJFF() + c668730Q4u2.LJFF());
                        c668730Q4u.LJIIIZ(c668730Q4u.LIZLLL() + c668730Q4u2.LIZLLL());
                        c668730Q4u.LJII(c668730Q4u.LIZIZ() + c668730Q4u2.LIZIZ());
                    }
                }
            }
        }
        return originLayoutConfigModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:229:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0717  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel LIZLLL(X.C668750Q4w r19, X.C408340Fsz r20, com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel r21, com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel r22) {
        /*
            Method dump skipped, instructions count: 1890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668700Q4r.LIZLLL(X.0Q4w, X.0Fsz, com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel, com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel):com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel");
    }
}
