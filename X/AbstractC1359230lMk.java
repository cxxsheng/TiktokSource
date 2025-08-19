package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1359230lMk extends AbstractC1021200cZX implements InterfaceC21119517e2<CommonUiState> {
    public CommonUiState d;
    public Function0<Unit> e;

    public abstract void LLLLJI(RecyclerView.ViewHolder viewHolder, CommonUiState commonUiState);

    public abstract RecyclerView.ViewHolder LLLLL(ViewGroup viewGroup);

    @Override // X.InterfaceC21119517e2
    public final Enum getState() {
        return this.d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1359230lMk(AbstractC1359480lN9 delegate) {
        super(delegate, true);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.d = CommonUiState.NONE;
    }

    @Override // X.AbstractC1021200cZX
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return LLLLL(parent);
    }

    @Override // X.AbstractC1021200cZX
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLJI(holder, this.d);
        TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.0lMm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1359230lMk abstractC1359230lMk = this.a;
                Function0<Unit> function0 = abstractC1359230lMk.e;
                if (function0 != null && abstractC1359230lMk.d == CommonUiState.NONE) {
                    function0.invoke();
                }
            }
        });
    }

    @Override // X.InterfaceC21119517e2
    public final void setState(Enum r2) {
        CommonUiState state = (CommonUiState) r2;
        Intrinsics.checkNotNullParameter(state, "state");
        this.d = state;
        notifyItemChanged(getItemCount() - 1);
    }
}
