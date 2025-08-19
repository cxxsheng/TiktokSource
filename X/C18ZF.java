package X;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ZF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZF implements C18ZR {
    public final Context a;
    public final C18YD b;
    public View c;
    public final C18YV d;
    public C18ZE e;
    public C18ZZ f;
    public Function0<Unit> g;
    public boolean h;
    public final C18ZM i;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        throw null;
    }

    @Override // X.C18ZR
    public final void LIZJ() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZE c18ze = this.e;
        if (c18ze != null) {
            c18ze.LIZJ();
        }
        C18ZZ c18zz = this.f;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LIZJ();
        }
    }

    @Override // X.C18ZR
    public final void LJ() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZE c18ze = this.e;
        if (c18ze != null) {
            c18ze.LJ();
        }
        C18ZZ c18zz = this.f;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LJ();
        }
    }

    @Override // X.C18ZR
    public final void LJII() {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZE c18ze = this.e;
        if (c18ze != null) {
            c18ze.LJII();
        }
        C18ZZ c18zz = this.f;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LJII();
        }
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
        InterfaceC21346718Za interfaceC21346718Za;
        C18ZE c18ze = this.e;
        if (c18ze != null) {
            c18ze.LJFF(i);
        }
        C18ZZ c18zz = this.f;
        if (c18zz != null && (interfaceC21346718Za = c18zz.LIZJ) != null) {
            interfaceC21346718Za.LJFF(i);
        }
    }

    public C18ZF(Context context, C18YD splashAd, View styleViewStub, C18YV viewEventCallback) {
        C21342518Xk c21342518Xk;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        Intrinsics.checkNotNullParameter(styleViewStub, "styleViewStub");
        Intrinsics.checkNotNullParameter(viewEventCallback, "viewEventCallback");
        this.a = context;
        this.b = splashAd;
        this.c = styleViewStub;
        this.d = viewEventCallback;
        C18ZM c18zm = new C18ZM();
        if (splashAd.LJJJJJ()) {
            if (splashAd.LJJJIL() != null) {
                c18zm.LIZJ = r1.LIZIZ;
                c18zm.LIZLLL = r1.LIZJ;
            }
        } else if (splashAd.LJFF() == 2 && (c21342518Xk = splashAd.C) != null) {
            c18zm.LIZJ = c21342518Xk.LJFF;
            c18zm.LIZLLL = c21342518Xk.LJ;
        }
        C18ZO c18zo = splashAd.R;
        if (c18zo != null) {
            c18zm.LJI = c18zo.LIZIZ;
        }
        c18zm.LJ = splashAd.LJJJJLI();
        c18zm.LJFF = C21342318Xi.LJFF();
        c18zm.LJII = "normal_splash";
        c18zm.LJIIIZ = splashAd.k;
        c18zm.LJIIIIZZ = 0;
        this.i = c18zm;
    }
}
