package X;

import android.app.Application;
import com.google.gson.Gson;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2313281FZz implements InterfaceC2313291Fa0 {
    public Application LIZ;
    public Boolean LIZIZ;
    public C1FA3 LIZJ;
    public Gson LIZLLL;
    public InterfaceC1377350lpy LJ;
    public InterfaceC694340R5h LJFF;
    public C0GCT LJI;
    public Function1<? super InterfaceC2313291Fa0, Unit> LJII;

    @Override // X.InterfaceC2313291Fa0
    public final C1FA3 LJFF() {
        LJIIIIZZ();
        return this.LIZJ;
    }

    @Override // X.InterfaceC2313291Fa0
    public final Application getAppContext() {
        LJIIIIZZ();
        return this.LIZ;
    }

    @Override // X.InterfaceC2313291Fa0
    public final Boolean getDebug() {
        LJIIIIZZ();
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2313291Fa0
    public final C0GCT getFileProvider() {
        LJIIIIZZ();
        return this.LJI;
    }

    @Override // X.InterfaceC2313291Fa0
    public final Gson getGson() {
        LJIIIIZZ();
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2313291Fa0
    public final InterfaceC1377350lpy getMob() {
        LJIIIIZZ();
        return this.LJ;
    }

    @Override // X.InterfaceC2313291Fa0
    public final InterfaceC694340R5h getMonitor() {
        LJIIIIZZ();
        return this.LJFF;
    }

    public final void LJIIIIZZ() {
        if (this.LJII != null) {
            synchronized (this) {
                Function1<? super InterfaceC2313291Fa0, Unit> function1 = this.LJII;
                if (function1 != null) {
                    Intrinsics.checkNotNull(function1);
                    function1.invoke(this);
                }
                this.LJII = null;
            }
        }
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LIZ(boolean z) {
        this.LIZIZ = Boolean.valueOf(z);
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LIZIZ(InterfaceC694340R5h monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LJFF = monitor;
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LIZJ(C2313361Fa7 hook) {
        Intrinsics.checkNotNullParameter(hook, "hook");
        this.LIZJ = hook;
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LIZLLL(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LJ(C0GCT fileProvider) {
        Intrinsics.checkNotNullParameter(fileProvider, "fileProvider");
        this.LJI = fileProvider;
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LJI(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZLLL = gson;
    }

    @Override // X.InterfaceC2313291Fa0
    public final void LJII(InterfaceC1377350lpy mob) {
        Intrinsics.checkNotNullParameter(mob, "mob");
        this.LJ = mob;
    }
}
