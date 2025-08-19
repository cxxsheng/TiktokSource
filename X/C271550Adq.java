package X;

import android.text.TextUtils;
import android.util.LongSparseArray;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.commonui.LIVE_DRAW_TOUCH_EVENT_OPT;
import com.bytedance.android.live.core.setting.LIVE_LOAD_MORE_INHIBITION;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent;
import com.bytedance.android.livesdk.model.LoadMoreConfig;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Adq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271550Adq extends C0BC0<C1161304Zk, C271670Ae2> {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final LiveVerticalViewPager.MoveDistanceCallBack LJI;
    public final LiveVerticalViewPager.IPageScrollFinishedListener LJII;
    public final IAiService LJIIIIZZ;
    public Disposable LJIIIZ;
    public final C275980Akz LJIIJ;

    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "RoomSessionTaskConst_SessionFeedInnerContextInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // com.bytedance.android.livesdk.room.Task.base.LiveTask
    public final List<String> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("RoomSessionTaskConst_session_inner_feed_reset_task");
        arrayList.add("RoomSessionTaskConst_SessionInitProviderAndExtraTask");
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031a  */
    @Override // X.InterfaceC2270431Dn4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C271550Adq.run():void");
    }

    public static void LJII(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        HashMap map = new HashMap();
        map.put("delay_status", str);
        C274490Aia c274490Aia = C274490Aia.LIZ;
        if (c274490Aia.getValue().intValue() != 0 && ServiceManager.getService(IFeatureService.class) != null) {
            InterfaceC912590ZkM featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager();
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) featureManager.getFeature("ai_engine_ready", bool)).booleanValue();
            Boolean bool2 = Boolean.TRUE;
            boolean zBooleanValue2 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_result_empty", bool2)).booleanValue();
            boolean zBooleanValue3 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_same_room", bool)).booleanValue();
            boolean zBooleanValue4 = ((Boolean) featureManager.getFeature("live_ai_load_more_inhibition_predict_will_slide", bool2)).booleanValue();
            LoadMoreConfig loadMoreConfig = LoadMoreConfig.INSTANCE;
            if (loadMoreConfig.isLoadMoreInhibitionDelayP1Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_1", bool)).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayP2Widget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_2", bool)).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayAllWidget() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_3", bool)).booleanValue()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (loadMoreConfig.isLoadMoreInhibitionDelayNextRoom() && ((Boolean) featureManager.getFeature("live_load_more_inhibition_delay_type_4", bool)).booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            String str2 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("ai_engine_ready", obj);
            if (!zBooleanValue2) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map.put("predict_result_empty", obj2);
            if (!zBooleanValue3) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("is_same_room", obj3);
            if (!zBooleanValue4) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("will_slide", obj4);
            if (!z) {
                obj5 = "0";
            } else {
                obj5 = ProfileManager.VERSION;
            }
            map.put("delay_type_1", obj5);
            if (!z2) {
                obj6 = "0";
            } else {
                obj6 = ProfileManager.VERSION;
            }
            map.put("delay_type_2", obj6);
            if (!z3) {
                obj7 = "0";
            } else {
                obj7 = ProfileManager.VERSION;
            }
            map.put("delay_type_3", obj7);
            if (!z4) {
                str2 = "0";
            }
            map.put("delay_type_4", str2);
            map.put("live_load_more_inhibition_setting", LIVE_LOAD_MORE_INHIBITION.INSTANCE.getValue().toString());
            map.put("live_ai_load_more_inhibition_setting", c274490Aia.getValue().toString());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_load_more_inhibition", map, C274780Aj3.class, Room.class);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LJIIIIZZ(Map map) {
        InterfaceC912590ZkM featureManager;
        C461801kD.LIZIZ(map);
        if (ServiceManager.getService(IFeatureService.class) != null && (featureManager = ((IFeatureService) ServiceManager.getService(IFeatureService.class)).getFeatureManager()) != null) {
            LongSparseArray longSparseArray = (LongSparseArray) featureManager.getFeature("live_room_type", new LongSparseArray());
            LongSparseArray longSparseArray2 = (LongSparseArray) featureManager.getFeature("room_tag_array_level1", new LongSparseArray());
            LongSparseArray longSparseArray3 = (LongSparseArray) featureManager.getFeature("room_tag_array_level2", new LongSparseArray());
            LongSparseArray longSparseArray4 = (LongSparseArray) featureManager.getFeature("room_tag_array_level3", new LongSparseArray());
            for (Map.Entry entry : map.entrySet()) {
                ArrayList arrayList = new ArrayList();
                if (((C361801Lx) entry.getValue()).LIZ() != null) {
                    for (C01M0 c01m0 : ((C361801Lx) entry.getValue()).LIZ()) {
                        arrayList.add(Long.valueOf(c01m0.LIZJ()));
                        String strValueOf = String.valueOf(c01m0.LIZ());
                        strValueOf.getClass();
                        switch (strValueOf.hashCode()) {
                            case 49:
                                if (strValueOf.equals(ProfileManager.VERSION)) {
                                    longSparseArray2.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                if (strValueOf.equals("2")) {
                                    longSparseArray3.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                            case 51:
                                if (strValueOf.equals("3")) {
                                    longSparseArray4.put(((Long) entry.getKey()).longValue(), Long.valueOf(c01m0.LIZJ()));
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                }
                longSparseArray.put(((Long) entry.getKey()).longValue(), TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
            }
            FeatureType featureType = FeatureType.MONITOR;
            featureManager.LJIILL("live_room_type", longSparseArray, featureType);
            featureManager.LJIILL("room_tag_array_level1", longSparseArray2, featureType);
            featureManager.LJIILL("room_tag_array_level2", longSparseArray3, featureType);
            featureManager.LJIILL("room_tag_array_level3", longSparseArray4, featureType);
        }
    }

    public C271550Adq(C272160Aep c272160Aep, C272400AfD c272400AfD, LiveUserBehaviorComponent liveUserBehaviorComponent) {
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        this.LJIIIIZZ = iAiService;
        if (iAiService != null) {
            iAiService.getHarService();
        }
        if (iAiService != null) {
            iAiService.getOhrService();
        }
        this.LJIIJ = C275310Aju.LIZ.getValue();
        LIVE_DRAW_TOUCH_EVENT_OPT.INSTANCE.getValue();
        this.LJI = c272160Aep;
        this.LJII = c272400AfD;
        this.LJIIIZ = null;
    }
}
