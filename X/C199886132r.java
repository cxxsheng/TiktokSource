package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartContentEvaluateConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199886132r extends C19968312xq {
    public static final /* synthetic */ int o = 0;
    public SmartContentEvaluateConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4046m;
    public SmartOutputData n;

    public C199886132r() {
        super("smart_content_evaluate");
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        if (this.i) {
            return null;
        }
        return this.n;
    }

    public final SmartInputData LJIJJ() {
        SmartServiceConfig batchCommonFeaturesServiceConfig;
        SmartContentEvaluateConfig smartContentEvaluateConfig = this.l;
        if (smartContentEvaluateConfig == null || (batchCommonFeaturesServiceConfig = smartContentEvaluateConfig.getBatchCommonFeaturesServiceConfig()) == null) {
            return null;
        }
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        MLDataCenterService.Companion.getClass();
        C19940212tJ.LIZ.fillFeatures(batchCommonFeaturesServiceConfig, smartInputData);
        return smartInputData;
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!AnonymousClass1339.LIZIZ) {
            AnonymousClass1339.LIZ = (SmartContentEvaluateConfig) ABManager.getInstance().getValueSafely(true, "smart_content_evaluate", 31744, SmartContentEvaluateConfig.class, null);
            AnonymousClass1339.LIZIZ = true;
        }
        SmartContentEvaluateConfig smartContentEvaluateConfig = AnonymousClass1339.LIZ;
        if (smartContentEvaluateConfig == null) {
            return null;
        }
        this.l = smartContentEvaluateConfig;
        this.f4046m = smartContentEvaluateConfig.runDelay;
        return smartContentEvaluateConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199886132r.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    @Override // X.C19968312xq, X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String aid;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        Aweme awemeLJ = C19948912ui.LJ();
        JSONObject jSONObjectLJIIL = null;
        if (awemeLJ != null) {
            aid = awemeLJ.getAid();
        } else {
            aid = null;
        }
        if (monitorData.LIZ.getRealConfig() == null) {
            return true;
        }
        SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19948912ui.LIZ(String.valueOf(aid)), null);
        try {
            JSONObject jSONObject = monitorData.LJFF;
            SmartOutputData smartOutputData = this.n;
            if (smartOutputData != null) {
                jSONObjectLJIIL = C199875132g.LJIIL(smartOutputData, null, null);
            }
            jSONObject.putOpt("last_result", jSONObjectLJIIL);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.con70.sma53", "obttruorig", "org/json/JSONException", ProfileManager.VERSION);
        }
        C19956312vu.LIZIZ(monitorData, realExtData, smartInputDataLJFF);
        return false;
    }

    public final List LJIJJLI(int i, int i2, List list) {
        int i3;
        if (i % i2 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        int i4 = (i / i2) + i3;
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = i5 * i2;
            List listSubList = list.subList(i6, Math.min(i6 + i2, i));
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            smartInputData.LJII = listSubList;
            arrayList.add(smartInputData);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r17, final com.ss.ugc.clientai.core.api.SmartInputData r19, final com.ss.ugc.clientai.core.api.SmartService.Callback r20) {
        /*
            r16 = this;
            r4 = 0
            r8 = r20
            r15 = r19
            if (r15 == 0) goto Lbf
            r9 = r16
            boolean r0 = r9.LJIJ(r15)
            if (r0 != 0) goto Lbf
            boolean r0 = X.C20011013Bh.LIZ
            r6 = 0
            if (r0 == 0) goto Lb5
            long r13 = java.lang.System.currentTimeMillis()
        L19:
            com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartContentEvaluateConfig r0 = r9.l
            if (r0 == 0) goto Lb2
            int r12 = r0.getResultNum()
        L21:
            com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartContentEvaluateConfig r0 = r9.l
            java.lang.String r5 = ""
            if (r0 == 0) goto L2d
            java.lang.String r1 = r0.getParamsName()
            if (r1 != 0) goto L2e
        L2d:
            r1 = r5
        L2e:
            if (r12 == 0) goto Lb9
            boolean r0 = android.text.TextUtils.equals(r1, r5)
            if (r0 != 0) goto Lb9
            java.util.Map<java.lang.String, java.lang.Object> r0 = r15.LJ
            if (r0 == 0) goto Lb0
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r3 = r0.get(r1)
        L40:
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto Lad
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto Lae
            int r2 = r3.size()
        L4c:
            com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartContentEvaluateConfig r0 = r9.l
            if (r0 == 0) goto L56
            java.lang.String r10 = r0.getGroupName()
            if (r10 != 0) goto L57
        L56:
            r10 = r5
        L57:
            com.ss.android.ugc.aweme.ml.impl.content_evaluate.SmartContentEvaluateConfig r0 = r9.l
            if (r0 == 0) goto Lab
            java.util.List r11 = r0.getGroupNameList()
        L5f:
            if (r2 == 0) goto La5
            if (r3 == 0) goto La5
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L93
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L93
        L70:
            boolean r0 = android.text.TextUtils.equals(r10, r5)
            if (r0 != 0) goto La5
            java.util.List r5 = r9.LJIJJLI(r2, r12, r3)
            long r3 = r9.f4046m
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 > 0) goto L82
            r3 = r17
        L82:
            com.ss.ugc.clientai.core.api.SmartInputData r6 = r9.LJIJJ()
            com.ss.ugc.clientai.core.api.SmartService r2 = r9.g
            if (r2 == 0) goto L92
            X.132u r7 = new X.132u
            r7.<init>()
            r2.LJIIL(r3, r5, r6, r7)
        L92:
            return
        L93:
            java.util.Iterator r1 = r3.iterator()
        L97:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 != 0) goto L97
        La5:
            if (r8 == 0) goto Laa
            r8.onSmartResult(r4)
        Laa:
            return
        Lab:
            r11 = r4
            goto L5f
        Lad:
            r3 = r4
        Lae:
            r2 = 0
            goto L4c
        Lb0:
            r3 = r4
            goto L40
        Lb2:
            r12 = 0
            goto L21
        Lb5:
            r13 = 0
            goto L19
        Lb9:
            if (r8 == 0) goto Lbe
            r8.onSmartResult(r4)
        Lbe:
            return
        Lbf:
            if (r8 == 0) goto Lc4
            r8.onSmartResult(r4)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199886132r.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }

    public static SmartOutputData LJIL(int i, String str, List list, List list2) {
        boolean z;
        ArrayList<SmartOutputData> arrayListLJ;
        ArrayList<SmartOutputData> arrayListLJ2;
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Iterator it2 = list.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    int i3 = i2 + 1;
                    SmartOutputData smartOutputData2 = ((AnonymousClass1331) it2.next()).LIZIZ;
                    if (smartOutputData2 != null && (arrayListLJ2 = smartOutputData2.LJ(str2)) != null) {
                        smartOutputData.LJ = 0;
                        int i4 = i2 * i;
                        Iterator<SmartOutputData> it3 = arrayListLJ2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            SmartOutputData next = it3.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append('_');
                            sb.append(i4);
                            mapLIZJ.put(StringBuilderCache.release(sb), next);
                            i4++;
                        }
                    }
                    i2 = i3;
                }
            }
        } else {
            if (TextUtils.equals(str, "")) {
                return null;
            }
            Iterator it4 = list.iterator();
            int i5 = 0;
            while (it4.hasNext()) {
                int i6 = i5 + 1;
                SmartOutputData smartOutputData3 = ((AnonymousClass1331) it4.next()).LIZIZ;
                if (smartOutputData3 != null && (arrayListLJ = smartOutputData3.LJ(str)) != null) {
                    smartOutputData.LJ = 0;
                    int i7 = i5 * i;
                    Iterator<SmartOutputData> it5 = arrayListLJ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        SmartOutputData next2 = it5.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        Map<String, Object> mapLIZJ2 = smartOutputData.LIZJ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append('_');
                        sb2.append(i7);
                        mapLIZJ2.put(StringBuilderCache.release(sb2), next2);
                        i7++;
                    }
                }
                i5 = i6;
            }
        }
        return smartOutputData;
    }
}
