package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768850Tz6 implements InterfaceC288860BDt {
    @Override // X.InterfaceC288860BDt
    public final boolean isLogin() {
        return CreativeLoginDSLKt.LJFF();
    }

    @Override // X.InterfaceC288860BDt
    public final Bundle LIZ() {
        C430840GoB c430840GoB = new C430840GoB();
        c430840GoB.LIZ.putString("login_title", C2268221DjV.LIZIZ().getString(R.string.__res_0x7f112f45));
        return c430840GoB.LIZ;
    }

    @Override // X.InterfaceC288860BDt
    public final void LIZJ(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        InterfaceC410930FxA iStickerPropService = C2268221DjV.LIZ().getIStickerPropService();
        String id = effect.getId();
        iStickerPropService.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        EventBusWrapper.post(new C1341480ku7());
    }

    @Override // X.InterfaceC288860BDt
    public final void LIZIZ(FragmentActivity context, String enterFrom, int i, Bundle bundle, Function0 onLoginSuccess) {
        String str;
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(onLoginSuccess, "onLoginSuccess");
        if (i != 241) {
            if (i == 242) {
                str = "click_favorite_prop";
            } else {
                "not support favorite login method".toString();
                throw new IllegalStateException("not support favorite login method");
            }
        } else {
            str = "click_my_prop";
        }
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(new C420420GTt(zIsLogin), new C430240GnD(context, enterFrom, str, bundle)), new ALambdaS849S0100000_18(onLoginSuccess, (Function0<Unit>) 326));
    }
}
