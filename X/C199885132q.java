package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig;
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

/* renamed from: X.132q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199885132q extends C19968312xq {
    public static final /* synthetic */ int o = 0;
    public SmartMultiTaskConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4045m;
    public SmartOutputData n;

    public C199885132q() {
        super("smart_multi_task_joint");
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
        SmartMultiTaskConfig smartMultiTaskConfig = this.l;
        if (smartMultiTaskConfig == null || (batchCommonFeaturesServiceConfig = smartMultiTaskConfig.getBatchCommonFeaturesServiceConfig()) == null) {
            return null;
        }
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        MLDataCenterService.Companion.getClass();
        C19940212tJ.LIZ.fillFeatures(batchCommonFeaturesServiceConfig, smartInputData);
        return smartInputData;
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!AnonymousClass1337.LIZIZ) {
            AnonymousClass1337.LIZ = (SmartMultiTaskConfig) ABManager.getInstance().getValueSafely(true, "smart_multi_task_joint", 31744, SmartMultiTaskConfig.class, null);
            AnonymousClass1337.LIZIZ = true;
        }
        SmartMultiTaskConfig smartMultiTaskConfig = AnonymousClass1337.LIZ;
        if (smartMultiTaskConfig == null) {
            return null;
        }
        this.l = smartMultiTaskConfig;
        this.f4045m = smartMultiTaskConfig.runDelay;
        return smartMultiTaskConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d4  */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r11) {
        /*
            r10 = this;
            r3 = 0
            if (r11 == 0) goto Leb
            boolean r0 = r10.LJIJ(r11)
            if (r0 != 0) goto Leb
            boolean r0 = X.C20011013Bh.LIZ
            if (r0 == 0) goto Le7
            long r8 = java.lang.System.currentTimeMillis()
        L11:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r10.l
            if (r0 == 0) goto Le4
            int r5 = r0.getResultNum()
        L19:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r10.l
            java.lang.String r7 = ""
            if (r0 == 0) goto L25
            java.lang.String r1 = r0.getParamsName()
            if (r1 != 0) goto L26
        L25:
            r1 = r7
        L26:
            if (r5 == 0) goto Leb
            boolean r0 = android.text.TextUtils.equals(r1, r7)
            if (r0 != 0) goto Leb
            java.util.Map<java.lang.String, java.lang.Object> r0 = r11.LJ
            if (r0 == 0) goto Le1
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r6 = r0.get(r1)
        L38:
            boolean r0 = r6 instanceof java.util.List
            if (r0 == 0) goto Ldd
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto Lde
            int r2 = r6.size()
        L44:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r10.l
            if (r0 == 0) goto L4e
            java.lang.String r4 = r0.getGroupName()
            if (r4 != 0) goto L4f
        L4e:
            r4 = r7
        L4f:
            if (r2 == 0) goto Leb
            if (r6 == 0) goto Leb
            boolean r0 = r6 instanceof java.util.Collection
            if (r0 == 0) goto Lca
            r0 = r6
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lca
        L60:
            boolean r0 = android.text.TextUtils.equals(r4, r7)
            if (r0 != 0) goto Leb
            java.util.List r2 = r10.LJIJJLI(r2, r5, r6)
            com.ss.ugc.clientai.core.api.SmartInputData r1 = r10.LJIJJ()
            com.ss.ugc.clientai.core.api.SmartService r0 = r10.g
            if (r0 == 0) goto Leb
            java.util.List r0 = r0.LJIILIIL(r2, r1)
            if (r0 == 0) goto Leb
            com.ss.ugc.clientai.core.api.SmartOutputData r4 = LJIL(r5, r4, r0)
            r10.n = r4
            X.131T r0 = r10.h
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r10.l
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig r0 = r0.getRealConfig()
            if (r0 == 0) goto L95
            X.131T r1 = r10.h
            if (r1 == 0) goto L95
            r0 = 200(0xc8, float:2.8E-43)
            r1.LJ(r0, r3)
        L95:
            boolean r0 = X.C20011013Bh.LIZ
            if (r0 == 0) goto Lc1
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 - r8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "runSync end cost:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " result:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " extInputs:"
            r1.append(r0)
            java.lang.String r0 = X.C199875132g.LJIIJ(r11)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        Lc1:
            X.1332 r0 = new X.1332
            r0.<init>()
            X.C20011913Bq.LIZ(r0)
            return r4
        Lca:
            java.util.Iterator r1 = r6.iterator()
        Lce:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 != 0) goto Lce
            return r3
        Ldd:
            r6 = r3
        Lde:
            r2 = 0
            goto L44
        Le1:
            r6 = r3
            goto L38
        Le4:
            r5 = 0
            goto L19
        Le7:
            r8 = 0
            goto L11
        Leb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199885132q.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.mtc.sma59", "obttruorig", "org/json/JSONException", ProfileManager.VERSION);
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

    public static SmartOutputData LJIL(int i, String str, List list) {
        ArrayList<SmartOutputData> arrayListLJ;
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        Iterator it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            SmartOutputData smartOutputData2 = ((AnonymousClass1331) it.next()).LIZIZ;
            if (smartOutputData2 != null && (arrayListLJ = smartOutputData2.LJ(str)) != null) {
                smartOutputData.LJ = 0;
                int i4 = i2 * i;
                Iterator<SmartOutputData> it2 = arrayListLJ.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    SmartOutputData next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append('_');
                    sb.append(i4);
                    mapLIZJ.put(StringBuilderCache.release(sb), next);
                    i4++;
                }
            }
            i2 = i3;
        }
        return smartOutputData;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r16, final com.ss.ugc.clientai.core.api.SmartInputData r18, final com.ss.ugc.clientai.core.api.SmartService.Callback r19) {
        /*
            r15 = this;
            r4 = 0
            r8 = r19
            r14 = r18
            if (r14 == 0) goto Lb4
            r9 = r15
            boolean r0 = r9.LJIJ(r14)
            if (r0 != 0) goto Lb4
            boolean r0 = X.C20011013Bh.LIZ
            r6 = 0
            if (r0 == 0) goto Laa
            long r12 = java.lang.System.currentTimeMillis()
        L18:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r9.l
            if (r0 == 0) goto La7
            int r11 = r0.getResultNum()
        L20:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r9.l
            java.lang.String r5 = ""
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.getParamsName()
            if (r1 != 0) goto L2d
        L2c:
            r1 = r5
        L2d:
            if (r11 == 0) goto Lae
            boolean r0 = android.text.TextUtils.equals(r1, r5)
            if (r0 != 0) goto Lae
            java.util.Map<java.lang.String, java.lang.Object> r0 = r14.LJ
            if (r0 == 0) goto La5
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r3 = r0.get(r1)
        L3f:
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto La2
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto La3
            int r2 = r3.size()
        L4b:
            com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMultiTaskConfig r0 = r9.l
            if (r0 == 0) goto L55
            java.lang.String r10 = r0.getGroupName()
            if (r10 != 0) goto L56
        L55:
            r10 = r5
        L56:
            if (r2 == 0) goto L9c
            if (r3 == 0) goto L9c
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L8a
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8a
        L67:
            boolean r0 = android.text.TextUtils.equals(r10, r5)
            if (r0 != 0) goto L9c
            java.util.List r5 = r9.LJIJJLI(r2, r11, r3)
            long r3 = r9.f4045m
            int r0 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r0 > 0) goto L79
            r3 = r16
        L79:
            com.ss.ugc.clientai.core.api.SmartInputData r6 = r9.LJIJJ()
            com.ss.ugc.clientai.core.api.SmartService r2 = r9.g
            if (r2 == 0) goto L89
            X.132v r7 = new X.132v
            r7.<init>()
            r2.LJIIL(r3, r5, r6, r7)
        L89:
            return
        L8a:
            java.util.Iterator r1 = r3.iterator()
        L8e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.feed.model.Aweme
            if (r0 != 0) goto L8e
        L9c:
            if (r8 == 0) goto La1
            r8.onSmartResult(r4)
        La1:
            return
        La2:
            r3 = r4
        La3:
            r2 = 0
            goto L4b
        La5:
            r3 = r4
            goto L3f
        La7:
            r11 = 0
            goto L20
        Laa:
            r12 = 0
            goto L18
        Lae:
            if (r8 == 0) goto Lb3
            r8.onSmartResult(r4)
        Lb3:
            return
        Lb4:
            if (r8 == 0) goto Lb9
            r8.onSmartResult(r4)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199885132q.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
