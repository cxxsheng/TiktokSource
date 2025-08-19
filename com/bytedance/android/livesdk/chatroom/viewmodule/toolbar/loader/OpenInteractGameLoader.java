package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.loader;

import X.AnonymousClass0799;
import X.C06RW;
import X.C1792506tM;
import X.C1929207aJ;
import X.C1929307aK;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1792606tN;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OpenInteractGameLoader extends C06RW {
    public final Function0<Unit> h;
    public final String i;

    @Override // X.C06RW, X.InterfaceC1791606tD
    public final void onLoad() {
        if (!AnonymousClass0799.LIZ.getValue().booleanValue()) {
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null) {
                c1929207aJLIZ.ml1().onValueChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 626), 387));
            }
        }
    }

    @Override // X.InterfaceC1791606tD
    public final List<InterfaceC1792606tN> LJ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Object value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        ArrayList arrayList = new ArrayList();
        if (!AnonymousClass0799.LIZ.getValue().booleanValue()) {
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1929207aJLIZ.f1271t.LIZ(c1929207aJLIZ, C1929207aJ.x[3])) != null && (value = interfaceC1162304Zu.getValue()) != null) {
                C1929207aJ c1929207aJLIZ2 = C1929307aK.LIZ();
                if (c1929207aJLIZ2 != null && (interfaceC1162204ZtMl1 = c1929207aJLIZ2.ml1()) != null && interfaceC1162204ZtMl1.getValue().booleanValue()) {
                    ALogger.d(this.i, "插件玩法显示在第一个icon");
                    arrayList.add(value);
                } else {
                    ALogger.d(this.i, "插件玩法消失");
                    return arrayList;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenInteractGameLoader(C1792506tM env, Function0<Unit> update) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(update, "update");
        this.h = update;
        this.i = "OpenInteractGameLoader";
    }
}
