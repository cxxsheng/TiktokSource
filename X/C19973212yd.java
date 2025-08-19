package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartMyPageReqCntConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.Calendar;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19973212yd extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int j = 0;
    public boolean e;
    public boolean f;
    public SmartMyPageReqCntConfig g;
    public SmartService h;
    public C131T i;

    public C19973212yd() {
        super("smart_my_page_req_cnt");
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

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) {
        Aweme aweme;
        String uid;
        String str;
        Aweme awemeLJIIJJI;
        String str2;
        String nickname;
        String nickname2;
        SmartOutputData smartOutputDataRunSync;
        User author;
        User author2;
        String uid2;
        String nickname3 = null;
        if (smartInputData == null || !enable()) {
            return null;
        }
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        Object obj = mapImportantMap.get("aweme");
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        mapImportantMap.remove("aweme");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
        if (abstractC19939512tC != null) {
            str = abstractC19939512tC.LIZIZ;
        } else {
            str = null;
        }
        AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(str);
        if (aweme == null) {
            if (abstractC19939512tCLJ != null) {
                awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI();
            } else {
                awemeLJIIJJI = null;
            }
        } else {
            awemeLJIIJJI = aweme;
        }
        smartInputData.LJII = awemeLJIIJJI;
        Object obj2 = mapImportantMap.get("enter_from");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        String str3 = "";
        if (str2 == null && (abstractC19939512tCLJ == null || (str2 = abstractC19939512tCLJ.LJFF) == null)) {
            str2 = "";
        }
        smartInputData.LIZIZ = str2;
        if (curUser != null && (uid2 = curUser.getUid()) != null) {
            str3 = uid2;
        }
        mapImportantMap.put("run_user_id", str3);
        mapImportantMap.put("run_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runSync my:");
        if (curUser != null) {
            nickname = curUser.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" aweme:");
        if (aweme != null && (author2 = aweme.getAuthor()) != null) {
            nickname2 = author2.getNickname();
        } else {
            nickname2 = null;
        }
        sb.append(nickname2);
        sb.append(" runKey:");
        sb.append(C199875132g.LJIIJ(smartInputData));
        sb.append(" importantExtMap:");
        sb.append(mapImportantMap);
        StringBuilderCache.release(sb);
        SmartService smartService = this.h;
        if (smartService != null) {
            smartOutputDataRunSync = smartService.runSync(smartInputData);
            if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                Integer numLIZ = C19973612yh.LIZ(smartOutputDataRunSync.getLabel());
                if (numLIZ != null) {
                    smartOutputDataRunSync.LIZJ().put("cnt", Integer.valueOf(numLIZ.intValue()));
                }
                Calendar calendar = C19975512z0.LIZ;
                Integer numLIZ2 = C19975512z0.LIZ(this.g, smartOutputDataRunSync.getLabel());
                if (numLIZ2 != null) {
                    smartOutputDataRunSync.LIZJ().put("cnt", Integer.valueOf(numLIZ2.intValue()));
                }
            }
        } else {
            smartOutputDataRunSync = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("runSync user:");
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname3 = author.getNickname();
        }
        sb2.append(nickname3);
        sb2.append(", result = ");
        sb2.append(smartOutputDataRunSync);
        StringBuilderCache.release(sb2);
        C131T c131t = this.i;
        if (c131t != null) {
            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
            concurrentHashMapLIZLLL.put("trigger_type", mapImportantMap.get("trigger_type"));
            concurrentHashMapLIZLLL.put("run_cur_time_ms", mapImportantMap.get("run_cur_time_ms"));
            concurrentHashMapLIZLLL.put("load_count", mapImportantMap.get("load_count"));
            concurrentHashMapLIZLLL.put("load_times", mapImportantMap.get("load_times"));
            C19959912wU c19959912wU = C19960112wW.LIZIZ;
            Object objLIZLLL = C19959912wU.LIZ().LIZLLL("real_track");
            if (objLIZLLL == null) {
                objLIZLLL = new JSONObject();
            }
            concurrentHashMapLIZLLL.put("predict_track", objLIZLLL);
        }
        return smartOutputDataRunSync;
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final C19948512ue LIZLLL(String method, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(method, "method");
        return null;
    }

    @Override // X.InterfaceC19961812wn
    public final boolean LIZ(C131V monitorData, C19948512ue realExtData) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        Intrinsics.checkNotNullParameter(realExtData, "realExtData");
        monitorData.getClass();
        monitorData.LJFF.put("real_track", realExtData.LJI());
        return false;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        OneSmartDataTrackConfig track;
        String strLJIIIZ;
        int iLJFF;
        String strLJIIIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_my_tab")) {
            if (!this.f) {
                this.f = true;
                User curUser = AccountProxyService.userService().getCurUser();
                if (curUser != null) {
                    curUser.getAwemeCount();
                    return;
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "exit_my_detail")) {
            return;
        }
        C131T c131t = this.i;
        if (c131t != null) {
            C19948512ue c19948512ue2 = new C19948512ue();
            C19959912wU c19959912wU = C19960112wW.LIZIZ;
            Object objLIZLLL = C19959912wU.LIZ().LIZLLL("real_track");
            if (objLIZLLL == null) {
                objLIZLLL = new JSONObject();
            }
            c19948512ue2.LJIIJJI(objLIZLLL, "real_track");
            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
        }
        SmartMyPageReqCntConfig smartMyPageReqCntConfig = this.g;
        if (smartMyPageReqCntConfig == null || (track = smartMyPageReqCntConfig.getTrack()) == null) {
            return;
        }
        SmartDataTrackerService.Companion.getClass();
        ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
        if (!iSmartDataTrackerService.enable(track.getScene())) {
            return;
        }
        SmartInputData smartInputData = new SmartInputData(0, 1, null);
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        mapImportantMap.put("real_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
        String str = "";
        if (c19948512ue == null || (strLJIIIZ = c19948512ue.LJIIIZ("author_id")) == null) {
            strLJIIIZ = "";
        }
        mapImportantMap.put("real_user_id", strLJIIIZ);
        int iLJFF2 = -1;
        if (c19948512ue != null) {
            iLJFF = c19948512ue.LJFF("total_count");
        } else {
            iLJFF = -1;
        }
        mapImportantMap.put("real_total_count", Integer.valueOf(iLJFF));
        if (c19948512ue != null) {
            iLJFF2 = c19948512ue.LJFF("max_aweme_index");
        }
        mapImportantMap.put("real_max_aweme_index", Integer.valueOf(iLJFF2));
        if (c19948512ue != null && (strLJIIIZ2 = c19948512ue.LJIIIZ("enter_aweme_id")) != null) {
            str = strLJIIIZ2;
        }
        mapImportantMap.put("real_enter_aweme_id", str);
        iSmartDataTrackerService.onSceneRealCheckAndReport(track.getScene(), smartInputData);
    }
}
