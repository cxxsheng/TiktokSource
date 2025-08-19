package X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.NewCoverEditRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.PickFrameScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U0Q, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U0Q extends LogicComponent<InterfaceC765660Ttx> implements InterfaceC680210QfQ, InterfaceC765660Ttx {
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final Lazy c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC765660Ttx
    public final boolean PG0() {
        return s0().f12455J;
    }

    @Override // X.InterfaceC765660Ttx
    public final void jN0() {
        s0().jN0();
    }

    @Override // X.InterfaceC765660Ttx
    public final void uR() {
        s0().L = true;
    }

    public final PickFrameScene s0() {
        return (PickFrameScene) this.c.getValue();
    }

    @Override // X.InterfaceC765660Ttx
    public final long xf0() {
        if (s0().f12455J) {
            return -1L;
        }
        return r1.G;
    }

    @Override // X.InterfaceC765660Ttx
    public final boolean b91() {
        View view = s0().l;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(R.id.b3p, s0(), "pick_scene");
    }

    @Override // X.InterfaceC765660Ttx
    public final Bitmap rT0() {
        PickFrameScene pickFrameSceneS0 = s0();
        if (pickFrameSceneS0.f12455J) {
            return pickFrameSceneS0.H;
        }
        C0S1H c0s1h = pickFrameSceneS0.D;
        if (c0s1h != null) {
            return c0s1h.LJJIFFI(pickFrameSceneS0.LLJZIJLIL().Ym0());
        }
        return null;
    }

    public C0U0Q(NewCoverEditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 55));
    }
}
