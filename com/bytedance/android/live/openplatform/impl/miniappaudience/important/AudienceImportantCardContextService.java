package com.bytedance.android.live.openplatform.impl.miniappaudience.important;

import X.AbstractC1465370o7w;
import X.C0AE5;
import X.C1471820oIL;
import X.C1616760s47;
import X.C1626410sJg;
import X.InterfaceC1623930sFg;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceImportantCardContextService extends AbstractC1465370o7w {
    public boolean a;
    public C1471820oIL b;

    public final void LJI() {
        Observable<C1626410sJg> observableLIZ;
        Disposable disposableSubscribe;
        if (this.a) {
            return;
        }
        this.a = true;
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher = ((IMsgWindowService) ServiceManager.LJIIJ(IMsgWindowService.class)).cardStateDispatcher(getOpenPlatformContext().c);
        C0AE5 c0ae5 = new C0AE5();
        c0ae5.a = 1;
        c0ae5.b = 3;
        C1616760s47<C1626410sJg> c1616760s47LIZ = interfaceC1623930sFgCardStateDispatcher.LIZ(c0ae5, MsgWindowPosition.TOP_RIGHT);
        if (c1616760s47LIZ != null && (observableLIZ = c1616760s47LIZ.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS937S0100000_53(this, 13), 411))) != null) {
            autoDispose(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceImportantCardContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }
}
