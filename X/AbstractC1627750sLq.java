package X;

import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdkapi.sti.framework.IIconModel;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1627750sLq<STATE> implements IIconModel<STATE>, InterfaceC1627770sLs<STATE> {
    public final STATE a;
    public final int b;
    public final C1627760sLr<STATE> c;
    public final int d;
    public final int e;

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void LIZIZ() {
    }

    @Override // X.InterfaceC1627770sLs
    public final C1627450sLM LIZJ(int i) {
        return this.c.LIZJ(i);
    }

    @Override // X.InterfaceC1627770sLs
    public final Observable<Long> LIZLLL() {
        return this.c.LIZLLL();
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJ() {
        this.c.LJ();
    }

    @Override // X.InterfaceC1627790sLu
    public final void LJFF() {
        this.c.LJFF();
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJI() {
        return this.c.LJI();
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJII(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.c.LJII(state);
    }

    @Override // X.InterfaceC1627770sLs
    public final <T extends InterfaceC1627490sLQ> T LJIIIZ(Class<T> templateClass) {
        Intrinsics.checkNotNullParameter(templateClass, "templateClass");
        return (T) this.c.LJIIIZ(templateClass);
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIIJ(long j, Long l, Object obj, Function1 function1) {
        this.c.LJIIJ(j, l, obj, function1);
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.c.LJIIJJI(disposable);
    }

    @Override // X.InterfaceC1627770sLs
    @Deprecated(message = "计划删除，请勿新增使用")
    public final ImageView LJIILIIL(float f, float f2, int i) {
        return this.c.LJIILIIL(f, f2, i);
    }

    @Override // X.InterfaceC1627790sLu
    public final int LJIILL(int i, long j) {
        return this.c.LJIILL(i, j);
    }

    @Override // X.InterfaceC1627770sLs
    public final Long LJIILLIIL() {
        return this.c.LJIILLIIL();
    }

    @Override // X.InterfaceC1627790sLu
    public final long LJIIZILJ(int i) {
        return this.c.LJIIZILJ(i);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void LJIJ(int i) {
    }

    @Override // X.InterfaceC1627770sLs
    public final boolean LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.c.LJIJI(disposable);
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIJJLI(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.c.LJIJJLI(txt);
    }

    @Override // X.InterfaceC1627770sLs
    public final void LJIL() {
        this.c.LJIL();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public boolean LJJ() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public long LJJIFFI() {
        return 0L;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public String LJJIII() {
        return "";
    }

    public abstract void LJJIIJ();

    @Override // X.InterfaceC1627770sLs
    public Context getContext() {
        return this.c.getContext();
    }

    @Override // X.InterfaceC1627770sLs
    public final STATE getCurrentState() {
        return this.c.getCurrentState();
    }

    @Override // X.InterfaceC1627770sLs
    public final InterfaceC1627490sLQ getCurrentView() {
        return this.c.getCurrentView();
    }

    public ViewModel getDataContext() {
        return this.c.getDataContext();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onAppear() {
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onDestroy() {
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public void onEntryEvent(C1627450sLM entryView, IIconModel.EntryEvent event) {
        Intrinsics.checkNotNullParameter(entryView, "entryView");
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC1627420sLJ
    public void onPause() {
    }

    @Override // X.InterfaceC1627420sLJ
    public void onResume() {
    }

    @Override // X.InterfaceC1627770sLs
    public final void performClick() {
        this.c.performClick();
    }

    @Override // X.InterfaceC1627790sLu
    public final void showNormalState() {
        this.c.showNormalState();
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public STATE LIZ() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int LJIILJJIL() {
        return this.b;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconHeight() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public int getIconWidth() {
        return this.d;
    }

    public final void LJJIIJZLJL() {
        Disposable disposable;
        InterfaceC1627770sLs<STATE> interfaceC1627770sLs = this.c.a;
        if ((interfaceC1627770sLs instanceof Disposable) && (disposable = (Disposable) interfaceC1627770sLs) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJIIL(IconServiceImpl service) {
        Intrinsics.checkNotNullParameter(service, "service");
        C1627760sLr<STATE> c1627760sLr = this.c;
        c1627760sLr.getClass();
        c1627760sLr.a = service;
        LJJIIJ();
    }

    public AbstractC1627750sLq(STATE initialState, int i) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        C1627760sLr<STATE> c1627760sLr = new C1627760sLr<>();
        this.a = initialState;
        this.b = i;
        this.c = c1627760sLr;
        this.d = (int) UIUtils.dip2Px(C442650HHg.LIZ(), 36.0f);
        this.e = (int) UIUtils.dip2Px(C442650HHg.LIZ(), 36.0f);
    }
}
