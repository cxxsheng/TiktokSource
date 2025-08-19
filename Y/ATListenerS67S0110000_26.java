package Y;

import X.C1179030gg6;
import X.C1281390jLC;
import X.C1IUN;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.quick.DPPPauseTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPFollowTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.DPPSCTitleBarPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.helper.ISearchGuessTouchPrefetchHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ATListenerS67S0110000_26 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS67S0110000_26(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS67S0110000_26 aTListenerS67S0110000_26, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        FragmentActivity activity;
        Aweme awemeLLIIL;
        boolean zGuessSearchFetch = false;
        if (view == null || motionEvent == null || (numValueOf = Integer.valueOf(motionEvent.getAction())) == null) {
            return false;
        }
        if (numValueOf.intValue() == 0) {
            DetailPagePanelParams detailPagePanelParams = ((DPPPauseTitleBarPresenter) aTListenerS67S0110000_26.l0).q;
            if (detailPagePanelParams != null && (awemeLLIIL = detailPagePanelParams.LLIIL()) != null) {
                C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
                c1179030gg6NewBuilder.LIZIZ = detailPagePanelParams.getEventType();
                c1179030gg6NewBuilder.LJ = awemeLLIIL.getAid();
                SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
                C1IUN c1iun = C1IUN.LIZJ;
                c1iun.LLJILJILJ().LIZ(searchEnterParamLJ, "full_recommend_search_icon");
                ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
                if (iSearchGuessTouchPrefetchHelperLJZI != null) {
                    zGuessSearchFetch = iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetch(searchEnterParamLJ, "recommend_page");
                }
            }
            aTListenerS67S0110000_26.z1 = zGuessSearchFetch;
        } else if (numValueOf.intValue() == 1) {
            float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = -scaledTouchSlop;
            if (x >= f && y >= f && x < (view.getRight() - view.getLeft()) + scaledTouchSlop && y < (view.getBottom() - view.getTop()) + scaledTouchSlop) {
                DPPPauseTitleBarPresenter dPPPauseTitleBarPresenter = (DPPPauseTitleBarPresenter) aTListenerS67S0110000_26.l0;
                boolean z = aTListenerS67S0110000_26.z1;
                dPPPauseTitleBarPresenter.getClass();
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, new C1281390jLC("", "", null));
                Fragment fragmentLJJJJLL = dPPPauseTitleBarPresenter.LJJJJLL();
                if (fragmentLJJJJLL != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
                    AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    asyncServiceFrom.withDialog(activity);
                    asyncServiceFrom.execute(new ALambdaS94S0110000_24(dPPPauseTitleBarPresenter, z, 8));
                }
                aTListenerS67S0110000_26.z1 = false;
            } else {
                ((DPPPauseTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJJLL();
                aTListenerS67S0110000_26.z1 = false;
                return false;
            }
        } else {
            if (numValueOf.intValue() != 3) {
                return false;
            }
            ((DPPPauseTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJJLL();
            aTListenerS67S0110000_26.z1 = false;
            return false;
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS67S0110000_26 aTListenerS67S0110000_26, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        FragmentActivity activity;
        Aweme awemeLLIIL;
        boolean zGuessSearchFetch = false;
        if (view == null || motionEvent == null || (numValueOf = Integer.valueOf(motionEvent.getAction())) == null) {
            return false;
        }
        if (numValueOf.intValue() == 0) {
            DetailPagePanelParams detailPagePanelParams = ((DPPSCTitleBarPresenter) aTListenerS67S0110000_26.l0).q;
            if (detailPagePanelParams != null && (awemeLLIIL = detailPagePanelParams.LLIIL()) != null) {
                C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
                c1179030gg6NewBuilder.LIZIZ = detailPagePanelParams.getEventType();
                c1179030gg6NewBuilder.LJ = awemeLLIIL.getAid();
                SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
                C1IUN c1iun = C1IUN.LIZJ;
                c1iun.LLJILJILJ().LIZ(searchEnterParamLJ, "full_recommend_search_icon");
                ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
                if (iSearchGuessTouchPrefetchHelperLJZI != null) {
                    zGuessSearchFetch = iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetch(searchEnterParamLJ, "recommend_page");
                }
            }
            aTListenerS67S0110000_26.z1 = zGuessSearchFetch;
        } else if (numValueOf.intValue() == 1) {
            float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = -scaledTouchSlop;
            if (x >= f && y >= f && x < (view.getRight() - view.getLeft()) + scaledTouchSlop && y < (view.getBottom() - view.getTop()) + scaledTouchSlop) {
                DPPSCTitleBarPresenter dPPSCTitleBarPresenter = (DPPSCTitleBarPresenter) aTListenerS67S0110000_26.l0;
                boolean z = aTListenerS67S0110000_26.z1;
                dPPSCTitleBarPresenter.getClass();
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, new C1281390jLC("", "", null));
                Fragment fragmentLJJJJLL = dPPSCTitleBarPresenter.LJJJJLL();
                if (fragmentLJJJJLL != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
                    AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    asyncServiceFrom.withDialog(activity);
                    asyncServiceFrom.execute(new ALambdaS94S0110000_24(dPPSCTitleBarPresenter, z, 10));
                }
                aTListenerS67S0110000_26.z1 = false;
            } else {
                ((DPPSCTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJL();
                aTListenerS67S0110000_26.z1 = false;
                return false;
            }
        } else {
            if (numValueOf.intValue() != 3) {
                return false;
            }
            ((DPPSCTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJL();
            aTListenerS67S0110000_26.z1 = false;
            return false;
        }
        return true;
    }

    public static final boolean onTouch$1(ATListenerS67S0110000_26 aTListenerS67S0110000_26, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        FragmentActivity activity;
        Aweme awemeLLIIL;
        boolean zGuessSearchFetch = false;
        if (view == null) {
            return false;
        }
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        String str = "";
        if (numValueOf == null) {
            return false;
        }
        if (numValueOf.intValue() == 0) {
            DetailPagePanelParams detailPagePanelParams = ((DPPFollowTitleBarPresenter) aTListenerS67S0110000_26.l0).q;
            if (detailPagePanelParams != null && (awemeLLIIL = detailPagePanelParams.LLIIL()) != null) {
                C1179030gg6 c1179030gg6NewBuilder = SearchEnterParam.Companion.newBuilder();
                c1179030gg6NewBuilder.LIZIZ = detailPagePanelParams.getEventType();
                c1179030gg6NewBuilder.LJ = awemeLLIIL.getAid();
                SearchEntranceService searchEntranceService = SearchEntranceService.INSTANCE;
                if (searchEntranceService.getSearchC2VariableCollector().isEnable()) {
                    JSONObject jSONObjectLJJJZ = DPPFollowTitleBarPresenter.LJJJZ();
                    c1179030gg6NewBuilder.LJLJJLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJJZ);
                    c1179030gg6NewBuilder.LJJIJIIJIL = LiveAudienceAvatarConfig.DEFAULT;
                    if (searchEntranceService.getSearchC2VariableCollector().LJII(jSONObjectLJJJZ)) {
                        String strLJIIIIZZ = searchEntranceService.getSearchC2VariableCollector().LJIIIIZZ(C2Scene.FEED_RECOMMEND_PAGE.getValue());
                        if (strLJIIIIZZ != null) {
                            str = strLJIIIIZZ;
                        }
                        c1179030gg6NewBuilder.LJ = str;
                    }
                }
                SearchEnterParam searchEnterParamLJ = c1179030gg6NewBuilder.LJ();
                C1IUN c1iun = C1IUN.LIZJ;
                c1iun.LLJILJILJ().LIZ(searchEnterParamLJ, "full_recommend_search_icon");
                ISearchGuessTouchPrefetchHelper iSearchGuessTouchPrefetchHelperLJZI = c1iun.LJZI();
                if (iSearchGuessTouchPrefetchHelperLJZI != null) {
                    zGuessSearchFetch = iSearchGuessTouchPrefetchHelperLJZI.guessSearchFetch(searchEnterParamLJ, "recommend_page");
                }
            }
            aTListenerS67S0110000_26.z1 = zGuessSearchFetch;
        } else if (numValueOf.intValue() == 1) {
            float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = -scaledTouchSlop;
            if (x >= f && y >= f && x < (view.getRight() - view.getLeft()) + scaledTouchSlop && y < (view.getBottom() - view.getTop()) + scaledTouchSlop) {
                DPPFollowTitleBarPresenter dPPFollowTitleBarPresenter = (DPPFollowTitleBarPresenter) aTListenerS67S0110000_26.l0;
                boolean z = aTListenerS67S0110000_26.z1;
                dPPFollowTitleBarPresenter.getClass();
                OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, new C1281390jLC("", "", null));
                Fragment fragmentLJJJJLL = dPPFollowTitleBarPresenter.LJJJJLL();
                if (fragmentLJJJJLL != null && (activity = fragmentLJJJJLL.getActivity()) != null) {
                    AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    asyncServiceFrom.withDialog(activity);
                    asyncServiceFrom.execute(new ALambdaS94S0110000_24(dPPFollowTitleBarPresenter, z, 9));
                }
                aTListenerS67S0110000_26.z1 = false;
            } else {
                ((DPPFollowTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJL();
                aTListenerS67S0110000_26.z1 = false;
                return false;
            }
        } else {
            if (numValueOf.intValue() != 3) {
                return false;
            }
            ((DPPFollowTitleBarPresenter) aTListenerS67S0110000_26.l0).LJJL();
            aTListenerS67S0110000_26.z1 = false;
            return false;
        }
        return true;
    }
}
