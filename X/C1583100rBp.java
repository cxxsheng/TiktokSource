package X;

import android.widget.TextView;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583100rBp extends Observable<CharSequence> {
    public final TextView a;
    public final C1333040kgV b;
    public Observer<? super CharSequence> c;

    public C1583100rBp(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.a = textView;
        C1333040kgV c1333040kgV = new C1333040kgV(textView);
        this.b = c1333040kgV;
        textView.addTextChangedListener(c1333040kgV);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super CharSequence> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c = observer;
        C1333040kgV c1333040kgV = this.b;
        c1333040kgV.c = observer;
        observer.onSubscribe(c1333040kgV);
        MainThreadPostUtils.LJ(new RunnableC1583090rBo(this));
    }
}
