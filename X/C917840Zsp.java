package X;

import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.experiments.LivePreviewPredictConfig;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917840Zsp {
    public static final List<String> LIZ = new ArrayList();
    public static int LIZIZ;
    public static int LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.getLiveRoom()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r9.getLiveRoom()
            if (r0 == 0) goto La3
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)
        L12:
            r8 = 0
            r6 = 1
            if (r2 == 0) goto L46
            java.lang.String r0 = r2.isEcomCart()
            java.lang.String r1 = "1"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L2c
            com.bytedance.android.livesdkapi.depend.model.live.RoomCart r0 = r2.roomCart
            if (r0 == 0) goto L95
            int r0 = r0.getShowCartExt()
            if (r0 != r6) goto L95
        L2c:
            r7 = 0
        L2d:
            java.lang.String r0 = r2.isLifeCart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L41
            com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r2.sceneTypeInfo
            if (r0 == 0) goto L7c
            boolean r0 = r0.isLife()
            if (r0 != r6) goto L7c
        L41:
            r7 = 1
        L42:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
        L46:
            boolean r0 = r9.isAd()
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r9)
            if (r0 == 0) goto L6a
            if (r1 == 0) goto L68
            int r0 = r1.intValue()
            if (r0 != 0) goto L60
            r8 = 4
        L5b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            return r0
        L60:
            int r0 = r1.intValue()
            if (r0 != r6) goto L68
            r8 = 5
            goto L5b
        L68:
            r8 = 3
            goto L5b
        L6a:
            if (r1 == 0) goto L5b
            int r0 = r1.intValue()
            if (r0 != 0) goto L74
            r8 = 1
            goto L5b
        L74:
            int r0 = r1.intValue()
            if (r0 != r6) goto L5b
            r8 = 2
            goto L5b
        L7c:
            int r0 = r2.businessLive
            if (r0 != r6) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r5 = r2.mRoomAuthStatus
            if (r5 == 0) goto L42
            long r3 = r5.commerceCard
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L41
            long r3 = r5.commerceCard
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L42
            goto L41
        L95:
            java.lang.String r0 = r2.itemExplicitInfo
            java.lang.String r0 = X.C407440FrX.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L2c
            r7 = -1
            goto L2d
        La3:
            r2 = r1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C917840Zsp.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.Integer");
    }

    public static void LIZJ(List list, JSONObject jSONObject) {
        Integer numValueOf;
        String strOptString;
        InterfaceC912590ZkM featureManager;
        Long lValueOf;
        Long lValueOf2;
        List<String> enableTabNameListForBind;
        Intrinsics.checkNotNullParameter(list, "list");
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.optInt("predict_type", -1));
            strOptString = jSONObject.optString("enter_from_merge", "");
        } else {
            numValueOf = null;
            strOptString = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                LivePreviewPredictConfig livePreviewPredictConfig = C917850Zsq.LIZ;
                if (livePreviewPredictConfig.getEnable() && strOptString != null && livePreviewPredictConfig.getEnableBindPredict() && (enableTabNameListForBind = livePreviewPredictConfig.getEnableTabNameListForBind()) != null && enableTabNameListForBind.contains(strOptString)) {
                    int i = LIZIZ + 1;
                    LIZIZ = i;
                    jSONObject.putOpt("predict_count", Integer.valueOf(i));
                    jSONObject.putOpt("consumed_live_preview_count", Integer.valueOf(LIZJ));
                } else {
                    return;
                }
            } else if (numValueOf.intValue() == 1) {
                if (C917850Zsq.LIZ.getEnable() && C917850Zsq.LIZ(strOptString)) {
                    if (jSONObject.optInt("consumed_live_preview_count") != 0) {
                        LIZJ = jSONObject.optInt("consumed_live_preview_count");
                    }
                } else {
                    return;
                }
            } else if (numValueOf.intValue() == 2 && C917850Zsq.LIZ.getEnable() && C917850Zsq.LIZIZ(strOptString)) {
                if (jSONObject.optInt("consumed_live_preview_count") != 0) {
                    LIZJ = jSONObject.optInt("consumed_live_preview_count");
                }
            } else {
                return;
            }
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && ((Boolean) featureManager.getFeature("ai_engine_ready", Boolean.FALSE)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                Integer numValueOf2 = Integer.valueOf(jSONObject.optInt("predict_type", -1));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (aweme != null && aweme.isLive() && numValueOf2 != null) {
                        if (numValueOf2.intValue() != 0 && numValueOf2.intValue() != 2) {
                            if (numValueOf2.intValue() == 1) {
                                List<String> list2 = LIZ;
                                IRoom liveRoom = aweme.getLiveRoom();
                                if (liveRoom != null) {
                                    lValueOf = Long.valueOf(liveRoom.getId());
                                } else {
                                    lValueOf = null;
                                }
                                ArrayList arrayList2 = (ArrayList) list2;
                                if (!arrayList2.contains(String.valueOf(lValueOf))) {
                                    JSONObject jSONObjectLIZ = LIZ(aweme, strOptString, new JSONObject());
                                    if (jSONObjectLIZ != null) {
                                        arrayList.add(jSONObjectLIZ);
                                    }
                                    IRoom liveRoom2 = aweme.getLiveRoom();
                                    if (liveRoom2 != null) {
                                        lValueOf2 = Long.valueOf(liveRoom2.getId());
                                    } else {
                                        lValueOf2 = null;
                                    }
                                    arrayList2.add(String.valueOf(lValueOf2));
                                }
                            }
                        } else {
                            JSONObject jSONObjectLIZ2 = LIZ(aweme, strOptString, new JSONObject());
                            if (jSONObjectLIZ2 != null) {
                                arrayList.add(jSONObjectLIZ2);
                            }
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                jSONObject.putOpt("predict_params", arrayList);
                Lazy lazy2 = ServiceCache.LIZ;
                IAiService iAiService = (IAiService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAiService.class);
                if (iAiService != null) {
                    iAiService.runPredict("aweme_live_preview_show_score_predict", jSONObject, null);
                }
            }
        }
    }

    public static JSONObject LIZ(Aweme aweme, String str, JSONObject jSONObject) throws JSONException {
        Room room;
        InterfaceC912590ZkM featureManager;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
            Lazy lazy = ServiceCache.LIZ;
            IFeatureService iFeatureService = (IFeatureService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IFeatureService.class);
            if (iFeatureService != null) {
                featureManager = iFeatureService.getFeatureManager();
            } else {
                featureManager = null;
            }
            try {
                jSONObject.putOpt("weak_room", new WeakReference(room));
                JSONObject jSONObjectPutOpt = new JSONObject().putOpt("position", Integer.valueOf(aweme.awemePosition)).putOpt("aweme_id", aweme.getAid()).putOpt("origin_position", Integer.valueOf(aweme.originAwemePosition)).putOpt("feed_fetch_count", Integer.valueOf(aweme.getFeedFetchCount())).putOpt("resp_from", aweme.respFrom).putOpt("item_pitaya_param", aweme.itemPitayaParam).putOpt("feed_item_pitaya_param", aweme.feedItemPitayaParam).putOpt("aweme_room_type", LIZIZ(aweme));
                int iIntValue = -1;
                int i = aweme.awemePosition - 1;
                if (featureManager != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("max_visited_live_position_");
                    sb.append(str);
                    iIntValue = ((Number) featureManager.getFeature(StringBuilderCache.release(sb), -1)).intValue();
                }
                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("live_item_gap", Integer.valueOf(i - iIntValue));
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = -1;
                if (featureManager != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("max_visited_live_end_show_time_");
                    sb2.append(str);
                    jLongValue = ((Number) featureManager.getFeature(StringBuilderCache.release(sb2), -1L)).longValue();
                }
                jSONObject.putOpt("aweme_params", jSONObjectPutOpt2.putOpt("live_time_gap", Long.valueOf(jCurrentTimeMillis - jLongValue)));
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.liv732", "gep", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
