package X;

import android.view.MotionEvent;
import android.view.View;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fj8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class ViewOnTouchListenerC2318951Fj8 implements View.OnTouchListener {
    public final long a;
    public final long b;
    public final PublishSubject<MotionEvent> c;
    public final PublishSubject<MotionEvent> d;
    public final PublishSubject<MotionEvent> e;
    public final PublishSubject<MotionEvent> f;
    public boolean g;

    public ViewOnTouchListenerC2318951Fj8(long j, long j2) {
        this.a = j;
        this.b = j2;
        PublishSubject<MotionEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        PublishSubject<MotionEvent> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.d = publishSubjectCreate2;
        PublishSubject<MotionEvent> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.e = publishSubjectCreate3;
        PublishSubject<MotionEvent> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.f = publishSubjectCreate4;
        this.g = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action != 7) {
                if (action != 2) {
                    if (action != 3) {
                        this.e.onNext(event);
                    } else {
                        this.f.onNext(event);
                    }
                } else {
                    this.d.onNext(event);
                }
            } else {
                this.e.onNext(event);
            }
        } else {
            this.c.onNext(MotionEvent.obtain(event));
        }
        if (view != null) {
            view.setPressed(this.g);
        }
        return this.g;
    }
}
