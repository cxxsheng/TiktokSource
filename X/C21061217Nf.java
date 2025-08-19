package X;

import android.view.ViewGroup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061217Nf implements C07VH {
    public final DataCenter a;
    public final CompositeDisposable b;
    public ViewGroup c;
    public final C21061117Ne d;
    public final C21060317Mw e;
    public final PublishSubject<InterfaceC21060117Mu> f;
    public final PublishSubject g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
        this.c = null;
    }

    public C21061217Nf(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = new CompositeDisposable();
        C21061117Ne c21061117Ne = new C21061117Ne();
        this.d = c21061117Ne;
        this.e = new C21060317Mw(c21061117Ne);
        PublishSubject<InterfaceC21060117Mu> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f = publishSubjectCreate;
        this.g = publishSubjectCreate;
    }

    public final void LIZ(InterfaceC21060117Mu interfaceC21060117Mu) {
        if (Intrinsics.areEqual(interfaceC21060117Mu, this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("petContainerRegion: ");
            sb.append(C21060217Mv.LIZ(interfaceC21060117Mu));
            C21223317um.LIZ("LivePet/LayoutManager", StringBuilderCache.release(sb));
        } else if (Intrinsics.areEqual(interfaceC21060117Mu, this.e)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("interactAreaRegion: ");
            sb2.append(C21060217Mv.LIZ(this.e));
            C21223317um.LIZ("LivePet/LayoutManager", StringBuilderCache.release(sb2));
        }
        this.f.onNext(interfaceC21060117Mu);
    }
}
