package com.bytedance.android.livesdk.interactivity.publicscreen.ui;

import X.C0XNL;
import X.C1577000r1z;
import X.C1578090r3k;
import X.C1580650r7s;
import X.C1589500rM9;
import X.C1591520rPP;
import X.C1591550rPS;
import X.InterfaceC1589520rMB;
import X.InterfaceC1591530rPQ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.RunnableC1591540rPR;
import Y.AComparatorS812S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.entity.RiskAdviseSyncData;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.ui.RiskAdviseView;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS56S1000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class RiskAdviseView extends FrameLayout {
    public final TextView a;
    public Disposable b;
    public final C1591550rPS c;
    public final PriorityQueue<InterfaceC1591530rPQ> d;
    public final C1591520rPP e;
    public final RunnableC1591540rPR f;
    public boolean g;
    public boolean h;

    public final void LIZIZ() {
        WRDSSettingItem wRDSSettingItem;
        RiskAdviseSyncData riskAdviseSyncData;
        WRDSSettingItem wRDSSettingItem2;
        WRDSSettingItem wRDSSettingItem3;
        RiskAdviseSyncData riskAdviseSyncData2;
        if (this.d.isEmpty()) {
            this.g = false;
            C1580650r7s c1580650r7sLJII = C1578090r3k.LJII();
            if (c1580650r7sLJII != null && (wRDSSettingItem3 = (WRDSSettingItem) c1580650r7sLJII.c.LIZ(c1580650r7sLJII, C1580650r7s.d[0])) != null && (riskAdviseSyncData2 = (RiskAdviseSyncData) wRDSSettingItem3.LIZJ()) != null) {
                LIZJ(riskAdviseSyncData2);
                return;
            } else {
                UtilityKotlinExtentionsKt.LJIJI(this);
                return;
            }
        }
        final InterfaceC1591530rPQ interfaceC1591530rPQPoll = this.d.poll();
        if (interfaceC1591530rPQPoll == null) {
            LIZIZ();
            return;
        }
        C1580650r7s c1580650r7sLJII2 = C1578090r3k.LJII();
        RiskAdviseSyncData riskAdviseSyncData3 = null;
        if (c1580650r7sLJII2 != null && (wRDSSettingItem2 = (WRDSSettingItem) c1580650r7sLJII2.c.LIZ(c1580650r7sLJII2, C1580650r7s.d[0])) != null) {
            riskAdviseSyncData3 = (RiskAdviseSyncData) wRDSSettingItem2.LIZJ();
        }
        if (interfaceC1591530rPQPoll.getPriority() < ImSdkSlowDbOpCostLimitSettings.DEFAULT && riskAdviseSyncData3 != null && riskAdviseSyncData3.adviseText != null) {
            this.g = false;
            this.d.clear();
            C1580650r7s c1580650r7sLJII3 = C1578090r3k.LJII();
            if (c1580650r7sLJII3 != null && (wRDSSettingItem = (WRDSSettingItem) c1580650r7sLJII3.c.LIZ(c1580650r7sLJII3, C1580650r7s.d[0])) != null && (riskAdviseSyncData = (RiskAdviseSyncData) wRDSSettingItem.LIZJ()) != null) {
                LIZJ(riskAdviseSyncData);
                return;
            } else {
                UtilityKotlinExtentionsKt.LJIJI(this);
                return;
            }
        }
        Text textLIZLLL = interfaceC1591530rPQPoll.LIZLLL();
        if (textLIZLLL != null) {
            this.g = true;
            C1589500rM9.LIZIZ(textLIZLLL, new InterfaceC1589520rMB() { // from class: X.0rPN
                @Override // X.InterfaceC1589520rMB
                public final void LIZIZ(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                    TextMessageTracer.LJJIFFI("platform advise image load fail");
                    this.LIZ.LIZIZ();
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZLLL(C1592980rRl rendResult) {
                    Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                    if (C1592970rRk.LIZIZ(rendResult)) {
                        TextMessageTracer.LJJIFFI("platform advise image load fail");
                        this.LIZ.LIZIZ();
                    }
                    LJ(rendResult.LIZ);
                }

                public final void LJ(SpannableString spannableString) {
                    TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                    TextMessageTracer.LJJIFFI("show platform advise");
                    this.LIZ.a.setText(spannableString);
                    C1591550rPS c1591550rPS = this.LIZ.c;
                    Map<String, String> mapLJIIJ = interfaceC1591530rPQPoll.LJIIJ();
                    c1591550rPS.getClass();
                    C1577000r1z.LIZ("livesdk_safety_warning_show", new ALambdaS889S0100000_5(mapLJIIJ, (Map<String, String>) 122));
                    RiskAdviseView riskAdviseView = this.LIZ;
                    riskAdviseView.getClass();
                    UtilityKotlinExtentionsKt.LJIL(riskAdviseView);
                    if (interfaceC1591530rPQPoll.getDuration() > 0) {
                        RiskAdviseView riskAdviseView2 = this.LIZ;
                        TimonTransmit.android_view_View_postDelayed(riskAdviseView2, riskAdviseView2.f, interfaceC1591530rPQPoll.getDuration());
                    }
                }

                @Override // X.InterfaceC1589520rMB
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    LJ(spannable);
                }
            });
        } else {
            LIZIZ();
        }
    }

    public final void LIZJ(RiskAdviseSyncData riskAdviseSyncData) {
        IText iText = riskAdviseSyncData.adviseText;
        if (iText == null) {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("hide risk advise");
            this.h = false;
            UtilityKotlinExtentionsKt.LJIJI(this);
            return;
        }
        C1589500rM9.LIZIZ(iText, new InterfaceC1589520rMB() { // from class: X.0rPO
            @Override // X.InterfaceC1589520rMB
            public final void LIZIZ(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
                TextMessageTracer.LJJIFFI("risk advise image load fail");
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZLLL(C1592980rRl rendResult) {
                Intrinsics.checkNotNullParameter(rendResult, "rendResult");
                if (C1592970rRk.LIZIZ(rendResult)) {
                    TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
                    TextMessageTracer.LJJIFFI("risk advise image load fail");
                }
                LJ(rendResult.LIZ);
            }

            public final void LJ(SpannableString spannableString) {
                TextMessageTracer textMessageTracer2 = TextMessageTracer.LIZ;
                TextMessageTracer.LJJIFFI("show risk advise");
                this.LIZ.a.setText(spannableString);
                RiskAdviseView riskAdviseView = this.LIZ;
                if (riskAdviseView.h) {
                    C1591550rPS c1591550rPS = riskAdviseView.c;
                    String string = spannableString.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c1591550rPS.getClass();
                    C1577000r1z.LIZ("livesdk_risk_remind_message_show", new ALambdaS56S1000000_5(string, 2));
                    this.LIZ.h = false;
                }
                RiskAdviseView riskAdviseView2 = this.LIZ;
                riskAdviseView2.getClass();
                UtilityKotlinExtentionsKt.LJIL(riskAdviseView2);
            }

            @Override // X.InterfaceC1589520rMB
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                LJ(spannable);
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ui.RiskAdviseView", "com_bytedance_android_livesdk_interactivity_publicscreen_ui_RiskAdviseView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0rPR] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rPS] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0rPP] */
    public RiskAdviseView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new C1577000r1z() { // from class: X.0rPS
        };
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3ebb, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._268_res_0x7f0abd46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = new PriorityQueue<>(10, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(24), 13));
        this.e = new OnMessageListener() { // from class: X.0rPP
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                if ((iMessage instanceof InterfaceC1591530rPQ) && iMessage != null) {
                    RiskAdviseView riskAdviseView = this.a;
                    riskAdviseView.d.add(iMessage);
                    riskAdviseView.LIZIZ();
                }
            }
        };
        this.f = new Runnable() { // from class: X.0rPR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
    }

    public final void LIZ(IRoom iRoom, DataCenter dataCenter) {
        Disposable disposableSubscribe;
        long roomId;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        WRDSSettingItem wRDSSettingItem;
        Observable<T> observable;
        UtilityKotlinExtentionsKt.LJIJI(this);
        C1580650r7s c1580650r7sLJII = C1578090r3k.LJII();
        if (c1580650r7sLJII != null && (wRDSSettingItem = (WRDSSettingItem) c1580650r7sLJII.c.LIZ(c1580650r7sLJII, C1580650r7s.d[0])) != null && (observable = wRDSSettingItem.LJ) != 0) {
            disposableSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 890), 390));
        } else {
            disposableSubscribe = null;
        }
        this.b = disposableSubscribe;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            } else {
                roomId = 0;
            }
            InterfaceC1591810rPs roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, roomId);
            if (roomDataContext != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null) {
                interfaceC1702406epLJIIL.LIZ(new ALambdaS916S0100000_32(this, 891));
            }
        }
    }
}
