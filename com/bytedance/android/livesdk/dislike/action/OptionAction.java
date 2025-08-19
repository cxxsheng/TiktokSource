package com.bytedance.android.livesdk.dislike.action;

import X.C1802606uz;
import X.C1802706v0;
import X.C1803806vB;
import X.C1803906vC;
import X.InterfaceC1787506sY;
import android.view.View;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class OptionAction {
    public final ActionsManager LIZ;
    public final Room LIZIZ;
    public final Lazy LIZJ;
    public boolean LIZLLL;

    public abstract void LIZ(View view);

    public void LIZLLL(Function1<? super Map<String, ? extends Object>, Unit> function1) {
    }

    public LoginGuideScene LJFF() {
        return C1802706v0.LIZJ;
    }

    public void LIZJ() {
        ((CompositeDisposable) this.LIZJ.getValue()).clear();
    }

    public OptionAction(ActionsManager actionsManager) {
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LIZ = actionsManager;
        this.LIZIZ = actionsManager.LIZIZ;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(288));
    }

    public void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ILoginGuideService.Companion.getClass();
        ILoginGuideService iLoginGuideServiceLIZ = C1802606uz.LIZ();
        if (iLoginGuideServiceLIZ != null && iLoginGuideServiceLIZ.intercept(new C1803806vB(new C1803906vC(LJFF())))) {
            return;
        }
        LIZ(v);
        InterfaceC1787506sY interfaceC1787506sY = this.LIZ.LIZ;
        if (interfaceC1787506sY != null) {
            interfaceC1787506sY.dismiss();
        }
    }
}
