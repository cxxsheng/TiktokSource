package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443160HJf implements ByteXGenericLifecycleObserver {
    public static C443160HJf c;
    public static final C443150HJe d = new Object() { // from class: X.0HJe
    };
    public boolean a = true;
    public final PublishSubject<Boolean> b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onAppForeground();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onAppBackground();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onAppBackground() {
        this.a = true;
        this.b.onNext(Boolean.TRUE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onAppForeground() {
        this.a = false;
        this.b.onNext(Boolean.FALSE);
    }

    public C443160HJf() {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(publishSubjectCreate, "PublishSubject.create<Boolean>()");
        this.b = publishSubjectCreate;
    }
}
