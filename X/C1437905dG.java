package X;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1437905dG extends OrientationEventListener implements ByteXGenericLifecycleObserver {
    public final PublishSubject<Integer> a;
    public int b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            registerListener();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            unregisterListener();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void registerListener() {
        enable();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void unregisterListener() {
        disable();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1437905dG(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.a = publishSubjectCreate;
        this.b = -1;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        if (i == -1) {
            return;
        }
        int i2 = this.b;
        int i3 = 30;
        int i4 = 60;
        if (i2 != 270) {
            if (i2 == 0) {
                i4 = 30;
                i3 = 60;
            } else {
                i3 = 45;
                i4 = 45;
            }
        }
        if (i > 45 && i <= 360 - i3) {
            if (i > 225) {
                if (i < i4 + 270) {
                    i = 270;
                } else if (i == 270) {
                }
            }
            this.b = i;
        }
        i = 0;
        if (i2 == -1 || i == i2) {
            this.a.onNext(Integer.valueOf(i));
        }
        this.b = i;
    }
}
