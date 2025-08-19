package X;

import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.broadcast.widget.PreviewFocusWidget;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Osy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637650Osy implements InterfaceC639470Ovu {
    public final /* synthetic */ PreviewFocusWidget LIZ;

    @Override // X.InterfaceC639470Ovu
    public final C637690Ot2 getCameraECInfo() {
        InterfaceC639670OwE interfaceC639670OwEZh = this.LIZ.zh();
        if (interfaceC639670OwEZh != null) {
            return interfaceC639670OwEZh.getCameraECInfo();
        }
        return null;
    }

    public C637650Osy(PreviewFocusWidget previewFocusWidget) {
        this.LIZ = previewFocusWidget;
    }

    @Override // X.InterfaceC639470Ovu
    public final void x2(int i) {
        Disposable disposable;
        InterfaceC639670OwE interfaceC639670OwEZh = this.LIZ.zh();
        if (interfaceC639670OwEZh != null) {
            interfaceC639670OwEZh.x2(i);
        }
        PreviewFocusWidget previewFocusWidget = this.LIZ;
        Disposable disposable2 = previewFocusWidget.u;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = previewFocusWidget.u) != null) {
            disposable.dispose();
        }
        Long value = C637640Osx.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        previewFocusWidget.u = Observable.timer(value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS119S0101000_15(previewFocusWidget, i, 4), 30));
    }
}
