package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21160117ka implements HybridDialog.IDialogActionListener {
    public final WeakReference<C21157217k7> LIZ;
    public final CompositeDisposable LIZIZ;
    public volatile boolean LIZJ;

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final /* synthetic */ void onScroll(int i) {
        HybridDialog.IDialogActionListener.CC.$default$onScroll(this, i);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final void onShow() {
        C21157217k7 c21157217k7;
        PublishSubject<Boolean> publishSubject;
        if (!C21147817ib.LIZJ && (c21157217k7 = this.LIZ.get()) != null && (publishSubject = c21157217k7.g) != null) {
            publishSubject.onNext(Boolean.TRUE);
        }
        C21223317um.LIZLLL("Recharge/CustomRechargePanelUtils", "panel onShow");
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
    public final void onDismiss() {
        PublishSubject<Unit> publishSubject;
        C21157217k7 c21157217k7;
        PublishSubject<Boolean> publishSubject2;
        C21223317um.LIZLLL("Recharge/CustomRechargePanelUtils", "panel onDismiss");
        if (!this.LIZJ) {
            C21223317um.LIZLLL("Recharge/CustomRechargePanelUtils", "back to recharge panel");
            if (!C21147817ib.LIZJ && (c21157217k7 = this.LIZ.get()) != null && (publishSubject2 = c21157217k7.g) != null) {
                publishSubject2.onNext(Boolean.FALSE);
            }
        }
        C21157217k7 c21157217k72 = this.LIZ.get();
        if (c21157217k72 != null && (publishSubject = c21157217k72.h) != null) {
            publishSubject.onNext(Unit.INSTANCE);
        }
        this.LIZIZ.dispose();
    }

    public C21160117ka(WeakReference<C21157217k7> dialogContext) {
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.LIZ = dialogContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZIZ = compositeDisposable;
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        RxUtilKt.LIZIZ(((C21169317m4) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(C21169317m4.class))).g.take(1L).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 203), 425)), compositeDisposable);
    }
}
