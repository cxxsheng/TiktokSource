package X;

import O.O;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.GuideTrackParamBlackListConfig;
import com.ss.android.ugc.aweme.basic.experiment.NearbyGeneralBubbleSetting;
import com.ss.android.ugc.aweme.basic.experiment.NearbyGuideTrackParamBlackListSetting;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.GuideScene;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyByteSyncGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleDoubleCheckManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0c8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004600c8l {
    public static final int LIZLLL() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (mainActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) mainActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return 0;
        }
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (!NearbyGeneralBubbleManager.LJIIZILJ(fragmentActivity, false)) {
            return 0;
        }
        if (NearbyGeneralBubbleManager.LJIILLIIL(fragmentActivity, false)) {
            return 1;
        }
        return 2;
    }

    public static final boolean LJI(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        long jLongValue;
        if (nearbyGeneralBubbleStruct == null) {
            return false;
        }
        Long redDotRemoveTimestamp = nearbyGeneralBubbleStruct.getRedDotRemoveTimestamp();
        if (redDotRemoveTimestamp != null) {
            jLongValue = redDotRemoveTimestamp.longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jLongValue != 0 && jLongValue <= jCurrentTimeMillis) {
            return false;
        }
        return true;
    }

    public static final boolean LJII(NearbyGeneralBubbleStruct bubbleStruct) {
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        if (C979750bUg.LJ(bubbleStruct.getPageType(), 0) == NearbyPageType.TAB_GROUP_BUY) {
            if (C2401111IsM.LIZIZ.z7()) {
                return C980830bWQ.LIZ();
            }
            return C980830bWQ.LIZIZ();
        }
        return C980830bWQ.LIZIZ();
    }

    public static final boolean LJFF(NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        if (nearbyGeneralBubbleStruct == null) {
            return false;
        }
        Keva keva = C1003980c7l.LIZ;
        Map<Integer, Integer> avoidOtherBubbleType = nearbyGeneralBubbleStruct.getAvoidOtherBubbleType();
        long j = 0;
        boolean z = true;
        if (avoidOtherBubbleType != null && (!avoidOtherBubbleType.isEmpty())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Map.Entry<Integer, Integer> entry : avoidOtherBubbleType.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                int iIntValue2 = entry.getValue().intValue();
                long j2 = C983070ba2.LJ.getLong(String.valueOf(iIntValue), j);
                if (j2 != j) {
                    long jLJIIJ = C1003980c7l.LJIIJ(iIntValue2, jCurrentTimeMillis);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isPassAvoidCondition: avoidBubbleType:");
                    sb.append(iIntValue);
                    sb.append(",avoidZeroTimeStamp:");
                    sb.append(jLJIIJ);
                    sb.append(", lastShowTime:");
                    sb.append(j2);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb));
                    if (jLJIIJ <= j2) {
                        return false;
                    }
                }
                j = 0;
            }
        }
        Map<Integer, Integer> avoidOtherBubbleTypeSec = nearbyGeneralBubbleStruct.getAvoidOtherBubbleTypeSec();
        if (avoidOtherBubbleTypeSec != null && (!avoidOtherBubbleTypeSec.isEmpty())) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            for (Map.Entry<Integer, Integer> entry2 : avoidOtherBubbleTypeSec.entrySet()) {
                int iIntValue3 = entry2.getKey().intValue();
                long jLongValue = entry2.getValue().longValue() * 1000;
                long j3 = C983070ba2.LJ.getLong(String.valueOf(iIntValue3), 0L);
                if (j3 != 0) {
                    long j4 = jCurrentTimeMillis2 - jLongValue;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("isPassAvoidCondition: avoidBubbleType:");
                    sb2.append(iIntValue3);
                    sb2.append(",avoidZeroTimeStamp:");
                    sb2.append(j4);
                    sb2.append(", lastShowTime:");
                    sb2.append(j3);
                    CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", StringBuilderCache.release(sb2));
                    if (j4 <= j3) {
                        return false;
                    }
                }
                z = true;
            }
        }
        return z;
    }

    public static final boolean LIZIZ(NearbyGeneralBubbleStruct bubbleStruct) {
        boolean z;
        String bubbleText;
        List<NearbyGeneralBubbleFrequencyBean> freqKeyArray;
        String dotText;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        String bubbleId = bubbleStruct.getBubbleId();
        if (bubbleId == null || bubbleId.length() == 0 || bubbleStruct.getType() == null) {
            return false;
        }
        String limitUid = bubbleStruct.getLimitUid();
        if (limitUid != null && limitUid.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        int iIntValue = -1;
        if (!z && (Intrinsics.areEqual(bubbleStruct.getLimitUid(), "0") || !TextUtils.equals(AccountProxyService.userService().getCurUserId(), bubbleStruct.getLimitUid()))) {
            C1004930c9I c1004930c9I = new C1004930c9I();
            Integer type = bubbleStruct.getType();
            if (type != null) {
                iIntValue = type.intValue();
            }
            c1004930c9I.LIZ = iIntValue;
            c1004930c9I.LIZIZ = false;
            c1004930c9I.LIZJ = "reason_uid_limited";
            c1004930c9I.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
            c1004930c9I.LJIIIZ = bubbleStruct;
            C1004750c90.LIZIZ(c1004930c9I.LIZ());
            return false;
        }
        String limitDid = bubbleStruct.getLimitDid();
        if (limitDid != null && limitDid.length() != 0 && (Intrinsics.areEqual(bubbleStruct.getLimitDid(), "0") || !TextUtils.equals(AppLog.getServerDeviceId(), bubbleStruct.getLimitDid()))) {
            C1004930c9I c1004930c9I2 = new C1004930c9I();
            Integer type2 = bubbleStruct.getType();
            if (type2 != null) {
                iIntValue = type2.intValue();
            }
            c1004930c9I2.LIZ = iIntValue;
            c1004930c9I2.LIZIZ = false;
            c1004930c9I2.LIZJ = "reason_did_limited";
            c1004930c9I2.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
            c1004930c9I2.LJIIIZ = bubbleStruct;
            C1004750c90.LIZIZ(c1004930c9I2.LIZ());
            return false;
        }
        Integer bubbleAction = bubbleStruct.getBubbleAction();
        int value = NearbyGeneralBubbleAction.ACTION_HIDE_BUBBLE.getValue();
        if (bubbleAction != null && bubbleAction.intValue() == value) {
            return true;
        }
        Integer bubbleAction2 = bubbleStruct.getBubbleAction();
        int value2 = NearbyGeneralBubbleAction.ACTION_UPDATE_DOT.getValue();
        if (bubbleAction2 != null && bubbleAction2.intValue() == value2) {
            Integer sceneType = bubbleStruct.getSceneType();
            if (sceneType != null && sceneType.intValue() > 0) {
                return true;
            }
        } else {
            Integer bubbleAction3 = bubbleStruct.getBubbleAction();
            int value3 = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction3 != null && bubbleAction3.intValue() == value3) {
                if (bubbleStruct.getDotStyle() == null) {
                    return false;
                }
                Integer dotStyle = bubbleStruct.getDotStyle();
                int value4 = NearbyGeneralDotStyle.STYLE_NORMAL.getValue();
                if ((dotStyle == null || dotStyle.intValue() != value4) && ((dotText = bubbleStruct.getDotText()) == null || dotText.length() == 0)) {
                    return false;
                }
            } else {
                Integer bubbleAction4 = bubbleStruct.getBubbleAction();
                int value5 = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
                if (bubbleAction4 == null || bubbleAction4.intValue() != value5 || (bubbleText = bubbleStruct.getBubbleText()) == null || bubbleText.length() == 0 || (freqKeyArray = bubbleStruct.getFreqKeyArray()) == null || freqKeyArray.isEmpty()) {
                    return false;
                }
            }
        }
        if (bubbleStruct.getScene() != null) {
            return true;
        }
        return false;
    }

    public static final void LIZ(EventMapBuilder eventMapBuilder, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (nearbyGeneralBubbleStruct != null) {
            if (nearbyGeneralBubbleStruct.getMessageGetTime() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - nearbyGeneralBubbleStruct.getMessageGetTime();
                if (jCurrentTimeMillis > 0) {
                    eventMapBuilder.appendParam("duration_with_guide_receive", jCurrentTimeMillis);
                }
            }
            try {
                HashMap map = (HashMap) new Gson().fromJson(nearbyGeneralBubbleStruct.getExtraFeedTrackParam(), new TypeToken<HashMap<String, String>>() { // from class: X.089w
                }.getType());
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.gu.bub.gen1.nea39", "aneagenbubm", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "NearbyGeneralBubbleTag", O.C("ExtraFeedTrackParam error. ", th.getMessage()));
            }
        }
    }

    public static final Map<String, String> LIZJ(GuideScene scene, NearbyGeneralBubbleStruct bubbleStruct) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        HashMap map = new HashMap();
        map.put("life_guide_scene", scene.getValue());
        map.put("life_guide_bubble_id", String.valueOf(bubbleStruct.getBubbleId()));
        map.put("life_guide_bubble_action", String.valueOf(bubbleStruct.getBubbleAction()));
        map.put("life_guide_type", String.valueOf(bubbleStruct.getType()));
        map.put("life_guide_bubble_type_category", String.valueOf(bubbleStruct.getBubbleTypeCategory()));
        return map;
    }

    /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.util.HashMap, java.util.LinkedHashMap] */
    public static final NearbyGeneralBubbleStruct LJIIIIZZ(NearbyGeneralBubbleStruct bubbleStruct, String TAG) {
        int iIntValue;
        Long l;
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = (NearbyGeneralBubbleStruct) NearbyGeneralBubbleSetting.LIZ.getValue();
        if (nearbyGeneralBubbleStruct != null) {
            CrashlyticsWrapper.log(4, TAG, "have settings bubble struct data");
            bubbleStruct.updateSettingsParams(nearbyGeneralBubbleStruct);
        }
        Integer throttleTime = bubbleStruct.getThrottleTime();
        if (throttleTime != null && throttleTime.intValue() > 0 && (l = NearbyByteSyncGeneralBubbleManager.LIZ.get(bubbleStruct.getBubbleId())) != null && System.currentTimeMillis() < l.longValue() + (throttleTime.intValue() * 1000)) {
            CrashlyticsWrapper.log(4, TAG, "preAddBubbleProcess: is throttle bubble!");
            Integer type = bubbleStruct.getType();
            if (type != null) {
                int iIntValue2 = type.intValue();
                C1004930c9I c1004930c9I = new C1004930c9I();
                c1004930c9I.LIZ = iIntValue2;
                c1004930c9I.LIZIZ = false;
                c1004930c9I.LIZJ = "reason_repeat_bubble_msg";
                c1004930c9I.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
                c1004930c9I.LJIIIZ = bubbleStruct;
                C1004750c90.LIZIZ(c1004930c9I.LIZ());
            }
            return null;
        }
        if (NearbyGeneralBubbleDoubleCheckManager.LIZIZ) {
            C1004750c90.LIZ(false, bubbleStruct, "double_check_not_finish");
            CrashlyticsWrapper.log(4, TAG, "preAddBubbleProcess: double check not finish");
            return null;
        }
        bubbleStruct.setMessageGetTime(System.currentTimeMillis());
        if (bubbleStruct.getPageType() == 1 && !C2401111IsM.LIZIZ.z7() && bubbleStruct.getSubstitutePageType() == 1) {
            C1004930c9I c1004930c9I2 = new C1004930c9I();
            Integer type2 = bubbleStruct.getType();
            if (type2 != null) {
                iIntValue = type2.intValue();
            } else {
                iIntValue = -1;
            }
            c1004930c9I2.LIZ = iIntValue;
            c1004930c9I2.LIZIZ = false;
            c1004930c9I2.LIZJ = "groupon_tab_not_exist";
            c1004930c9I2.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
            c1004930c9I2.LJIIIZ = bubbleStruct;
            C1004750c90.LIZIZ(c1004930c9I2.LIZ());
            return null;
        }
        try {
            GuideTrackParamBlackListConfig guideTrackParamBlackListConfig = (GuideTrackParamBlackListConfig) NearbyGuideTrackParamBlackListSetting.LIZ.getValue();
            if (guideTrackParamBlackListConfig != null) {
                String extraFeedTrackParam = bubbleStruct.getExtraFeedTrackParam();
                if (extraFeedTrackParam != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = new Gson().fromJson(extraFeedTrackParam, (Type) Map.class);
                    if (guideTrackParamBlackListConfig.getFeedParamsKeys() != null) {
                        T element = objectRef.element;
                        Intrinsics.checkNotNullExpressionValue(element, "element");
                        ?? linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : ((Map) element).entrySet()) {
                            if (!r6.contains((String) entry.getKey())) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        objectRef.element = linkedHashMap;
                    }
                    if (guideTrackParamBlackListConfig.getFeedParamsValues() != null) {
                        T element2 = objectRef.element;
                        Intrinsics.checkNotNullExpressionValue(element2, "element");
                        ?? linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry2 : ((Map) element2).entrySet()) {
                            if (!r6.contains((String) entry2.getValue())) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        objectRef.element = linkedHashMap2;
                    }
                    bubbleStruct.setExtraFeedTrackParam(new Gson().toJson(objectRef.element));
                }
                String extraDiamondTrackParam = bubbleStruct.getExtraDiamondTrackParam();
                if (extraDiamondTrackParam != null) {
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = new Gson().fromJson(extraDiamondTrackParam, (Type) Map.class);
                    if (guideTrackParamBlackListConfig.getDiamondParamsKeys() != null) {
                        T element3 = objectRef2.element;
                        Intrinsics.checkNotNullExpressionValue(element3, "element");
                        ?? linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry entry3 : ((Map) element3).entrySet()) {
                            if (!r5.contains((String) entry3.getKey())) {
                                linkedHashMap3.put(entry3.getKey(), entry3.getValue());
                            }
                        }
                        objectRef2.element = linkedHashMap3;
                    }
                    if (guideTrackParamBlackListConfig.getDiamondParamsValues() != null) {
                        T element4 = objectRef2.element;
                        Intrinsics.checkNotNullExpressionValue(element4, "element");
                        ?? linkedHashMap4 = new LinkedHashMap();
                        for (Map.Entry entry4 : ((Map) element4).entrySet()) {
                            if (!r5.contains((String) entry4.getValue())) {
                                linkedHashMap4.put(entry4.getKey(), entry4.getValue());
                            }
                        }
                        objectRef2.element = linkedHashMap4;
                    }
                    bubbleStruct.setExtraDiamondTrackParam(new Gson().toJson(objectRef2.element));
                    return bubbleStruct;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.gu.bub.gen1.nea39", "pre1abubpr", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return bubbleStruct;
    }

    public static final void LJ(NearbyGeneralBubbleStruct bubbleStruct, String TAG, Function1<? super NearbyGeneralBubbleStruct, Unit> function) {
        Intrinsics.checkNotNullParameter(bubbleStruct, "bubbleStruct");
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(function, "function");
        C1267020iy1.LIZ(LIZJ(GuideScene.TRIGGER, bubbleStruct));
        Integer bubbleAction = bubbleStruct.getBubbleAction();
        int value = NearbyGeneralBubbleAction.ACTION_SHOW_BUBBLE.getValue();
        if (bubbleAction == null || bubbleAction.intValue() != value) {
            Integer bubbleAction2 = bubbleStruct.getBubbleAction();
            int value2 = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction2 == null || bubbleAction2.intValue() != value2) {
                Integer bubbleAction3 = bubbleStruct.getBubbleAction();
                int value3 = NearbyGeneralBubbleAction.ACTION_HIDE_BUBBLE.getValue();
                if (bubbleAction3 != null && bubbleAction3.intValue() == value3) {
                    NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                    NearbyGeneralBubbleManager.LJ(bubbleStruct);
                    return;
                }
                Integer bubbleAction4 = bubbleStruct.getBubbleAction();
                int value4 = NearbyGeneralBubbleAction.ACTION_UPDATE_DOT.getValue();
                if (bubbleAction4 == null || bubbleAction4.intValue() != value4) {
                    return;
                }
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
                NearbyGeneralBubbleManager.LJIL(bubbleStruct);
                return;
            }
        }
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJIIIIZZ = LJIIIIZZ(bubbleStruct, TAG);
        if (nearbyGeneralBubbleStructLJIIIIZZ != null) {
            int iIntValue = -1;
            if (C979750bUg.LJIIIIZZ(bubbleStruct.getPageType()) && !BaseMainPageExperimentHelper.LIZJ()) {
                C1004930c9I c1004930c9I = new C1004930c9I();
                Integer type = nearbyGeneralBubbleStructLJIIIIZZ.getType();
                if (type != null) {
                    iIntValue = type.intValue();
                }
                c1004930c9I.LIZ = iIntValue;
                c1004930c9I.LIZIZ = false;
                c1004930c9I.LIZJ = "reason_nearby_in_bottom";
                c1004930c9I.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
                c1004930c9I.LJIIIZ = bubbleStruct;
                C1004750c90.LIZIZ(c1004930c9I.LIZ());
                return;
            }
            if (LJII(bubbleStruct)) {
                C1004930c9I c1004930c9I2 = new C1004930c9I();
                Integer type2 = nearbyGeneralBubbleStructLJIIIIZZ.getType();
                if (type2 != null) {
                    iIntValue = type2.intValue();
                }
                c1004930c9I2.LIZ = iIntValue;
                c1004930c9I2.LIZIZ = false;
                c1004930c9I2.LIZJ = "reason_current_tab_is_nearby";
                c1004930c9I2.LJFF = Integer.valueOf(bubbleStruct.getAttribute());
                c1004930c9I2.LJIIIZ = bubbleStruct;
                C1004750c90.LIZIZ(c1004930c9I2.LIZ());
                return;
            }
            function.invoke(nearbyGeneralBubbleStructLJIIIIZZ);
        }
    }
}
