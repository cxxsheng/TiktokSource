package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.AbstractC1443570nYm;
import X.C04YG;
import X.C06ZD;
import X.C078W;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1756906nc;
import X.C1815506x4;
import X.C1888507Lc;
import X.C945080aal;
import X.InterfaceC1613306Dg;
import X.InterfaceC1702406ep;
import X.ViewOnClickListenerC1274604s1;
import Y.AConsumerS91S0100000_3;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.WebcastPaidLiveDataMessage;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ToolbarVSMsgBoardBehavior implements C078W, OnMessageListener {
    public final boolean a;
    public final DataCenter b;
    public C1888507Lc c;
    public View d;
    public ToolbarVSMsgBoardBehavior e;
    public Disposable f;
    public Disposable g;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 297));

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
        this.c = null;
    }

    public final void LIZIZ(String str) {
        InterfaceC1702406ep<C06ZD> interfaceC1702406epAm1;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epAm1 = roomContextLIZLLL.am1()) != null) {
            interfaceC1702406epAm1.LIZ(new ALambdaS129S1100000_3(str, this, 13));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarVSMsgBoardBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof WebcastPaidLiveDataMessage) {
            InterfaceC1613306Dg interfaceC1613306DgLJIILIIL = C1756906nc.LJIILIIL();
            if (interfaceC1613306DgLJIILIIL != null) {
                interfaceC1613306DgLJIILIIL.paidStatusChanged(this.b);
            }
            ((IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class)).enqueueEvent("ticket_unpaid", new JSONObject());
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        IImageModel iImageModel;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        this.c = c1888507Lc;
        if (c1888507Lc != null && (iImageModel = c1888507Lc.LIZJ) != null && C1673506aA.LJFF().LJIJJLI(ToolbarButton.VS_MESSAGE_BOARD)) {
            Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(iImageModel, C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f), false, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.f = observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 409), new Consumer() { // from class: X.06wy
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ALogger.e("ToolbarVSMsgBoardBehavior", "load remote img error");
                }
            });
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (!this.a && (command instanceof C1815506x4)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move to more = ");
            C1815506x4 c1815506x4 = (C1815506x4) command;
            sb.append(c1815506x4.LIZ);
            ALogger.e("ToolbarVSMsgBoardBehavior", StringBuilderCache.release(sb));
            DataCenter dataCenter = this.b;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_vs_message_board_move_to_more", Boolean.valueOf(c1815506x4.LIZ));
            }
            if (c1815506x4.LIZ) {
                if (this.e == null) {
                    this.e = new ToolbarVSMsgBoardBehavior(true, this.b);
                }
                C1673506aA.LIZJ().LIZJ(this.e, ToolbarButton.VS_MESSAGE_BOARD);
                return;
            }
            C1673506aA.LIZJ().LJFF(this.e, ToolbarButton.VS_MESSAGE_BOARD);
        }
    }

    public ToolbarVSMsgBoardBehavior(boolean z, DataCenter dataCenter) {
        this.a = z;
        this.b = dataCenter;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static void LIZ(ToolbarVSMsgBoardBehavior toolbarVSMsgBoardBehavior, View view) {
        String simpleName;
        toolbarVSMsgBoardBehavior.LIZJ(view, "active");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarVSMsgBoardBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarVSMsgBoardBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarVSMsgBoardBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1702406ep<Unit> interfaceC1702406epBn1;
        Maybe<AbstractC1443570nYm<Unit>> maybeLIZIZ;
        String str;
        InterfaceC1613306Dg interfaceC1613306DgLJIILIIL;
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        if (DataCenterExtensionsKt.room(dataCenter) != null && (interfaceC1613306DgLJIILIIL = C1756906nc.LJIILIIL()) != null && interfaceC1613306DgLJIILIIL.roomToolbarDataHasDress(DataCenterExtensionsKt.room(dataCenter)) && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager")) != null) {
            iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), this);
        }
        this.d = view;
        Map map = (Map) this.h.getValue();
        if (map != null) {
            if (this.a) {
                str = "more";
            } else {
                str = "toolbar";
            }
            map.put("source", str);
        }
        LIZIZ("livesdk_vs_guest_book_icon_show");
        View view2 = this.d;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ViewOnClickListenerC1274604s1(new ALambdaS887S0100000_3(this, 646), 500L));
        }
        Disposable disposableSubscribe = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.Bn1()) != null && (maybeLIZIZ = interfaceC1702406epBn1.LIZIZ()) != null) {
            disposableSubscribe = maybeLIZIZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS226S0300000_3(dataCenter, this, view, 16), 405));
        }
        this.g = disposableSubscribe;
        LiveAccessibilityHelper.LIZIZ(this.d, "留言墙", true);
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarVSMsgBoardBehavior.LIZJ(android.view.View, java.lang.String):void");
    }
}
