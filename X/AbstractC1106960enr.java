package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0enr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1106960enr<CONFIG> extends AbstractC1106950enq implements Observer<CONFIG> {
    public abstract C0UKK LJFF();

    @Override // X.AbstractC1106950enq, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1106950enq
    public void onDestroy() {
        C0UKK c0ukkLJFF = LJFF();
        if (c0ukkLJFF != null) {
            c0ukkLJFF.LIZLLL(this);
        }
        super.onDestroy();
    }

    @Override // X.AbstractC1106950enq, X.InterfaceC1106920enn
    public final void onReady() {
        TransmitHandler transmitHandler;
        super.onReady();
        C0UKK c0ukkLJFF = LJFF();
        if (c0ukkLJFF != null && c0ukkLJFF.getValue() != null && (transmitHandler = this.c) != null) {
            transmitHandler.post(new Runnable(this) { // from class: X.0ent
                public CallbackRunnable _d_p;
                public final /* synthetic */ AbstractC1106960enr<CONFIG> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C1107600eot value;
                    AbstractC1106960enr<CONFIG> abstractC1106960enr = this.a;
                    C0UKK c0ukkLJFF2 = abstractC1106960enr.LJFF();
                    if (c0ukkLJFF2 != null) {
                        value = c0ukkLJFF2.getValue();
                    } else {
                        value = null;
                    }
                    abstractC1106960enr.onChanged(value);
                }
            });
        }
        TransmitHandler transmitHandler2 = this.c;
        if (transmitHandler2 != null) {
            transmitHandler2.post(new Runnable(this) { // from class: X.0ens
                public CallbackRunnable _d_p;
                public final /* synthetic */ AbstractC1106960enr<CONFIG> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C0UKK c0ukkLJFF2 = this.a.LJFF();
                    if (c0ukkLJFF2 != null) {
                        c0ukkLJFF2.LIZLLL(this.a);
                    }
                    C0UKK c0ukkLJFF3 = this.a.LJFF();
                    if (c0ukkLJFF3 != null) {
                        AbstractC1106950enq abstractC1106950enq = this.a;
                        c0ukkLJFF3.LJIIL(abstractC1106950enq.a, abstractC1106950enq);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1106960enr(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
    }
}
