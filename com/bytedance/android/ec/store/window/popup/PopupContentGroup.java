package com.bytedance.android.ec.store.window.popup;

import X.AbstractC616210NzU;
import X.C0BGA;
import X.C0BGB;
import X.C616270Nza;
import X.C616320Nzf;
import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.store.window.popup.entity.PopupActionType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PopupContentGroup extends AbstractC616210NzU<C616270Nza, C616320Nzf, ViewGroup> {
    public final List<AbstractC616210NzU<?, ?, ?>> c;
    public final CompositeDisposable d;

    @Override // X.AbstractC616210NzU, io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // X.AbstractC616210NzU, io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC616210NzU
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        linearLayout.setPadding(0, eCDensityUtil.getDp(Integer.valueOf(((C616270Nza) this.b.LJ).LIZ)), 0, eCDensityUtil.getDp(Integer.valueOf(((C616270Nza) this.b.LJ).LIZ)));
        return linearLayout;
    }

    @Override // X.AbstractC616210NzU
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final ViewGroup LIZIZ(Context context, Runnable closeDelegate) {
        Object next;
        C0BGB c0bgb;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeDelegate, "closeDelegate");
        ViewGroup viewGroup = (ViewGroup) super.LIZIZ(context, closeDelegate);
        Iterator<T> it = this.c.iterator();
        while (it.hasNext()) {
            AbstractC616210NzU abstractC616210NzU = (AbstractC616210NzU) it.next();
            View viewLIZIZ = abstractC616210NzU.LIZIZ(context, closeDelegate);
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            viewGroup.addView(viewLIZIZ, eCDensityUtil.getDp(Integer.valueOf(abstractC616210NzU.b.LIZ)), eCDensityUtil.getDp(Integer.valueOf(abstractC616210NzU.b.LIZIZ)));
        }
        Iterator<T> it2 = this.a.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (((C0BGA) next).LIZ != PopupActionType.DELAYED_CLOSE_SELF);
        if ((next instanceof C0BGB) && (c0bgb = (C0BGB) next) != null) {
            Observable<Long> observableTimer = Observable.timer(c0bgb.LIZIZ, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            this.d.add(SchedulerUtilKt.io2main(observableTimer).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(closeDelegate, 15), 10), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(19), 10)));
        }
        return viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PopupContentGroup(List<? extends C0BGA> actions, C616320Nzf uiConfig, List<? extends AbstractC616210NzU<?, ?, ?>> elements) {
        super(actions, uiConfig);
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.c = elements;
        this.d = new CompositeDisposable();
    }
}
