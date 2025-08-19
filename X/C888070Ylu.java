package X;

import Y.ACallableS0S2010000_6;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.keva.Keva;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Ylu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888070Ylu extends BaseModule implements InterfaceC888200Ym7 {
    public CachalotFeedViewModule d;
    public final HashMap<String, InterfaceC888110Yly> e = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        EventBusWrapper.unregister(this);
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        EventBusWrapper.register(this);
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC888200Ym7
    public final boolean LLLILZ(FeedStructModel feedStructModel) {
        FragmentActivity fragmentActivity;
        Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            fragmentActivity = c0zhlB0.LIZJ;
        } else {
            fragmentActivity = null;
        }
        return C0YQS.LIZ(feedStructModel, C886210Yiu.LIZIZ(fragmentActivity));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof CachalotFeedViewModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof CachalotFeedViewModule) {
            obj = next;
        }
        this.d = (CachalotFeedViewModule) obj;
        InterfaceC888110Yly interfaceC888110Yly = new InterfaceC888110Yly() { // from class: X.0Ylw
            @Override // X.InterfaceC888110Yly
            public final boolean LIZ(Aweme aweme, Object obj2) {
                if (obj2 == null || !(obj2 instanceof SearchMixFeed)) {
                    return false;
                }
                SearchMixFeed searchMixFeed = (SearchMixFeed) obj2;
                if (searchMixFeed.isAweme() && searchMixFeed.getAweme() != null && Intrinsics.areEqual(aweme, searchMixFeed.getAweme()) && aweme != null && !aweme.isAd() && !aweme.commerceVideoTypeAllowDuetReact()) {
                    return true;
                }
                return false;
            }
        };
        this.e.put("video_card", interfaceC888110Yly);
        this.e.put("photo_card", interfaceC888110Yly);
    }

    @Subscribe
    public final void onEvent(DeleteAwemeEvent event) {
        FragmentActivity fragmentActivity;
        Aweme aweme;
        FeedStructModel feedStructModelLJLLJ;
        C874120YAt c874120YAt;
        Object next;
        JsonObject log;
        JsonElement jsonElement;
        String strLJIIIIZZ;
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerOut() && C1IUN.LIZJ.d(event.LIZIZ)) {
            Activity topActivity = ActivityStack.getTopActivity();
            C0ZHL c0zhlB0 = B0();
            String asString = null;
            if (c0zhlB0 != null) {
                fragmentActivity = c0zhlB0.LIZJ;
            } else {
                fragmentActivity = null;
            }
            if (Intrinsics.areEqual(topActivity, fragmentActivity) && (feedStructModelLJLLJ = LJLLJ((aweme = event.LIZ), new InterfaceC888100Ylx() { // from class: X.0Ylv
                @Override // X.InterfaceC888100Ylx
                public final ArrayList<String> LIZ() {
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add("video_card");
                    arrayList.add("photo_card");
                    return arrayList;
                }
            })) != null) {
                if (LLLILZ(feedStructModelLJLLJ)) {
                    C0ZHL c0zhlB02 = B0();
                    String str = "";
                    if (c0zhlB02 == null || (strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB02)) == null) {
                        strLJIIIIZZ = "";
                    }
                    if (aweme != null && (aid = aweme.getAid()) != null) {
                        str = aid;
                    }
                    Task.call(new ACallableS0S2010000_6(str, false, strLJIIIIZZ, 1), ThreadPoolHelper.getBackgroundExecutor());
                    return;
                }
                C0ZHL c0zhlB03 = B0();
                if (c0zhlB03 != null && (c874120YAt = c0zhlB03.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC888040Ylr) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof InterfaceC888040Ylr)) {
                        next = null;
                    }
                    InterfaceC888040Ylr interfaceC888040Ylr = (InterfaceC888040Ylr) next;
                    if (interfaceC888040Ylr != null) {
                        BusinessDataItem businessDataItem = feedStructModelLJLLJ.getBusinessDataItem();
                        if (businessDataItem != null && (log = businessDataItem.getLog()) != null && (jsonElement = log.get("search_result_id")) != null) {
                            asString = jsonElement.getAsString();
                        }
                        interfaceC888040Ylr.LLLFF(asString, aweme, p0(feedStructModelLJLLJ));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC888200Ym7
    public final HashMap<String, Object> p0(FeedStructModel feedStructModel) {
        Object data;
        SearchMixFeed searchMixFeed;
        String asString;
        Integer numValueOf;
        String string;
        AdEventData adEventData;
        JsonObject log;
        JsonElement jsonElement;
        String asString2;
        JsonObject log2;
        JsonElement jsonElement2;
        PageConfig pageConfig;
        String str;
        JsonObject log3;
        JsonElement jsonElement3;
        String asString3;
        String strLJIIL;
        HashMap<String, Object> map = new HashMap<>();
        BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
        Aweme aweme = null;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (data instanceof SearchMixFeed) {
            searchMixFeed = (SearchMixFeed) data;
        } else {
            searchMixFeed = null;
        }
        FeedModel feedModel = feedStructModel.getFeedModel();
        if (feedModel != null && (strLJIIL = C898070Z4w.LJIIL(feedModel)) != null) {
            map.put("search_keyword", strLJIIL);
        }
        BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
        if (businessDataItem2 != null && (log3 = businessDataItem2.getLog()) != null && (jsonElement3 = log3.get("search_result_id")) != null && (asString3 = jsonElement3.getAsString()) != null) {
            map.put("search_result_id", asString3);
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (pageConfig = c0zhlB0.LJ) != null && (str = pageConfig.LIZ) != null) {
            map.put("enter_from", str);
        }
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
        if (businessDataItem3 != null && (log2 = businessDataItem3.getLog()) != null && (jsonElement2 = log2.get("search_id")) != null) {
            asString = jsonElement2.getAsString();
        } else {
            asString = null;
        }
        String strLIZIZ = c882420Ycn.LIZIZ(asString);
        if (strLIZIZ != null) {
            map.put("log_pb", strLIZIZ);
        }
        if (searchMixFeed != null) {
            numValueOf = Integer.valueOf(searchMixFeed.getDocType());
        } else {
            numValueOf = null;
        }
        map.put("doc_type", String.valueOf(numValueOf));
        BusinessDataItem businessDataItem4 = feedStructModel.getBusinessDataItem();
        if (businessDataItem4 != null && (log = businessDataItem4.getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString2 = jsonElement.getAsString()) != null) {
            map.put("search_id", asString2);
        }
        if (searchMixFeed != null) {
            aweme = searchMixFeed.getAweme();
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ == null || (adEventData = awemeRawAdLIZIZ.getAdEventData()) == null || (string = Integer.valueOf(adEventData.isAladdin()).toString()) == null) {
            string = "0";
        }
        map.put("is_aladdin", string);
        map.put("search_content_type", "single_content");
        return map;
    }

    @Override // X.InterfaceC888200Ym7
    public final FeedStructModel LJLLJ(Aweme aweme, InterfaceC888100Ylx interfaceC888100Ylx) {
        C898510Z6o c898510Z6oK0;
        FeedStructModel struct;
        CopyOnWriteArrayList<FeedStructModel> children;
        CopyOnWriteArrayList<FeedStructModel> children2;
        Object data;
        Aweme aweme2;
        Object data2;
        Aweme aweme3;
        ArrayList<String> arrayListLIZ = interfaceC888100Ylx.LIZ();
        HashMap<String, InterfaceC888110Yly> map = this.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, InterfaceC888110Yly> entry : map.entrySet()) {
            if (arrayListLIZ != null && arrayListLIZ.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set set = CollectionsKt___CollectionsKt.toSet(linkedHashMap.values());
        CachalotFeedViewModule cachalotFeedViewModule = this.d;
        if (cachalotFeedViewModule == null || (c898510Z6oK0 = cachalotFeedViewModule.K0()) == null || (struct = c898510Z6oK0.getStruct()) == null || (children = struct.getChildren()) == null) {
            return null;
        }
        Iterator<FeedStructModel> it = children.iterator();
        FeedStructModel feedStructModel = null;
        while (it.hasNext()) {
            FeedStructModel next = it.next();
            Integer layoutType = next.getLayoutType();
            if (layoutType != null && layoutType.intValue() == 1) {
                BusinessDataItem businessDataItem = next.getBusinessDataItem();
                if (businessDataItem != null) {
                    data2 = businessDataItem.getData();
                } else {
                    data2 = null;
                }
                if (set == null || !I0(data2, aweme, set)) {
                    if (data2 instanceof SearchMixFeed) {
                        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) data2;
                        if (baseFlowFeed != null) {
                            aweme3 = baseFlowFeed.getAweme();
                        } else {
                            aweme3 = null;
                        }
                        if (Intrinsics.areEqual(aweme3, aweme)) {
                        }
                    }
                }
                feedStructModel = next;
            }
            Integer layoutType2 = next.getLayoutType();
            if (layoutType2 != null && layoutType2.intValue() == 2 && (children2 = next.getChildren()) != null) {
                Iterator<FeedStructModel> it2 = children2.iterator();
                while (it2.hasNext()) {
                    FeedStructModel next2 = it2.next();
                    BusinessDataItem businessDataItem2 = next2.getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data = businessDataItem2.getData();
                    } else {
                        data = null;
                    }
                    if (set == null || !I0(data, aweme, set)) {
                        if (data instanceof SearchMixFeed) {
                            BaseFlowFeed baseFlowFeed2 = (BaseFlowFeed) data;
                            if (baseFlowFeed2 != null) {
                                aweme2 = baseFlowFeed2.getAweme();
                            } else {
                                aweme2 = null;
                            }
                            if (Intrinsics.areEqual(aweme2, aweme)) {
                            }
                        }
                    }
                    feedStructModel = next2;
                }
            }
        }
        return feedStructModel;
    }

    public static boolean I0(Object obj, Aweme aweme, Collection collection) {
        for (Object obj2 : collection) {
            if (((InterfaceC888110Yly) obj2).LIZ(aweme, obj)) {
                if (obj2 != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
