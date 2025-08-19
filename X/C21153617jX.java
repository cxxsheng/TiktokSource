package X;

import com.bytedance.android.live.recharge.panel.dynamic.DynamicRechargePanelScope;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21153617jX implements Disposable {
    public final CompositeDisposable a;
    public final InterfaceC21151917jG b;
    public final C17MJ c;
    public final DynamicRechargePanelScope d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public C21153617jX(CompositeDisposable cd, C21155217jn entranceParams, C21151717jE rechargeListener, C17MJ dialog, DynamicRechargePanelScope panelScope) {
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        Intrinsics.checkNotNullParameter(rechargeListener, "rechargeListener");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(panelScope, "panelScope");
        this.a = cd;
        this.b = rechargeListener;
        this.c = dialog;
        this.d = panelScope;
    }
}
