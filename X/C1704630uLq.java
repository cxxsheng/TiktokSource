package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.voice.GeneralNewVoiceViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704630uLq extends AbstractC1704790uM6<C1706600uP1> implements InterfaceC1704800uM7 {
    @Override // X.InterfaceC1704800uM7
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1704800uM7
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1952;
    }

    @Override // X.AbstractC578430Mfe
    public final AbstractViewOnClickListenerC1702500uIP LIZIZ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewLIZLLL = LIZLLL(R.layout.__res_0x7f0d1952, parent);
        final RecyclerView recyclerView = (RecyclerView) parent;
        return new GeneralNewVoiceViewHolder<C0MUX>(viewLIZLLL, recyclerView) { // from class: X.0uP1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZLLL, recyclerView);
                Intrinsics.checkNotNullParameter(viewLIZLLL, "itemView");
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            }
        };
    }
}
