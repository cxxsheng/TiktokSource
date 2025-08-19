package X;

import android.view.View;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PV9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PV9 {
    public static final C0PV9 LIZ = new C0PV9();
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final long LIZLLL;
    public static final Integer LJ;
    public static final String LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final HashSet<String> LJIIIIZZ;
    public static final HashSet<String> LJIIIZ;
    public static boolean LJIIJ;

    public static boolean LIZ() {
        if (LJIIIIZZ() && LJIIJ) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIIZZ() {
        if (!LJI && !LJII) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    static {
        /*
            X.0PV9 r0 = new X.0PV9
            r0.<init>()
            X.C0PV9.LIZ = r0
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean> r0 = com.bytedance.android.live.core.setting.LiveInfraSettingKeys.LIVE_KTV_FAKE_XIGUA_COPYRIGHT
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            java.lang.String r4 = "KTVCopyrightUtils"
            X.C0PV9.LIZIZ = r4
            java.lang.String r0 = "UNLIMITED"
            X.C0PV9.LIZJ = r0
            r0 = 1128(0x468, double:5.573E-321)
            X.C0PV9.LIZLLL = r0
            boolean r0 = r2.booleanValue()
            if (r0 == 0) goto Lb4
            r0 = 247160(0x3c578, float:3.46345E-40)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L28:
            X.C0PV9.LJ = r0
            java.lang.String r5 = X.C633800Oml.LIZIZ
            X.C0PV9.LJFF = r5
            boolean r0 = r2.booleanValue()
            r2 = 1
            if (r0 != 0) goto L4c
            com.bytedance.android.live.core.setting.SettingKey<java.lang.Integer> r0 = com.bytedance.android.live.core.setting.LiveInfraSettingKeys.LIVE_KTV_CHECK_COPYRIGHT_OPTION
            java.lang.Object r1 = r0.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            r3 = 0
            if (r1 == 0) goto Lb0
            int r0 = r1.intValue()
            if (r0 == 0) goto L4d
            int r0 = r1.intValue()
            if (r0 != r2) goto Lb0
        L4c:
            r3 = 1
        L4d:
            X.C0PV9.LJI = r3
            java.lang.Boolean r0 = X.C633800Oml.LIZ
            boolean r0 = r0.booleanValue()
            r2 = r0 ^ 1
            X.C0PV9.LJII = r2
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            X.C0PV9.LJIIIIZZ = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            X.C0PV9.LJIIIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init: needCheckAppCopyright: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", needCheckRegionCopyright: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", region: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = X.C269880Ab9.LIZIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = " :"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", invoke class :"
            r1.append(r0)
            java.lang.Class<X.0PV9> r0 = X.C0PV9.class
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            return
        Lb0:
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            goto L4d
        Lb4:
            java.lang.Class<com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext> r0 = com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext r0 = (com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext) r0
            if (r0 == 0) goto Lc8
            int r0 = r0.appId()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L28
        Lc8:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PV9.<clinit>():void");
    }

    public static void LJII(View view) {
        if (LJIIIIZZ() && view != null) {
            view.setVisibility(8);
        }
    }

    public static boolean LIZJ(C0PV8 c0pv8) {
        if (c0pv8 == null) {
            return !LJIIIIZZ();
        }
        return LJFF(String.valueOf(c0pv8.LJIIIZ()), c0pv8.LJ(), c0pv8.LJFF());
    }

    public static boolean LJIIIZ(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        if (LJIIJ || C269950AbG.LJ(ktvContext) != 0) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Long l) {
        boolean zLIZIZ;
        if (!LJIIIIZZ()) {
            return true;
        }
        if (l == null || l.longValue() == 0) {
            return false;
        }
        if (LJI) {
            zLIZIZ = LIZIZ(l.toString(), null);
        } else {
            zLIZIZ = true;
        }
        if (LJII) {
            if (zLIZIZ && LJI(l.toString(), null)) {
                return true;
            }
            return false;
        }
        return zLIZIZ;
    }

    public static void LJIIJ(AbstractC650230PVq model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (LJIIIIZZ() && (model instanceof C0PV8)) {
            C0PV8 c0pv8 = (C0PV8) model;
            if (!LIZJ(c0pv8)) {
                c0pv8.LJJJ();
                c0pv8.LJJIZ();
                c0pv8.LJJJI();
            }
        }
    }

    public static boolean LIZLLL(KtvMusic ktvMusic) {
        ArrayList arrayList;
        C2470609fR c2470609fR;
        if (ktvMusic == null) {
            return !LJIIIIZZ();
        }
        String strValueOf = String.valueOf(ktvMusic.LJIILIIL());
        List<Long> listLJFF = ktvMusic.LJFF();
        List<String> list = null;
        if (listLJFF != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator<T> it = listLJFF.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) ((Number) it.next()).longValue()));
            }
        } else {
            arrayList = null;
        }
        Map<Long, C2470609fR> mapLJIIIIZZ = ktvMusic.LJIIIIZZ();
        if (mapLJIIIIZZ != null && (c2470609fR = mapLJIIIIZZ.get(Long.valueOf(LIZLLL))) != null) {
            list = c2470609fR.b;
        }
        return LJFF(strValueOf, arrayList, list);
    }

    public static boolean LIZIZ(String str, List list) {
        if (list != null && !list.isEmpty()) {
            if (!CollectionsKt___CollectionsKt.contains(list, LJ)) {
                return false;
            }
            LJIIIIZZ.add(str);
            return true;
        }
        return LJIIIIZZ.contains(str);
    }

    public static boolean LJI(String str, List list) {
        if (list != null && !list.isEmpty()) {
            if (!list.contains(LIZJ) && !list.contains(LJFF)) {
                return false;
            }
            LJIIIZ.add(str);
            return true;
        }
        return LJIIIZ.contains(str);
    }

    public static boolean LJFF(String str, List list, List list2) {
        boolean zLIZIZ;
        if (!LJIIIIZZ()) {
            return true;
        }
        if (LJI) {
            zLIZIZ = LIZIZ(str, list);
        } else {
            zLIZIZ = true;
        }
        if (LJII) {
            if (zLIZIZ && LJI(str, list2)) {
                return true;
            }
            return false;
        }
        return zLIZIZ;
    }
}
