package X;

import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997650bxY extends QGroupPresenter2 implements InterfaceC997660bxZ {
    @Override // X.InterfaceC997660bxZ
    public final void onViewAttachedToWindow() {
        Iterator<QIPresenter> it = getPresenters().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QIPresenter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            QIPresenter qIPresenter = next;
            if (qIPresenter instanceof InterfaceC997660bxZ) {
                ((InterfaceC997660bxZ) qIPresenter).onViewAttachedToWindow();
            }
        }
    }

    @Override // X.InterfaceC997660bxZ
    public final void onViewDetachedFromWindow() {
        Iterator<QIPresenter> it = getPresenters().iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            QIPresenter next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            QIPresenter qIPresenter = next;
            if (qIPresenter instanceof InterfaceC997660bxZ) {
                ((InterfaceC997660bxZ) qIPresenter).onViewDetachedFromWindow();
            }
        }
    }
}
