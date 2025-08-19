package X;

import android.content.Context;
import android.widget.ImageView;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.framework.IconServiceImpl;
import com.bytedance.android.livesdk.revenue.service.sti.IconTemplateProvider;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1627780sLt<S> implements C17S3<S> {
    public final InterfaceC1627770sLs<S> a;
    public final IconTemplateProvider b;

    @Override // X.C17S3
    public final Observable<Long> LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.C17S3
    public final void LJFF() {
        this.a.LJFF();
    }

    @Override // X.C17S3
    public final Long LJIILLIIL() {
        return this.a.LJIILLIIL();
    }

    @Override // X.C17S3
    public final void LJIL() {
        this.a.LJIL();
    }

    @Override // X.C17S3
    public final Context getContext() {
        return this.a.getContext();
    }

    @Override // X.C17S3
    public final S getCurrentState() {
        return this.a.getCurrentState();
    }

    @Override // X.C17S3
    public final void showNormalState() {
        this.a.showNormalState();
    }

    @Override // X.C17S3
    public final InterfaceC21071517Re getCurrentView() {
        InterfaceC1627490sLQ currentView = this.a.getCurrentView();
        if (currentView != null) {
            return this.b.LIZ(currentView);
        }
        return null;
    }

    @Override // X.C17S3
    public final long LJIIZILJ(int i) {
        return this.a.LJIIZILJ(i);
    }

    @Override // X.C17S3
    public final void LJII(S state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.a.LJII(state);
    }

    @Override // X.C17S3
    public final boolean LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.a.LJIIJJI(disposable);
    }

    @Override // X.C17S3
    public final boolean LJIJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return this.a.LJIJI(disposable);
    }

    @Override // X.C17S3
    public final void LJJI(String txt) {
        Intrinsics.checkNotNullParameter(txt, "txt");
        this.a.LJIJJLI(txt);
    }

    public C1627780sLt(IconServiceImpl original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.a = original;
        this.b = new IconTemplateProvider();
    }

    @Override // X.C17S3
    public final C1627830sLy LIZJ(int i) {
        C1627450sLM c1627450sLMLIZJ = this.a.LIZJ(i);
        Intrinsics.checkNotNullParameter(c1627450sLMLIZJ, "<this>");
        return new C1627830sLy(c1627450sLMLIZJ.LIZ, c1627450sLMLIZJ.LIZIZ, c1627450sLMLIZJ.LIZJ);
    }

    @Override // X.C17S3
    public final <T extends InterfaceC21071517Re> T LJIIIZ(Class<T> templateClass) {
        Intrinsics.checkNotNullParameter(templateClass, "templateClass");
        this.b.getClass();
        Iterator it = ((ArrayList) IconTemplateProvider.LIZIZ).iterator();
        while (it.hasNext()) {
            C1627920sM7 c1627920sM7 = (C1627920sM7) it.next();
            if (Intrinsics.areEqual(c1627920sM7.LIZIZ, templateClass)) {
                InterfaceC1627490sLQ interfaceC1627490sLQLJIIIZ = this.a.LJIIIZ(c1627920sM7.LIZ);
                Intrinsics.checkNotNullExpressionValue(interfaceC1627490sLQLJIIIZ, "createIconTemplate(...)");
                T t2 = (T) this.b.LIZ(interfaceC1627490sLQLJIIIZ);
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.android.livesdk.revenue.service.sti.RevIconServiceImpl.createIconTemplate");
                return t2;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // X.C17S3
    public final int LJIILL(int i, long j) {
        return this.a.LJIILL(i, j);
    }

    @Override // X.C17S3
    @Deprecated(message = "反正就是Deprecated的")
    public final ImageView LJIILIIL(float f, float f2, int i) {
        return this.a.LJIILIIL(f, f2, i);
    }

    @Override // X.C17S3
    public final void LJIIJ(long j, Long l, Object obj, Function1 function1) {
        this.a.LJIIJ(j, l, obj, function1);
    }
}
