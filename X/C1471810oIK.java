package X;

import Y.AConsumerS117S0100000_30;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471810oIK extends C1937707bg implements Observer<KVData>, OnMessageListener {
    public IMessageManager b;
    public C1802006ut c;
    public DataCenter d;
    public C1471820oIL e;
    public CompositeDisposable f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1471810oIK(IExternalButton ext) {
        super(ext);
        Intrinsics.checkNotNullParameter(ext, "ext");
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            C1673506aA.LJFF().LIZ(ToolbarButton.COMMERCE.extended());
        } else {
            C1673506aA.LJFF().LJ(ToolbarButton.COMMERCE.extended());
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int intType;
        Integer numLIZ;
        if (iMessage != null && 1001 <= (intType = iMessage.getIntType()) && intType < 2001 && (numLIZ = C922900a0z.LIZ(iMessage)) != null) {
            int iIntValue = numLIZ.intValue();
            C1802006ut c1802006ut = this.c;
            if (c1802006ut != null) {
                c1802006ut.LIZ(iIntValue);
            }
            if (iIntValue == 10) {
                C1867007Cv.LJ(this.d, true);
                C1803506v8.LIZIZ(this.d);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && !NewCommonSlotOpt.LIZIZ()) {
            Object data = kVData.getData();
            if (data instanceof C1460190nza) {
                C1460190nza c1460190nza = (C1460190nza) data;
                if (c1460190nza.LIZIZ() == 0) {
                    LIZIZ(false);
                } else {
                    if (c1460190nza.LIZIZ() != 1) {
                        return;
                    }
                    LIZIZ(true);
                }
            }
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.j0(view, dataCenter);
        dataCenter.removeObserver(this);
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza()).getClass();
        C1471820oIL c1471820oIL = this.e;
        if (c1471820oIL != null) {
            c1471820oIL.LIZIZ();
        }
        C1471820oIL c1471820oIL2 = this.e;
        if (c1471820oIL2 != null && (function0 = c1471820oIL2.LIZ.LJI) != null) {
            function0.invoke();
        }
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.C1937707bg, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Observable<C1626410sJg> observableLIZ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.f = new CompositeDisposable();
        dataCenter.observe("data_live_mini_app_commerce_status", this, true);
        this.d = dataCenter;
        this.c = new C1802006ut(dataCenter);
        dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza()).getClass();
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(this.d);
        C0AE5 c0ae5 = new C0AE5();
        c0ae5.a = 1;
        c0ae5.b = 1;
        C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgCardStateDispatcher.LIZ(c0ae5, MsgWindowPosition.BOTTOM_RIGHT);
        if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 51), 552))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C959440axv.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1164), 552));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
        }
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(1002, this);
        }
    }
}
