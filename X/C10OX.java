package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeUploadMessageStruct;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10OX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OX implements InterfaceC1340080krr {
    public static final C10OX LIZ = new C10OX();

    public static void LIZLLL(boolean z) {
        String str;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (z) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        eventMapBuilder.appendParam("enter_from", str);
        eventMapBuilder.appendParam("tab_name", "collection_groupbuy");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_groupbuy_tab_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "mobCollectGroupbuyShow", "(Z)V", "0");
    }

    @Override // X.InterfaceC1340080krr
    public final void LIZIZ(String enterFrom, String previousPage) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilder.appendParam("previous_page", previousPage);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_favourite_privacy", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "mobEnterCollectPrivacyManagePage", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1340080krr
    public final void LIZ(boolean z, FavoritesFolderInfo favoritesFolderInfo) {
        String str;
        Object id;
        String name;
        String str2 = "private";
        if (z) {
            str = "private";
            str2 = "public";
        } else {
            str = "public";
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "privacy_setting");
        String str3 = "";
        if (favoritesFolderInfo == null || (id = favoritesFolderInfo.getId()) == null) {
            id = "";
        }
        eventMapBuilder.appendParam("folder_id", id);
        if (favoritesFolderInfo != null && (name = favoritesFolderInfo.getName()) != null) {
            str3 = name;
        }
        eventMapBuilder.appendParam("folder_name", str3);
        eventMapBuilder.appendParam("from_status", str);
        eventMapBuilder.appendParam("to_status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_folder_privacy_button_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "mobFolderPrivacyChanged", "(ZLcom/ss/android/ugc/aweme/feed/model/FavoritesFolderInfo;)V", "0");
    }

    public static void LIZJ(boolean z, String enterMethod, SubTabItemDataWrapper subTabItemDataWrapper, boolean z2) {
        String str;
        String str2;
        String str3;
        String strLIZ;
        String str4;
        int i;
        String str5;
        C19282610Pd c19282610Pd;
        C19269310Ka c19269310KaLIZ;
        String str6;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String str7 = "";
        if (subTabItemDataWrapper == null || (str = subTabItemDataWrapper.LIZJ) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (z) {
                str3 = "personal_homepage";
            } else {
                str3 = "others_homepage";
            }
            eventMapBuilder.appendParam("enter_from", str3);
            eventMapBuilder.appendParam("enter_method", enterMethod);
            if (subTabItemDataWrapper != null) {
                strLIZ = C10OT.LIZ(subTabItemDataWrapper);
            } else {
                strLIZ = str;
            }
            eventMapBuilder.appendParam("tab_name_v2", strLIZ);
            eventMapBuilder.appendParam("tab_name", str);
            String str8 = "0";
            if (!z2) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_red_dot", str4);
            if (C10O2.LIZIZ) {
                if (subTabItemDataWrapper != null) {
                    str6 = subTabItemDataWrapper.LJFF;
                } else {
                    str6 = null;
                }
                eventMapBuilder.appendParam("parent_tab_name", str6);
                eventMapBuilder.appendParam("tab_name", str);
            }
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            Lazy lazy = CollectDotDataCenter.LIZ;
            if (subTabItemDataWrapper != null && (c19269310KaLIZ = subTabItemDataWrapper.LIZ()) != null) {
                i = c19269310KaLIZ.LIZ;
            } else {
                i = -1;
            }
            JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(i);
            if (jSONObject != null) {
                if (!z2) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                mapBuilder.put("has_dot", str5);
                Object objOpt = jSONObject.opt("bubble");
                if ((objOpt instanceof C19282610Pd) && (c19282610Pd = (C19282610Pd) objOpt) != null) {
                    mapBuilder.put("dot_type", "yellow_dot");
                    if (c19282610Pd.LIZLLL().length() != 0) {
                        str8 = ProfileManager.VERSION;
                    }
                    mapBuilder.put("has_bubble", str8);
                    mapBuilder.put("bubble_type", c19282610Pd.LJ());
                    int i2 = C19270110Ki.LIZ[c19282610Pd.LIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            str7 = "nearby_daodian";
                        }
                    } else {
                        str7 = "groupbuy_discount";
                    }
                    mapBuilder.put("bubble_category", str7);
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_personal_collection_tab", mapBuilder, "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "mobChangeCollectionChildTab", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/profile/subtab/SubTabItemDataWrapper;Z)V", "0");
        }
        if (Intrinsics.areEqual(str, "团购")) {
            EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
            eventMapBuilder2.appendParam("enter_from", "collection_groupbuy");
            eventMapBuilder2.appendParam("enter_method", enterMethod);
            eventMapBuilder2.appendParam("tab_name", "collection_groupbuy");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_groupbuy_tab_click", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "com.ss.android.ugc.aweme.profile.tab.collectdialog.ProfileCollectOpenMobHelper", "mobCollectGroupbuyClick", "(Ljava/lang/String;)V", "0");
            JSONObject jSONObject2 = new JSONObject();
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(TeaAgent.getServerDeviceId());
                sb.append('_');
                sb.append(System.currentTimeMillis());
                jSONObject2.put("report_id", StringBuilderCache.release(sb));
                jSONObject2.put("event_name", "collect_group_page");
                jSONObject2.put("action", "expose");
                Result.m1866constructorimpl(jSONObject2.put("client_timestamp", System.currentTimeMillis()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab.col38.pro134", "rgrbuypagexp3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LifeNoticeUploadMessageStruct lifeNoticeUploadMessageStruct = new LifeNoticeUploadMessageStruct(10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            GsonUtil.LIZ.getClass();
            iNearbyServiceLIZIZ.LLLIILIL(applicationContext, GsonUtil.LIZIZ(lifeNoticeUploadMessageStruct));
        }
        if (subTabItemDataWrapper != null && z) {
            String strLIZ2 = C10OT.LIZ(subTabItemDataWrapper);
            EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
            eventMapBuilder3.appendParam("enter_from", "personal_homepage");
            if (C10OT.LIZ) {
                str2 = "click_guide_bar";
            } else {
                str2 = "click";
            }
            eventMapBuilder3.appendParam("enter_method", str2);
            eventMapBuilder3.appendParam("tab_name", strLIZ2);
            eventMapBuilder3.appendParam("previous_enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_collection_page_show", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "com.ss.android.ugc.aweme.profile.tab.util.CollectMobUtil", "mobPageShow", "(ZLcom/ss/android/ugc/aweme/profile/subtab/SubTabItemDataWrapper;)V", "0");
            C10OT.LIZ = false;
        }
    }
}
