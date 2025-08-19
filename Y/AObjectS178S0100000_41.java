package Y;

import X.AbstractC20455714uG;
import X.C03WD;
import X.C156Z;
import X.C1857590yKY;
import X.C204921150i;
import X.RunnableC204917150e;
import android.app.Application;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.frontier.ws.WsChannelBridgeService;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideUI;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerGarbageFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.StrangerListTabModeFragment;
import com.ss.android.ugc.aweme.notice.api.DouyinNoticeManager;
import com.ss.android.ugc.aweme.notice.api.list.NoticeListService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AObjectS178S0100000_41 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public AObjectS178S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS178S0100000_41 aObjectS178S0100000_41, Object obj) {
        ((NoticePushGuideUI) aObjectS178S0100000_41.l0).getRipsContext().LIZLLL(((NoticePushGuideUI) aObjectS178S0100000_41.l0).getClass());
    }

    public static final void onChanged$0(AObjectS178S0100000_41 aObjectS178S0100000_41, Object obj) {
        if (Intrinsics.areEqual("NOTIFICATION", obj)) {
            WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
            if (!wsServiceManager.getWsMessageService().isConnected()) {
                WsChannelBridgeService wsChannelBridgeService = wsServiceManager.getWsChannelBridgeService();
                Application application = ((FragmentActivity) aObjectS178S0100000_41.l0).getApplication();
                Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                wsChannelBridgeService.initAndConnect(application, "MainTabClick");
                MonitorUtils.monitorStatusRate("aweme_long_connection_progress", 10, null);
            }
            if (!C156Z.LIZ) {
                C156Z.LIZ = true;
                DouyinNoticeManager.LIZ.getClass();
                Object value = DouyinNoticeManager.LIZIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((NoticeListService) value).fetchGameHelperNotice();
            }
        }
    }

    public static final void onChanged$5(AObjectS178S0100000_41 aObjectS178S0100000_41, Object obj) {
        C204921150i c204921150i = (C204921150i) aObjectS178S0100000_41.l0;
        c204921150i.getClass();
        ThreadUtils.runOnUiThread(new RunnableC204917150e(c204921150i));
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("state change: activity=");
        sb.append(((C204921150i) aObjectS178S0100000_41.l0).f4159t);
        sb.append(", state=");
        sb.append(obj);
        sb.append(", hasCode=");
        sb.append(((C204921150i) aObjectS178S0100000_41.l0).hashCode());
        campaignLogger.d("OrderConcertBottomPresenter", StringBuilderCache.release(sb));
    }

    public static final void onChanged$2(AObjectS178S0100000_41 aObjectS178S0100000_41, Object obj) {
        List mutableList;
        List list = (List) obj;
        C1857590yKY c1857590yKY = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
        C1857590yKY c1857590yKY2 = null;
        C1857590yKY c1857590yKY3 = null;
        RecyclerView recyclerView = null;
        RecyclerView recyclerView2 = null;
        if (c1857590yKY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY = null;
        }
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        c1857590yKY.setData(mutableList);
        boolean z = true;
        if (((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).c.isLoading()) {
            C1857590yKY c1857590yKY4 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
            if (c1857590yKY4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                c1857590yKY4 = null;
            }
            List<T> list2 = c1857590yKY4.mItems;
            if (list2 != 0 && list2.size() == 0) {
                return;
            }
            C1857590yKY c1857590yKY5 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
            if (c1857590yKY5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            } else {
                c1857590yKY3 = c1857590yKY5;
            }
            c1857590yKY3.showLoadMoreLoading();
            return;
        }
        C1857590yKY c1857590yKY6 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
        if (c1857590yKY6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY6 = null;
        }
        List<T> list3 = c1857590yKY6.mItems;
        if (list3 == 0 || list3.size() != 0) {
            z = false;
        }
        if (z) {
            View view = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).f;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emptyView");
                view = null;
            }
            view.setVisibility(0);
            RecyclerView recyclerView3 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).e;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setVisibility(8);
            return;
        }
        View view2 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).f;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            view2 = null;
        }
        view2.setVisibility(8);
        RecyclerView recyclerView4 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setVisibility(0);
        if (Intrinsics.areEqual(((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).c.g, Boolean.TRUE)) {
            C1857590yKY c1857590yKY7 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
            if (c1857590yKY7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                c1857590yKY7 = null;
            }
            RecyclerView recyclerView5 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).e;
            if (recyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            } else {
                recyclerView2 = recyclerView5;
            }
            c1857590yKY7.LLLLLLZ(recyclerView2, false, "上拉加载更多");
            return;
        }
        C1857590yKY c1857590yKY8 = ((StrangerGarbageFragmentV2) aObjectS178S0100000_41.l0).d;
        if (c1857590yKY8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
        } else {
            c1857590yKY2 = c1857590yKY8;
        }
        c1857590yKY2.LLLLLLLLLL();
    }

    public static final void onChanged$3(AObjectS178S0100000_41 aObjectS178S0100000_41, Object obj) {
        List mutableList;
        List list = (List) obj;
        C1857590yKY c1857590yKY = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
        C1857590yKY c1857590yKY2 = null;
        DmtStatusView dmtStatusView = null;
        C1857590yKY c1857590yKY3 = null;
        RecyclerView recyclerView = null;
        if (c1857590yKY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
            c1857590yKY = null;
        }
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        c1857590yKY.setData(mutableList);
        DmtStatusView dmtStatusView2 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.reset();
        AbstractC20455714uG abstractC20455714uG = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).o;
        if (abstractC20455714uG == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
            abstractC20455714uG = null;
        }
        if (abstractC20455714uG.isLoading()) {
            C1857590yKY c1857590yKY4 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
            if (c1857590yKY4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                c1857590yKY4 = null;
            }
            List<T> list2 = c1857590yKY4.mItems;
            if (list2 != 0 && list2.size() == 0) {
                DmtStatusView dmtStatusView3 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView3 = null;
                }
                dmtStatusView3.showLoading();
                RecyclerView recyclerView2 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).d;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView2 = null;
                }
                recyclerView2.setVisibility(8);
                DmtStatusView dmtStatusView4 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    dmtStatusView = dmtStatusView4;
                }
                dmtStatusView.setVisibility(0);
            } else {
                RecyclerView recyclerView3 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).d;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView3 = null;
                }
                recyclerView3.setVisibility(0);
                DmtStatusView dmtStatusView5 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView5 = null;
                }
                dmtStatusView5.setVisibility(8);
                C1857590yKY c1857590yKY5 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
                if (c1857590yKY5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                } else {
                    c1857590yKY3 = c1857590yKY5;
                }
                c1857590yKY3.showLoadMoreLoading();
            }
        } else {
            C1857590yKY c1857590yKY6 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
            if (c1857590yKY6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                c1857590yKY6 = null;
            }
            List<T> list3 = c1857590yKY6.mItems;
            if (list3 != 0 && list3.size() == 0) {
                DmtStatusView dmtStatusView6 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView6 = null;
                }
                dmtStatusView6.showEmpty(true);
                RecyclerView recyclerView4 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).d;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView4 = null;
                }
                recyclerView4.setVisibility(8);
                DmtStatusView dmtStatusView7 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView7 = null;
                }
                dmtStatusView7.setVisibility(0);
            } else {
                RecyclerView recyclerView5 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).d;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                    recyclerView5 = null;
                }
                recyclerView5.setVisibility(0);
                DmtStatusView dmtStatusView8 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).e;
                if (dmtStatusView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView8 = null;
                }
                dmtStatusView8.setVisibility(8);
            }
            AbstractC20455714uG abstractC20455714uG2 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).o;
            if (abstractC20455714uG2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("strangerModel");
                abstractC20455714uG2 = null;
            }
            if (Intrinsics.areEqual(abstractC20455714uG2.g, Boolean.TRUE)) {
                C1857590yKY c1857590yKY7 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
                if (c1857590yKY7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                    c1857590yKY7 = null;
                }
                RecyclerView recyclerView6 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).d;
                if (recyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                } else {
                    recyclerView = recyclerView6;
                }
                c1857590yKY7.LLLLLLLZIL(recyclerView, false);
            } else {
                C1857590yKY c1857590yKY8 = ((StrangerListTabModeFragment) aObjectS178S0100000_41.l0).g;
                if (c1857590yKY8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapterV2");
                } else {
                    c1857590yKY2 = c1857590yKY8;
                }
                c1857590yKY2.LLLLLLLLLL();
            }
        }
        StrangerListTabModeFragment strangerListTabModeFragment = (StrangerListTabModeFragment) aObjectS178S0100000_41.l0;
        Disposable disposable = strangerListTabModeFragment.r;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableCreate = Observable.create(new AOSubscribeS779S0100000_41(strangerListTabModeFragment, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Disposable disposableSubscribe = C03WD.LIZ(observableCreate).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(strangerListTabModeFragment, 57), 36), new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(strangerListTabModeFragment, 58), 36));
        Intrinsics.checkNotNull(disposableSubscribe);
        IMExtKt.autoDispose(disposableSubscribe, strangerListTabModeFragment.getViewLifecycleOwner());
        strangerListTabModeFragment.r = disposableSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$4(Y.AObjectS178S0100000_41 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS178S0100000_41.onChanged$4(Y.AObjectS178S0100000_41, java.lang.Object):void");
    }
}
