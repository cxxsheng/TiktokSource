package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.chunkstreamprediction.InterruptibleDrawingViewHelper;
import com.bytedance.ies.abmock.ABManager;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289001Ebv extends AppearEventCourier {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Function0<String> LIZ;

    @Override // com.lynx.tasm.behavior.ui.list.AppearEventCourier, com.lynx.tasm.behavior.ui.list.AppearEventCourierInterface
    public final void onListNodeAttached(final ListViewHolder holder) {
        String strInvoke;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Runnable defaultMobRunnable = new Runnable() { // from class: X.1Ebx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.lynx.tasm.behavior.ui.list.AppearEventCourier*/.onListNodeAttached(holder);
            }
        };
        if (ABManager.getInstance().getIntValue(true, "search_list_fix_appear_courier_patch_v2", 31744, 1) == 1) {
            Function0<String> function0 = this.LIZ;
            if (function0 == null || (strInvoke = function0.invoke()) == null) {
                strInvoke = "";
            }
            defaultMobRunnable = new InterruptibleDrawingViewHelper.DefaultMobRunnable(strInvoke, defaultMobRunnable);
        }
        InterruptibleDrawingViewHelper.LIZIZ(holder.itemView, defaultMobRunnable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2289001Ebv(EventEmitter eventEmitter, RecyclerView recyclerView, Function0<String> function0) {
        super(eventEmitter, recyclerView);
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.LIZ = function0;
    }
}
