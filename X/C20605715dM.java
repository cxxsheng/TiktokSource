package X;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15dM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20605715dM extends RecyclerView.ViewHolder {
    public final boolean a;
    public LinearLayout b;
    public SmartImageView c;
    public DuxTextView d;
    public DuxTextView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20605715dM(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
    }
}
