package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicResult;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RGQ implements InterfaceC688810QtI, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public C0RGR b;
    public final C692300Qyv<Boolean> c;
    public final C694510R5y<Unit> d;
    public final C694510R5y<Unit> e;
    public final C692300Qyv<Boolean> f;

    @Override // X.InterfaceC688810QtI
    public final C692300Qyv Hh() {
        return this.f;
    }

    @Override // X.InterfaceC688810QtI
    public final C694510R5y Wi() {
        return this.d;
    }

    @Override // X.InterfaceC688810QtI
    public final C692300Qyv<Boolean> ea() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688810QtI
    public final C694510R5y h7() {
        return this.e;
    }

    @Override // X.InterfaceC688810QtI
    public final void Eh() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.Eh();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void P9() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.P9();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void S7() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.S7();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void U8() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.U8();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void gc() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.gc();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void h3() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.h3();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void k4() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.k4();
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void p8() {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.p8();
        }
    }

    public final C0RGR LIZIZ() {
        if (this.b == null) {
            this.b = (C0RGR) getDiContainer().LJIILIIL(null, C0RGR.class);
        }
        return this.b;
    }

    @Override // X.InterfaceC688810QtI
    public final C690470Qvy u1() {
        C690470Qvy c690470QvyU1;
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ == null || (c690470QvyU1 = c0rgrLIZIZ.u1()) == null) {
            return new C690470Qvy(null);
        }
        return c690470QvyU1;
    }

    @Override // X.InterfaceC688810QtI
    public final void A6(AVMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.A6(music);
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void Ki(boolean z) {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.Ki(z);
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void T5(boolean z) {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.T5(z);
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void xe(AVChooseMusicResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.xe(result);
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void za(Integer num) {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.za(num);
        }
    }

    public C0RGQ(RecordMusicRootComponent lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = new C692300Qyv<>(Boolean.FALSE);
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
        this.f = new C692300Qyv<>(null);
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(C0RGR.class, new ALambdaS489S0200000_16(lifecycleOwner, this, 409));
    }

    @Override // X.InterfaceC688810QtI
    public final void LIZ(Boolean bool, Boolean bool2, Boolean bool3) {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.G50(bool, bool2, bool3, false);
        }
    }

    @Override // X.InterfaceC688810QtI
    public final void A7(boolean z, String str, AVMusic aVMusic, String str2) {
        C0RGR c0rgrLIZIZ = LIZIZ();
        if (c0rgrLIZIZ != null) {
            c0rgrLIZIZ.A7(z, str, aVMusic, str2);
        }
    }
}
