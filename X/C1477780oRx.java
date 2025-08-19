package X;

import android.view.View;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import com.bytedance.android.live.xplay.basic.api.XplayException;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477780oRx implements C07VH, InterfaceC647870PMo {
    public final InterfaceC1477790oRy a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC647870PMo
    public final Observable<InterfaceC644720PAl> LIZLLL() {
        return this.a.LJJLIL();
    }

    @Override // X.InterfaceC647870PMo
    public final Observable<XplayException> LJIIIIZZ() {
        return this.a.getOnError();
    }

    @Override // X.InterfaceC647870PMo
    public final Observable<XplayBasicState> LJIIIZ() {
        return this.a.LJJLJ();
    }

    @Override // X.InterfaceC647870PMo
    public final List<C648030PNe> LLZZLLIL() {
        return this.a.LJIIIZ();
    }

    @Override // X.InterfaceC647870PMo
    public final View getXplayView() {
        return this.a.getXplayView();
    }

    @Override // X.InterfaceC647870PMo
    public final void LJFF(Function2<? super View, ? super String, Unit> function2) {
        this.a.LJFF(function2);
    }

    @Override // X.InterfaceC647870PMo
    public final int switchRemoteSimulcastStreamType(int i) {
        return this.a.switchRemoteSimulcastStreamType(i);
    }

    public C1477780oRx(InterfaceC1477790oRy xplayCoreService) {
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        this.a = xplayCoreService;
    }

    @Override // X.InterfaceC647870PMo
    public final void LJII(C647860PMn callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a.LJII(callback);
    }

    @Override // X.InterfaceC647870PMo
    public final void LIZ(String str, boolean z) {
        this.a.LIZ(str, z);
    }

    @Override // X.InterfaceC647870PMo
    public final void LIZJ(float f, float f2, float f3) {
        this.a.LIZJ(f, f2, f3);
    }

    @Override // X.InterfaceC647870PMo
    public final void LIZIZ(String str, float f, float f2, float f3, boolean z) {
        this.a.LIZIZ(str, f, f2, f3, z);
    }
}
