package X;

import android.content.Context;
import android.widget.ImageView;
import com.bytedance.android.livesdk.revenue.sti.IRevIconModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17S1, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17S1<S> implements IRevIconModel<S>, C17S3<S> {
    public final S a;
    public final int b;
    public final C17S2<S> c;
    public final int d;
    public final int e;

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void LIZIZ() {
    }

    @Override // X.C17S3
    public final C1627830sLy LIZJ(int i) {
        return this.c.LIZJ(i);
    }

    @Override // X.C17S3
    public final Observable<Long> LIZLLL() {
        return this.c.LIZLLL();
    }

    @Override // X.C17S3
    public final void LJFF() {
        this.c.LJFF();
    }

    @Override // X.C17S3
    public final void LJII(S state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c.LJII(state);
    }

    @Override // X.C17S3
    public final <T extends InterfaceC21071517Re> T LJIIIZ(Class<T> templateClass) {
        Intrinsics.checkNotNullParameter(templateClass, "templateClass");
        return (T) this.c.LJIIIZ(templateClass);
    }

    @Override // X.C17S3
    public final void LJIIJ(long j, Long l, Object obj, Function1 function1) {
        this.c.LJIIJ(j, l, obj, function1);
    }

    @Override // X.C17S3
    public final boolean LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.c.LJIIJJI(disposable);
    }

    @Override // X.C17S3
    @Deprecated(message = "计划删除，请勿新增使用")
    public final ImageView LJIILIIL(float f, float f2, int i) {
        return this.c.LJIILIIL(f, f2, i);
    }

    @Override // X.C17S3
    public final int LJIILL(int i, long j) {
        return this.c.LJIILL(i, j);
    }

    @Override // X.C17S3
    public final Long LJIILLIIL() {
        return this.c.LJIILLIIL();
    }

    @Override // X.C17S3
    public final long LJIIZILJ(int i) {
        return this.c.LJIIZILJ(i);
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void LJIJ(int i) {
    }

    @Override // X.C17S3
    public final boolean LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.c.LJIJI(disposable);
    }

    @Override // X.C17S3
    public final void LJIL() {
        this.c.LJIL();
    }

    @Override // X.C17S3
    public final void LJJI(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.c.LJJI(txt);
    }

    public abstract void LJJII();

    @Override // X.C17S3
    public final Context getContext() {
        return this.c.getContext();
    }

    @Override // X.C17S3
    public final S getCurrentState() {
        return this.c.getCurrentState();
    }

    @Override // X.C17S3
    public final InterfaceC21071517Re getCurrentView() {
        return this.c.getCurrentView();
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void onAppear() {
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void onDestroy() {
    }

    @Override // X.C17S3
    public final void showNormalState() {
        this.c.showNormalState();
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final S LIZ() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final int LJIILJJIL() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final int getIconHeight() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final int getIconWidth() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public final void LJJ(C1627780sLt service) {
        Intrinsics.checkNotNullParameter(service, "service");
        C17S2<S> c17s2 = this.c;
        c17s2.getClass();
        c17s2.a = service;
        LJJII();
    }

    @Override // com.bytedance.android.livesdk.revenue.sti.IRevIconModel
    public void onEntryEvent(C1627830sLy c1627830sLy, IRevIconModel.EntryEvent entryEvent) {
        C1627840sLz.onEntryEvent(this, c1627830sLy, entryEvent);
    }

    public C17S1(S initialState, int i) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        C17S2<S> c17s2 = new C17S2<>();
        this.a = initialState;
        this.b = i;
        this.c = c17s2;
        int iLIZ = (int) C1641050shI.LIZ(36.0f);
        this.d = iLIZ;
        this.e = iLIZ;
    }
}
