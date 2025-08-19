package com.bytedance.android.ec.adapter.impl;

import X.C1IVQ;
import X.C1IVS;
import X.C1IVV;
import X.C2388431IVa;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.adapter.api.IECLivePlayFragmentCreatedEnv;
import com.bytedance.android.ec.adapter.api.IECToolbarHandler;
import com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter;
import com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout;
import com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction;
import com.bytedance.android.ec.adapter.impl.utils.MessageUtil;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.livesdkapi.buynow.IECBuyNowService;
import com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.livesdkapi.drawer.ILiveDrawerParentAction;
import com.bytedance.android.livesdkapi.linkmic.IECLiveLinkmicService;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayService;
import com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.ILivePlayFragmentCreatedEnv;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class CommerceServiceAdapterDelegate implements IHostCommerceServiceLive {
    public static final C2388431IVa Companion = new Object() { // from class: X.1IVa
    };
    public final IHostCommerceServiceAdapter realServiceLive;

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public IECLiveLinkmicService getECLiveLinkmicService() {
        return null;
    }

    public /* bridge */ /* synthetic */ void tryShowSaasCouponDialog(Context context, Bundle bundle, Function1 function1) {
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void injectMessage() {
        MessageUtil.injectMessage();
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public boolean enableFullLiveCommerce() {
        return this.realServiceLive.enableFullLiveCommerce();
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public boolean isProductDetailPageExpanded() {
        return this.realServiceLive.isProductDetailPageExpanded();
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public boolean onBackPressed() {
        return this.realServiceLive.onBackPressed();
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void updatePromotionList() {
        this.realServiceLive.updatePromotionList();
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive, com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive
    public IECBuyNowService getBuyNowService() {
        final com.bytedance.android.ec.adapter.api.buynow.IECBuyNowService buyNowService = this.realServiceLive.getBuyNowService();
        if (buyNowService != null) {
            return new IECBuyNowService() { // from class: X.0JYW
                @Override // com.bytedance.android.livesdkapi.buynow.IECBuyNowService
                public final void appendParams(Map<String, Object> targetParams, String str) {
                    Intrinsics.checkNotNullParameter(targetParams, "targetParams");
                    buyNowService.appendParams(targetParams, str);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public IECLiveReplayService getECLiveReplayService() {
        final com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayService eCLiveReplayService = this.realServiceLive.getECLiveReplayService();
        if (eCLiveReplayService != null) {
            return new IECLiveReplayService() { // from class: X.1GoB
                @Override // com.bytedance.android.livesdkapi.livereplay.IECLiveReplayService
                public final InterfaceC1721506hu getECProductWidget(Context context, final ILiveRoomInfo roomInfo, String replayId, long j, final IECLiveReplayParams params) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                    Intrinsics.checkNotNullParameter(replayId, "replayId");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return C2271151DoE.LIZIZ(eCLiveReplayService.getECProductWidget(context, new com.bytedance.android.ec.model.live.model.ILiveRoomInfo() { // from class: X.1GoD
                        @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                        public final String broadcastId() {
                            return roomInfo.authorId();
                        }

                        @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                        public final String broadcastSecId() {
                            return roomInfo.secAuthorId();
                        }

                        @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
                        public final String roomId() {
                            return roomInfo.roomId();
                        }
                    }, replayId, j, new com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams() { // from class: X.11IX
                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final JSONObject getEcomLiveParams() {
                            return params.getEcomLiveParams();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final long getReplayProgress() {
                            return params.getReplayProgress();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final Map<String, String> reportParams() {
                            return params.reportParams();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final void seekReplayProgress(long j2) {
                            params.seekReplayProgress(j2);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            params.addReplayProgressListener(listener);
                        }

                        @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams
                        public final void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            params.removeReplayProgressListener(listener);
                        }
                    }), true);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void callInjection() {
        this.realServiceLive.callInjection();
        MessageUtil.injectMessage();
        ECLiveEntranceMonitor.trace("callInjection", "CommerceServiceAdapterDelegate", false);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVV, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility] */
    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility() {
        final com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility liveBizWindowLayoutAbility = this.realServiceLive.getLiveBizWindowLayoutAbility();
        if (liveBizWindowLayoutAbility != null) {
            ?? r2 = new AbsLiveBizWindowLayoutAbility() { // from class: X.1IVV
                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowLayoutAbility.enable();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowLayoutAbility.getBizTag();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getCloseBtnLayoutParams(layoutParams);
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getMuteBtnLayoutParams(layoutParams);
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
                public final RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getBizWindowLayoutParams(i, i2, layoutParams);
                }
            };
            liveBizWindowLayoutAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVV) r2, 0));
            return r2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVQ, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility] */
    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility() {
        final com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLogAbility liveBizWindowLogAbility = this.realServiceLive.getLiveBizWindowLogAbility();
        if (liveBizWindowLogAbility != null) {
            ?? r2 = new AbsLiveBizWindowLogAbility() { // from class: X.1IVQ
                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowLogAbility.enable();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowLogAbility.getBizTag();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility
                public final Map<String, String> getBizExtra(boolean z) {
                    return liveBizWindowLogAbility.getBizExtra(z);
                }
            };
            liveBizWindowLogAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVQ) r2, 1));
            return r2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVS, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility] */
    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility() {
        final com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility liveBizWindowWidgetAbility = this.realServiceLive.getLiveBizWindowWidgetAbility();
        if (liveBizWindowWidgetAbility != null) {
            ?? r2 = new AbsLiveBizWindowWidgetAbility() { // from class: X.1IVS
                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowWidgetAbility.enable();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowWidgetAbility.getBizTag();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onAttach() {
                    liveBizWindowWidgetAbility.onAttach();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onBizInteractViewClick() {
                    liveBizWindowWidgetAbility.onBizInteractViewClick();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final void onDetach() {
                    liveBizWindowWidgetAbility.onDetach();
                }

                @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
                public final View getBizInteractView(Context context, int i, int i2) {
                    return liveBizWindowWidgetAbility.getBizInteractView(context, i, i2);
                }
            };
            liveBizWindowWidgetAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVS) r2, 2));
            return r2;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public JSONObject getLiveShoppingData(int i) {
        return this.realServiceLive.getLiveShoppingData(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void handleWebcastInRoomSchema(Map<String, Object> map) {
        this.realServiceLive.handleWebcastInRoomSchema(map);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void notifyPromotionNum(int i) {
        this.realServiceLive.notifyPromotionNum(i);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void switchFlashConfig(boolean z) {
        this.realServiceLive.switchFlashConfig(z);
    }

    public CommerceServiceAdapterDelegate(IHostCommerceServiceAdapter realServiceLive) {
        Intrinsics.checkNotNullParameter(realServiceLive, "realServiceLive");
        this.realServiceLive = realServiceLive;
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public boolean initPlayFragmentEnv(final ILivePlayFragmentCreatedEnv iLivePlayFragmentCreatedEnv) {
        return this.realServiceLive.initPlayFragmentEnv(new IECLivePlayFragmentCreatedEnv(iLivePlayFragmentCreatedEnv) { // from class: X.1IVY
            public final ILivePlayFragmentCreatedEnv LIZ;

            @Override // com.bytedance.android.ec.adapter.api.IECLivePlayFragmentCreatedEnv
            public final IECToolbarHandler getToolbarHandler(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return null;
            }

            {
                this.LIZ = iLivePlayFragmentCreatedEnv;
            }

            @Override // com.bytedance.android.ec.adapter.api.IECLivePlayFragmentCreatedEnv
            public final void registerToolbarHandler(String key, final IECToolbarHandler handler) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(handler, "handler");
                ILivePlayFragmentCreatedEnv iLivePlayFragmentCreatedEnv2 = this.LIZ;
                if (iLivePlayFragmentCreatedEnv2 != null) {
                    iLivePlayFragmentCreatedEnv2.registerToolbarHandler(key, new IToolbarHandler() { // from class: X.1IVZ
                        @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                        public final boolean onClick() {
                            return handler.onClick();
                        }

                        @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                        public final void onDestroy() {
                            handler.onDestroy();
                        }

                        @Override // com.bytedance.android.livesdkapi.room.handler.viewinterface.IToolbarHandler
                        public final View getView(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            return handler.getView(context);
                        }
                    });
                }
            }
        });
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public ILiveDrawerCommonFragment getLiveDrawerCommonFragment(final ILiveDrawerParentAction parentAction) {
        Intrinsics.checkNotNullParameter(parentAction, "parentAction");
        final com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment liveDrawerCommonFragment = this.realServiceLive.getLiveDrawerCommonFragment(new IECLiveDrawerParentAction() { // from class: X.1ILA
            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final void closeLoading() {
                parentAction.closeLoading();
            }

            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final void showLoading() {
                parentAction.showLoading();
            }

            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final IECLiveDoubleBallSwipeRefreshLayout createRefreshLayout(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                final ILiveDoubleBallSwipeRefreshLayout iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout = parentAction.createRefreshLayout(context);
                return new IECLiveDoubleBallSwipeRefreshLayout() { // from class: X.1ILD
                    @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout
                    public final ViewGroup getView() {
                        return iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.getView();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout
                    public final boolean isRefreshing() {
                        return iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.isRefreshing();
                    }

                    @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout
                    public final void setEnabledPull(boolean z) {
                        iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.setEnabledPull(z);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout
                    public final void setRefreshing(boolean z) {
                        iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.setRefreshing(z);
                    }

                    @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout
                    public final void setOnRefreshListener(final IECLiveDoubleBallSwipeRefreshLayout.OnECRefreshListener onECRefreshListener) {
                        ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener onRefreshListener;
                        ILiveDoubleBallSwipeRefreshLayout iLiveDoubleBallSwipeRefreshLayout = iLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout;
                        if (onECRefreshListener != null) {
                            onRefreshListener = new ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener() { // from class: X.1ILE
                                @Override // com.bytedance.android.livesdkapi.drawer.ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener
                                public final void onRefresh() {
                                    onECRefreshListener.onRefresh();
                                }
                            };
                        } else {
                            onRefreshListener = null;
                        }
                        iLiveDoubleBallSwipeRefreshLayout.setOnRefreshListener(onRefreshListener);
                    }
                };
            }

            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final void enterRoom(String room, Bundle bundle) {
                Intrinsics.checkNotNullParameter(room, "room");
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                parentAction.enterRoom(room, bundle);
            }

            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final void logEvent(String event, String str, Map<String, String> logMap) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(logMap, "logMap");
                parentAction.logEvent(event, str, logMap);
            }

            @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction
            public final Disposable dislikeCard(long j, long j2, String requestId, String enterMethod, Function1<? super Boolean, Unit> callback) {
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return parentAction.LIZ(j, callback, String.valueOf(j2), requestId, enterMethod);
            }
        });
        if (liveDrawerCommonFragment != null) {
            return new ILiveDrawerCommonFragment() { // from class: X.1IVX
                @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment
                public final Fragment getFragment() {
                    return liveDrawerCommonFragment.getFragment();
                }

                @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment
                public final void refresh() {
                    liveDrawerCommonFragment.refresh();
                }

                @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment
                public final long tabId() {
                    return liveDrawerCommonFragment.tabId();
                }

                @Override // com.bytedance.android.livesdkapi.drawer.ILiveDrawerCommonFragment
                public final void tabOnClick() {
                    liveDrawerCommonFragment.tabOnClick();
                }
            };
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r1 r2
      0x0023: PHI (r1v4 java.lang.String) = (r1v0 java.lang.String), (r1v5 java.lang.String) binds: [B:22:0x003c, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x0023: PHI (r2v5 java.lang.String) = (r2v1 java.lang.String), (r2v6 java.lang.String) binds: [B:22:0x003c, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f A[PHI: r0 r1 r2
      0x002f: PHI (r0v2 java.lang.String) = (r0v0 java.lang.String), (r0v4 java.lang.String) binds: [B:25:0x0040, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:25:0x0040, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x002f: PHI (r2v4 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String) binds: [B:25:0x0040, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b A[PHI: r2
      0x003b: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String), (r2v6 java.lang.String) binds: [B:19:0x0038, B:8:0x001b, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f A[PHI: r1 r2
      0x003f: PHI (r1v1 java.lang.String) = (r1v0 java.lang.String), (r1v4 java.lang.String), (r1v4 java.lang.String) binds: [B:22:0x003c, B:12:0x0027, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x003f: PHI (r2v2 java.lang.String) = (r2v1 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:22:0x003c, B:12:0x0027, B:14:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv covertLiveAbilityEnv(com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv r6) {
        /*
            r5 = this;
            com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv r4 = new com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv
            r3 = 0
            if (r6 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.getRoom()
            if (r0 == 0) goto L37
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r2 = r0.toString()
        L17:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.getRoom()
            if (r0 == 0) goto L3b
            java.lang.String r1 = r0.getAnchorId()
            if (r1 == 0) goto L3b
        L23:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r6.getRoom()
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getRequestId()
            if (r0 == 0) goto L3f
        L2f:
            kotlin.jvm.functions.Function1 r3 = r6.isShowingOnToolbar()
        L33:
            r4.<init>(r2, r1, r0, r3)
            return r4
        L37:
            r2 = r3
            if (r6 == 0) goto L3b
            goto L17
        L3b:
            r1 = r3
            if (r6 == 0) goto L3f
            goto L23
        L3f:
            r0 = r3
            if (r6 == 0) goto L33
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.adapter.impl.CommerceServiceAdapterDelegate.covertLiveAbilityEnv(com.bytedance.android.livesdkapi.service.floatwindow.platform.model.LiveBizWindowAbilityEnv):com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv");
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void chooseCategory(String str, String str2) {
        this.realServiceLive.chooseCategory(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void sendMessage(JSONObject jSONObject, Function1<? super JSONObject, Unit> function1) {
        this.realServiceLive.sendMessage(jSONObject, function1);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void hookECOMLiveParams(String params, Bundle bundle) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.realServiceLive.hookECOMLiveParams(params, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public Fragment showLivePromotionListFragment(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.realServiceLive.showLivePromotionListFragment(context, jSONObject);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void setEnterRoomInfo(Context context, String str, Bundle bundle) {
        this.realServiceLive.setEnterRoomInfo(context, str, bundle);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive, com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive
    public void setAddress(String addressId, int i, String str) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.realServiceLive.setAddress(addressId, i, str);
    }

    @Override // com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive
    public void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<? super DialogFragment, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.realServiceLive.tryShowLiveFlashFragment(context, bundle, function1);
    }

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareHostCommerceServiceLive
    public void roomEnter(String roomId, String anchorId, String str, Map<String, String> eventParmas) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(eventParmas, "eventParmas");
        this.realServiceLive.roomEnter(roomId, anchorId, str, eventParmas);
    }
}
