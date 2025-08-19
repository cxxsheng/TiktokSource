package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.053e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13323053e extends RecyclerView.ViewHolder {
    public final Function2<SubscriptionCardUIModel, Integer, Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C13323053e(View itemView, Function2<? super SubscriptionCardUIModel, ? super Integer, Unit> clickCallBack) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        this.a = clickCallBack;
    }
}
