package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTA, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTA extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final C0QT7 a;
    public StatTagItem b;
    public StatTagItem c;
    public final TextView d;

    public final boolean h2() {
        StatTagItem statTagItem = this.b;
        if (statTagItem != null && this.c != null) {
            Long lValueOf = null;
            Long lValueOf2 = Long.valueOf(statTagItem.getId());
            StatTagItem statTagItem2 = this.c;
            if (statTagItem2 != null) {
                lValueOf = Long.valueOf(statTagItem2.getId());
            }
            if (Intrinsics.areEqual(lValueOf2, lValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QTA(View itemView, C0QT7 onStatClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onStatClickListener, "onStatClickListener");
        this.a = onStatClickListener;
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yzq);
    }
}
