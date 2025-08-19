package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Me3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C577440Me3<PROXY extends SplitDataEx<? extends BaseContent>, T extends SplitDataEx<? extends BaseContent>> extends BasicViewHolder<PROXY> {
    public final Function1<PROXY, T> M4;
    public final BasicViewHolder<T> N4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1702130uHo T2(C1707170uPw c1707170uPw) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        this.N4.B3();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public void onAttachedToWindow() {
        this.N4.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public void onDetachedFromWindow() {
        this.N4.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void Y3(RecyclerView.LayoutParams layoutParams) {
        this.Q = layoutParams;
        this.N4.Y3(layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C577440Me3(View itemView, Function0<? extends BasicViewHolder<T>> delegateProvider, Function1<? super PROXY, ? extends T> mapper) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(delegateProvider, "delegateProvider");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.M4 = mapper;
        BasicViewHolder<T> basicViewHolderInvoke = delegateProvider.invoke();
        basicViewHolderInvoke.B4 = this;
        this.N4 = basicViewHolderInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public void r2(PROXY item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Message message = item.LIZ;
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.v1 = message;
        this.C1 = (BaseContent) item.LIZIZ;
        this.N4.r2(this.M4.invoke(item), i, payloads);
    }
}
