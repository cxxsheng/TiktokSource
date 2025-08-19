package X;

import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService;
import com.ss.android.ugc.aweme.memories.publish.MemoriesIntentExtKt$initEditEnv$1;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.ClickFrom;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LocalThemeVideoMemoryAweme;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MementoExtKt;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesPublishSettings;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Mob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.PublishConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.UIConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStructHelper;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.ToolThemeVideoSupportTemplate;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0m6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387730m6i {
    /* JADX WARN: Removed duplicated region for block: B:87:0x0530  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer r122, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig r123, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource r124, java.lang.String r125, java.util.ArrayList r126) {
        /*
            Method dump skipped, instructions count: 2228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1387730m6i.LIZ(com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig, com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesSource, java.lang.String, java.util.ArrayList):void");
    }

    public static final String LIZJ(ArrayList<Memento> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (C0L89.LIZLLL(arrayList)) {
            return null;
        }
        if (C0L89.LIZJ(arrayList)) {
            return "slideshow";
        }
        if (C0L89.LIZIZ(arrayList)) {
            return "multi_photo";
        }
        if (arrayList.size() <= 1 || arrayList.isEmpty()) {
            return null;
        }
        Iterator<Memento> it = arrayList.iterator();
        while (it.hasNext()) {
            if (MementoExtKt.isVideo(it.next())) {
                if (!ToolThemeVideoSupportTemplate.LIZ()) {
                    return null;
                }
                return "sound_sync";
            }
        }
        return null;
    }

    public static final CreationData LIZIZ(InfiniComposer infiniComposer, LaunchConfig launchConfig, ArrayList<Memento> mementos, MemoriesPublishSettings publishSettings, String creationId) {
        String strLJ;
        String strLJ2;
        String enterMethod;
        String strLJ3;
        Aweme playerAweme;
        LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme;
        int i;
        int i2;
        UIConfig ui;
        String playerTitle;
        boolean z;
        boolean z2;
        boolean z3;
        String strLJ4;
        int iIntValue;
        String activityVideoType;
        Integer intOrNull;
        String activityMobJson;
        String shootEnterFrom;
        String strLJ5;
        String enterMethod2;
        String strLJ6;
        String enterFrom;
        String shootWay;
        String strLJ7;
        MemoriesThemeVideoServerInfo serverInfo;
        MemoriesThemeVideoServerInfo serverInfo2;
        String shootEnterFrom2;
        String enterFrom2;
        String shootWay2;
        String activityMobJson2;
        String activityVideoType2;
        int iIntValue2;
        ArrayList<String> hashtagList;
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        Intrinsics.checkNotNullParameter(mementos, "mementos");
        Intrinsics.checkNotNullParameter(publishSettings, "publishSettings");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Aweme playerAweme2 = null;
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesIntentExtKt$initEditEnv$1(null), 2, null);
        Intent intent = new Intent();
        PublishModel publishModel = new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        PublishConfig publishConfig = launchConfig.getPublishConfig();
        Memento memento = (Memento) CollectionsKt___CollectionsKt.firstOrNull((List) mementos);
        if (memento != null) {
            playerAweme2 = memento.getPlayerAweme();
        }
        String str = "";
        if (publishConfig != null && (hashtagList = publishConfig.getHashtagList()) != null) {
            StringBuilder sb = new StringBuilder("");
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = hashtagList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str2 = next;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('#');
                sb2.append(str2);
                String strRelease = StringBuilderCache.release(sb2);
                arrayList.add(new Triple(str2, Integer.valueOf(sb.length()), Integer.valueOf(sb.length() + strRelease.length())));
                sb.append(" ");
                sb.append(strRelease);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            publishModel.setText(StringsKt__StringsKt.trimStart((CharSequence) string).toString());
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Triple triple = (Triple) it2.next();
                arrayList2.add(AVTextExtraStructHelper.LIZLLL(((Number) triple.getSecond()).intValue(), ((Number) triple.getThird()).intValue(), (String) triple.getFirst()));
            }
            publishModel.setTextExtra(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
            intent.putExtra("extra_publish_model", (Parcelable) publishModel);
        }
        if (playerAweme2 instanceof LocalThemeVideoMemoryAweme) {
            LocalThemeVideoMemoryAweme localThemeVideoMemoryAweme2 = (LocalThemeVideoMemoryAweme) playerAweme2;
            String title = localThemeVideoMemoryAweme2.getServerInfo().getTitle();
            if (title != null && title.length() != 0) {
                StringBuilder sb3 = new StringBuilder("");
                ArrayList arrayList3 = new ArrayList();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('#');
                String title2 = localThemeVideoMemoryAweme2.getServerInfo().getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                sb4.append(title2);
                sb4.append(' ');
                String strRelease2 = StringBuilderCache.release(sb4);
                String title3 = localThemeVideoMemoryAweme2.getServerInfo().getTitle();
                if (title3 == null) {
                    title3 = "";
                }
                arrayList3.add(new Triple(title3, Integer.valueOf(sb3.length()), Integer.valueOf(sb3.length() + strRelease2.length())));
                sb3.append(" ");
                sb3.append(strRelease2);
                String string2 = sb3.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                publishModel.setText(StringsKt__StringsKt.trimStart((CharSequence) string2).toString());
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Triple triple2 = (Triple) it3.next();
                    arrayList4.add(AVTextExtraStructHelper.LIZLLL(((Number) triple2.getSecond()).intValue(), ((Number) triple2.getThird()).intValue(), (String) triple2.getFirst()));
                }
                publishModel.setTextExtra(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                intent.putExtra("extra_publish_model", (Parcelable) publishModel);
            }
        }
        Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
        anchor.setType(13056);
        anchor.setTitle("往日回忆");
        anchor.setContent("{}");
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://lf3-static.bytednsdoc.com/obj/eden-cn/nulogeh7kyhdkl/past_memory_anchor_icon_test.png?x-resource-account=public"));
        anchor.setIcon(urlModel);
        anchor.setSource(3);
        anchor.setFrom("outer_add");
        CommerceModel commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        commerceModel.setAnchor(anchor);
        intent.putExtra("EXTRA_PUBLISH_COMMERCE_MODEL", (Serializable) commerceModel);
        PublishConfig publishConfig2 = launchConfig.getPublishConfig();
        if (publishConfig2 != null && (activityVideoType2 = publishConfig2.getActivityVideoType()) != null) {
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(activityVideoType2);
            if (intOrNull2 != null) {
                iIntValue2 = intOrNull2.intValue();
            } else {
                iIntValue2 = -1;
            }
            intent.putExtra("activity_video_type", iIntValue2);
        }
        Mob mob = launchConfig.getMob();
        if (mob != null && (activityMobJson2 = mob.getActivityMobJson()) != null) {
            intent.putExtra("activity_mob_json", activityMobJson2);
        }
        String strLIZJ = LIZJ(mementos);
        Mob mob2 = launchConfig.getMob();
        String str3 = "self_share";
        if (mob2 == null || (shootWay2 = mob2.getShootWay()) == null || (strLJ = C0L89.LJ(shootWay2)) == null) {
            strLJ = "self_share";
        }
        intent.putExtra("shoot_way", strLJ);
        Mob mob3 = launchConfig.getMob();
        String str4 = "flashback";
        if (mob3 == null || (enterFrom2 = mob3.getEnterFrom()) == null || (strLJ2 = C0L89.LJ(enterFrom2)) == null) {
            strLJ2 = "flashback";
        }
        intent.putExtra("enter_from", strLJ2);
        Mob mob4 = launchConfig.getMob();
        if (mob4 == null || (enterMethod = mob4.getEnterMethod()) == null) {
            enterMethod = "";
        }
        intent.putExtra("enter_method", enterMethod);
        Mob mob5 = launchConfig.getMob();
        if (mob5 == null || (shootEnterFrom2 = mob5.getShootEnterFrom()) == null || (strLJ3 = C0L89.LJ(shootEnterFrom2)) == null) {
            strLJ3 = "flashback";
        }
        intent.putExtra("shoot_enter_from", strLJ3);
        intent.putExtra("today_in_past", ProfileManager.VERSION);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setShootWay(strLJ);
        editReportModel.setEnterFrom(strLJ2);
        editReportModel.setEnterMethod(enterMethod);
        editReportModel.setShootEnterFrom(strLJ3);
        editReportModel.setContentSource("upload");
        editReportModel.setContentType(strLIZJ);
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        C702680RaZ.LJIIIIZZ(intent, editReportModel);
        String id = null;
        MemoriesMobModel memoriesMobModel = new MemoriesMobModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        Memento memento2 = (Memento) CollectionsKt___CollectionsKt.firstOrNull((List) mementos);
        if (memento2 != null) {
            playerAweme = memento2.getPlayerAweme();
        } else {
            playerAweme = null;
        }
        if (playerAweme instanceof LocalThemeVideoMemoryAweme) {
            localThemeVideoMemoryAweme = (LocalThemeVideoMemoryAweme) playerAweme;
        } else {
            localThemeVideoMemoryAweme = null;
        }
        if (mementos.isEmpty()) {
            i = 0;
        } else {
            Iterator<Memento> it4 = mementos.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (MementoExtKt.isAweme(it4.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        memoriesMobModel.setAwemeMementoCount(Integer.valueOf(i));
        if (mementos.isEmpty()) {
            i2 = 0;
        } else {
            Iterator<Memento> it5 = mementos.iterator();
            i2 = 0;
            while (it5.hasNext()) {
                if (MementoExtKt.isLocal(it5.next()) && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        memoriesMobModel.setLocalMementoCount(Integer.valueOf(i2));
        memoriesMobModel.setMemoriesScene(MemoriesPlayerMob.LJJIIZI(launchConfig));
        memoriesMobModel.setEnterMethod(publishSettings.getEnterEditMethod().getFrom());
        if (localThemeVideoMemoryAweme != null && (serverInfo2 = localThemeVideoMemoryAweme.getServerInfo()) != null) {
            id = serverInfo2.getId();
        }
        memoriesMobModel.setTopicId(id);
        if ((localThemeVideoMemoryAweme == null || (serverInfo = localThemeVideoMemoryAweme.getServerInfo()) == null || (playerTitle = serverInfo.getTitle()) == null) && ((ui = launchConfig.getUi()) == null || (playerTitle = ui.getPlayerTitle()) == null)) {
            playerTitle = "往年今日";
        }
        memoriesMobModel.setTheme(playerTitle);
        if (localThemeVideoMemoryAweme != null) {
            z = true;
        } else {
            z = false;
        }
        memoriesMobModel.setMemoriesRecall(Boolean.valueOf(z));
        if (!mementos.isEmpty()) {
            Iterator<Memento> it6 = mementos.iterator();
            while (it6.hasNext()) {
                Aweme playerAweme3 = it6.next().getPlayerAweme();
                if (playerAweme3 != null && playerAweme3.pastMemorySubType == 7) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        memoriesMobModel.setContainSpecificReview(Boolean.valueOf(z2));
        memoriesMobModel.setEntranceStoryCategory("memories");
        if (publishSettings.getEnterEditMethod() == ClickFrom.ENTER_FROM_CLICK_TEMPLATE_EDIT_PUBLISH) {
            z3 = true;
        } else {
            z3 = false;
        }
        memoriesMobModel.setEnterThemeVideoAdjustPage(Boolean.valueOf(z3));
        ArrayList arrayList5 = new ArrayList();
        Iterator<Memento> it7 = mementos.iterator();
        while (it7.hasNext()) {
            String entranceTitle = it7.next().getEntranceTitle();
            if (entranceTitle != null) {
                arrayList5.add(entranceTitle);
            }
        }
        memoriesMobModel.setSelectEntranceTitle(arrayList5);
        ArrayList arrayList6 = new ArrayList();
        Iterator<Memento> it8 = mementos.iterator();
        while (it8.hasNext()) {
            String entranceTheme = it8.next().getEntranceTheme();
            if (entranceTheme != null) {
                arrayList6.add(entranceTheme);
            }
        }
        memoriesMobModel.setSelectStoryCategory(arrayList6);
        intent.putExtra("memories_mob_model", (Parcelable) memoriesMobModel);
        intent.putExtra("origin", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        intent.putExtra("extra_edit_start_activity_time", jCurrentTimeMillis);
        intent.putExtra("extra_start_enter_edit_page", jCurrentTimeMillis);
        intent.putExtra("creation_id", creationId);
        C2268221DjV.LIZ().LJJLIIJ();
        CreationData creationData = (CreationData) MemoriesComposerBridgeService.LIZ.buildCreationDataFromComposer(infiniComposer, intent);
        creationData.getEditReportModel().setContentSource("upload");
        EditReportModel editReportModel2 = creationData.getEditReportModel();
        Mob mob6 = launchConfig.getMob();
        if (mob6 != null && (shootWay = mob6.getShootWay()) != null && (strLJ7 = C0L89.LJ(shootWay)) != null) {
            str3 = strLJ7;
        }
        editReportModel2.setShootWay(str3);
        EditReportModel editReportModel3 = creationData.getEditReportModel();
        Mob mob7 = launchConfig.getMob();
        if (mob7 == null || (enterFrom = mob7.getEnterFrom()) == null || (strLJ4 = C0L89.LJ(enterFrom)) == null) {
            strLJ4 = "flashback";
        }
        editReportModel3.setEnterFrom(strLJ4);
        String strLIZJ2 = LIZJ(mementos);
        if (strLIZJ2 != null && (strLJ6 = C0L89.LJ(strLIZJ2)) != null) {
            creationData.getEditReportModel().setContentType(strLJ6);
        }
        EditReportModel editReportModel4 = creationData.getEditReportModel();
        Mob mob8 = launchConfig.getMob();
        if (mob8 != null && (enterMethod2 = mob8.getEnterMethod()) != null) {
            str = enterMethod2;
        }
        editReportModel4.setEnterMethod(str);
        EditReportModel editReportModel5 = creationData.getEditReportModel();
        Mob mob9 = launchConfig.getMob();
        if (mob9 != null && (shootEnterFrom = mob9.getShootEnterFrom()) != null && (strLJ5 = C0L89.LJ(shootEnterFrom)) != null) {
            str4 = strLJ5;
        }
        editReportModel5.setShootEnterFrom(str4);
        Mob mob10 = launchConfig.getMob();
        if (mob10 != null && (activityMobJson = mob10.getActivityMobJson()) != null && (!StringsKt__StringsKt.isBlank(activityMobJson))) {
            creationData.getEditReportModel().setActivityMobJson(activityMobJson);
        }
        EditContextModel editContextModel = creationData.getEditContextModel();
        PublishConfig publishConfig3 = launchConfig.getPublishConfig();
        if (publishConfig3 != null && (activityVideoType = publishConfig3.getActivityVideoType()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(activityVideoType)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        editContextModel.setActivityVideoType(iIntValue);
        return creationData;
    }
}
