package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QT9, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QT9 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final C0QT7 a;
    public StatTagItem b;
    public StatTagItem c;
    public final TextView d;

    public final boolean h2() {
        Long lValueOf;
        Boolean boolValueOf;
        StatTagItem statTagItem = this.b;
        if (statTagItem != null && this.c != null) {
            Boolean boolValueOf2 = null;
            Long lValueOf2 = Long.valueOf(statTagItem.getId());
            StatTagItem statTagItem2 = this.c;
            if (statTagItem2 != null) {
                lValueOf = Long.valueOf(statTagItem2.getId());
            } else {
                lValueOf = null;
            }
            if (Intrinsics.areEqual(lValueOf2, lValueOf)) {
                StatTagItem statTagItem3 = this.b;
                if (statTagItem3 != null) {
                    boolValueOf = Boolean.valueOf(statTagItem3.isStat());
                } else {
                    boolValueOf = null;
                }
                StatTagItem statTagItem4 = this.c;
                if (statTagItem4 != null) {
                    boolValueOf2 = Boolean.valueOf(statTagItem4.isStat());
                }
                if (Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QT9(View itemView, C0QT7 onTagClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onTagClickListener, "onTagClickListener");
        this.a = onTagClickListener;
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zzp);
    }
}
