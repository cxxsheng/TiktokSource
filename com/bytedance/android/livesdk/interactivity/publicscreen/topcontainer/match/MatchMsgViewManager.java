package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match;

import X.AbstractC1597600rZD;
import X.C1576400r11;
import X.C1616150s38;
import X.C1616160s39;
import X.C1674706aM;
import X.C18567078w;
import X.C1887107Ko;
import X.InterfaceC1575530qzc;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1591810rPs;
import X.InterfaceC1597590rZC;
import X.InterfaceC1597720rZP;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MatchMsgViewManager implements InterfaceC1597720rZP, OnMessageListener {
    public final ViewGroup a;
    public InterfaceC1597590rZC b;
    public AbstractC1597600rZD<IMatchHotMessage> c;
    public AbstractC1597600rZD<IMatchHotMessage> d;
    public final CompositeDisposable e;
    public boolean f;
    public long g;
    public final long h;
    public long i;
    public boolean j;
    public final C1616150s38 k;
    public final String l;

    @Override // X.InterfaceC1597720rZP
    public final String getId() {
        return this.l;
    }

    @Override // X.InterfaceC1597720rZP
    public final void onUnload() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append(" onUnload");
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        this.d = null;
        this.c = null;
        this.e.clear();
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(this.k);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0s38] */
    public MatchMsgViewManager(ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.e = new CompositeDisposable();
        this.f = true;
        this.h = 60000L;
        this.k = new C18567078w() { // from class: X.0s38
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                this.a.j = z;
            }
        };
        this.l = "MatchMsgViewManager";
    }

    @Override // X.InterfaceC1597720rZP
    public final void LIZIZ(InterfaceC1597590rZC container) {
        InterfaceC1702406ep<InterfaceC1575530qzc> interfaceC1702406epDr;
        InterfaceC1575530qzc value;
        PropertyOwner propertyOwnerJX;
        Disposable disposableSubscribe;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value2;
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.l);
        sb.append(" onLoad");
        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
        this.b = container;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value2 = interfaceC1702406epLJIIL.getValue()) != null) {
            RxUtilKt.LIZIZ(C1576400r11.LIZJ(value2, "WebcastMatchHotMessage", this), this.e);
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(this.k);
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(container.getDataCenter(), null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epDr = interfaceC1583400rCJLIZ.Dr()) != null && (value = interfaceC1702406epDr.getValue()) != null && (propertyOwnerJX = value.jX()) != null && (disposableSubscribe = propertyOwnerJX.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 888), 388))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0297  */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0s33] */
    /* JADX WARN: Type inference failed for: r2v9, types: [X.0s34] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r14) {
        /*
            Method dump skipped, instructions count: 1013
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.MatchMsgViewManager.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }
}
