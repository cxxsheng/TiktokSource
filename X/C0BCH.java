package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCH extends RecyclerView.ViewHolder {
    public static final Integer[] d = {Integer.valueOf(R.id.yer), Integer.valueOf(R.id.yes), Integer.valueOf(R.id.yev), Integer.valueOf(R.id.yew), Integer.valueOf(R.id.yex), Integer.valueOf(R.id.yey), Integer.valueOf(R.id.yez), Integer.valueOf(R.id.ye0), Integer.valueOf(R.id.ye1), Integer.valueOf(R.id.ye2), Integer.valueOf(R.id.yet), Integer.valueOf(R.id.yeu)};
    public final C0BCF a;
    public int b;
    public C1739470vG2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BCH(View itemView, C0BCF itemClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = itemClickListener;
    }
}
