package X;

import com.ss.android.ugc.aweme.ml.impl.profile.SmartTabLandingConfig;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.130a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199817130a extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int j = 0;
    public boolean e;
    public boolean f;
    public SmartTabLandingConfig g;
    public SmartService h;
    public C131T i;

    public C199817130a() {
        super("smart_tab_landing_ml");
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.h;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.h;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.h;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r13) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199817130a.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        monitorData.LJFF.put("real_track", realExtData.LJI());
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf A[PHI: r0
      0x00bf: PHI (r0v11 java.lang.Object) = (r0v6 java.lang.Object), (r0v12 java.lang.Object) binds: [B:42:0x00bd, B:40:0x00b7] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC19936012sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSmartCommonEvent(java.lang.String r12, X.C19948512ue r13) {
        /*
            r11 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "enter_personal_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            r1 = 1
            if (r0 == 0) goto L18
            boolean r0 = r11.f
            if (r0 != 0) goto L17
            r11.LJIIIZ()
            r11.f = r1
        L17:
            return
        L18:
            java.lang.String r0 = "tab_landing_real_report"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.ml.impl.profile.SmartTabLandingConfig r0 = r11.g
            r10 = -1
            java.lang.String r3 = "default_server_landing_tab"
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig r9 = r0.getTrack()
            if (r9 == 0) goto La6
            X.131v r0 = com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService r6 = X.C131S.LIZ
            java.lang.String r0 = r9.getScene()
            boolean r0 = r6.enable(r0)
            if (r0 == 0) goto La6
            com.ss.ugc.clientai.core.api.SmartInputData r5 = new com.ss.ugc.clientai.core.api.SmartInputData
            r0 = 0
            r8 = 0
            r5.<init>(r0, r1, r8)
            java.util.Map r7 = r5.importantMap()
            if (r13 == 0) goto Lcc
            int r0 = r13.LJFF(r3)
        L4f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r3, r0)
            java.lang.String r1 = "smart_landing_tab_type"
            if (r13 == 0) goto Lca
            int r0 = r13.LJFF(r1)
        L5e:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7.put(r1, r0)
            java.lang.String r4 = "tab_stay_duration"
            if (r13 == 0) goto Lc8
            java.lang.String r0 = r13.LJIIIZ(r4)
        L6d:
            r7.put(r4, r0)
            if (r13 == 0) goto Lc6
            java.lang.String r0 = "user"
            java.lang.Object r2 = r13.LIZIZ(r0)
        L78:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.profile.model.User
            if (r0 == 0) goto Lc4
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
        L7e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "on event TAB_LANDING_REAL_REPORT, user_name = "
            r1.append(r0)
            if (r2 == 0) goto L8d
            java.lang.String r8 = r2.getNickname()
        L8d:
            r1.append(r8)
            java.lang.String r0 = ", tab_stay_duration="
            r1.append(r0)
            java.lang.Object r0 = r7.get(r4)
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = r9.getScene()
            r6.onSceneRealCheckAndReport(r0, r5)
        La6:
            X.131T r6 = r11.i
            if (r6 == 0) goto L17
            X.12ue r5 = new X.12ue
            r5.<init>()
            java.lang.String r1 = "smart_landing_type"
            if (r13 == 0) goto Lb9
            java.lang.String r0 = r13.LJIIIZ(r1)
            if (r0 != 0) goto Lbf
        Lb9:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            if (r13 == 0) goto Lce
        Lbf:
            int r10 = r13.LJFF(r3)
            goto Lce
        Lc4:
            r2 = r8
            goto L7e
        Lc6:
            r2 = r8
            goto L78
        Lc8:
            r0 = r8
            goto L6d
        Lca:
            r0 = -1
            goto L5e
        Lcc:
            r0 = -1
            goto L4f
        Lce:
            r5.LJIIJJI(r0, r1)     // Catch: java.lang.Exception -> Ld9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Exception -> Ld9
            r5.LJIIJJI(r0, r3)     // Catch: java.lang.Exception -> Ld9
            goto Le5
        Ld9:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ml.im.pr.sma61"
            java.lang.String r2 = "osmacome"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le5:
            r0 = 200(0xc8, float:2.8E-43)
            r6.LJ(r0, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199817130a.onSmartCommonEvent(java.lang.String, X.12ue):void");
    }
}
