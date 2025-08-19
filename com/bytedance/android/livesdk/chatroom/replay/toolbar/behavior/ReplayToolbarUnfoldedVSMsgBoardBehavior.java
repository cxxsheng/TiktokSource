package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1704406f9;
import X.C1704906fE;
import X.C1706406fT;
import X.C1712206gP;
import X.C1721806hx;
import X.C18424073j;
import X.C1888507Lc;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1815206x1;
import Y.AConsumerS91S0100000_3;
import Y.ATListenerS614S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ReplayToolbarUnfoldedVSMsgBoardBehavior implements C078W, OnMessageListener {
    public final Context a;
    public final DataCenter b;
    public final boolean c;
    public View d;
    public Disposable e;
    public long f;
    public final long g;
    public Disposable h;
    public final Lazy i;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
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

    public final void LIZ() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        DataCenter dataCenter = this.b;
        Boolean bool = Boolean.FALSE;
        if ((!((Boolean) dataCenter.get("showPanelBefore", (String) bool)).booleanValue() && ((Boolean) this.b.get("show_msg_board", (String) bool)).booleanValue()) || !TextUtils.isEmpty((CharSequence) this.b.get("comment_id"))) {
            LIZJ(this.d, "passive");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayToolbarUnfoldedVSMsgBoardBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String messageMethod;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        if (Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(VSMessageType.INSTANCE.getPAID_LIVE_DATA_MESSAGE()))) {
            InterfaceC1815206x1 interfaceC1815206x1LJII = C1704906fE.LJII();
            if (interfaceC1815206x1LJII != null) {
                interfaceC1815206x1LJII.paidStatusChanged(this.b);
            }
            C18424073j c18424073jLIZ = C1706406fT.LIZ();
            if (c18424073jLIZ != null) {
                c18424073jLIZ.sendJsEvent("ticket_unpaid", new JSONObject());
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static void LIZIZ(ReplayToolbarUnfoldedVSMsgBoardBehavior replayToolbarUnfoldedVSMsgBoardBehavior, View view) {
        String simpleName;
        replayToolbarUnfoldedVSMsgBoardBehavior.LIZJ(view, "active");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarUnfoldedVSMsgBoardBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarUnfoldedVSMsgBoardBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarUnfoldedVSMsgBoardBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String msgBoardSchema;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl12;
        IImageModel vsMsgBoardIcon;
        InterfaceC1815206x1 interfaceC1815206x1LJII;
        IMessageManager iMessageManager;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        if (DataCenterExtensionsKt.LIZ(dataCenter) != null && (interfaceC1815206x1LJII = C1704906fE.LJII()) != null && interfaceC1815206x1LJII.replayToolbarDataHasDress(DataCenterExtensionsKt.LIZ(dataCenter)) && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager")) != null) {
            iMessageManager.addMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getPAID_LIVE_DATA_MESSAGE()), this);
        }
        this.d = view;
        C1721806hx.LIZ(dataCenter).LJ("livesdk_vs_guest_book_icon_show", (Map) this.i.getValue(), new Object[0]);
        InterfaceC1815206x1 interfaceC1815206x1LJII2 = C1704906fE.LJII();
        if (interfaceC1815206x1LJII2 != null && interfaceC1815206x1LJII2.canShowMsgBoard(dataCenter)) {
            InterfaceC1815206x1 interfaceC1815206x1LJII3 = C1704906fE.LJII();
            Disposable disposableSubscribe = null;
            if (interfaceC1815206x1LJII3 != null) {
                msgBoardSchema = interfaceC1815206x1LJII3.getMsgBoardSchema(dataCenter);
            } else {
                msgBoardSchema = null;
            }
            if (!TextUtils.isEmpty(msgBoardSchema)) {
                C1673506aA.LJFF().LIZ(ToolbarButton.VS_MESSAGE_BOARD.extended());
                C1721806hx.LIZ(this.b).LJ("livesdk_vs_guest_book_icon_show", (Map) this.i.getValue(), new Object[0]);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon).setBackgroundDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f086c3b));
                InterfaceC1815206x1 interfaceC1815206x1LJII4 = C1704906fE.LJII();
                if (interfaceC1815206x1LJII4 != null && (vsMsgBoardIcon = interfaceC1815206x1LJII4.getVsMsgBoardIcon(dataCenter)) != null && C1673506aA.LJFF().LJIJJLI(ToolbarButton.VS_MESSAGE_BOARD)) {
                    Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(vsMsgBoardIcon, C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f), false, null);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.e = observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 195), new Consumer() { // from class: X.06x0
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            ALogger.e("ToolbarVSMsgBoardBehavior", "load remote img error");
                        }
                    });
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS614S0100000_3(this, 6));
                ReplayDataContext.Q.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtIl12 = replayDataContextLIZIZ.il1()) != null && interfaceC1162204ZtIl12.getValue().booleanValue()) {
                    LIZ();
                    return;
                }
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtIl1 = replayDataContextLIZIZ2.il1()) != null && (observableOnValueChanged = interfaceC1162204ZtIl1.onValueChanged()) != null) {
                    disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 371), 193));
                }
                this.h = disposableSubscribe;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarUnfoldedVSMsgBoardBehavior.LIZJ(android.view.View, java.lang.String):void");
    }

    public ReplayToolbarUnfoldedVSMsgBoardBehavior(Context mContext, DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = mContext;
        this.b = dataCenter;
        this.c = z;
        this.g = 500L;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 178));
    }
}
