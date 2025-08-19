package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.post_locate.SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.130i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199825130i extends SmartService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static final /* synthetic */ int o = 0;
    public boolean e;
    public boolean f;
    public boolean g;
    public SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel h;
    public int i;
    public SmartService j;
    public C131T k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel f4034m;
    public float n;

    public C199825130i() {
        super("smart_post_locate_preload");
        this.l = "";
        this.n = 0.5f;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.j;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        String strLJIIIZ = realExtData.LJIIIZ("has_click_play_history");
        if (strLJIIIZ == null) {
            return true;
        }
        String strLJIIIZ2 = realExtData.LJIIIZ("nick_name");
        if (Intrinsics.areEqual(strLJIIIZ, ProfileManager.VERSION)) {
            str = "true";
        } else {
            str = "false";
        }
        jSONObject.put("ss_result", str);
        jSONObject.putOpt("real_nick_name", strLJIIIZ2);
        return false;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Object objLIZIZ;
        Aweme awemeLJIIJJI;
        String str;
        String nickname;
        User author;
        User author2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_personal_detail") && !this.g) {
            this.g = true;
            SmartService smartService = this.j;
            if (smartService != null) {
                smartService.LJIIIZ();
            }
        }
        if (Intrinsics.areEqual(type, "post_locate_real_report") && c19948512ue != null && (objLIZIZ = c19948512ue.LIZIZ("enter_from_aweme_id")) != null) {
            AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(objLIZIZ.toString());
            String nickname2 = null;
            if (abstractC19939512tCLJ != null) {
                awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI();
            } else {
                awemeLJIIJJI = null;
            }
            if (abstractC19939512tCLJ != null) {
                str = abstractC19939512tCLJ.LJFF;
            } else {
                str = null;
            }
            SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLJIIJJI, str);
            Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
            Object objLIZIZ2 = c19948512ue.LIZIZ("has_click_play_history");
            mapImportantMap.put("has_click_play_history", objLIZIZ2);
            mapImportantMap.put("post_locate_num_and_duration", c19948512ue.LIZIZ("post_locate_num_and_duration"));
            mapImportantMap.put("post_locate_play_num", c19948512ue.LIZIZ("post_locate_play_num"));
            if (awemeLJIIJJI != null && (author2 = awemeLJIIJJI.getAuthor()) != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            mapImportantMap.put("real_nick_name", nickname);
            SmartDataTrackerService.Companion.getClass();
            C131S.LIZ.onSceneRealCheckAndReport(this.l, smartInputDataLJFF);
            C131T c131t = this.k;
            if (c131t != null) {
                C19948512ue c19948512ue2 = new C19948512ue();
                try {
                    c19948512ue2.LJIIJJI(objLIZIZ2, "has_click_play_history");
                    if (awemeLJIIJJI != null && (author = awemeLJIIJJI.getAuthor()) != null) {
                        nickname2 = author.getNickname();
                    }
                    c19948512ue2.LJIIJJI(nickname2, "nick_name");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.pos10.sma55", "osmacome", "java/lang/Exception", ProfileManager.VERSION);
                }
                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
            }
            if (awemeLJIIJJI != null) {
                awemeLJIIJJI.getAid();
                User author3 = awemeLJIIJJI.getAuthor();
                if (author3 != null) {
                    author3.getNickname();
                }
            }
            smartInputDataLJFF.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0042, code lost:
    
        if (r5.f != false) goto L16;
     */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r6, com.ss.ugc.clientai.core.api.SmartInputData r8, final com.ss.ugc.clientai.core.api.SmartService.Callback r9) {
        /*
            r5 = this;
            int r0 = r5.i
            r3 = 1
            int r0 = r0 + 1
            r5.i = r0
            X.12tC r0 = X.AbstractC19939512tC.LJIILJJIL
            r2 = 0
            if (r0 == 0) goto L45
            java.lang.String r0 = r0.LIZIZ
        Le:
            X.12tC r0 = X.C19939612tD.LJ(r0)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LJIIJJI()
            if (r4 == 0) goto L48
            com.ss.android.ugc.aweme.ml.impl.post_locate.SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel r1 = r5.h
            boolean r0 = r5.enable()
            if (r0 == 0) goto L35
            if (r1 == 0) goto L35
            com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig r1 = r1.getFilters()
            if (r1 == 0) goto L40
            X.0vnN r0 = com.ss.android.ugc.aweme.ml.infra.PortraitFilterConfig.Companion
            r0.getClass()
            boolean r0 = X.C1760140vnN.LIZ(r1)
            if (r0 != 0) goto L40
        L35:
            if (r9 == 0) goto L3f
            com.ss.ugc.clientai.core.api.SmartOutputData r0 = new com.ss.ugc.clientai.core.api.SmartOutputData
            r0.<init>(r2)
            r9.onSmartResult(r0)
        L3f:
            return
        L40:
            boolean r0 = r5.f
            if (r0 == 0) goto L48
            goto L35
        L45:
            r0 = r2
            goto Le
        L47:
            r4 = r2
        L48:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startSmartPreloadJudge enabled:"
            r1.append(r0)
            boolean r0 = r5.enable()
            r1.append(r0)
            java.lang.String r0 = " aid:"
            r1.append(r0)
            if (r4 == 0) goto Lb3
            java.lang.String r0 = r4.getAid()
        L63:
            r1.append(r0)
            r0 = 45
            r1.append(r0)
            if (r4 == 0) goto Lb1
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r0.getNickname()
        L77:
            r1.append(r0)
            java.lang.String r0 = " runCount:"
            r1.append(r0)
            int r0 = r5.i
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.f = r3
            if (r8 == 0) goto La2
            java.util.Map r1 = r8.importantMap()
            if (r1 == 0) goto La2
            if (r4 == 0) goto L9d
            com.ss.android.ugc.aweme.profile.model.User r0 = r4.getAuthor()
            if (r0 == 0) goto L9d
            java.lang.String r2 = r0.getNickname()
        L9d:
            java.lang.String r0 = "predict_nick_name"
            r1.put(r0, r2)
        La2:
            com.ss.ugc.clientai.core.api.SmartService r3 = r5.j
            if (r3 == 0) goto Lb0
            X.130j r2 = new X.130j
            r2.<init>()
            r0 = 0
            r3.LJIIJJI(r0, r8, r2)
        Lb0:
            return
        Lb1:
            r0 = r2
            goto L77
        Lb3:
            r0 = r2
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199825130i.LJIIJJI(long, com.ss.ugc.clientai.core.api.SmartInputData, com.ss.ugc.clientai.core.api.SmartService$Callback):void");
    }
}
