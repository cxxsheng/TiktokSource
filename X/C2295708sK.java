package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoEntrance;
import com.ss.ugc.aweme.LVideoEntranceData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2295708sK extends LandscapeFragmentBasePresenter implements C09AN {
    public LVideoEntrance u;

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
    }

    @Override // X.C09AN
    public final String getLink() {
        LVideoEntrance lVideoEntrance = this.u;
        if (lVideoEntrance != null) {
            return lVideoEntrance.link;
        }
        return null;
    }

    @Override // X.C09AN
    public final String getTitle() {
        LVideoEntrance lVideoEntrance = this.u;
        if (lVideoEntrance != null) {
            return lVideoEntrance.title;
        }
        return null;
    }

    @Override // X.C09AN
    public final void onClickClose() {
        LLJZIJLIL().V2.setValue(new C2300408t5());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2295708sK(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final EventMapBuilder LLLIILIL(String str) {
        String aid;
        Integer numValueOf;
        Long lValueOf;
        String strLJIIZILJ;
        String strLJIJJLI;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LLJZ().g1);
        eventMapBuilderNewBuilder.appendParam("previous_page", LLJZ().k4);
        eventMapBuilderNewBuilder.appendParam("button_name", "shopping_cart");
        eventMapBuilderNewBuilder.appendParam("button_text", str);
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        String requestId = null;
        if (landscapeFeedItemLLFZ != null && (aweme6 = landscapeFeedItemLLFZ.getAweme()) != null) {
            aid = aweme6.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        LandscapeFeedItem landscapeFeedItemLLFZ2 = LLFZ();
        if (landscapeFeedItemLLFZ2 != null && (aweme5 = landscapeFeedItemLLFZ2.getAweme()) != null) {
            numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme5));
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_source", numValueOf);
        LandscapeFeedItem landscapeFeedItemLLFZ3 = LLFZ();
        if (landscapeFeedItemLLFZ3 != null && (aweme4 = landscapeFeedItemLLFZ3.getAweme()) != null) {
            lValueOf = Long.valueOf(C1695730u7U.LJJ(aweme4));
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("episode_type", lValueOf);
        LandscapeFeedItem landscapeFeedItemLLFZ4 = LLFZ();
        if (landscapeFeedItemLLFZ4 != null && (aweme3 = landscapeFeedItemLLFZ4.getAweme()) != null) {
            strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme3);
        } else {
            strLJIIZILJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", strLJIIZILJ);
        LandscapeFeedItem landscapeFeedItemLLFZ5 = LLFZ();
        if (landscapeFeedItemLLFZ5 != null && (aweme2 = landscapeFeedItemLLFZ5.getAweme()) != null) {
            strLJIJJLI = C1695730u7U.LJIJJLI(aweme2);
        } else {
            strLJIJJLI = null;
        }
        eventMapBuilderNewBuilder.appendParam("episode_id", strLJIJJLI);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        LandscapeFeedItem landscapeFeedItemLLFZ6 = LLFZ();
        if (landscapeFeedItemLLFZ6 != null && (aweme = landscapeFeedItemLLFZ6.getAweme()) != null) {
            requestId = aweme.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
        return eventMapBuilderNewBuilder;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        EpisodeInfoStructNew episodeInfoStructNew;
        LVideoEntranceData lVideoEntranceData;
        List<LVideoEntrance> list;
        Object next;
        Intrinsics.checkNotNullParameter(view, "view");
        LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
        if (landscapeFeedItemLLFZ != null && (aweme = landscapeFeedItemLLFZ.getAweme()) != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            String str = null;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null && (lVideoEntranceData = episodeInfoStructNew.entranceData) != null && (list = lVideoEntranceData.play) != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((LVideoEntrance) next).type == 1000) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LVideoEntrance lVideoEntrance = (LVideoEntrance) next;
                if (lVideoEntrance != null) {
                    this.u = lVideoEntrance;
                    FrescoHelper.LIZJ((SimpleDraweeView) view, lVideoEntrance.icon);
                    LVideoEntrance lVideoEntrance2 = this.u;
                    if (lVideoEntrance2 != null) {
                        str = lVideoEntrance2.title;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_show", LLLIILIL(str).builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.LandscapeFormatIconPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter.LandscapeFormatIconPresenter", "init", "(Lcom/ss/android/ugc/aweme/kiwi/model/QModel;Landroid/view/View;)V", "0");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS18S0200000_4(view, this, 222));
                    C2307808uH.LIZ(getQuery(), C2297808sf.LJIIJ);
                    AhaUtil.Companion.getClass();
                    C0HHR.LIZ(view, C817760Vvn.LJFF(R.string.__res_0x7f115535));
                }
            }
        }
    }
}
