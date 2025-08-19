package X;

import Y.AObjectS287S0100000_17;
import android.app.Activity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ComposerReturnLogic;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ability.ReturnLogicCommonFunctionKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0S8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720570S8e implements InterfaceC2397781Imz, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final InterfaceC720530S8a b;
    public final InterfaceC720540S8b c;
    public final C705340Rer<Unit> d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC2397781Imz
    public final void LIZ() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LIZIZ() {
        ReturnLogicCommonFunctionKt.LJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LIZJ() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LIZLLL() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LJ() {
        ReturnLogicCommonFunctionKt.LIZLLL(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LJFF() {
        ReturnLogicCommonFunctionKt.LIZIZ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LJII() {
        ReturnLogicCommonFunctionKt.LIZJ(this.a, this.b, this.c);
    }

    @Override // X.InterfaceC2397781Imz
    public final void LJI() {
        C428370GkC.LIZIZ(this);
        CreationData creationData = (CreationData) this.a.LJIILIIL(null, CreationData.class);
        Activity activity = (Activity) this.a.LJIILIIL(null, Activity.class);
        if (creationData != null && C1920960zyl.LIZ(creationData) && activity != null) {
            ComposerReturnLogic.LIZ(activity, creationData, null);
        } else {
            ReturnLogicCommonFunctionKt.LIZ(this.a, this.b);
        }
        this.d.LJ(new AObjectS287S0100000_17(this, 95));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C697120RFz c697120RFz) {
        this.c.LIZJ();
    }

    public C720570S8e(ObjectContainer diContainer, InterfaceC720530S8a onPreLogic, InterfaceC720540S8b onPostLogic, C705340Rer<Unit> hostComponentDestroyed) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(onPreLogic, "onPreLogic");
        Intrinsics.checkNotNullParameter(onPostLogic, "onPostLogic");
        Intrinsics.checkNotNullParameter(hostComponentDestroyed, "hostComponentDestroyed");
        this.a = diContainer;
        this.b = onPreLogic;
        this.c = onPostLogic;
        this.d = hostComponentDestroyed;
    }
}
