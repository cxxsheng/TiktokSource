package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartUserPageReqCntConfig;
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

/* renamed from: X.12ye, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19973312ye extends SmartService implements InterfaceC19936012sd, InterfaceC19961812wn {
    public static final /* synthetic */ int j = 0;
    public boolean e;
    public boolean f;
    public SmartUserPageReqCntConfig g;
    public SmartService h;
    public C131T i;

    public C19973312ye() {
        super("smart_user_page_req_cnt");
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
        User user;
        String str;
        String nickname;
        SmartOutputData smartOutputDataRunSync;
        Object jSONObject;
        String nickname2;
        String uid;
        Aweme aweme2;
        String uid2;
        String uid3;
        User author;
        User author2;
        User user2;
        String uid4 = null;
        if (smartInputData == null || !enable()) {
            return null;
        }
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        Object obj = mapImportantMap.get("user_id");
        if (obj == null) {
            obj = mapImportantMap.get("sec_id");
        }
        int i = 1;
        if (obj == null) {
            Object obj2 = mapImportantMap.get("aweme");
            if (obj2 instanceof Aweme) {
                aweme2 = (Aweme) obj2;
            } else {
                aweme2 = null;
            }
            mapImportantMap.remove("aweme");
            Object obj3 = mapImportantMap.get("user");
            if ((obj3 instanceof User) && (user2 = (User) obj3) != null) {
                uid2 = user2.getUid();
            } else {
                uid2 = null;
            }
            if (aweme2 != null && (author2 = aweme2.getAuthor()) != null) {
                uid3 = author2.getUid();
            } else {
                uid3 = null;
            }
            if (!Intrinsics.areEqual(uid2, uid3)) {
                if (aweme2 != null) {
                    author = aweme2.getAuthor();
                } else {
                    author = null;
                }
                mapImportantMap.put("user", author);
            } else {
                i = 0;
            }
            Object obj4 = mapImportantMap.get("user");
            if (!(obj4 instanceof User) || (user = (User) obj4) == null || user.getUid() == null) {
                return null;
            }
        } else {
            Object obj5 = mapImportantMap.get("aweme");
            if (obj5 instanceof Aweme) {
                aweme = (Aweme) obj5;
            } else {
                aweme = null;
            }
            mapImportantMap.remove("aweme");
            if (aweme != null) {
                user = aweme.getAuthor();
                Intrinsics.checkNotNull(user, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            } else {
                user = new User();
                user.setUid(obj.toString());
                i = 0;
            }
            mapImportantMap.put("user", user);
        }
        smartInputData.LJII = null;
        Object obj6 = mapImportantMap.get("enter_from");
        if (obj6 instanceof String) {
            str = (String) obj6;
        } else {
            str = null;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        smartInputData.LIZIZ = str;
        mapImportantMap.put("run_cur_time_ms", Long.valueOf(System.currentTimeMillis()));
        if (user != null && (uid = user.getUid()) != null) {
            str2 = uid;
        }
        mapImportantMap.put("run_user_id", str2);
        mapImportantMap.put("use_author", Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runSync user:");
        if (user != null) {
            nickname = user.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(" vs ");
        sb.append((String) null);
        sb.append(" useAuthor:");
        sb.append(i);
        sb.append(" aweme:");
        sb.append((String) null);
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
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("runSync user:");
                if (user != null) {
                    nickname2 = user.getNickname();
                } else {
                    nickname2 = null;
                }
                sb2.append(nickname2);
                sb2.append(" vs ");
                sb2.append((String) null);
                sb2.append(", result = ");
                sb2.append(smartOutputDataRunSync);
                StringBuilderCache.release(sb2);
            }
        } else {
            smartOutputDataRunSync = null;
        }
        C131T c131t = this.i;
        if (c131t != null) {
            ConcurrentHashMap<String, Object> concurrentHashMapLIZLLL = c131t.LIZLLL();
            concurrentHashMapLIZLLL.put("trigger_type", mapImportantMap.get("trigger_type"));
            concurrentHashMapLIZLLL.put("run_cur_time_ms", mapImportantMap.get("run_cur_time_ms"));
            concurrentHashMapLIZLLL.put("load_count", mapImportantMap.get("load_count"));
            concurrentHashMapLIZLLL.put("load_times", mapImportantMap.get("load_times"));
            C19959812wT c19959812wT = C19960012wV.LIZLLL;
            if (user != null) {
                uid4 = user.getUid();
            }
            C19960012wV c19960012wVLIZIZ = C19959812wT.LIZIZ(uid4);
            if (c19960012wVLIZIZ == null || (jSONObject = c19960012wVLIZIZ.LIZLLL("real_track")) == null) {
                jSONObject = new JSONObject();
            }
            concurrentHashMapLIZLLL.put("predict_track", jSONObject);
        }
        return smartOutputDataRunSync;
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
        String strLJIIIZ3;
        Object jSONObject;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "enter_personal_detail")) {
            if (!this.f) {
                this.f = true;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(type, "exit_user_detail")) {
            return;
        }
        C131T c131t = this.i;
        if (c131t != null) {
            C19948512ue c19948512ue2 = new C19948512ue();
            C19959812wT c19959812wT = C19960012wV.LIZLLL;
            if (c19948512ue != null) {
                strLJIIIZ3 = c19948512ue.LJIIIZ("author_id");
            } else {
                strLJIIIZ3 = null;
            }
            C19960012wV c19960012wVLIZIZ = C19959812wT.LIZIZ(strLJIIIZ3);
            if (c19960012wVLIZIZ == null || (jSONObject = c19960012wVLIZIZ.LIZLLL("real_track")) == null) {
                jSONObject = new JSONObject();
            }
            c19948512ue2.LJIIJJI(jSONObject, "real_track");
            c131t.LJ(CameraPositionSearchWaitTime.DEFAULT, c19948512ue2);
        }
        SmartUserPageReqCntConfig smartUserPageReqCntConfig = this.g;
        if (smartUserPageReqCntConfig == null || (track = smartUserPageReqCntConfig.getTrack()) == null) {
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
