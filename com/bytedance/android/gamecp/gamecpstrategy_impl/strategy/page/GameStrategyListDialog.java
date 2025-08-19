package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page;

import X.AnonymousClass1208;
import X.C0WPS;
import X.C1109704Fo;
import X.C12CK;
import X.C1478570oTE;
import X.C19599911fW;
import X.C19661211pP;
import X.C19670511qu;
import X.C19705111wU;
import X.C19706611wj;
import X.C19759412Cn;
import X.C826900WPd;
import X.C846970X4i;
import X.C903660ZQj;
import X.InterfaceC19661911pW;
import X.InterfaceC19705211wV;
import X.InterfaceC19711311xU;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS126S0100000_39;
import Y.ASListenerS27S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.LayoutAnimationController;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.gamedetail.PageVideoAndLiveProcessor;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.business.view.CommonErrorView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.StrategyFeedPlayController;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.api.GamePromoteStrategyApi;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyListDialog;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.ies.sve_core.Store;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0121000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class GameStrategyListDialog extends DialogFragment {
    public static final C19706611wj Companion = new Object() { // from class: X.11wj
    };
    public static final String TAG = "GameStrategyListDialog";
    public boolean isStrategySecondPageLynx;
    public ConstraintLayout mClTabView;
    public Disposable mCloseStrategyPageDispose;
    public GamePromoteStrategyContentAdapterV2 mContentAdapter;
    public View mContentView;
    public GameFeedTabInfo mCurTabInfo;
    public int mCurTabPosition;
    public Disposable mHideNativeNaviDispose;
    public View mIvBack;
    public RecyclerView mListView;
    public InterfaceC19705211wV mListener;
    public Disposable mLiveEndDispose;
    public int mLiveOffset;
    public LoadingStatusView mLoadingView;
    public GameDetailLynxCard mLynxCard;
    public GameStrategyDialogTitleView mNativeTitleView;
    public int mPromoteScene;
    public Disposable mRequestDispose;
    public View mStatusBarView;
    public Store mStore;
    public GamePromoteStrategyTabAdapterV2 mTabAdapter;
    public RecyclerView mTabListView;
    public int mVideoOffset;
    public FrameLayout mflbackground;
    public InterfaceC19661911pW pageAccessoryProcessor;
    public long totalScrollY;
    public boolean useNewUi;
    public List<GameFeedItem> mFeedList = CollectionsKt__CollectionsKt.emptyList();
    public String mGameId = "";
    public String mGameName = "";
    public String mRoomId = "";
    public String mAnchorId = "";
    public String mVideoId = "";
    public String mBizType = "";
    public String schema = "";
    public int headerBgColor = R.color.white;
    public boolean mMuteWhenEnter = true;
    public boolean isLight = true;
    public String detailPageInitialData = "";
    public List<GameFeedTabInfo> mTabList = CollectionsKt__CollectionsKt.emptyList();
    public final boolean mIsPortrait = !C0WPS.LIZ();

    private final void setContentAdapterListener() {
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.mContentAdapter;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.q = new InterfaceC19711311xU() { // from class: X.11wS
                @Override // X.InterfaceC19711311xU
                public final void LIZ() {
                    InterfaceC19705211wV interfaceC19705211wV = this.LIZ.mListener;
                    if (interfaceC19705211wV != null) {
                        interfaceC19705211wV.LIZ();
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZLLL(int i) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    RecyclerView recyclerView = this.LIZ.mListView;
                    if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).k2();
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LJ(final int i) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                    RecyclerView recyclerView = this.LIZ.mListView;
                    if (recyclerView != null && (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i)) != null && (viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder)) {
                        GameStrategyListDialog gameStrategyListDialog = this.LIZ;
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).l2();
                        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = gameStrategyListDialog.mContentAdapter;
                        if (gamePromoteStrategyContentAdapterV22 != null) {
                            gamePromoteStrategyContentAdapterV22.n = -1;
                        }
                    }
                    final GameStrategyListDialog gameStrategyListDialog2 = this.LIZ;
                    RecyclerView recyclerView2 = gameStrategyListDialog2.mListView;
                    if (recyclerView2 != null) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView2, new Runnable() { // from class: X.11wT
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView recyclerView3 = gameStrategyListDialog2.mListView;
                                if (recyclerView3 != null) {
                                    recyclerView3.scrollToPosition(i);
                                }
                            }
                        }, 500L);
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LJFF(C19708111wy list) {
                    String str;
                    Intrinsics.checkNotNullParameter(list, "list");
                    GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = this.LIZ.mContentAdapter;
                    if (gamePromoteStrategyContentAdapterV22 != null) {
                        C19708111wy c19708111wy = new C19708111wy(null);
                        GameStrategyListDialog gameStrategyListDialog = this.LIZ;
                        c19708111wy.LIZ = list.LIZ;
                        c19708111wy.LIZJ = list.LIZJ;
                        c19708111wy.LIZLLL = list.LIZLLL;
                        c19708111wy.LJ = list.LJ;
                        GameFeedTabInfo gameFeedTabInfo = gameStrategyListDialog.mCurTabInfo;
                        if (gameFeedTabInfo == null || (str = gameFeedTabInfo.a) == null) {
                            str = "";
                        }
                        c19708111wy.LJFF = str;
                        StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapterV22.p;
                        strategyFeedPlayController.getClass();
                        GameCPLogger.LIZJ("StrategyFeedPlayController", "setDetailFeedList ");
                        strategyFeedPlayController.LIZLLL = c19708111wy;
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZIZ(int i, long j) {
                    RecyclerView recyclerView = this.LIZ.mListView;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof GameStrategyVideoViewHolder) && viewHolderFindViewHolderForAdapterPosition != null) {
                        int i2 = GameStrategyVideoViewHolder.S;
                        ((GameStrategyVideoViewHolder) viewHolderFindViewHolderForAdapterPosition).m2(j, false);
                    }
                }

                @Override // X.InterfaceC19711311xU
                public final void LIZJ(C19706811wl state, boolean z) {
                    RecyclerView recyclerView;
                    GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22;
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (z && (((recyclerView = this.LIZ.mListView) == null || !recyclerView.isComputingLayout()) && (gamePromoteStrategyContentAdapterV22 = this.LIZ.mContentAdapter) != null)) {
                        gamePromoteStrategyContentAdapterV22.LLLLLJLJLL(state, false);
                    }
                    InterfaceC19705211wV interfaceC19705211wV = this.LIZ.mListener;
                    if (interfaceC19705211wV != null) {
                        interfaceC19705211wV.LIZIZ(state);
                    }
                }
            };
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        removeStatusBarView();
        GameDetailLynxCard gameDetailLynxCard = this.mLynxCard;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.LJFF();
        }
    }

    private final void initStrategyLogger() {
        C19705111wU.LIZ = Integer.valueOf(this.mPromoteScene);
        C19705111wU.LIZIZ = this.mRoomId;
        C19705111wU.LIZJ = this.mAnchorId;
        C19705111wU.LIZLLL = this.mGameId;
    }

    private final void showLoadingView() {
        RecyclerView recyclerView = this.mListView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LoadingStatusView loadingStatusView = this.mLoadingView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = this.mLoadingView;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
        }
        LoadingStatusView loadingStatusView3 = this.mLoadingView;
        if (loadingStatusView3 != null) {
            loadingStatusView3.LIZLLL();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        Disposable disposable;
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            interfaceC19661911pW.LIZLLL();
        }
        super.dismiss();
        Disposable disposable2 = this.mRequestDispose;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.mRequestDispose) != null) {
            disposable.dispose();
        }
    }

    public final void hideLoadingView() {
        RecyclerView recyclerView = this.mListView;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LoadingStatusView loadingStatusView = this.mLoadingView;
        if (loadingStatusView != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(loadingStatusView);
        }
        LoadingStatusView loadingStatusView2 = this.mLoadingView;
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.mContentAdapter;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onPause();
        }
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            interfaceC19661911pW.LIZ(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.mContentAdapter;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onResume();
        }
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            interfaceC19661911pW.onResume(true);
        }
    }

    public final void showEmpty() {
        RecyclerView recyclerView = this.mListView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LoadingStatusView loadingStatusView = this.mLoadingView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = this.mLoadingView;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
        }
        LoadingStatusView loadingStatusView3 = this.mLoadingView;
        if (loadingStatusView3 != null) {
            loadingStatusView3.LIZIZ();
        }
    }

    public final void showError() {
        RecyclerView recyclerView = this.mListView;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LoadingStatusView loadingStatusView = this.mLoadingView;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = this.mLoadingView;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
        }
        LoadingStatusView loadingStatusView3 = this.mLoadingView;
        if (loadingStatusView3 != null) {
            loadingStatusView3.LIZJ();
        }
    }

    private final View getEmptyView() {
        Context context = getContext();
        if (context != null) {
            C1109704Fo c1109704Fo = new C1109704Fo(context);
            c1109704Fo.setImageLayoutParams(new LinearLayout.LayoutParams(C826900WPd.LIZIZ(240.0f), C826900WPd.LIZIZ(160.0f)));
            c1109704Fo.setMsgText(C826900WPd.LJIIJ(R.string.__res_0x7f113581));
            c1109704Fo.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            return c1109704Fo;
        }
        return new View(getContext());
    }

    private final void removeStatusBarView() {
        Window window;
        ViewGroup viewGroup;
        View view = this.mStatusBarView;
        if (view != null && view.getParent() != null) {
            if (GameCpTargetUtils.isDouyinOrDylite()) {
                Dialog dialog = getDialog();
                if (dialog == null || (window = dialog.getWindow()) == null) {
                    return;
                }
            } else {
                FragmentActivity activity = getActivity();
                if (activity == null || (window = activity.getWindow()) == null) {
                    return;
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
    }

    private final View getErrorView() {
        Context context = getContext();
        if (context != null) {
            CommonErrorView commonErrorView = new CommonErrorView(context, null, 0);
            commonErrorView.setOnRetryClickListener(new ALambdaS870S0100000_39(this, 150));
            commonErrorView.setImageLayoutParams(new LinearLayout.LayoutParams(C826900WPd.LIZIZ(240.0f), C826900WPd.LIZIZ(160.0f)));
            commonErrorView.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            commonErrorView.setRetryButtonBackground(C826900WPd.LJFF(R.drawable.__res_0x7f0821d9));
            commonErrorView.setRetryButtonTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cc8));
            return commonErrorView;
        }
        return new View(getContext());
    }

    private final void initLoadingView() {
        View view = this.mContentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        this.mLoadingView = (LoadingStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._388_res_0x7f0ac3e7);
        Context context = getContext();
        if (context != null) {
            if (GameCpTargetUtils.isSaaS()) {
                LoadingStatusView loadingStatusView = this.mLoadingView;
                if (loadingStatusView != null) {
                    C19661211pP c19661211pPLIZ = C19661211pP.LIZ(context);
                    c19661211pPLIZ.LIZIZ(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705fc));
                    loadingStatusView.setBuilder(c19661211pPLIZ);
                }
            } else {
                LoadingStatusView loadingStatusView2 = this.mLoadingView;
                if (loadingStatusView2 != null) {
                    C19661211pP c19661211pPLIZ2 = C19661211pP.LIZ(getContext());
                    c19661211pPLIZ2.LIZLLL = getErrorView();
                    c19661211pPLIZ2.LIZJ = getEmptyView();
                    c19661211pPLIZ2.LIZIZ = new DouyinLoadingLayout(context);
                    loadingStatusView2.setBuilder(c19661211pPLIZ2);
                }
            }
        }
        showLoadingView();
    }

    private final void initStrategyTabRecyclerView() {
        View view = this.mContentView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        this.mClTabView = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dsv);
        View view3 = this.mContentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
        } else {
            view2 = view3;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wqj);
        this.mTabListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Sd
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view4, parent, state);
                    if (parent.getChildLayoutPosition(view4) == state.getItemCount() - 1) {
                        outRect.right = C826900WPd.LIZIZ(8.0f);
                    }
                }
            });
        }
        Context context = getContext();
        if (context != null) {
            GamePromoteStrategyTabAdapterV2 gamePromoteStrategyTabAdapterV2 = new GamePromoteStrategyTabAdapterV2(context, new ArrayList(), "promote_detail_walkthrough");
            this.mTabAdapter = gamePromoteStrategyTabAdapterV2;
            gamePromoteStrategyTabAdapterV2.c = new ALambdaS976S0100000_39(this, 21);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(0);
            RecyclerView recyclerView2 = this.mTabListView;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(linearLayoutManager);
            }
            RecyclerView recyclerView3 = this.mTabListView;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter(this.mTabAdapter);
            }
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        WindowManager.LayoutParams attributes = null;
        if (dialog != null) {
            window = dialog.getWindow();
            if (window != null) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
                }
                attributes = window.getAttributes();
            }
        } else {
            window = null;
        }
        if (this.mIsPortrait) {
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -1;
            }
        } else if (attributes != null) {
            attributes.width = C826900WPd.LIZIZ(375.0f);
            attributes.gravity = 85;
            attributes.height = -1;
        }
        if (window != null) {
            window.setAttributes(attributes);
        }
        if (!this.isStrategySecondPageLynx) {
            initStatusBarView();
        }
        if (this.isStrategySecondPageLynx && !this.isLight) {
            C846970X4i.LIZLLL(window);
        } else {
            C846970X4i.LJ(window);
        }
        C846970X4i.LIZ(window);
    }

    private final void initStatusBarView() {
        FragmentActivity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog;
        if (this.mStatusBarView == null && this.mIsPortrait) {
            this.mStatusBarView = new View(getActivity());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, C903660ZQj.LIZ(getActivity()));
            View view = this.mStatusBarView;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            View view2 = this.mStatusBarView;
            if (view2 != null) {
                view2.setBackgroundResource(R.color.white);
            }
            View view3 = this.mStatusBarView;
            if (view3 != null) {
                view3.bringToFront();
            }
            View view4 = null;
            if (!GameCpTargetUtils.isDouyinOrDylite() ? !((activity = getActivity()) == null || (window = activity.getWindow()) == null) : !((dialog = getDialog()) == null || (window = dialog.getWindow()) == null)) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(this.mStatusBarView);
            View view5 = this.mContentView;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            } else {
                view4 = view5;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.dsu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C19670511qu.LJII(C903660ZQj.LIZ(getActivity()), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
    }

    private final void initStrategyContentRecyclerView() {
        View view = this.mContentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wqf);
        this.mListView = recyclerView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.11wP
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    int childLayoutPosition = parent.getChildLayoutPosition(view2);
                    int itemCount = state.getItemCount() - 1;
                    if (childLayoutPosition == 0) {
                        GameStrategyListDialog gameStrategyListDialog = this.a;
                        if (!gameStrategyListDialog.isStrategySecondPageLynx || gameStrategyListDialog.isLight) {
                            outRect.top = C826900WPd.LIZIZ(8.0f);
                        }
                    }
                    if (childLayoutPosition != itemCount) {
                        outRect.bottom = C826900WPd.LIZIZ(8.0f);
                    }
                }
            });
        }
        RecyclerView recyclerView2 = this.mListView;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS27S0100000_39(this, 10));
        }
        Context context = getContext();
        if (context != null) {
            GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = new GamePromoteStrategyContentAdapterV2(context, this.mPromoteScene, "promote_detail_walkthrough", new ArrayList(), this.mStore, true, this.mMuteWhenEnter, 16);
            this.mContentAdapter = gamePromoteStrategyContentAdapterV2;
            gamePromoteStrategyContentAdapterV2.o = new ALambdaS870S0100000_39(this, 151);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            linearLayoutManager.setOrientation(1);
            RecyclerView recyclerView3 = this.mListView;
            if (recyclerView3 != null) {
                recyclerView3.setLayoutManager(linearLayoutManager);
            }
            RecyclerView recyclerView4 = this.mListView;
            if (recyclerView4 != null) {
                recyclerView4.setAdapter(this.mContentAdapter);
            }
        }
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = this.mContentAdapter;
        if (gamePromoteStrategyContentAdapterV22 != null) {
            StrategyFeedPlayController strategyFeedPlayController = gamePromoteStrategyContentAdapterV22.p;
            strategyFeedPlayController.getClass();
            IFeedPlayerController iFeedPlayerController = strategyFeedPlayController.LIZJ;
            if (iFeedPlayerController != null) {
                iFeedPlayerController.setEnterMethod("strategy_card");
            }
        }
        RecyclerView recyclerView5 = this.mListView;
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.11wO
                public boolean a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView6, int i) {
                    RecyclerView.LayoutManager layoutManager;
                    GameStrategyListDialog gameStrategyListDialog;
                    GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV23;
                    GameStrategyListDialog gameStrategyListDialog2;
                    GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV24;
                    RecyclerView recyclerView7;
                    boolean z;
                    Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                    super.onScrollStateChanged(recyclerView6, i);
                    if (i != 0 && !this.a) {
                        return;
                    }
                    RecyclerView recyclerView8 = this.b.mListView;
                    if (recyclerView8 != null) {
                        if (recyclerView8.canScrollVertically(-1)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        recyclerView8.setNestedScrollingEnabled(z);
                    }
                    RecyclerView recyclerView9 = this.b.mListView;
                    if (recyclerView9 != null) {
                        layoutManager = recyclerView9.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                    GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV25 = this.b.mContentAdapter;
                    if (gamePromoteStrategyContentAdapterV25 != null && iFindLastVisibleItemPosition == gamePromoteStrategyContentAdapterV25.getItemCount() - 1 && (gamePromoteStrategyContentAdapterV24 = (gameStrategyListDialog2 = this.b).mContentAdapter) != null && gamePromoteStrategyContentAdapterV24.r && (recyclerView7 = gameStrategyListDialog2.mListView) != null) {
                        recyclerView7.smoothScrollToPosition(iFindLastVisibleItemPosition);
                    }
                    if (!recyclerView6.canScrollVertically(1) && (gamePromoteStrategyContentAdapterV23 = (gameStrategyListDialog = this.b).mContentAdapter) != null && gamePromoteStrategyContentAdapterV23.r) {
                        gameStrategyListDialog.requestStrategyFeedList(false, false, "", gameStrategyListDialog.mCurTabPosition, 10);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView6, int i, int i2) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(recyclerView6, "recyclerView");
                    super.onScrolled(recyclerView6, i, i2);
                    if (i2 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.a = z;
                }
            });
        }
    }

    private final void initView() {
        int i;
        initLoadingView();
        initStrategyContentRecyclerView();
        initStrategyTabRecyclerView();
        View view = this.mContentView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        this.mLynxCard = (GameDetailLynxCard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_l);
        View view3 = this.mContentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view3 = null;
        }
        GameStrategyDialogTitleView gameStrategyDialogTitleView = (GameStrategyDialogTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.y_k);
        this.mNativeTitleView = gameStrategyDialogTitleView;
        if (gameStrategyDialogTitleView != null) {
            if (this.isStrategySecondPageLynx) {
                i = 8;
            } else {
                i = 0;
            }
            gameStrategyDialogTitleView.setVisibility(i);
        }
        View view4 = this.mContentView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.iv_back);
        this.mIvBack = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 142));
        }
        View view5 = this.mContentView;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
        } else {
            view2 = view5;
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iu__res_0x7f0a3cda);
        this.mflbackground = frameLayout;
        if (this.isStrategySecondPageLynx && !this.isLight) {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            FrameLayout frameLayout2 = this.mflbackground;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundColor(this.headerBgColor);
            }
        } else if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("gamecpCloseStrategyListPage").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.mCloseStrategyPageDispose = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 316));
    }

    private final void parseParams() {
        String string;
        String string2;
        int i;
        String string3;
        String string4;
        String string5;
        String string6;
        boolean z;
        boolean z2;
        String string7;
        int i2;
        String string8;
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("game_id")) == null) {
            string = "";
        }
        this.mGameId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("game_name")) == null) {
            string2 = "";
        }
        this.mGameName = string2;
        Bundle arguments3 = getArguments();
        boolean z3 = false;
        if (arguments3 != null) {
            i = arguments3.getInt("promote_scene");
        } else {
            i = 0;
        }
        this.mPromoteScene = i;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string3 = arguments4.getString("room_id")) == null) {
            string3 = "";
        }
        this.mRoomId = string3;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string4 = arguments5.getString("anchor_id")) == null) {
            string4 = "";
        }
        this.mAnchorId = string4;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (string5 = arguments6.getString("video_id")) == null) {
            string5 = "";
        }
        this.mVideoId = string5;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (string6 = arguments7.getString("biz_type")) == null) {
            string6 = "";
        }
        this.mBizType = string6;
        Bundle arguments8 = getArguments();
        boolean z4 = true;
        if (arguments8 != null) {
            z = arguments8.getBoolean("is_mute");
        } else {
            z = true;
        }
        this.mMuteWhenEnter = z;
        Bundle arguments9 = getArguments();
        if (arguments9 != null) {
            z2 = arguments9.getBoolean("use_new_ui");
        } else {
            z2 = false;
        }
        this.useNewUi = z2;
        Bundle arguments10 = getArguments();
        if (arguments10 != null) {
            z4 = arguments10.getBoolean("is_light");
        }
        this.isLight = z4;
        Bundle arguments11 = getArguments();
        if (arguments11 != null) {
            z3 = arguments11.getBoolean("is_strategy_second_page_test");
        }
        this.isStrategySecondPageLynx = z3;
        Bundle arguments12 = getArguments();
        if (arguments12 == null || (string7 = arguments12.getString("schema")) == null) {
            string7 = "";
        }
        this.schema = string7;
        Bundle arguments13 = getArguments();
        if (arguments13 != null) {
            i2 = arguments13.getInt("header_bg_color");
        } else {
            i2 = R.color.white;
        }
        this.headerBgColor = i2;
        Bundle arguments14 = getArguments();
        if (arguments14 != null && (string8 = arguments14.getString("detailPageInitialData")) != null) {
            str = string8;
        }
        this.detailPageInitialData = str;
    }

    public final void bindStore(Store store) {
        this.mStore = store;
    }

    public final void setListener(InterfaceC19705211wV listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.mIsPortrait) {
            i = R.style.__res_0x7f120829;
        } else {
            i = R.style.__res_0x7f12082a;
        }
        setStyle(0, i);
    }

    private final void initTrack(View view) {
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIJJLI(this, view, "strategy_detail", new LinkedHashMap(), MapsKt__MapsKt.mapOf(TuplesKt.to("previous_page", "promote_detail"), TuplesKt.to("previous_module", "['strategy_area','see_more']")), true, false);
    }

    public final int getLabelSelectPosition(List<GameFeedTabInfo> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list.get(i).c, Boolean.TRUE)) {
                    return i;
                }
            }
        }
        return 0;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        if (this.mIsPortrait && Build.VERSION.SDK_INT >= 28) {
            Window window = dialogOnCreateDialog.getWindow();
            if (window != null) {
                attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.layoutInDisplayCutoutMode = 1;
                }
            } else {
                attributes = null;
            }
            Window window2 = dialogOnCreateDialog.getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Disposable disposable;
        Disposable disposable2;
        Disposable disposable3;
        List<Fragment> fragments;
        int size;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC19705211wV interfaceC19705211wV = this.mListener;
        if (interfaceC19705211wV != null) {
            interfaceC19705211wV.onDismiss();
        }
        InterfaceC19661911pW interfaceC19661911pW = this.pageAccessoryProcessor;
        if (interfaceC19661911pW != null) {
            interfaceC19661911pW.onDismiss();
        }
        Disposable disposable4 = this.mLiveEndDispose;
        if ((disposable4 == null || !disposable4.isDisposed()) && (disposable = this.mLiveEndDispose) != null) {
            disposable.dispose();
        }
        Disposable disposable5 = this.mHideNativeNaviDispose;
        if ((disposable5 == null || !disposable5.isDisposed()) && (disposable2 = this.mHideNativeNaviDispose) != null) {
            disposable2.dispose();
        }
        Disposable disposable6 = this.mCloseStrategyPageDispose;
        if ((disposable6 == null || !disposable6.isDisposed()) && (disposable3 = this.mCloseStrategyPageDispose) != null) {
            disposable3.dispose();
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && (fragments = fragmentManager.getFragments()) != null && (size = fragments.size()) >= 2) {
            Intrinsics.checkNotNull(fragments);
            Fragment fragment = fragments.get(size - 2);
            if (fragment instanceof AudienceGamePromoteDialogV2) {
                fragment.setUserVisibleHint(true);
            }
        }
    }

    public final void runLayoutAnimation(RecyclerView recyclerView, Function0<Unit> function0) {
        if (recyclerView == null) {
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(200L);
        LayoutAnimationController layoutAnimationController = new LayoutAnimationController(alphaAnimation);
        layoutAnimationController.setDelay(0.0f);
        recyclerView.setLayoutAnimation(layoutAnimationController);
        function0.invoke();
        recyclerView.scheduleLayoutAnimation();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        GameDetailLynxCard gameDetailLynxCard;
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = this.mContentView;
        View view3 = null;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view2 = null;
        }
        View rootView = view2.getRootView();
        if (rootView instanceof FrameLayout) {
            frameLayout = (FrameLayout) rootView;
        } else {
            frameLayout = null;
        }
        PageVideoAndLiveProcessor pageVideoAndLiveProcessor = new PageVideoAndLiveProcessor(this, frameLayout, getArguments(), false, false);
        this.pageAccessoryProcessor = pageVideoAndLiveProcessor;
        pageVideoAndLiveProcessor.LIZIZ(true);
        super.onViewCreated(view, bundle);
        parseParams();
        initWindow();
        initView();
        setContentAdapterListener();
        View view4 = this.mContentView;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
        } else {
            view3 = view4;
        }
        initTrack(view3);
        requestStrategyFeedList(true, true, "", 0, 10);
        initStrategyLogger();
        this.mLiveEndDispose = C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 317), 75));
        if (this.isStrategySecondPageLynx && (gameDetailLynxCard = this.mLynxCard) != null) {
            GameDetailLynxCard.LIZJ(gameDetailLynxCard, this.schema, new LinkedHashMap());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d145e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mContentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void requestStrategyFeedList(final boolean z, final boolean z2, String str, int i, int i2) {
        int i3;
        Disposable disposable;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2;
        String str2 = str;
        if (z) {
            showLoadingView();
        } else {
            hideLoadingView();
        }
        if (!z && !z2 && (gamePromoteStrategyContentAdapterV2 = this.mContentAdapter) != null) {
            gamePromoteStrategyContentAdapterV2.LLLLLJIL(1, gamePromoteStrategyContentAdapterV2.r);
        }
        Disposable disposable2 = this.mRequestDispose;
        int i4 = 0;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.mRequestDispose) != null) {
            disposable.dispose();
        }
        GamePromoteStrategyApi gamePromoteStrategyApi = (GamePromoteStrategyApi) C12CK.LIZ().LIZIZ(GamePromoteStrategyApi.class);
        String str3 = this.mGameId;
        Disposable disposableSubscribe = null;
        if (z) {
            i3 = 0;
        } else {
            GameFeedTabInfo gameFeedTabInfo = this.mCurTabInfo;
            if (gameFeedTabInfo != null) {
                str2 = gameFeedTabInfo.a;
            } else {
                str2 = null;
            }
            i3 = this.mVideoOffset;
        }
        Integer numValueOf = Integer.valueOf(i3);
        if (!z) {
            i4 = this.mLiveOffset;
        }
        Observable<C19759412Cn<GetGameFeedResponse>> observableObserveOn = gamePromoteStrategyApi.getGameFeed(str3, str2, numValueOf, Integer.valueOf(i4), Integer.valueOf(i2), 1, 0).observeOn(AndroidSchedulers.mainThread());
        if (observableObserveOn != null) {
            disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS1S0121000_39(z, this, z2, i, 1), 75), new AConsumerS126S0100000_39((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyListDialog.requestStrategyFeedList.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    if (th2 instanceof CustomApiServerException) {
                        CustomApiServerException customApiServerException = (CustomApiServerException) th2;
                        ToastUtil.LIZIZ(customApiServerException.getPrompt(), 0);
                        Intrinsics.checkNotNullExpressionValue(customApiServerException.getXTtLogId(), "getXTtLogId(...)");
                    }
                    if (z2) {
                        this.hideLoadingView();
                        this.showError();
                    } else if (z) {
                        ToastUtil.LIZ(R.string.__res_0x7f119877);
                        GameStrategyListDialog gameStrategyListDialog = this;
                        GamePromoteStrategyTabAdapterV2 gamePromoteStrategyTabAdapterV2 = gameStrategyListDialog.mTabAdapter;
                        if (gamePromoteStrategyTabAdapterV2 != null) {
                            gamePromoteStrategyTabAdapterV2.LLLLJI(gameStrategyListDialog.mCurTabPosition);
                        }
                        this.hideLoadingView();
                    } else {
                        ToastUtil.LIZ(R.string.__res_0x7f119877);
                        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV22 = this.mContentAdapter;
                        if (gamePromoteStrategyContentAdapterV22 != null) {
                            gamePromoteStrategyContentAdapterV22.LLLLLJIL(3, gamePromoteStrategyContentAdapterV22.r);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, 75));
        }
        this.mRequestDispose = disposableSubscribe;
    }
}
