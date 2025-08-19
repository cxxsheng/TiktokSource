package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.AbstractC19783912Ly;
import X.C0CCE;
import X.C0XNL;
import X.C12M5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C287730B9k;
import X.C297810Bf6;
import X.C304460Bpp;
import X.C304470Bpq;
import X.C306630BtK;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C666830Pyw;
import X.C668650Q4m;
import X.C668670Q4o;
import X.C668690Q4q;
import X.C668770Q4y;
import X.C670840QCx;
import X.C945080aal;
import X.HandlerC283160AwZ;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC287720B9j;
import X.InterfaceC312270C5u;
import X.InterfaceC668580Q4f;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.api.LiveAdjustPositionApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.GetPositionPanelResponse;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.PositionItem;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkAudiHamletFitRecyclerLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkHeightFitRecyclerLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkWidthFitRecyclerLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.common.BaseLiveDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.multilink.base.model.IAdjustPositionResponse;
import com.bytedance.android.livesdk.multilink.base.model.IPositionItem;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class AdjustGuestPositionDialog extends BaseLiveDialog implements View.OnClickListener, InterfaceC287720B9j {
    public static final C304470Bpq Companion = new Object() { // from class: X.0Bpq
    };
    public static final String TAG = "AdjustGuestPositionDialog";
    public int adapterCurrentUserPosition;
    public C287730B9k adjustGuestPositionListAdapter;
    public final CompositeDisposable compositeDisposable;
    public int currentUserPosition;
    public ArrayList<IPositionItem> guestInfoList;
    public Map<Long, PositionItem> guestInfoMap;
    public boolean isInited;
    public Button mConfirmBtn;
    public LinkWindowLayoutConfig mLayoutConfig;
    public int mLayoutType;
    public RecyclerView mRecyclerViewPanel;
    public final IRoom mRoom;
    public final int mScene;
    public int mTargetPosition;
    public final int mUiLayout;
    public final int padDialogMarginTop;
    public Disposable timer;
    public View titleTv;
    public int toPosition;
    public final Lazy weakHandler$delegate;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final HandlerC283160AwZ getWeakHandler() {
        return (HandlerC283160AwZ) this.weakHandler$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.common.BaseLiveDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        startPingRequest(LinkmicAdjustPositionPingType.AdjustPositionPingType_Cancel);
    }

    public final void recycleResources() {
        QmiHandler.removeCallbacksAndMessages2(getWeakHandler(), null);
        this.guestInfoList.clear();
        this.compositeDisposable.dispose();
    }

    private final void initViews() {
        this.titleTv = findViewById(R.id.title);
        Button button = (Button) findViewById(R.id.ewk);
        this.mConfirmBtn = button;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        }
        this.mRecyclerViewPanel = (RecyclerView) findViewById(R.id.wl7);
        Button button2 = this.mConfirmBtn;
        if (button2 != null) {
            button2.setBackgroundResource(R.drawable.__res_0x7f086053);
        }
        Button button3 = this.mConfirmBtn;
        if (button3 != null) {
            button3.setEnabled(false);
        }
    }

    public final void startLockPosition() {
        this.timer.dispose();
        Disposable disposableSubscribe = C1631590sS2.LIZIZ(1L, 5L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 78), 34));
        RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "bind(...)");
        this.timer = disposableSubscribe;
    }

    private final void setAdapterForRv() {
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        RecyclerView recyclerView;
        RecyclerView.LayoutManager multiLinkWidthFitRecyclerLayoutManager;
        int i = this.mLayoutType;
        if ((i == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal() || i == MicPanelType.AUDIO_COMMON_WINDOW_LAYOUT.ordinal()) && (linkWindowLayoutConfig = this.mLayoutConfig) != null && (recyclerView = this.mRecyclerViewPanel) != null) {
            Integer numLJI = C309430Bxq.LJI();
            if (numLJI != null && numLJI.intValue() == 28) {
                multiLinkWidthFitRecyclerLayoutManager = new MultiLinkAudiHamletFitRecyclerLayoutManager(linkWindowLayoutConfig);
            } else {
                C668670Q4o c668670Q4oLIZLLL = linkWindowLayoutConfig.LIZLLL();
                if (c668670Q4oLIZLLL != null && c668670Q4oLIZLLL.LJ() == 2) {
                    multiLinkWidthFitRecyclerLayoutManager = new MultiLinkHeightFitRecyclerLayoutManager(linkWindowLayoutConfig);
                } else {
                    multiLinkWidthFitRecyclerLayoutManager = new MultiLinkWidthFitRecyclerLayoutManager(linkWindowLayoutConfig);
                }
            }
            recyclerView.setLayoutManager(multiLinkWidthFitRecyclerLayoutManager);
        }
    }

    public final void requestGuestInfo() {
        String userIdByPotion = getUserIdByPotion(this.mTargetPosition);
        if (userIdByPotion == null || userIdByPotion.length() == 0 || this.mRoom == null) {
            return;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(userIdByPotion)) {
            Observable<C12M5<GetPositionPanelResponse>> positionPanel = ((LiveAdjustPositionApi) LiveClient.get().getService(LiveAdjustPositionApi.class)).getPositionPanel(this.mRoom.getId(), KtExtFunsKt.parseLong(userIdByPotion), userIdByPotion);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.compositeDisposable.add(positionPanel.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 39), 34), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 75), 34)));
        }
        HandlerC283160AwZ weakHandler = getWeakHandler();
        if (weakHandler != null) {
            weakHandler.sendEmptyMessageDelayed(5, 5000L);
        }
    }

    private final boolean isCommonWindowLayout(int i) {
        C670840QCx c670840QCx = C668690Q4q.LIZ;
        return C668690Q4q.LJIIIIZZ(i);
    }

    private final int getToRealPosition(IPositionItem iPositionItem) {
        Map<Long, PositionItem> map = this.guestInfoMap;
        if (map != null) {
            for (Map.Entry<Long, PositionItem> entry : map.entrySet()) {
                if (entry.getValue().equals(iPositionItem)) {
                    return (int) entry.getKey().longValue();
                }
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC287720B9j
    public void onItemClick(int i) {
        if (i == this.adapterCurrentUserPosition) {
            Button button = this.mConfirmBtn;
            if (button != null) {
                button.setBackgroundResource(R.drawable.__res_0x7f086053);
            }
            Button button2 = this.mConfirmBtn;
            if (button2 != null) {
                button2.setEnabled(false);
                return;
            }
            return;
        }
        Button button3 = this.mConfirmBtn;
        if (button3 != null) {
            button3.setBackgroundResource(R.drawable.__res_0x7f086052);
        }
        Button button4 = this.mConfirmBtn;
        if (button4 == null) {
            return;
        }
        button4.setEnabled(true);
    }

    private final String getUserIdByPotion(int i) {
        IBaseUser user;
        String idString;
        List<T> onlineUserList = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter().getOnlineUserList();
        if (onlineUserList == 0) {
            return "0";
        }
        int size = onlineUserList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) onlineUserList.get(i2);
            if (iLinkPlayerInfoBridge != null && iLinkPlayerInfoBridge.getUserPositionFlex() == i) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) onlineUserList.get(i2);
                if (iLinkPlayerInfoBridge2 == null || (user = iLinkPlayerInfoBridge2.getUser()) == null || (idString = user.getIdString()) == null) {
                    return "0";
                }
                return idString;
            }
        }
        return "0";
    }

    private final void startAdjustPosition(Map<Object, Object> map) {
        if (this.mRoom == null) {
            return;
        }
        LiveAdjustPositionApi liveAdjustPositionApi = (LiveAdjustPositionApi) LiveClient.get().getService(LiveAdjustPositionApi.class);
        long id = this.mRoom.getId();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Observable<C12M5<IAdjustPositionResponse>> observableAdjustPosition = liveAdjustPositionApi.adjustPosition(id, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(observableAdjustPosition.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 76), 34), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 77), 34)));
    }

    public final void startPingRequest(LinkmicAdjustPositionPingType linkmicAdjustPositionPingType) {
        if (this.mRoom == null) {
            return;
        }
        Observable<AbstractC19783912Ly> observablePingAdjustPosition = ((LiveAdjustPositionApi) LiveClient.get().getService(LiveAdjustPositionApi.class)).pingAdjustPosition(this.mRoom.getId(), linkmicAdjustPositionPingType.ordinal());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(observablePingAdjustPosition.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(linkmicAdjustPositionPingType, this, 16), 34), new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(linkmicAdjustPositionPingType, this, 17), 34)));
    }

    public final LinkWindowLayoutConfig updateLayoutConfigForStageEnlarge(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        int iLIZIZ;
        if (linkWindowLayoutConfig.LJIJJ() != 30) {
            return linkWindowLayoutConfig;
        }
        LinkWindowLayoutConfig linkWindowLayoutConfigLIZJ = linkWindowLayoutConfig.LIZJ();
        C668650Q4m c668650Q4mLJ = linkWindowLayoutConfigLIZJ.LJ();
        int i = 0;
        if (c668650Q4mLJ != null) {
            iLIZIZ = c668650Q4mLJ.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        List<C666830Pyw> listLJIIIIZZ = linkWindowLayoutConfigLIZJ.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            for (Object obj : listLJIIIIZZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C666830Pyw c666830Pyw = (C666830Pyw) obj;
                if (i == 0) {
                    c666830Pyw.LJIIJ((iLIZIZ - c666830Pyw.LIZIZ()) / 2);
                } else {
                    double dLIZIZ = c666830Pyw.LIZIZ() - c666830Pyw.LIZJ();
                    c666830Pyw.LJIIIIZZ(c666830Pyw.LIZIZ());
                    c666830Pyw.LJIIIZ(c666830Pyw.LIZLLL() - dLIZIZ);
                }
                i = i2;
            }
        }
        return linkWindowLayoutConfigLIZJ;
    }

    public void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        IPositionItem iPositionItem;
        String str;
        HashMap map = new HashMap();
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.ewk) {
            C287730B9k c287730B9k = this.adjustGuestPositionListAdapter;
            if (c287730B9k != null) {
                iPositionItem = c287730B9k.h;
                if (iPositionItem != null) {
                    String userIdByPotion = getUserIdByPotion(this.currentUserPosition);
                    userIdByPotion.toString();
                    map.put(userIdByPotion, String.valueOf(getToRealPosition(iPositionItem)));
                    String str2 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("即将换位的用户uid -> ");
                    sb.append(userIdByPotion);
                    sb.append(", 即将换位的位置 ——> ");
                    sb.append(getToRealPosition(iPositionItem));
                    ALogger.i(str2, StringBuilderCache.release(sb));
                    this.toPosition = getToRealPosition(iPositionItem);
                }
            } else {
                iPositionItem = null;
            }
            if (iPositionItem != null) {
                int toRealPosition = getToRealPosition(iPositionItem);
                int i = this.mTargetPosition;
                HashMap map2 = new HashMap();
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(C309430Bxq.LJ()), null, map2);
                map2.put("seat_num", String.valueOf(i));
                map2.put("to_seat_num", String.valueOf(toRealPosition));
                map2.put("is_guest", ProfileManager.VERSION);
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 28) {
                    str = "avatar";
                } else {
                    str = "classic";
                }
                map2.put("play_layout", str);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_order_submit", map2, IRoom.class, C274780Aj3.class);
            }
            startAdjustPosition(map);
            TextView textView = (TextView) findViewById(R.id.ewk);
            if (textView != null) {
                textView.setEnabled(false);
            }
        }
    }

    public final void initData(Map<Long, ? extends IPositionItem> map) {
        boolean z;
        String userIdByPotion = getUserIdByPotion(this.mTargetPosition);
        int i = this.mLayoutType;
        if (i == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal() || i == MicPanelType.AUDIO_COMMON_WINDOW_LAYOUT.ordinal()) {
            if (map != null) {
                Iterator<Map.Entry<Long, ? extends IPositionItem>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    C297810Bf6.LIZ.add(it.next().getValue());
                }
            }
            ArrayList<IPositionItem> arrayList = C297810Bf6.LIZ;
            if (arrayList != null) {
                this.guestInfoList = arrayList;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                this.adjustGuestPositionListAdapter = new C287730B9k(context, this.guestInfoList, this.mLayoutType, this.mUiLayout);
                setAdapterForRv();
                C287730B9k c287730B9k = this.adjustGuestPositionListAdapter;
                if (c287730B9k != null) {
                    c287730B9k.g = this;
                }
                RecyclerView recyclerView = this.mRecyclerViewPanel;
                if (recyclerView != null) {
                    recyclerView.setAdapter(c287730B9k);
                }
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("选中用户uid -> ");
                sb.append(userIdByPotion);
                ALogger.i(str, StringBuilderCache.release(sb));
                ArrayList<IPositionItem> adapterList = this.guestInfoList;
                Intrinsics.checkNotNullParameter(adapterList, "adapterList");
                int i2 = 0;
                if (userIdByPotion != null && userIdByPotion.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    int size = adapterList.size();
                    while (i2 < size) {
                        String userId = adapterList.get(i2).getUserId();
                        userId.toString();
                        if (Intrinsics.areEqual(userId, userIdByPotion)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    i2 = 10;
                } else {
                    i2 = 10;
                }
                this.adapterCurrentUserPosition = i2;
                if (i2 == 10) {
                    ToastUtil.centerToast("麦位拉取失败，请重试");
                }
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前设置高亮位置 ： ");
                sb2.append(this.adapterCurrentUserPosition);
                ALogger.i(str2, StringBuilderCache.release(sb2));
                C287730B9k c287730B9k2 = this.adjustGuestPositionListAdapter;
                if (c287730B9k2 != null) {
                    c287730B9k2.f = this.adapterCurrentUserPosition;
                }
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int iLJIIIZ;
        super.onCreate(bundle);
        findInflateLayout(this.mScene, this.mUiLayout);
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前布局 -> ");
        sb.append(this.mLayoutType);
        ALogger.i(str, StringBuilderCache.release(sb));
        int i = this.mLayoutType;
        if (i == MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal() || i == MicPanelType.AUDIO_COMMON_WINDOW_LAYOUT.ordinal()) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3962, (ViewGroup) null));
        }
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            int iLJJI = C1621630sBy.LJJI();
            int iLJIL = C1621630sBy.LJIL();
            if (C304460Bpp.LIZ.getValue().booleanValue() && iLJJI > iLJIL) {
                iLJIIIZ = (int) (iLJIL - UtilityKotlinExtentionsKt.LJIIIZ(this.padDialogMarginTop));
            } else {
                iLJIIIZ = -2;
            }
            window.setLayout(-1, iLJIIIZ);
        }
        initViews();
        int i2 = this.mUiLayout;
        if (i2 == 21) {
            i2 = 27;
        }
        if (isCommonWindowLayout(i2)) {
            Triple triple = new Triple(0, 0, "AdjustGuestPositionDialog#onCreate");
            C670840QCx c670840QCx = C668690Q4q.LIZ;
            C668690Q4q.LJIIJ(new C668770Q4y(i2, 0, null, false, 0, false, null, triple, null, null, 894), new InterfaceC668580Q4f() { // from class: X.0Bpo
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    this.LIZ.dismiss();
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                    LinkWindowLayoutConfig linkWindowLayoutConfigUpdateLayoutConfigForStageEnlarge;
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.LIZ.LJIJJ() == 30) {
                        linkWindowLayoutConfigUpdateLayoutConfigForStageEnlarge = this.LIZ.updateLayoutConfigForStageEnlarge(response.LIZ);
                    } else {
                        linkWindowLayoutConfigUpdateLayoutConfigForStageEnlarge = response.LIZ;
                    }
                    AdjustGuestPositionDialog adjustGuestPositionDialog = this.LIZ;
                    adjustGuestPositionDialog.mLayoutConfig = linkWindowLayoutConfigUpdateLayoutConfigForStageEnlarge;
                    adjustGuestPositionDialog.updateRecyclerViewLPFromLayoutConfig(linkWindowLayoutConfigUpdateLayoutConfigForStageEnlarge);
                    this.LIZ.requestGuestInfo();
                }
            });
            return;
        }
        requestGuestInfo();
    }

    public final void updateRecyclerViewLPFromLayoutConfig(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        float fLJIIIZ;
        ViewGroup.LayoutParams layoutParams;
        float fLJIIIZ2;
        float fLJIIIZ3;
        float fLJIIIZ4;
        float fLJIIIZ5;
        float fLIZIZ;
        float f;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        int iLJJI = C1621630sBy.LJJI();
        int iLJIL = C1621630sBy.LJIL();
        View view = this.titleTv;
        if (view != null && (layoutParams3 = view.getLayoutParams()) != null) {
            fLJIIIZ = layoutParams3.height;
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(20);
        }
        RecyclerView recyclerView = this.mRecyclerViewPanel;
        ViewGroup.LayoutParams layoutParams4 = null;
        if (recyclerView != null) {
            layoutParams = recyclerView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            fLJIIIZ2 = marginLayoutParams2.topMargin;
        } else {
            fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(18);
        }
        Button button = this.mConfirmBtn;
        if (button != null) {
            layoutParams4 = button.getLayoutParams();
        }
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            fLJIIIZ3 = marginLayoutParams.height;
            fLJIIIZ4 = marginLayoutParams.topMargin;
            fLJIIIZ5 = marginLayoutParams.bottomMargin;
        } else {
            fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(44);
            fLJIIIZ4 = UtilityKotlinExtentionsKt.LJIIIZ(20);
            fLJIIIZ5 = UtilityKotlinExtentionsKt.LJIIIZ(34);
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 28) {
            f = 1.4f;
        } else {
            C668650Q4m c668650Q4mLJ = linkWindowLayoutConfig.LJ();
            float fLIZJ = 0.0f;
            if (c668650Q4mLJ != null) {
                fLIZIZ = c668650Q4mLJ.LIZIZ();
            } else {
                fLIZIZ = 0.0f;
            }
            C668650Q4m c668650Q4mLJ2 = linkWindowLayoutConfig.LJ();
            if (c668650Q4mLJ2 != null) {
                fLIZJ = c668650Q4mLJ2.LIZJ();
            }
            f = fLIZIZ / fLIZJ;
        }
        float fLJJI = C1621630sBy.LJJI() - (C1621630sBy.LIZJ(64.0f) * 2);
        float fLJIIIZ6 = f * fLJJI;
        float f2 = iLJIL;
        float f3 = f2 / iLJJI;
        if (C304460Bpp.LIZ.getValue().booleanValue() && (iLJJI > iLJIL || fLJIIIZ6 > f2 || f3 < f)) {
            fLJIIIZ6 = (((((f2 - UtilityKotlinExtentionsKt.LJIIIZ(this.padDialogMarginTop)) - fLJIIIZ) - fLJIIIZ2) - fLJIIIZ3) - fLJIIIZ4) - fLJIIIZ5;
            fLJJI = (1 / f) * fLJIIIZ6;
        }
        RecyclerView recyclerView2 = this.mRecyclerViewPanel;
        if (recyclerView2 != null && (layoutParams2 = recyclerView2.getLayoutParams()) != null) {
            layoutParams2.width = (int) fLJJI;
            layoutParams2.height = (int) fLJIIIZ6;
        }
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AdjustGuestPositionDialog adjustGuestPositionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adjustGuestPositionDialog, view);
        } else {
            OperateMonitor.onClick(view, adjustGuestPositionDialog.getClass().getName());
            com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(adjustGuestPositionDialog, view);
        }
    }

    private final void findInflateLayout(int i, int i2) {
        int iOrdinal;
        if (isCommonWindowLayout(i2)) {
            if (i == 5) {
                iOrdinal = MicPanelType.AUDIO_COMMON_WINDOW_LAYOUT.ordinal();
            } else {
                iOrdinal = MicPanelType.VIDEO_COMMON_WINDOW_LAYOUT.ordinal();
            }
        } else {
            iOrdinal = 0;
        }
        this.mLayoutType = iOrdinal;
    }

    public static void com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AdjustGuestPositionDialog adjustGuestPositionDialog, View view) {
        String simpleName;
        adjustGuestPositionDialog.com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(adjustGuestPositionDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.di.AdjustGuestPositionDialog", "com_bytedance_android_live_liveinteract_chatroom_chatroom_dialog_AdjustGuestPositionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustGuestPositionDialog(Context context, int i, int i2, IRoom iRoom, int i3) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC312270C5u value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe2;
        C0CCE value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe3;
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mScene = i;
        this.mUiLayout = i2;
        this.mTargetPosition = i3;
        this.mRoom = iRoom;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.compositeDisposable = compositeDisposable;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.timer = emptyDisposable;
        this.weakHandler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 70));
        this.guestInfoList = new ArrayList<>();
        this.padDialogMarginTop = 70;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 72), 34), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(35), 34))) != null) {
            compositeDisposable.add(disposableSubscribe3);
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 73), 34), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(36), 34))) != null) {
            compositeDisposable.add(disposableSubscribe2);
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) teamFightContextLIZJ.e.LIZ(teamFightContextLIZJ, TeamFightContext.k[2])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 74), 34))) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        this.isInited = true;
    }
}
