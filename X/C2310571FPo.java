package X;

import O.O;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.NullValueException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgNewFeedPendant;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310571FPo {
    public static String LIZ = "";
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static boolean LIZIZ(UgAwemeActivitySetting ugAwemeActivitySetting) {
        Long startTime;
        Long endTime = null;
        if (ugAwemeActivitySetting == null) {
            startTime = null;
        } else {
            try {
                startTime = ugAwemeActivitySetting.getStartTime();
                endTime = ugAwemeActivitySetting.getEndTime();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.PendantMobHelper", "isInServerTime", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return SpecActUtilImpl.LIZIZ().LIZ(startTime, endTime, "活动挂件");
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, JSONObject jSONObject) {
        for (Map.Entry<String, Object> entry : JsonExtKt.toMap(jSONObject).entrySet()) {
            eventMapBuilder.appendParam(entry.getKey(), entry.getValue().toString());
        }
    }

    public static void LJFF(int i, String actId) {
        Intrinsics.checkNotNullParameter(actId, "actId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("act_id", actId);
        eventMapBuilderNewBuilder.appendParam("code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_pendant_setting_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobSettingCheckEvent", "(Ljava/lang/String;I)V", "0");
    }

    public static void LJ(int i, FragmentActivity context, String actId) {
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(context, "context");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("act_id", actId);
        eventMapBuilderNewBuilder.appendParam("code", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_pendant_resource_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobResourceLoadEvent", "(Ljava/lang/String;ILandroid/content/Context;)V", "0");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LuckyActivityStageManager.INSTANCE.getClass();
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(context, i, "pendant_resource_load", linkedHashMap);
    }

    public static void LIZJ(UgAwemeActivitySetting ugAwemeActivitySetting, FragmentActivity fragmentActivity, String enterFrom, ResourceMaterial resourceMaterial, C1FPV stateViewModel, C1FPK c1fpk) {
        boolean z;
        String activityId;
        String aid;
        String str;
        String id;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        String text;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(stateViewModel, "stateViewModel");
        if (c1fpk != null && !c1fpk.getCollapsed()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (ugAwemeActivitySetting == null) {
            activityId = "";
        } else {
            try {
                activityId = ugAwemeActivitySetting.getActivityId();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.PendantMobHelper", "mobEnterActivityPageEvent", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            }
            if (activityId == null) {
                activityId = "";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
        if (awemeAl1 == null || (aid = awemeAl1.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        if (z && !UniversalPendantManager.f12746J) {
            str = "big";
        } else {
            str = "small";
        }
        eventMapBuilderNewBuilder.appendParam("decoration_type", str);
        String cycleId = null;
        C2310651FPw.LIZ(eventMapBuilderNewBuilder, fragmentActivity, false, null, 6);
        if (resourceMaterial != null) {
            cycleId = resourceMaterial.getCycleId();
        }
        eventMapBuilderNewBuilder.appendParam("rid", cycleId);
        if (resourceMaterial == null || (id = resourceMaterial.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("material_id", id);
        if (resourceMaterial != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null && (text = defaultContent.getText()) != null) {
            str2 = text;
        }
        eventMapBuilderNewBuilder.appendParam("text", str2);
        LuckyActivityStageManager.INSTANCE.getClass();
        LIZ(eventMapBuilderNewBuilder, LuckyActivityStageManager.LJ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_activity_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobEnterActivityPageEvent", "(Lcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/ss/android/ugc/aweme/global/config/settings/pojo/ResourceMaterial;Lcom/ss/android/ugc/aweme/specact/pendant/viewmodel/UniversalPendantStateViewModel;Lcom/ss/android/ugc/aweme/specact/pendant/UniversalPendantView;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[PHI: r1
      0x0029: PHI (r1v1 int) = (r1v0 int), (r1v10 int) binds: [B:14:0x0026, B:8:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r9, androidx.fragment.app.FragmentActivity r10, java.lang.String r11, com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial r12, X.C1FPV r13, X.C1FPK r14) {
        /*
            java.lang.String r0 = "fragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "stateViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r3 = 1
            if (r14 == 0) goto L25
            boolean r0 = r14.getTimeLimitState()
            if (r0 != r3) goto L25
            r1 = 1
        L19:
            boolean r0 = r14.getCollapsed()
            if (r0 != 0) goto L29
            r8 = 1
        L20:
            java.lang.String r5 = ""
            if (r9 == 0) goto L3e
            goto L2b
        L25:
            r1 = 0
            if (r14 == 0) goto L29
            goto L19
        L29:
            r8 = 0
            goto L20
        L2b:
            java.lang.String r4 = r9.getActivityId()     // Catch: com.bytedance.ies.NullValueException -> L32
            if (r4 != 0) goto L3f
            goto L3e
        L32:
            r7 = move-exception
            java.lang.String r6 = "c.s.a.u.aw.spe.pen1.man.PendantMobHelper"
            java.lang.String r4 = "mobWidgetShowEvent"
            java.lang.String r2 = "com/bytedance/ies/NullValueException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r4, r2, r0)
        L3e:
            r4 = r5
        L3f:
            java.lang.String r6 = "homepage_widget_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C2002107m4.al1(r10)
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L52
            r5 = r0
        L52:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r11)
            java.lang.String r0 = "activity_id"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "if_temp"
            r2.appendParam(r0, r1)
            if (r8 == 0) goto Lb2
            java.lang.String r1 = "big"
        L6a:
            java.lang.String r0 = "decoration_type"
            r2.appendParam(r0, r1)
            if (r12 == 0) goto Lb0
            java.lang.String r1 = r12.getCycleId()
        L75:
            java.lang.String r0 = "rid"
            r2.appendParam(r0, r1)
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial> r0 = r13.a
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial r0 = (com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial) r0
            if (r0 == 0) goto Lae
            int r1 = r0.getPendantType()
            r0 = 3
            if (r1 != r0) goto Lae
        L8b:
            java.lang.String r0 = "if_3d_dynamic"
            r2.appendParam(r0, r3)
            com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager r0 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.INSTANCE
            r0.getClass()
            org.json.JSONObject r0 = com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager.LJ()
            LIZ(r2, r0)
            java.util.Map r7 = r2.builder()
            java.lang.String r8 = "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper"
            java.lang.String r9 = "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper"
            java.lang.String r10 = "mobWidgetShowEvent"
            java.lang.String r11 = "(Lcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/ss/android/ugc/aweme/global/config/settings/pojo/ResourceMaterial;Lcom/ss/android/ugc/aweme/specact/pendant/viewmodel/UniversalPendantStateViewModel;Lcom/ss/android/ugc/aweme/specact/pendant/UniversalPendantView;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            return
        Lae:
            r3 = 0
            goto L8b
        Lb0:
            r1 = 0
            goto L75
        Lb2:
            java.lang.String r1 = "small"
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2310571FPo.LJII(com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting, androidx.fragment.app.FragmentActivity, java.lang.String, com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial, X.1FPV, X.1FPK):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01be A[PHI: r13
      0x01be: PHI (r13v1 boolean) = (r13v0 boolean), (r13v4 boolean) binds: [B:104:0x01ba, B:8:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(boolean r18, boolean r19, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting r20, androidx.fragment.app.FragmentActivity r21, java.lang.String r22, com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial r23, X.C1FPV r24, X.C1FPK r25, X.InterfaceC2310731FQe r26) {
        /*
            Method dump skipped, instructions count: 449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2310571FPo.LJI(boolean, boolean, com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting, androidx.fragment.app.FragmentActivity, java.lang.String, com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial, X.1FPV, X.1FPK, X.1FQe):void");
    }

    public static void LIZLLL(String repoKey, UgAwemeActivitySetting ugAwemeActivitySetting, FragmentActivity fragmentActivity, String enterFrom, String resourceMaterialId, String cycleId, int i, int i2, int i3, int i4) {
        String activityId;
        String aid;
        UgNewFeedPendant newFeedPendant;
        List<ResourceMaterial> resourceMaterialList;
        Intrinsics.checkNotNullParameter(repoKey, "repoKey");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(resourceMaterialId, "resourceMaterialId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        Set<String> set = LIZIZ;
        if (set.contains(repoKey)) {
            CampaignLogger.INSTANCE.e("selector", O.C("mobFrequencyLimit: 已经上报过该id的频控埋点，本次不上报，material id = ", resourceMaterialId, "，repoKey = ", repoKey));
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(repoKey)) {
            set.add(repoKey);
        }
        String str = "";
        if (ugAwemeActivitySetting == null) {
            activityId = "";
        } else {
            try {
                activityId = ugAwemeActivitySetting.getActivityId();
            } catch (NullValueException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.man.PendantMobHelper", "mobFrequencyLimit", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
            }
            if (activityId == null) {
                activityId = "";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
        if (awemeAl1 == null || (aid = awemeAl1.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        eventMapBuilderNewBuilder.appendParam("rid", cycleId);
        eventMapBuilderNewBuilder.appendParam("material_id", resourceMaterialId);
        eventMapBuilderNewBuilder.appendParam("controlled_type", i);
        eventMapBuilderNewBuilder.appendParam("controlled_z", i2);
        eventMapBuilderNewBuilder.appendParam("controlled_y", i4);
        eventMapBuilderNewBuilder.appendParam("controlled_n", i3);
        if (StringExtKt.isNotNullOrEmpty(resourceMaterialId) && ugAwemeActivitySetting != null && (newFeedPendant = ugAwemeActivitySetting.getNewFeedPendant()) != null && (resourceMaterialList = newFeedPendant.getResourceMaterialList()) != null) {
            Iterator<T> it = resourceMaterialList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ResourceMaterial resourceMaterial = (ResourceMaterial) it.next();
                if (Intrinsics.areEqual(resourceMaterialId, resourceMaterial.getId())) {
                    String activityName = resourceMaterial.getActivityName();
                    if (activityName != null) {
                        str = activityName;
                    }
                }
            }
        }
        eventMapBuilderNewBuilder.appendParam("activity_name", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_decoration_controlled", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "com.ss.android.ugc.aweme.specact.pendant.manager.PendantMobHelper", "mobFrequencyLimit", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/global/config/settings/pojo/UgAwemeActivitySetting;Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIII)V", "0");
    }
}
