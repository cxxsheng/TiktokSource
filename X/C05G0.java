package X;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.Option;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05G0, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05G0 extends RecyclerView.ViewHolder {
    public final Function1<Option, Unit> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C05G0(TextView itemView, Function1<? super Option, Unit> clickCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = clickCallback;
    }
}
