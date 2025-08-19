package X;

import Y.ACallableS0S0311000_38;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabPublishGuideComponent;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.generalpost.PastMemoryType;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerConfig;
import com.ss.ugc.aweme.sticker.QuickFlashStickerStyleType;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11EU, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11EU {
    public static final C11EU LIZ = new C11EU();

    public static Integer LJ(C11ET c11et) {
        JSONObject jSONObjectLJJIIJZLJL;
        String strLJFF = c11et.LJFF();
        if (strLJFF != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLJFF)) != null) {
            Lazy<Keva> lazy = ProfileTipManager.LIZLLL;
            String strOptString = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_type");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            return Integer.valueOf(C11EO.LIZLLL(strOptString, strOptString2));
        }
        return null;
    }

    public static String LIZLLL(String str) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<QuickFlashStickerConfig> quickFlashSticker;
        QuickFlashStickerConfig quickFlashStickerConfig;
        QuickFlashStickerStyleType flashStyleType;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("flash_mob_type");
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                return queryParameter;
            }
            String queryParameter2 = uri.getQueryParameter("config");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            if (!TextUtils.isEmpty(queryParameter2)) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(Uri.decode(queryParameter2)).optJSONObject("infini_editor");
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                GlobalStickersConfig globalStickers = ((EditorComposer) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EditorComposer.class)).getGlobalStickers();
                if (globalStickers != null && (quickFlashSticker = globalStickers.getQuickFlashSticker()) != null && (quickFlashStickerConfig = (QuickFlashStickerConfig) CollectionsKt___CollectionsKt.firstOrNull((List) quickFlashSticker)) != null && (flashStyleType = quickFlashStickerConfig.getFlashStyleType()) != null) {
                    String string = Integer.valueOf(flashStyleType.getValue()).toString();
                    if (string != null) {
                        return string;
                    }
                }
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos7", "gfla1mty", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C11ET c11et) {
        try {
            String strLJFF = c11et.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            JSONObject jSONObject = new JSONObject(strLJFF);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                eventMapBuilder.appendParam(next, jSONObject.optString(next));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos7", "apexp", "org/json/JSONException", ProfileManager.VERSION);
            PandaLog.LIZIZ("PostTabPublishGuideCom", ExceptionsKt__ExceptionsKt.stackTraceToString(e));
        }
    }

    public static void LIZJ(EventMapBuilder eventMapBuilder, C11ET c11et) {
        try {
            String strLJFF = c11et.LJFF();
            if (strLJFF == null) {
                strLJFF = "";
            }
            JSONObject jSONObject = new JSONObject(strLJFF);
            String strLIZ = C021A.LIZ("banner_type", jSONObject);
            if (!TextUtils.isEmpty(strLIZ)) {
                eventMapBuilder.appendParam("banner_type", strLIZ);
                if (c11et.LJI() == null) {
                    eventMapBuilder.appendParam("guide_id", C021A.LIZ("guide_id", jSONObject));
                }
                String strLIZ2 = C021A.LIZ("guide_title", jSONObject);
                if (!TextUtils.isEmpty(strLIZ2)) {
                    eventMapBuilder.appendParam("guide_title", strLIZ2);
                }
                eventMapBuilder.appendParam("flash_mob_type", LIZLLL(C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{c11et.LJIIJJI(), c11et.LJIIL()}))));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.uti.pos7", "appip", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, C11ET c11et) {
        C19501111Be c19501111BeLJIILLIIL;
        C19501111Be c19501111BeLJIILLIIL2;
        Map<String, String> mobParams;
        Set<Map.Entry<String, String>> setEntrySet;
        C19501111Be c19501111BeLJIILLIIL3 = c11et.LJIILLIIL();
        if ((c19501111BeLJIILLIIL3 != null && c19501111BeLJIILLIIL3.LIZIZ() == PastMemoryType.PastMemorySubType_ANNIVERASARY.getType()) || (((c19501111BeLJIILLIIL = c11et.LJIILLIIL()) != null && c19501111BeLJIILLIIL.LIZIZ() == PastMemoryType.PastMemorySubType_MILESTONE.getType()) || ((c19501111BeLJIILLIIL2 = c11et.LJIILLIIL()) != null && c19501111BeLJIILLIIL2.LIZIZ() == PastMemoryType.PastMemorySubType_THEME_STORY.getType()))) {
            try {
                String strLJIIJJI = c11et.LJIIJJI();
                if (strLJIIJJI == null) {
                    strLJIIJJI = c11et.LJIIL();
                }
                Unit unit = null;
                if (strLJIIJJI != null && (mobParams = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().getMobParams(strLJIIJJI)) != null && (setEntrySet = mobParams.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        eventMapBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.uti.pos7", "appendGeneralPostParams", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJII(C11EU c11eu, C11ET publishGuideTip, boolean z, PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition, int i, int i2) {
        int i3 = i;
        PostTabPublishGuideComponent.PublishGuidePosition position = publishGuidePosition;
        if ((i2 & 4) != 0) {
            position = PostTabPublishGuideComponent.PublishGuidePosition.BOTTOM;
        }
        if ((i2 & 8) != 0) {
            i3 = 0;
        }
        c11eu.getClass();
        Intrinsics.checkNotNullParameter(publishGuideTip, "publishGuideTip");
        Intrinsics.checkNotNullParameter(position, "position");
        Task.call(new ACallableS0S0311000_38(publishGuideTip, z, position, i3, LJ(publishGuideTip), 0), MobClickHelper.getExecutorService());
    }

    public static void LJFF(String str, C11ET c11et, boolean z, PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition, int i, Integer num) {
        String strLJIILIIL;
        String strReplace$default;
        String str2;
        Object objValueOf;
        String string;
        if (c11et.LJIILL() != null) {
            strLJIILIIL = Html.fromHtml(c11et.LJIILL()).toString();
        } else {
            strLJIILIIL = c11et.LJIILIIL();
        }
        EventMapBuilder eventMapBuilder = null;
        if (strLJIILIIL != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJIILIIL, "￼", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_zero_publish", str2);
        if (StringUtilsKt.isNonNullOrEmpty(c11et.LJII())) {
            objValueOf = c11et.LJII();
        } else {
            objValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        }
        eventMapBuilderNewBuilder.appendParam("guide_type", objValueOf);
        String str3 = "";
        if (c11et.LJI() == null) {
            string = "";
        } else {
            string = c11et.LJI().toString();
        }
        eventMapBuilderNewBuilder.appendParam("guide_id", string);
        eventMapBuilderNewBuilder.appendParam("guide_title", c11et.LJIIZILJ());
        eventMapBuilderNewBuilder.appendParam("guide_line", strReplace$default);
        String strLIZJ = c11et.LIZJ();
        if (strLIZJ != null) {
            str3 = strLIZJ;
        }
        eventMapBuilderNewBuilder.appendParam("button_line", str3);
        eventMapBuilderNewBuilder.appendParam("guide_location", publishGuidePosition.getLogStr());
        if (z) {
            eventMapBuilderNewBuilder.appendParam("homepage_task_num", i);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        LIZ(eventMapBuilderNewBuilder, c11et);
        try {
            IMemoriesDataService iMemoriesDataServiceDataService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService();
            String strLJIIJJI = c11et.LJIIJJI();
            if (strLJIIJJI == null) {
                strLJIIJJI = c11et.LJIIL();
            }
            Integer annualMemoryType = iMemoriesDataServiceDataService.getAnnualMemoryType(strLJIIJJI);
            if (annualMemoryType != null) {
                eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", annualMemoryType.intValue());
                eventMapBuilder = eventMapBuilderNewBuilder;
            }
            Result.m1866constructorimpl(eventMapBuilder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.uti.pos7", "mobGuideShow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LIZJ(eventMapBuilderNewBuilder, c11et);
        LIZIZ(eventMapBuilderNewBuilder, c11et);
        if (Intrinsics.areEqual(str, "homepage_publish_guide_show_warm") && num != null) {
            eventMapBuilderNewBuilder.appendParam("cold_start_show_cnt", num);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostPublishGuideMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.PostPublishGuideMobUtil", "mobGuideShow", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/api/PublishGuideTip;ZLcom/ss/android/ugc/aweme/profile/tab2/post_tab/component/my/PostTabPublishGuideComponent$PublishGuidePosition;ILjava/lang/Integer;)V", "0");
    }

    public static void LJI(C11EU c11eu, final C11ET publishGuideTip, final String clickPosition, final String scheme, boolean z, PostTabPublishGuideComponent.PublishGuidePosition publishGuidePosition, int i, int i2) {
        final int i3 = i;
        final PostTabPublishGuideComponent.PublishGuidePosition position = publishGuidePosition;
        final boolean z2 = z;
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        if ((i2 & 16) != 0) {
            position = PostTabPublishGuideComponent.PublishGuidePosition.BOTTOM;
        }
        if ((i2 & 32) != 0) {
            i3 = 0;
        }
        c11eu.getClass();
        Intrinsics.checkNotNullParameter(publishGuideTip, "publishGuideTip");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(position, "position");
        final Integer numLJ = LJ(publishGuideTip);
        Task.call(new Callable() { // from class: X.11EV
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String strLJIILIIL;
                String strReplace$default;
                String str;
                Object objValueOf;
                String string;
                if (publishGuideTip.LJIILL() != null) {
                    strLJIILIIL = Html.fromHtml(publishGuideTip.LJIILL()).toString();
                } else {
                    strLJIILIIL = publishGuideTip.LJIILIIL();
                }
                EventMapBuilder eventMapBuilder = null;
                if (strLJIILIIL != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strLJIILIIL, "￼", "", false, 4, (Object) null);
                } else {
                    strReplace$default = null;
                }
                C11EU c11eu2 = C11EU.LIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                if (z2) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_zero_publish", str);
                if (StringUtilsKt.isNonNullOrEmpty(publishGuideTip.LJII())) {
                    objValueOf = publishGuideTip.LJII();
                } else {
                    objValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
                }
                eventMapBuilderNewBuilder.appendParam("guide_type", objValueOf);
                String str2 = "";
                if (publishGuideTip.LJI() == null) {
                    string = "";
                } else {
                    string = publishGuideTip.LJI().toString();
                }
                eventMapBuilderNewBuilder.appendParam("guide_id", string);
                eventMapBuilderNewBuilder.appendParam("guide_title", publishGuideTip.LJIIZILJ());
                eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
                eventMapBuilderNewBuilder.appendParam("guide_line", strReplace$default);
                String strLIZJ = publishGuideTip.LIZJ();
                if (strLIZJ != null) {
                    str2 = strLIZJ;
                }
                eventMapBuilderNewBuilder.appendParam("button_line", str2);
                eventMapBuilderNewBuilder.appendParam("guide_location", position.getLogStr());
                C11ET c11et = publishGuideTip;
                boolean z3 = z2;
                int i4 = i3;
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                c11eu2.getClass();
                C11EU.LIZ(eventMapBuilderNewBuilder, c11et);
                if (z3) {
                    eventMapBuilderNewBuilder.appendParam("homepage_task_num", i4);
                }
                try {
                    IMemoriesDataService iMemoriesDataServiceDataService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService();
                    String strLJIIJJI = c11et.LJIIJJI();
                    if (strLJIIJJI == null) {
                        strLJIIJJI = c11et.LJIIL();
                    }
                    Integer annualMemoryType = iMemoriesDataServiceDataService.getAnnualMemoryType(strLJIIJJI);
                    if (annualMemoryType != null) {
                        eventMapBuilderNewBuilder.appendParam("yearbook_flashback_cnt_case", annualMemoryType.intValue());
                        eventMapBuilder = eventMapBuilderNewBuilder;
                    }
                    Result.m1866constructorimpl(eventMapBuilder);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.uti.PostPublishGuideMobUtil$publishGuideClickMob$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                eventMapBuilderNewBuilder.appendParam("landing_to_camera", DataTransferHelperKt.toIntSafely(Uri.parse(scheme).getQueryParameter("landing_to_camera")));
                C11EU.LIZJ(eventMapBuilderNewBuilder, publishGuideTip);
                C11EU.LIZIZ(eventMapBuilderNewBuilder, publishGuideTip);
                eventMapBuilderNewBuilder.appendParam("cold_start_show_cnt", numLJ);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_publish_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostPublishGuideMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.PostPublishGuideMobUtil$publishGuideClickMob$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }
}
