package com.bytedance.android.ec.hybrid.card.impl;

import X.C0N19;
import X.C0NB7;
import X.C592370N5c;
import X.C593800NAp;
import X.C593830NAs;
import X.C593900NAz;
import X.C593910NBa;
import android.net.Uri;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxCardDefaultLoad implements C0N19 {
    public static final ECLynxCardDefaultLoad LIZ = new ECLynxCardDefaultLoad();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(46));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ECLynxCardDefaultLoad$lynxKitService$2) new Function0<ILynxKitService>() { // from class: com.bytedance.android.ec.hybrid.card.impl.ECLynxCardDefaultLoad$lynxKitService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ILynxKitService invoke() {
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null) {
                return iHybridHostServiceObtainECHostService.geIlynxKitService();
            }
            return null;
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(47));

    public final ILynxKitService LIZJ() {
        return (ILynxKitService) LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession LIZIZ(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r6, X.C593800NAp r7) {
        /*
            r5 = this;
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService r0 = r0.abService()
            r4 = 1
            if (r0 == 0) goto L6c
            int r0 = r0.LJIILIIL()
            if (r0 != r4) goto L6c
            r0 = 1
        L10:
            r3 = 0
            if (r0 == 0) goto L6e
            boolean r0 = r6.LJJI
            if (r0 == 0) goto L6e
            com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession r2 = new com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession
            r2.<init>()
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r0 = r7.LJIIL
            if (r0 == 0) goto L52
            java.lang.String r1 = r0.LJIJI
            if (r1 == 0) goto L52
            int r0 = r1.length()
            if (r0 > 0) goto L2b
            r4 = 0
        L2b:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L52
        L35:
            r2.LIZ = r1
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r1 = r7.LJIIL
            if (r1 == 0) goto L50
            java.lang.String r0 = r1.LIZLLL
        L3d:
            r2.LIZJ = r0
            if (r1 == 0) goto L43
            java.lang.Integer r3 = r1.LJIIZILJ
        L43:
            r2.LIZLLL = r3
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZIZ = r0
            return r2
        L50:
            r0 = r3
            goto L3d
        L52:
            com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam r0 = r7.LJIIL
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.LIZLLL
            if (r0 != 0) goto L5c
        L5a:
            java.lang.String r0 = ""
        L5c:
            android.net.Uri r1 = android.net.Uri.parse(r0)
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "scene_tag"
            java.lang.String r1 = com.bytedance.android.ec.hybrid.card.util.UriUtilKt.safeGetQuery(r1, r0)
            goto L35
        L6c:
            r0 = 0
            goto L10
        L6e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.card.impl.ECLynxCardDefaultLoad.LIZIZ(com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam, X.0NAp):com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession");
    }

    public final ILynxKitInitParam LIZ(Uri uri, ECLynxLoadParam eCLynxLoadParam, C593800NAp c593800NAp) {
        Map linkedHashMap;
        Map<String, Object> map = eCLynxLoadParam.LJIIL;
        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        C592370N5c c592370N5c = eCLynxLoadParam.LJIJJLI;
        if (c592370N5c != null && c592370N5c.LIZIZ && eCLynxLoadParam.LJFF != null) {
            linkedHashMap.put("sharedLynxGroupID", eCLynxLoadParam.LJIJ);
        }
        Integer num = eCLynxLoadParam.LJIILLIIL;
        String str = eCLynxLoadParam.LJII;
        List<String> list = eCLynxLoadParam.LJIIIIZZ;
        Map<String, Object> map2 = eCLynxLoadParam.LJIIIZ;
        Map<String, Object> map3 = eCLynxLoadParam.LJIILIIL;
        String str2 = eCLynxLoadParam.LIZLLL;
        C593900NAz c593900NAz = c593800NAp.LJI;
        C593910NBa c593910NBa = c593800NAp.LJFF;
        List<Object> list2 = eCLynxLoadParam.LJJIFFI;
        ECLynxCardPerfSession eCLynxCardPerfSession = c593800NAp.LJII;
        String str3 = eCLynxLoadParam.LJFF;
        Integer num2 = eCLynxLoadParam.LJIIZILJ;
        boolean z = eCLynxLoadParam.LJJIII;
        UIUtils uIUtils = UIUtils.INSTANCE;
        C593830NAs c593830NAs = new C593830NAs(null, num, str, list, map2, map3, linkedHashMap, str2, uri, c593900NAz, c593910NBa, list2, false, eCLynxCardPerfSession, str3, num2, z, false, uIUtils.getScreenWidth(eCLynxLoadParam.LIZIZ), uIUtils.getScreenHeight(eCLynxLoadParam.LIZIZ), 16384);
        C0NB7 c0nb7 = (C0NB7) LIZIZ.getValue();
        ILynxKitService iLynxKitServiceLIZJ = LIZJ();
        Intrinsics.checkNotNull(iLynxKitServiceLIZJ);
        return c0nb7.LIZ(c593830NAs, iLynxKitServiceLIZJ);
    }
}
