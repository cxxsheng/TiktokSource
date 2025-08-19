package com.bytedance.android.live.impl.service;

import X.C08EE;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.android.livesdkapi.model.LiveHandleRoomOptimizeConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomService {
    public static volatile WeakReference<IRoom> LIZ;
    public static JSONObject LIZJ;
    public static String LIZIZ = "";
    public static final Boolean LIZLLL = LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE.INSTANCE.getValue();
    public static final LiveHandleRoomOptimizeConfig LJ = new SettingKey<LiveHandleRoomOptimizeConfig>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_HANDLE_ROOM_JSON_OPTIMIZE_CONFIG
        {
            new LiveHandleRoomOptimizeConfig();
            new LiveHandleRoomOptimizeConfig();
        }
    }.getValue();
    public static final Set<String> LJFF = new LinkedHashSet();

    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r9) {
        /*
            if (r9 == 0) goto L63
            java.lang.String r1 = r9.isEcomCart()
        L6:
            java.lang.String r0 = "1"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r5 = 1
            if (r0 != 0) goto L1d
            if (r9 == 0) goto L61
            com.bytedance.android.livesdkapi.depend.model.live.IRoomCart r0 = r9.getRoomCart()
            if (r0 == 0) goto L61
            int r0 = r0.getShowCartExt()
            if (r0 != r5) goto L61
        L1d:
            r8 = 0
        L1e:
            if (r9 == 0) goto L4f
            int r0 = r9.getBusinessLive()
            if (r0 != r5) goto L5f
            r0 = 1
        L27:
            r6 = 1
            if (r0 == 0) goto L3e
            if (r9 == 0) goto L50
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r9.getRoomAuthStatus()
            if (r0 == 0) goto L50
            long r3 = r0.getCommerceCard()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L50
        L3d:
            r8 = 1
        L3e:
            if (r9 == 0) goto L4f
        L40:
            long r1 = r9.getHasGamePromote()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 == 0) goto L4e
            int r0 = r9.isGameRoom()
            if (r0 != r5) goto L4f
        L4e:
            r8 = 2
        L4f:
            return r8
        L50:
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r9.getRoomAuthStatus()
            if (r0 == 0) goto L40
            long r1 = r0.getCommerceCard()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L40
            goto L3d
        L5f:
            r0 = 0
            goto L27
        L61:
            r8 = -1
            goto L1e
        L63:
            r1 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.service.RoomService.LIZ(com.bytedance.android.livesdkapi.depend.model.live.IRoom):int");
    }

    public static void LJFF(IRoom iRoom) {
        Object objCreateFailure;
        AdStrategyFeatures adStrategyFeatures;
        HashMap<String, Object> data;
        FeatureManager featureManager = FeatureManager.LIZ;
        String str = (String) featureManager.getFeature("video_live_ad_features", "{}");
        long jLongValue = ((Number) featureManager.getFeature("video_live_ad_room_id", -1L)).longValue();
        try {
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.im.se.roo7", "putAdFeatures", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Unit unit = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (iRoom != null) {
            adStrategyFeatures = iRoom.getAdStrategyFeatures();
        } else {
            adStrategyFeatures = null;
        }
        if (adStrategyFeatures != null || (iRoom != null && jLongValue == iRoom.getRoomId())) {
            AdStrategyFeatures adStrategyFeatures2 = iRoom.getAdStrategyFeatures();
            if (adStrategyFeatures2 != null && (data = adStrategyFeatures2.getData()) != null) {
                for (Map.Entry<String, Object> entry : data.entrySet()) {
                    LJFF.add(entry.getKey());
                    boolean z = C08EE.LIZ;
                    C08EE.LIZ("AdSmartFeatureLog", new ALambdaS832S0100000_1(entry, 14));
                    FeatureManager.LIZ.LJIILL(entry.getKey(), entry.getValue(), FeatureType.DYNAMIC);
                }
            }
            if (jSONObject != null) {
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Set<String> set = LJFF;
                            Intrinsics.checkNotNull(next);
                            set.add(next);
                            boolean z2 = C08EE.LIZ;
                            C08EE.LIZ("AdSmartFeatureLog", new ALambdaS178S1100000_1(next, jSONObject, 3));
                            FeatureManager.LIZ.LJIILL(next, jSONObject.opt(next), FeatureType.DYNAMIC);
                        }
                        unit = Unit.INSTANCE;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.im.se.roo7", "putAdFeatures", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return;
                }
            }
            Result.m1866constructorimpl(unit);
            return;
        }
        boolean z3 = C08EE.LIZ;
        C08EE.LIZ("AdSmartFeatureLog", AFLambdaS320S0000000_22.get$arr$(368));
        FeatureManager.LIZ.LJIILL("live_is_ad", Boolean.FALSE, FeatureType.DYNAMIC);
    }

    public static Map LIZIZ(IRoom iRoom) {
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Integer numValueOf2;
        String city;
        String locationCity;
        IFollowInfo followInfo;
        IFollowInfo followInfo2;
        IFollowInfo followInfo3;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("room_id", String.valueOf(iRoom.getRoomId()));
        String anchorId = iRoom.getAnchorId();
        anchorId.toString();
        pairArr[1] = TuplesKt.to("anchor_id", anchorId);
        pairArr[2] = TuplesKt.to("room_user_count", String.valueOf(iRoom.getUserCount()));
        IRoomStats stats = iRoom.getStats();
        Integer numValueOf3 = null;
        if (stats != null) {
            numValueOf = Integer.valueOf(stats.getTotalUser());
        } else {
            numValueOf = null;
        }
        pairArr[3] = TuplesKt.to("room_total_user_count", String.valueOf(numValueOf));
        IBaseUser owner = iRoom.getOwner();
        if (owner != null && (followInfo3 = owner.getFollowInfo()) != null) {
            lValueOf = Long.valueOf(followInfo3.getFollowerCount());
        } else {
            lValueOf = null;
        }
        pairArr[4] = TuplesKt.to("anchor_fans_count", String.valueOf(lValueOf));
        IBaseUser owner2 = iRoom.getOwner();
        if (owner2 != null && (followInfo2 = owner2.getFollowInfo()) != null) {
            lValueOf2 = Long.valueOf(followInfo2.getFollowingCount());
        } else {
            lValueOf2 = null;
        }
        pairArr[5] = TuplesKt.to("anchor_follow_count", String.valueOf(lValueOf2));
        IBaseUser owner3 = iRoom.getOwner();
        if (owner3 != null && (followInfo = owner3.getFollowInfo()) != null) {
            lValueOf3 = Long.valueOf(followInfo.getFollowStatus());
        } else {
            lValueOf3 = null;
        }
        pairArr[6] = TuplesKt.to("follow_status", String.valueOf(lValueOf3));
        IBaseUser owner4 = iRoom.getOwner();
        if (owner4 != null) {
            numValueOf2 = Integer.valueOf(owner4.getGender());
        } else {
            numValueOf2 = null;
        }
        pairArr[7] = TuplesKt.to("anchor_gender", String.valueOf(numValueOf2));
        IBaseUser owner5 = iRoom.getOwner();
        if (owner5 != null) {
            numValueOf3 = Integer.valueOf(owner5.getAgeRange());
        }
        pairArr[8] = TuplesKt.to("anchor_age_range", String.valueOf(numValueOf3));
        IBaseUser owner6 = iRoom.getOwner();
        String str = "";
        if (owner6 == null || (city = owner6.getCity()) == null) {
            city = "";
        }
        pairArr[9] = TuplesKt.to("anchor_city", city);
        IBaseUser owner7 = iRoom.getOwner();
        if (owner7 != null && (locationCity = owner7.getLocationCity()) != null) {
            str = locationCity;
        }
        pairArr[10] = TuplesKt.to("anchor_location_city", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x02fd A[Catch: JSONException -> 0x0315, LOOP:2: B:123:0x02f7->B:125:0x02fd, LOOP_END, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0315, blocks: (B:113:0x02cb, B:115:0x02cf, B:117:0x02dd, B:118:0x02e4, B:120:0x02e8, B:122:0x02ee, B:123:0x02f7, B:125:0x02fd), top: B:318:0x02cb }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x059e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.IRoom r17) {
        /*
            Method dump skipped, instructions count: 1869
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.service.RoomService.LIZLLL(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    public static void LIZJ(String str, List list) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if ((Intrinsics.areEqual("client_targets_rec_info", next) || Intrinsics.areEqual("feed_draw_client_targets_rec_info", next)) && (obj instanceof String)) {
                    JSONObject jSONObject2 = new JSONObject((String) obj);
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        FeatureManager featureManager = FeatureManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("explicit_");
                        sb.append(next2);
                        featureManager.LJIILL(StringBuilderCache.release(sb), jSONObject2.get(next2), FeatureType.DYNAMIC);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("explicit_");
                        sb2.append(next2);
                        ((ArrayList) list).add(StringBuilderCache.release(sb2));
                    }
                }
                FeatureManager featureManager2 = FeatureManager.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("explicit_");
                sb3.append(next);
                featureManager2.LJIILL(StringBuilderCache.release(sb3), obj, FeatureType.DYNAMIC);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("explicit_");
                sb4.append(next);
                ((ArrayList) list).add(StringBuilderCache.release(sb4));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.se.roo7", "handleExplicitInfo", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0230 A[Catch: Exception -> 0x02cc, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240 A[Catch: Exception -> 0x02cc, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02b9 A[Catch: Exception -> 0x02cc, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0166 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e A[Catch: Exception -> 0x02cc, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013a A[Catch: Exception -> 0x02cc, TRY_LEAVE, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0169 A[Catch: Exception -> 0x02ca, TryCatch #2 {Exception -> 0x02ca, blocks: (B:61:0x0152, B:63:0x0158, B:67:0x0169, B:69:0x016f, B:71:0x0175, B:72:0x01a2, B:64:0x0163), top: B:143:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0175 A[Catch: Exception -> 0x02ca, LOOP:1: B:69:0x016f->B:71:0x0175, LOOP_END, TryCatch #2 {Exception -> 0x02ca, blocks: (B:61:0x0152, B:63:0x0158, B:67:0x0169, B:69:0x016f, B:71:0x0175, B:72:0x01a2, B:64:0x0163), top: B:143:0x0152 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020b A[Catch: Exception -> 0x02cc, TryCatch #1 {Exception -> 0x02cc, blocks: (B:18:0x0082, B:21:0x008e, B:23:0x0094, B:25:0x009a, B:37:0x00dd, B:39:0x00ed, B:42:0x00f5, B:44:0x010e, B:46:0x0114, B:47:0x011a, B:49:0x0122, B:51:0x0128, B:58:0x0136, B:60:0x013a, B:95:0x0205, B:97:0x020b, B:99:0x0212, B:101:0x021a, B:102:0x0222, B:103:0x0229, B:104:0x0230, B:106:0x0236, B:110:0x0240, B:112:0x0246, B:118:0x0254, B:125:0x0268, B:127:0x0280, B:129:0x0297, B:131:0x02a9, B:121:0x025b, B:123:0x0262, B:132:0x02b9, B:94:0x01f7, B:26:0x00a4, B:28:0x00b8, B:30:0x00c0, B:34:0x00cc, B:36:0x00d2, B:75:0x01b4, B:91:0x01dd, B:88:0x01d3, B:90:0x01d9, B:84:0x01c6, B:86:0x01cc), top: B:141:0x0082, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.impl.service.RoomService.LJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.util.List):void");
    }
}
