package X;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928910aAg {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    @JvmStatic
    public static final String LIZ(int i) {
        switch (i) {
            case 1:
                return "STATE_DRAGGING";
            case 2:
                return "STATE_SETTLING";
            case 3:
                return "STATE_EXPANDED";
            case 4:
                return "STATE_COLLAPSED";
            case 5:
                return "STATE_HIDDEN";
            case 6:
                return "STATE_HALF_EXPANDED";
            default:
                return "";
        }
    }

    public static Room LIZJ(User user) {
        String str;
        Room room;
        if (user == null || (str = user.roomData) == null || str.length() == 0) {
            return null;
        }
        try {
            room = (Room) C09E0.LIZ().fromJson(user.roomData, Room.class);
            if (room != null) {
                try {
                    room.init();
                    return room;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.ut.liv67", "getUserRoomData", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return room;
                }
            }
        } catch (Exception e2) {
            e = e2;
            room = null;
        }
        return room;
    }

    @JvmStatic
    public static final void LJFF(Bundle bundle, Aweme aweme) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (aweme == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(aweme.extraInfo)) {
            try {
                JSONObject extraInfoJson = aweme.getExtraInfoJson();
                if (extraInfoJson != null) {
                    double dOptDouble = extraInfoJson.optDouble("feed_draw_valid_draw_valid_depth_wce");
                    double dOptDouble2 = extraInfoJson.optDouble("feed_draw_valid_draw_valid_staytime_wce");
                    if (!Double.isNaN(dOptDouble)) {
                        jSONObject.putOpt("feed_draw_valid_draw_valid_depth_wce", Double.valueOf(dOptDouble));
                    }
                    if (!Double.isNaN(dOptDouble2)) {
                        jSONObject.putOpt("feed_draw_valid_draw_valid_staytime_wce", Double.valueOf(dOptDouble2));
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ut.liv67", "processLivePredictScoresParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (jSONObject.length() > 0) {
            bundle.putString("sati_rec_pred_scores", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }

    @JvmStatic
    public static final String LIZIZ(AwemeRawAd awemeRawAd, Integer num) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (awemeRawAd == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(awemeRawAd.getEcpRedPack())) {
                jSONObject.put("ad_red_packet_ecp", awemeRawAd.getEcpRedPack());
            }
            if (!TextUtils.isEmpty(awemeRawAd.getLiveActivityExtra())) {
                JSONObject jSONObject2 = new JSONObject(awemeRawAd.getLiveActivityExtra());
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.putOpt(next, jSONObject2.get(next));
                }
            }
            if (awemeRawAd.isAdxCoinLiveAd() && num != null && num.intValue() == 2 && !LiveAdOuterService.LJIIL().LJI()) {
                jSONObject.put("auto_open_task_panel_source", "feed_ad_button");
            }
            if (jSONObject.length() <= 0) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("live_activity", jSONObject));
            }
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.ut.liv67", "getEnterLiveActivityParams", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @JvmStatic
    public static final void LJI(Bundle bundle, Aweme aweme) {
        long j;
        Long lValueOf;
        InterfaceC902890ZNk featureOuterService;
        IFeatureService iFeatureServiceLIZ;
        InterfaceC912590ZkM featureManager;
        InterfaceC902890ZNk featureOuterService2;
        IFeatureService iFeatureServiceLIZ2;
        InterfaceC912590ZkM featureManager2;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (aweme == null) {
            return;
        }
        try {
            AdStrategyFeatures adStrategyFeaturesLIZJ = CommonAdUtilsKt.LIZJ(aweme);
            JSONObject jSONObject = new JSONObject();
            Set<Map.Entry<String, Object>> setEntrySet = adStrategyFeaturesLIZJ.getData().entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            Boolean boolValueOf = null;
            if (aweme.isLive()) {
                NewLiveRoomStruct newRoomStruct = aweme.getNewRoomStruct();
                if (newRoomStruct != null) {
                    lValueOf = Long.valueOf(newRoomStruct.id);
                } else {
                    lValueOf = null;
                }
            } else {
                User author = aweme.getAuthor();
                if (author != null) {
                    j = author.roomId;
                } else {
                    NewLiveRoomStruct newRoomStruct2 = aweme.getNewRoomStruct();
                    if (newRoomStruct2 != null) {
                        j = newRoomStruct2.id;
                    }
                    lValueOf = null;
                }
                lValueOf = Long.valueOf(j);
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (featureOuterService2 = liveService.getFeatureOuterService()) != null && (iFeatureServiceLIZ2 = ((C902900ZNl) featureOuterService2).LIZ()) != null && (featureManager2 = iFeatureServiceLIZ2.getFeatureManager()) != null) {
                featureManager2.LJIILL("video_live_ad_room_id", lValueOf, FeatureType.DYNAMIC);
            }
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null && (featureOuterService = liveService2.getFeatureOuterService()) != null && (iFeatureServiceLIZ = ((C902900ZNl) featureOuterService).LIZ()) != null && (featureManager = iFeatureServiceLIZ.getFeatureManager()) != null) {
                boolValueOf = Boolean.valueOf(featureManager.LJIILL("video_live_ad_features", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), FeatureType.DYNAMIC));
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ut.liv67", "processRoomAdFeatures", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static boolean LIZLLL(Uri uri, Room room, User user) {
        String uid;
        Object objCreateFailure;
        if (room == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("room_id");
        String queryParameter2 = uri.getQueryParameter("user_id");
        long id = room.getId();
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (queryParameter != null) {
            try {
                if (Long.parseLong(queryParameter) == id) {
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.ut.liv67", "judgeUrlRoomIdValid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (queryParameter2 != null && TextUtils.equals(queryParameter2, uid)) {
            return true;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0580 A[Catch: all -> 0x060f, LOOP:0: B:340:0x057a->B:342:0x0580, LOOP_END, TryCatch #8 {all -> 0x060f, blocks: (B:339:0x0560, B:340:0x057a, B:342:0x0580, B:343:0x0594, B:345:0x059a, B:347:0x05a0, B:348:0x05a6, B:350:0x05ac, B:352:0x05b2, B:354:0x05ba, B:356:0x05c0, B:357:0x05c7, B:359:0x05cd, B:361:0x05d3, B:363:0x05db, B:365:0x05e1, B:366:0x05f1, B:368:0x05f7, B:370:0x05fd, B:371:0x05ff, B:372:0x0604, B:374:0x060a), top: B:482:0x0560 }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x059a A[Catch: all -> 0x060f, TryCatch #8 {all -> 0x060f, blocks: (B:339:0x0560, B:340:0x057a, B:342:0x0580, B:343:0x0594, B:345:0x059a, B:347:0x05a0, B:348:0x05a6, B:350:0x05ac, B:352:0x05b2, B:354:0x05ba, B:356:0x05c0, B:357:0x05c7, B:359:0x05cd, B:361:0x05d3, B:363:0x05db, B:365:0x05e1, B:366:0x05f1, B:368:0x05f7, B:370:0x05fd, B:371:0x05ff, B:372:0x0604, B:374:0x060a), top: B:482:0x0560 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05ac A[Catch: all -> 0x060f, TryCatch #8 {all -> 0x060f, blocks: (B:339:0x0560, B:340:0x057a, B:342:0x0580, B:343:0x0594, B:345:0x059a, B:347:0x05a0, B:348:0x05a6, B:350:0x05ac, B:352:0x05b2, B:354:0x05ba, B:356:0x05c0, B:357:0x05c7, B:359:0x05cd, B:361:0x05d3, B:363:0x05db, B:365:0x05e1, B:366:0x05f1, B:368:0x05f7, B:370:0x05fd, B:371:0x05ff, B:372:0x0604, B:374:0x060a), top: B:482:0x0560 }] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05cd A[Catch: all -> 0x060f, TryCatch #8 {all -> 0x060f, blocks: (B:339:0x0560, B:340:0x057a, B:342:0x0580, B:343:0x0594, B:345:0x059a, B:347:0x05a0, B:348:0x05a6, B:350:0x05ac, B:352:0x05b2, B:354:0x05ba, B:356:0x05c0, B:357:0x05c7, B:359:0x05cd, B:361:0x05d3, B:363:0x05db, B:365:0x05e1, B:366:0x05f1, B:368:0x05f7, B:370:0x05fd, B:371:0x05ff, B:372:0x0604, B:374:0x060a), top: B:482:0x0560 }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x05f7 A[Catch: all -> 0x060f, TryCatch #8 {all -> 0x060f, blocks: (B:339:0x0560, B:340:0x057a, B:342:0x0580, B:343:0x0594, B:345:0x059a, B:347:0x05a0, B:348:0x05a6, B:350:0x05ac, B:352:0x05b2, B:354:0x05ba, B:356:0x05c0, B:357:0x05c7, B:359:0x05cd, B:361:0x05d3, B:363:0x05db, B:365:0x05e1, B:366:0x05f1, B:368:0x05f7, B:370:0x05fd, B:371:0x05ff, B:372:0x0604, B:374:0x060a), top: B:482:0x0560 }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0666  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x06bb A[Catch: all -> 0x0774, TryCatch #4 {all -> 0x0774, blocks: (B:417:0x06b5, B:419:0x06bb, B:422:0x06c9, B:424:0x06d7, B:427:0x06e3, B:429:0x06e9, B:436:0x06fb, B:437:0x0718, B:439:0x071c, B:441:0x0727, B:446:0x0732, B:448:0x0742, B:449:0x0746, B:451:0x074d, B:452:0x0751, B:459:0x0762, B:460:0x0770, B:421:0x06c1), top: B:474:0x06b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:421:0x06c1 A[Catch: all -> 0x0774, TryCatch #4 {all -> 0x0774, blocks: (B:417:0x06b5, B:419:0x06bb, B:422:0x06c9, B:424:0x06d7, B:427:0x06e3, B:429:0x06e9, B:436:0x06fb, B:437:0x0718, B:439:0x071c, B:441:0x0727, B:446:0x0732, B:448:0x0742, B:449:0x0746, B:451:0x074d, B:452:0x0751, B:459:0x0762, B:460:0x0770, B:421:0x06c1), top: B:474:0x06b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:432:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x071c A[Catch: all -> 0x0774, TryCatch #4 {all -> 0x0774, blocks: (B:417:0x06b5, B:419:0x06bb, B:422:0x06c9, B:424:0x06d7, B:427:0x06e3, B:429:0x06e9, B:436:0x06fb, B:437:0x0718, B:439:0x071c, B:441:0x0727, B:446:0x0732, B:448:0x0742, B:449:0x0746, B:451:0x074d, B:452:0x0751, B:459:0x0762, B:460:0x0770, B:421:0x06c1), top: B:474:0x06b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0410 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v110, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v119, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v164, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v176, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v181, types: [T, android.net.Uri] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.net.Uri LJ(android.net.Uri r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, int r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C928910aAg.LJ(android.net.Uri, com.ss.android.ugc.aweme.feed.model.Aweme, int):android.net.Uri");
    }
}
