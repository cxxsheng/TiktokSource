package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin;

import X.AbstractC1443570nYm;
import X.AbstractC1587160rIN;
import X.C0UVR;
import X.C1576400r11;
import X.C1577860r3N;
import X.C1587300rIb;
import X.C1588460rKT;
import X.C1588600rKh;
import X.C1588640rKl;
import X.InterfaceC1162704Zy;
import X.InterfaceC1577290r2S;
import X.InterfaceC1588520rKZ;
import X.InterfaceC1588610rKi;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.RunnableC1588660rKn;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.plugin.FeaturePluginType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.featureplugin.ChatRoomAuthPlugin;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatRoomAuthPlugin implements C0UVR, Observer<KVData> {
    public final PublicScreenContext a;
    public final DataCenter b;
    public final FeaturePluginType c;
    public boolean d;
    public final CompositeDisposable e;
    public final RunnableC1588660rKn f;
    public final long g;
    public final C1588600rKh h;
    public final C1588640rKl i;

    @Override // X.C0UVR
    public final FeaturePluginType getType() {
        return this.c;
    }

    @Override // X.C0UVR
    public final void onUnload() {
        this.e.dispose();
    }

    @Override // X.C0UVR
    public final void onInit() {
        this.a.zh0(this.h);
        this.b.observe("data_room_comment_status", this);
    }

    @Override // X.C0UVR
    public final void onDestroy() {
        this.b.removeObserver(this);
        this.a.tb0(this.h);
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.f);
    }

    @Override // X.C0UVR
    public final void onLoad() {
        InterfaceC1591810rPs roomDataContext;
        Observable<AbstractC1443570nYm<IRoom>> observableOnValueChanged;
        Disposable disposableSubscribe;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 841);
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.b, 0L)) != null) {
            InterfaceC1162704Zy<IRoom> interactionDataPrepared = roomDataContext.getInteractionDataPrepared();
            if (interactionDataPrepared != null) {
                IRoom value = interactionDataPrepared.getValue();
                if (value != null) {
                    aLambdaS916S0100000_32.invoke(value);
                    return;
                } else if (roomDataContext == null) {
                    return;
                }
            }
            InterfaceC1162704Zy<IRoom> interactionDataPrepared2 = roomDataContext.getInteractionDataPrepared();
            if (interactionDataPrepared2 == null || (observableOnValueChanged = interactionDataPrepared2.onValueChanged()) == null || (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(aLambdaS916S0100000_32, (Function1<? super Bitmap, Unit>) 136), 372))) == null) {
                return;
            }
            DisposableKt.bind(disposableSubscribe, this.e);
        }
    }

    public final void LIZ(int i) {
        boolean z;
        C1577860r3N c1577860r3N = new C1577860r3N();
        C1587300rIb c1587300rIb = C1587300rIb.LIZIZ;
        if (i == 8) {
            z = true;
        } else {
            z = false;
        }
        c1577860r3N.LIZ(AbstractC1587160rIN.class, c1587300rIb, z);
        this.b.lambda$put$1("cmd_change_interactivity_component_visibility", c1577860r3N);
    }

    public final void LIZIZ(boolean z) {
        long roomId;
        Object obj = null;
        Object obj2 = this.b.get("data_room", (String) null);
        if (!(obj2 instanceof IRoom)) {
            obj2 = null;
        }
        IRoom iRoom = (IRoom) obj2;
        if (iRoom != null) {
            roomId = iRoom.getRoomId();
        } else {
            roomId = 0;
        }
        DataCenter dataCenter = this.b;
        Boolean bool = Boolean.FALSE;
        if (dataCenter != null) {
            Object obj3 = dataCenter.get("data_is_anchor", (String) null);
            if (obj3 instanceof Boolean) {
                obj = obj3;
            }
            Boolean bool2 = (Boolean) obj;
            if (bool2 != null) {
                bool = bool2;
            }
        }
        IRoomMessage iRoomMessageLIZ = C1576400r11.LIZ(roomId, z, bool.booleanValue(), iRoom);
        C1588460rKT.LIZLLL(iRoomMessageLIZ, PSMessageAction.SYSTEM);
        InterfaceC1588610rKi value = this.a.Pz0().getValue();
        if (value != null) {
            value.LIZ(iRoomMessageLIZ);
        }
    }

    public final void LIZJ(boolean z) {
        if (z == this.d) {
            return;
        }
        if (z) {
            InterfaceC1588610rKi value = this.a.Pz0().getValue();
            if (value != null) {
                value.LJJIIZ();
                value.LJJIIJ(this.i);
            }
            this.d = true;
        } else {
            this.d = false;
            InterfaceC1588610rKi value2 = this.a.Pz0().getValue();
            if (value2 != null) {
                value2.LJJJJIZL(AFLambdaS390S0000000_32.get$arr$(293));
            }
            InterfaceC1588610rKi value3 = this.a.Pz0().getValue();
            if (value3 != null) {
                value3.LJIJ(this.i);
            }
        }
        InterfaceC1588610rKi value4 = this.a.Pz0().getValue();
        if (value4 != null && value4.LJJIJIIJIL()) {
            LIZIZ(z);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Boolean bool;
        boolean zBooleanValue;
        InterfaceC1702406ep<InterfaceC1588610rKi> interfaceC1702406epPz0;
        InterfaceC1588610rKi value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 1871873441 && key.equals("data_room_comment_status") && (bool = (Boolean) kVData.getData()) != null && (zBooleanValue = bool.booleanValue()) != this.d && (interfaceC1702406epPz0 = this.a.Pz0()) != null && (value = interfaceC1702406epPz0.getValue()) != null && !value.LJJ()) {
                if (zBooleanValue) {
                    QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.f);
                    LIZ(0);
                } else {
                    GlobalHandler.LIZIZ().postDelayed(this.f, this.g);
                }
                LIZJ(zBooleanValue);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0rKn] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0rKh] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0rKl] */
    public ChatRoomAuthPlugin(DataCenter dataCenter, PublicScreenContext publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = publicScreenContext;
        this.b = dataCenter;
        this.c = FeaturePluginType.ChatRoomAuth;
        this.d = true;
        this.e = new CompositeDisposable();
        this.f = new Runnable() { // from class: X.0rKn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(8);
            }
        };
        this.g = PageSessionHandleDelay.DEFAULT;
        this.h = new InterfaceC1588520rKZ() { // from class: X.0rKh
            @Override // X.InterfaceC1588520rKZ
            public final void LJFF(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LIZIZ() {
                ChatRoomAuthPlugin chatRoomAuthPlugin = this.a;
                if (!chatRoomAuthPlugin.d) {
                    chatRoomAuthPlugin.LIZIZ(false);
                }
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LIZLLL() {
                ChatRoomAuthPlugin chatRoomAuthPlugin = this.a;
                if (!chatRoomAuthPlugin.d) {
                    GlobalHandler.LIZIZ().postDelayed(chatRoomAuthPlugin.f, chatRoomAuthPlugin.g);
                }
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJI(IBaseLiveMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJIIL(AbstractC1587520rIx<?> message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC1588520rKZ
            public final void LJ(AbstractC1587520rIx<?> message, ShowArea showArea) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(showArea, "showArea");
            }
        };
        this.i = new InterfaceC1577290r2S() { // from class: X.0rKl
            @Override // X.InterfaceC1577290r2S
            public final boolean LIZ(AbstractC1587520rIx<?> textMessage) {
                Intrinsics.checkNotNullParameter(textMessage, "textMessage");
                if (!this.LIZ.d && !textMessage.LJJIIZ().booleanValue()) {
                    return true;
                }
                return false;
            }
        };
    }
}
