package X;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343940DTp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final FeedCardProductGlobalRecycler recycler, final Context context) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        do {
            if (recycler.LIZ().LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recycler.LIZ().LIZ(new TextView(context));
                        recycler.LIZ().LIZ(new TextView(context));
                        recycler.LIZ().LIZ(new TextView(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_text");
                    }
                });
            }
            if (((C0BPI) recycler.LIZJ.getValue()).LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C0BPH) recycler.LIZJ.getValue()).LIZ(new C0DJY(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_waist");
                    }
                });
            }
            if (((C0BPI) recycler.LIZLLL.getValue()).LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C0BPH) recycler.LIZLLL.getValue()).LIZ(new C2165108Tm(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_label_price");
                    }
                });
            }
            if (((C0BPI) recycler.LJ.getValue()).LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C0BPH) recycler.LJ.getValue()).LIZ(new C341240DJf(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_common_price");
                    }
                });
            }
            if (recycler.LIZIZ().LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        recycler.LIZIZ().LIZ(new C1068903zw(context));
                        recycler.LIZIZ().LIZ(new C1068903zw(context));
                        recycler.LIZIZ().LIZ(new C1068903zw(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_coupon_text");
                    }
                });
            }
            i++;
        } while (i < 7);
    }
}
