package X;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0eP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091610eP6 implements SheetAction {
    public final Aweme a;
    public final FragmentActivity b;
    public final SharePackage c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f116382;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return ChannelKey.notRelated.getValue();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return iconId();
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        if (ShareFeedImpl.LJJI().LJIJJ(this.c)) {
            return R.drawable.__res_0x7f08335a;
        }
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859c1;
        }
        if (C1363470lTa.LIZJ) {
            return R.drawable.__res_0x7f083359;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f08335a;
        }
        return R.drawable.__res_0x7f083358;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        Object objValueOf;
        String previousPage;
        List<String> listMutableListOf;
        Context contextP;
        Aweme awemeById;
        FeedParam feedParamP;
        String str;
        String aid;
        FeedParam feedParamP2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        MutableLiveData<List<String>> mutableLiveData;
        MutableLiveData<List<String>> mutableLiveData2;
        FeedParam feedParamP3;
        FeedParam feedParamP4;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C1090930eO0.LIZJ(this.b);
        String str2 = null;
        if ((baseListFragmentPanelLIZJ instanceof BaseListFragmentPanel) && baseListFragmentPanelLIZJ != null) {
            baseListFragmentPanelLIZJ.getFeedContext();
        } else {
            baseListFragmentPanelLIZJ = null;
        }
        int currentIndexP = 0;
        if (!DetailPagePanelProxy.LJ(this.b)) {
            if (baseListFragmentPanelLIZJ != null && (feedParamP4 = baseListFragmentPanelLIZJ.getFeedParamP()) != null) {
                objValueOf = Integer.valueOf(feedParamP4.getRecommendRank(this.a.getAid()));
            } else {
                objValueOf = null;
            }
        } else {
            objValueOf = String.valueOf(sharePackage.getExtras().getInt("recommend_rank", 0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("recommend_rank", String.valueOf(objValueOf));
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        String strLIZIZ = c882420Ycn.LIZIZ(this.a.getRequestId());
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAwemeLogPb(...)");
        linkedHashMap.put("log_pb", strLIZIZ);
        String strLIZJ = C16EO.LIZJ(this.a);
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getAuthorId(...)");
        linkedHashMap.put("author_id", strLIZJ);
        if (baseListFragmentPanelLIZJ == null || (feedParamP3 = baseListFragmentPanelLIZJ.getFeedParamP()) == null || (previousPage = feedParamP3.getPreviousPage()) == null) {
            previousPage = "homepage_hot";
        }
        linkedHashMap.put("previous_page", previousPage);
        C554160Lhb c554160LhbLIZJ = C1229410hzM.LIZJ(this.b);
        if (c554160LhbLIZJ != null && (mutableLiveData2 = c554160LhbLIZJ.d) != null) {
            listMutableListOf = mutableLiveData2.getValue();
        } else {
            listMutableListOf = null;
        }
        if (!TypeIntrinsics.isMutableList(listMutableListOf)) {
            listMutableListOf = null;
        }
        String str3 = "";
        if (listMutableListOf == null) {
            String[] strArr = new String[1];
            String aid2 = this.a.getAid();
            if (aid2 != null) {
                str3 = aid2;
            }
            strArr[0] = str3;
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(strArr);
        } else {
            String aid3 = this.a.getAid();
            if (aid3 != null) {
                str3 = aid3;
            }
            listMutableListOf.add(str3);
        }
        if (baseListFragmentPanelLIZJ != null) {
            contextP = baseListFragmentPanelLIZJ.getContextP();
        } else {
            contextP = null;
        }
        C554160Lhb c554160LhbLIZJ2 = C1229410hzM.LIZJ(contextP);
        if (c554160LhbLIZJ2 != null && (mutableLiveData = c554160LhbLIZJ2.d) != null) {
            mutableLiveData.setValue(listMutableListOf);
        }
        if (baseListFragmentPanelLIZJ != null && (iFeedDataContextFeedDataContext = baseListFragmentPanelLIZJ.feedDataContext()) != null) {
            iFeedDataContextFeedDataContext.LJIIJ(this.a.getAid(), "none");
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null) {
            if (baseListFragmentPanelLIZJ != null && (feedParamP2 = baseListFragmentPanelLIZJ.getFeedParamP()) != null) {
                aid = feedParamP2.getAid();
            } else {
                aid = null;
            }
            awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        } else {
            awemeById = null;
        }
        C2205141BCb.LIZIZ(this.a, awemeById, this.b, linkedHashMap);
        if (baseListFragmentPanelLIZJ != null && (feedParamP = baseListFragmentPanelLIZJ.getFeedParamP()) != null) {
            Aweme aweme = this.a;
            BaseListFragmentPanel baseListFragmentPanelLIZJ2 = C1090930eO0.LIZJ(this.b);
            if ((baseListFragmentPanelLIZJ2 instanceof BaseListFragmentPanel) && baseListFragmentPanelLIZJ2 != null) {
                currentIndexP = baseListFragmentPanelLIZJ2.getCurrentIndexP();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "recommend_page");
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
            eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
            eventMapBuilderNewBuilder.appendParam("aweme_type", String.valueOf(aweme.getAwemeType()));
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(aweme.getRequestId()));
            eventMapBuilderNewBuilder.appendParam("dislike_type", "dislike");
            eventMapBuilderNewBuilder.appendParam("item_rank", currentIndexP + 1);
            eventMapBuilderNewBuilder.appendParam("rec_from_group_id", feedParamP.getFromGroupId());
            eventMapBuilderNewBuilder.appendParam("process_id", feedParamP.getProcessId());
            boolean zAreEqual = Intrinsics.areEqual(feedParamP.getAid(), aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("is_outer", zAreEqual ? 1 : 0);
            if (!zAreEqual) {
                eventMapBuilderNewBuilder.appendParam("from_gid", feedParamP.getAid());
            }
            HashMap<String, String> map = feedParamP.extra;
            if (map != null) {
                str2 = map.get("recommend_rank");
            }
            eventMapBuilderNewBuilder.appendParam("recommend_rank", str2);
            if (Intrinsics.areEqual(feedParamP.getAwemeType(), "68")) {
                str = "2";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("flow_type", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", feedParamP.getPreviousPage());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dislike", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.NotRelatedAction", "com.ss.android.ugc.aweme.share.improve.action.NotRelatedAction", "mobDislike", "(Lcom/ss/android/ugc/aweme/feed/param/FeedParam;Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
        }
    }

    public C1091610eP6(Aweme aweme, FragmentActivity activity, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.a = aweme;
        this.b = activity;
        this.c = sharePackage;
    }
}
