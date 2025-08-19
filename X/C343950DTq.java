package X;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.android.shopping.inflow.common.recycler.FeedCardProductGlobalRecycler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DTq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C343950DTq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final FeedCardProductGlobalRecycler recycler, final Context context) {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        do {
            if (recycler.LIZ().LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTu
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
            if (((C0BPI) recycler.LJFF.getValue()).LIZJ()) {
                C1I13.LIZ(new AbstractRunnableC344010DTw() { // from class: X.0DTv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((C0BPH) recycler.LJFF.getValue()).LIZ(new C1053203xP(context));
                        ((C0BPH) recycler.LJFF.getValue()).LIZ(new C1053203xP(context));
                        ((C0BPH) recycler.LJFF.getValue()).LIZ(new C1053203xP(context));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("create_recreson");
                    }
                });
            }
            i++;
        } while (i < 7);
    }
}
