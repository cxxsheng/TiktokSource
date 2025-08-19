package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.C04YG;
import X.C05F3;
import X.C1438100nPx;
import X.C1578490r4O;
import X.C1578850r4y;
import X.C1580910r8I;
import X.C1580920r8J;
import X.C1581320r8x;
import X.C1621630sBy;
import X.C635880Oq7;
import X.C636650OrM;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1580710r7y;
import X.InterfaceC1580850r8C;
import X.InterfaceC1580870r8E;
import X.InterfaceC1586490rHI;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ILinkChannelMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.base.im.RoomChannelIMManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget;
import com.bytedance.android.livesdk.message.model.LinkChannelMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ChatChannelWidget extends RoomRecyclableWidget implements InterfaceC1586490rHI, OnMessageListener, Observer<KVData> {
    public InterfaceC1579180r5V a;
    public InterfaceC1580850r8C b;
    public C1581320r8x c;
    public RecyclerView d;
    public ViewGroup e;
    public TextView f;
    public ChannelLinkerSeatListView g;
    public HSImageView h;
    public int k;
    public IChannelLinkService l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6606m;
    public C1438100nPx o;
    public final int p;
    public CompositeDisposable i = new CompositeDisposable();
    public final CompositeDisposable j = new CompositeDisposable();
    public final CompositeDisposable n = new CompositeDisposable();

    @Override // X.InterfaceC1586490rHI
    public final void LLLLLIL() {
    }

    @Override // X.InterfaceC1586490rHI
    public final void LLLLZLLLI() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d38da;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        if (isScreenPortrait()) {
            return this.p;
        }
        return 0;
    }

    public final InterfaceC1579000r5D Kg() {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            return interfaceC1702406epMS.getValue();
        }
        return null;
    }

    public ChatChannelWidget() {
        int i;
        if (PadConfigUtils.LIZJ()) {
            i = 0;
        } else {
            boolean z = C636650OrM.LIZ;
            if (C636650OrM.LJIIJ) {
                i = 20;
            } else {
                i = 16;
            }
        }
        this.p = i;
    }

    public final void Lg() {
        IChannelLinkService iChannelLinkService;
        BehaviorSubject<List<IChannelLinkService.IOnlineUserLinkerStatus>> behaviorSubjectLJIILJJIL;
        List<IChannelLinkService.IOnlineUserLinkerStatus> value;
        if (C635880Oq7.LIZ.getValue().booleanValue() && (iChannelLinkService = this.l) != null && (behaviorSubjectLJIILJJIL = iChannelLinkService.LJIILJJIL()) != null && (value = behaviorSubjectLJIILJJIL.getValue()) != null && value.size() > 0) {
            C1580910r8I.LJI(MultiTabType.CHANNEL_CHAT_TAB.getTabId(), "chat_tray");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        RoomChannelIMManager roomChannelIMManagerGF;
        C1438100nPx c1438100nPx;
        C1578850r4y.LIZIZ("ChatChannelWidget unload");
        this.dataCenter.removeObserver(this);
        C1438100nPx c1438100nPx2 = this.o;
        if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = this.o) != null) {
            c1438100nPx.LIZLLL();
        }
        ChannelLinkerSeatListView channelLinkerSeatListView = this.g;
        if (channelLinkerSeatListView != null) {
            ValueAnimator valueAnimator = channelLinkerSeatListView.k;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            channelLinkerSeatListView.B.clear();
            Disposable disposable = channelLinkerSeatListView.C;
            if (disposable != null) {
                disposable.dispose();
            }
            channelLinkerSeatListView.D.clear();
            Animator animator = channelLinkerSeatListView.F;
            if (animator != null) {
                animator.cancel();
            }
            channelLinkerSeatListView.F = null;
        }
        InterfaceC1579000r5D interfaceC1579000r5DKg = Kg();
        if (interfaceC1579000r5DKg != null && (roomChannelIMManagerGF = interfaceC1579000r5DKg.gF()) != null) {
            roomChannelIMManagerGF.removeMessageListener(this);
        }
        this.i.dispose();
        Disposable disposable2 = this.f6606m;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.n.clear();
        this.j.clear();
        this.l = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uh() {
        BehaviorSubject<List<IChannelLinkService.IOnlineUserLinkerStatus>> behaviorSubjectLJIILJJIL;
        List<IChannelLinkService.IOnlineUserLinkerStatus> value;
        PropertyOwner memberCount;
        if (!C635880Oq7.LIZ.getValue().booleanValue()) {
            return;
        }
        if (OrientationUtils.LJIIL() && PadConfigUtils.LIZJ()) {
            float screenWidth = ScreenUtils.getScreenWidth() * 0.3f;
            InterfaceC1579180r5V interfaceC1579180r5V = this.a;
            if (interfaceC1579180r5V != null && (memberCount = interfaceC1579180r5V.getMemberCount()) != null) {
                long jLongValue = ((Number) memberCount.c).longValue();
                if (jLongValue >= 5) {
                    if (screenWidth < C1621630sBy.LIZJ(320.0f)) {
                        HSImageView hSImageView = this.h;
                        if (hSImageView != null) {
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                            return;
                        }
                        return;
                    }
                } else if (jLongValue == 4) {
                    if (screenWidth < C1621630sBy.LIZJ(282.0f)) {
                        HSImageView hSImageView2 = this.h;
                        if (hSImageView2 != null) {
                            UtilityKotlinExtentionsKt.LJIJI(hSImageView2);
                            return;
                        }
                        return;
                    }
                } else if (jLongValue == 3 && screenWidth < C1621630sBy.LIZJ(244.0f)) {
                    HSImageView hSImageView3 = this.h;
                    if (hSImageView3 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(hSImageView3);
                        return;
                    }
                    return;
                }
            }
        }
        IChannelLinkService iChannelLinkService = this.l;
        boolean z = false;
        if (iChannelLinkService != null && (behaviorSubjectLJIILJJIL = iChannelLinkService.LJIILJJIL()) != null && (value = behaviorSubjectLJIILJJIL.getValue()) != null && value.size() > 0) {
            HSImageView hSImageView4 = this.h;
            if (hSImageView4 != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView4);
            }
            IChannelLinkService iChannelLinkService2 = this.l;
            if (iChannelLinkService2 != null && iChannelLinkService2.LJIIL()) {
                z = true;
            }
            if (z) {
                ImageLoader.LIZIZ(this.h, R.drawable.__res_0x7f087110);
                HSImageView hSImageView5 = this.h;
                if (hSImageView5 != null) {
                    hSImageView5.setImportantForAccessibility(1);
                }
                HSImageView hSImageView6 = this.h;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119324));
                sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119332));
                LiveAccessibilityHelper.LIZ(hSImageView6, StringBuilderCache.release(sb));
            } else {
                ImageLoader.LIZIZ(this.h, R.drawable.__res_0x7f087111);
                HSImageView hSImageView7 = this.h;
                if (hSImageView7 != null) {
                    hSImageView7.setImportantForAccessibility(1);
                }
                HSImageView hSImageView8 = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119324));
                sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119333));
                LiveAccessibilityHelper.LIZ(hSImageView8, StringBuilderCache.release(sb2));
            }
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0nRc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1438100nPx c1438100nPx;
                    ChatChannelWidget chatChannelWidget = this.a;
                    if (chatChannelWidget.isViewValid()) {
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.CHAT_CHANNEL_LINK_HAS_SHOW_LINK_VOLUME_FAST_SWITCH_TIPS;
                        if (!pluginProperty.LIZ().booleanValue()) {
                            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                            C1438100nPx c1438100nPx2 = chatChannelWidget.o;
                            if (c1438100nPx2 != null && c1438100nPx2.LJII() && (c1438100nPx = chatChannelWidget.o) != null) {
                                c1438100nPx.LIZLLL();
                            }
                            Context context = chatChannelWidget.context;
                            if (context != null) {
                                View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3a94, (ViewGroup) null);
                                C1438100nPx c1438100nPx3 = new C1438100nPx(context);
                                c1438100nPx3.d = viewInflate;
                                c1438100nPx3.e = 0;
                                c1438100nPx3.f6901m = 3L;
                                c1438100nPx3.l = true;
                                c1438100nPx3.LIZ();
                                chatChannelWidget.o = c1438100nPx3;
                                HSImageView hSImageView9 = chatChannelWidget.h;
                                if (hSImageView9 != null) {
                                    c1438100nPx3.LJIIIIZZ(hSImageView9, 2, 0, -C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(4.0f));
                                }
                            }
                        }
                    }
                }
            }, 200L);
            return;
        }
        HSImageView hSImageView9 = this.h;
        if (hSImageView9 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(hSImageView9);
    }

    public Long Jg(Object[] objArr) {
        Long l;
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if ((obj instanceof Long) && (l = (Long) obj) != null && l.longValue() > -1) {
                return l;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_chat_channel_member_panel_close_event")) {
            uh();
        }
    }

    public final void Ig(IChannelLinkService iChannelLinkService) {
        this.l = iChannelLinkService;
        this.n.clear();
        RxUtilKt.LIZIZ(RxUtilKt.LJ(iChannelLinkService.LJIILJJIL()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 650), 296)), this.n);
        uh();
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if ((this.p & i) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnterClear scene=");
            sb.append(i);
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIJI(contentView);
            C1581320r8x c1581320r8x = this.c;
            if (c1581320r8x != null) {
                c1581320r8x.LIZJ.LJIIL = false;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if ((this.p & i) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExitClear scene=");
            sb.append(i);
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
            C1581320r8x c1581320r8x = this.c;
            if (c1581320r8x != null) {
                c1581320r8x.LIZJ.LJIIL = true;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        C1578850r4y.LIZIZ("ChatChannelWidget init");
        this.g = (ChannelLinkerSeatListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.owo);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.owj);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfo);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfm);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfn);
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 653)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        LinkChannelMessage.ChannelLinkerApplyContent applyContent;
        InterfaceC1579180r5V interfaceC1579180r5V;
        PropertyOwner propertyOwnerLIZ;
        Object objKX0;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1580870r8E> interfaceC1702406epFG;
        InterfaceC1580870r8E value;
        if (iMessage instanceof LinkChannelMessage) {
            LinkChannelMessage linkChannelMessage = (LinkChannelMessage) iMessage;
            int messageType = (int) linkChannelMessage.getMessageType();
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_CREATE.getValue()) {
                linkChannelMessage.getCreateContent();
                return;
            }
            if (messageType == ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_CLOSE.getValue()) {
                linkChannelMessage.getCloseContent();
                return;
            }
            if (messageType != ILinkChannelMessage.LinkChannelMessageType.TYPE_LINKER_CHANNEL_APPLY.getValue() || (applyContent = linkChannelMessage.getApplyContent()) == null || (interfaceC1579180r5V = this.a) == null || (propertyOwnerLIZ = interfaceC1579180r5V.LIZ()) == null || !((Boolean) propertyOwnerLIZ.c).booleanValue()) {
                return;
            }
            long channelId = 0;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContextLIZLLL)) != null && (interfaceC1702406epFG = interfaceC1580710r7yLIZ.FG()) != null && (value = interfaceC1702406epFG.getValue()) != null) {
                InterfaceC1579180r5V interfaceC1579180r5V2 = this.a;
                if (interfaceC1579180r5V2 != null) {
                    channelId = interfaceC1579180r5V2.getChannelId();
                }
                objKX0 = value.KX0(channelId);
            } else {
                objKX0 = null;
            }
            boolean z = objKX0 instanceof IChannelLinkService;
            User applicantUser = applyContent.getApplicantUser();
            if (applicantUser == null) {
                return;
            }
            ChannelLinkUserInfo channelLinkUserInfo = new ChannelLinkUserInfo(applicantUser, new C1580920r8J(ChannelLinkUserInfo.ChannelUserRole.LinkApplicant, true), null);
            ChannelLinkerSeatListView channelLinkerSeatListView = this.g;
            if (channelLinkerSeatListView == null) {
                return;
            }
            ((LinkedList) channelLinkerSeatListView.f6603t).offer(channelLinkUserInfo);
            channelLinkerSeatListView.P1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ee  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoad(java.lang.Object[] r21) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelWidget.onLoad(java.lang.Object[]):void");
    }

    public void th(Context context, long j, InterfaceC1579180r5V chatChannel, InterfaceC1579000r5D chatManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChannelMemberManagerDialog(context, dataCenter, j, chatChannel, chatManager));
    }
}
