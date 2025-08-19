package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.post_locate.SmartPostLocateMagicNumberPredictConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.130e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199821130e extends SmartService implements InterfaceC19961812wn, InterfaceC19936012sd {
    public static final /* synthetic */ int n = 0;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public SmartService i;
    public C131T j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public SmartPostLocateMagicNumberPredictConfig f4033m;

    public C199821130e() {
        super("smart_post_locate_magic_number_predict");
        this.k = "";
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService = this.i;
        if (smartService != null) {
            return smartService.LJII();
        }
        return null;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartService smartService = this.i;
        if (smartService != null) {
            return smartService.enable();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r13) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199821130e.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        JSONObject jSONObject = monitorData.LIZJ;
        String strLJIIIZ2 = realExtData.LJIIIZ("req_duration");
        if (strLJIIIZ2 == null || (strLJIIIZ = realExtData.LJIIIZ("total_aweme_count")) == null) {
            return true;
        }
        String strLJIIIZ3 = realExtData.LJIIIZ("nick_name");
        jSONObject.put("req_duration", strLJIIIZ2);
        jSONObject.put("total_aweme_count", strLJIIIZ);
        jSONObject.putOpt("real_nick_name", strLJIIIZ3);
        return false;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Object objLIZIZ;
        AbstractC19939512tC abstractC19939512tCLJ;
        Aweme awemeLJIIJJI;
        String nickname;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_personal_detail") && !this.g) {
            this.g = true;
            SmartService smartService = this.i;
            if (smartService != null) {
                smartService.LJIIIZ();
            }
        }
        if (Intrinsics.areEqual(type, "post_locate_magic_number_real_report") && c19948512ue != null && (objLIZIZ = c19948512ue.LIZIZ("locate_aid")) != null && (abstractC19939512tCLJ = C19939612tD.LJ(objLIZIZ.toString())) != null && (awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI()) != null) {
            String nickname2 = null;
            if (this.l) {
                SmartInputData smartInputDataLJFF = C199875132g.LJFF(awemeLJIIJJI, abstractC19939512tCLJ.LJFF);
                Map<String, Object> mapImportantMap = smartInputDataLJFF.importantMap();
                mapImportantMap.put("req_duration", c19948512ue.LIZIZ("req_duration"));
                mapImportantMap.put("strategy", c19948512ue.LIZIZ("strategy"));
                mapImportantMap.put("is_req_success", c19948512ue.LIZIZ("is_req_success"));
                mapImportantMap.put("total_aweme_count", c19948512ue.LIZIZ("total_aweme_count"));
                User author = awemeLJIIJJI.getAuthor();
                if (author != null) {
                    nickname = author.getNickname();
                } else {
                    nickname = null;
                }
                mapImportantMap.put("real_nick_name", nickname);
                SmartDataTrackerService.Companion.getClass();
                C131S.LIZ.onSceneRealCheckAndReport(this.k, smartInputDataLJFF);
                awemeLJIIJJI.getAid();
                User author2 = awemeLJIIJJI.getAuthor();
                if (author2 != null) {
                    author2.getNickname();
                }
                smartInputDataLJFF.toString();
            }
            C131T c131t = this.j;
            if (c131t != null) {
                C19948512ue c19948512ue2 = new C19948512ue();
                try {
                    c19948512ue2.LJIIJJI(c19948512ue.LIZIZ("req_duration"), "req_duration");
                    c19948512ue2.LJIIJJI(c19948512ue.LIZIZ("total_aweme_count"), "total_aweme_count");
                    User author3 = awemeLJIIJJI.getAuthor();
                    if (author3 != null) {
                        nickname2 = author3.getNickname();
                    }
                    c19948512ue2.LJIIJJI(nickname2, "nick_name");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.im.pos10.sma84", "osmacome", "java/lang/Exception", ProfileManager.VERSION);
                }
                c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
                awemeLJIIJJI.getAid();
                User author4 = awemeLJIIJJI.getAuthor();
                if (author4 != null) {
                    author4.getNickname();
                }
            }
        }
    }
}
