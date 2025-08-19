package com.bytedance.android.live.broadcast.bgbroadcast.game.link.widget;

import X.AbstractC15790060b;
import X.C063P;
import X.C078V;
import X.C07J7;
import X.C07J8;
import X.C0PON;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1633706Lc;
import X.C1673506aA;
import X.C17J1;
import X.C17JQ;
import X.C17K1;
import X.C17K2;
import X.C17K4;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C270180Abd;
import X.InterfaceC1448780nhB;
import X.InterfaceC1573205z5;
import X.InterfaceC1702506eq;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveCancelLinkDialog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveLinkDialog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveWindowManger;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScreenControlWidget extends AbstractC15790060b implements C17JQ, C07J8, InterfaceC1573205z5 {
    public final InterfaceC1448780nhB a;
    public final ViewGroup b;
    public final IMessage c;
    public ScreenLiveControlWidget d;
    public ScreenLiveLinkWidget e;
    public C07J7 f;
    public boolean g;
    public ScreenLiveLinkDialog h;
    public final CompositeDisposable i = new CompositeDisposable();

    @Override // X.InterfaceC1525205rL
    public final boolean o9(Runnable runnable, boolean z) {
        return false;
    }

    @Override // X.AbstractC15790060b, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C17JQ
    public final ScreenLiveLinkDialog Ja() {
        return this.h;
    }

    @Override // X.C17JQ
    public final LiveWidget LLJLLL() {
        return this.e;
    }

    @Override // X.C17JQ
    public final boolean S8() {
        if (this.e != null) {
            return true;
        }
        return false;
    }

    @Override // X.C17JQ
    public final int LIZJ() {
        Integer num;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (num = (Integer) dataCenter.get("data_link_state", (String) 0)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.C17JQ
    public final boolean o2() {
        InterfaceC1448780nhB interfaceC1448780nhB;
        if (!this.g || ((interfaceC1448780nhB = this.a) != null && interfaceC1448780nhB.getLiveVideoClientFactory() != null)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        C063P.LIZLLL(getComponentContext(), InterfaceC1573205z5.class);
        this.i.dispose();
    }

    @Override // X.C17JQ
    public final void ge() {
        int iIntValue;
        Integer num;
        if (this.e != null) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int iLIZIZ = C270180Abd.LIZIZ(iIntValue, 128);
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_link_state", Integer.valueOf(iLIZIZ));
            }
            InterfaceC1448780nhB interfaceC1448780nhB = this.a;
            if (interfaceC1448780nhB != null) {
                interfaceC1448780nhB.LIZIZ(this.e);
            }
            this.e = null;
            onMultiAnchorStateChange(0);
        }
    }

    @Override // X.C07J8
    public final void Jd() {
        int size;
        List<AnchorLinkUser> list;
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (DataCenterExtensionsKt.room(dataCenter).isPaidRoom()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a995));
            return;
        }
        final ScreenLiveLinkWidget screenLiveLinkWidget = this.e;
        if (screenLiveLinkWidget != null) {
            HashMap map = new HashMap();
            map.put("channel_id", String.valueOf(C17J1.LIZ()));
            map.put("room_status", "connection");
            AnchorLinkUserCenter anchorLinkUserCenter = screenLiveLinkWidget.j;
            if (anchorLinkUserCenter != null && (list = anchorLinkUserCenter.c) != null) {
                size = ((CopyOnWriteArrayList) list).size();
            } else {
                size = 0;
            }
            map.put("anchor_cnt", String.valueOf(size));
            C2359291HGy.LIZLLL().sendLog("livesdk_interact_icon_click", map, Room.class);
            if (screenLiveLinkWidget.q == null) {
                Context context = screenLiveLinkWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                final ScreenLiveCancelLinkDialog screenLiveCancelLinkDialog = new ScreenLiveCancelLinkDialog(context);
                screenLiveCancelLinkDialog.setOnFinishListener(new Runnable() { // from class: X.17JV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!screenLiveLinkWidget.isViewValid()) {
                            return;
                        }
                        C17I9.Jg(screenLiveLinkWidget, "screen_live_close_link", false, 6);
                        ToastUtil.centerToast(R.string.__res_0x7f119b1c);
                        screenLiveCancelLinkDialog.dismiss();
                    }
                });
                screenLiveCancelLinkDialog.setOnCancelFinishListener(new Runnable() { // from class: X.17Ju
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        screenLiveCancelLinkDialog.dismiss();
                    }
                });
                screenLiveLinkWidget.q = screenLiveCancelLinkDialog;
            }
            ScreenLiveCancelLinkDialog screenLiveCancelLinkDialog2 = screenLiveLinkWidget.q;
            if (screenLiveCancelLinkDialog2 != null && !screenLiveCancelLinkDialog2.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(screenLiveCancelLinkDialog2);
                return;
            }
            return;
        }
        C17K1 c17k1Builder = ScreenLiveLinkDialog.builder(this.dataCenter, this);
        c17k1Builder.getClass();
        ScreenLiveLinkDialog screenLiveLinkDialog = new ScreenLiveLinkDialog();
        screenLiveLinkDialog.params = c17k1Builder;
        screenLiveLinkDialog.lifecycleOwner = c17k1Builder.LIZIZ;
        screenLiveLinkDialog.dataCenter = c17k1Builder.LIZ;
        this.h = screenLiveLinkDialog;
        DataCenter dataCenter2 = this.dataCenter;
        C17K4 c17k4 = new C17K4();
        c17k4.e = new C17K2(c17k4);
        c17k4.c = screenLiveLinkDialog;
        c17k4.q = dataCenter2;
        c17k4.r = false;
        c17k4.f4422t = 3;
        c17k4.f = true;
        ScreenLiveLinkDialog screenLiveLinkDialog2 = this.h;
        if (screenLiveLinkDialog2 != null) {
            screenLiveLinkDialog2.setInitFragment(c17k4);
        }
        ScreenLiveLinkDialog screenLiveLinkDialog3 = this.h;
        if (screenLiveLinkDialog3 == null) {
            return;
        }
        Context context2 = this.context;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context2).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        screenLiveLinkDialog3.show(supportFragmentManager, "LinkDialog");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean zBooleanValue;
        LiveMode streamType;
        Room room;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        Boolean bool = (Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
        enableSubWidgetManager();
        boolean zLIZ = WidgetFrameworkOptHelper.LIZ();
        this.d = new ScreenLiveControlWidget(this.c);
        this.subWidgetManager.load(this.d, zLIZ, zLIZ);
        this.f = new C07J7(this, this);
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) new Room())) != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType == LiveMode.SCREEN_RECORD) {
            c078vLJFF.LIZJ(this.f, ToolbarButton.PK);
        }
        Pair pairLIZ = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(1));
        if (pairLIZ != null) {
            C183Q.LIZ("IScreenLinkInternalService", (C1627510sLS) pairLIZ.getFirst());
            C0PON c0pon = (C0PON) pairLIZ.getFirst();
            ((InterfaceC1702506eq) c0pon.b.LIZ(c0pon, C0PON.c[0])).LIZLLL(this);
            RxUtilKt.LIZIZ((Disposable) pairLIZ.getSecond(), this.i);
        }
        if (C063P.LIZIZ(getComponentContext())) {
            C063P.LIZJ(getComponentContext(), InterfaceC1573205z5.class, this);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.api.ILinkControlWidget, X.InterfaceC1562005xH
    public final void onSei(String str) {
        ScreenLiveLinkWidget screenLiveLinkWidget = this.e;
        if (screenLiveLinkWidget != null) {
            screenLiveLinkWidget.f5586m = str;
            ScreenLiveWindowManger screenLiveWindowManger = screenLiveLinkWidget.k;
            if (screenLiveWindowManger != null) {
                screenLiveWindowManger.LIZJ(str);
            }
        }
    }

    @Override // X.C17JQ
    public final void H6(int i) {
        Widget widgetLIZ;
        Integer num;
        if (this.e != null) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        int iIntValue = 0;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        }
        int i2 = iIntValue | 128;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_link_state", Integer.valueOf(i2));
        }
        InterfaceC1448780nhB interfaceC1448780nhB = this.a;
        if (interfaceC1448780nhB != null) {
            widgetLIZ = interfaceC1448780nhB.LIZ();
        } else {
            widgetLIZ = null;
        }
        this.e = (ScreenLiveLinkWidget) widgetLIZ;
        onMultiAnchorStateChange(2);
    }

    @Override // X.C17JQ
    public final void onMultiAnchorStateChange(int i) {
        C07J7 c07j7 = this.f;
        if (c07j7 != null && c07j7.b) {
            if (i == 1) {
                LottieAnimationView lottieAnimationView = c07j7.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://");
                sb.append("lf1-webcastcdn-tos.douyinstatic.com");
                sb.append("/obj/live-android/anchor_waiting.webp");
                ImageUtil.LIZJ(lottieAnimationView, StringBuilderCache.release(sb));
                return;
            }
            if (i == 2) {
                LottieAnimationView lottieAnimationView2 = c07j7.e;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://");
                sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
                sb2.append("/obj/live-android/anchor_online.webp");
                ImageUtil.LIZJ(lottieAnimationView2, StringBuilderCache.release(sb2));
                return;
            }
            c07j7.e.clearAnimation();
            LottieAnimationView lottieAnimationView3 = c07j7.e;
            if (lottieAnimationView3 == null) {
                return;
            }
            lottieAnimationView3.setVisibility(0);
            c07j7.e.setImageResource(R.drawable.__res_0x7f08716f);
        }
    }

    public ScreenControlWidget(InterfaceC1448780nhB interfaceC1448780nhB, ViewGroup viewGroup, IMessage iMessage) {
        this.a = interfaceC1448780nhB;
        this.b = viewGroup;
        this.c = iMessage;
    }
}
