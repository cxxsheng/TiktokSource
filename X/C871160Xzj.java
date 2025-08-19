package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.view.SearchRoundImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C871160Xzj extends RecyclerView.ViewHolder {
    public final Function2<Integer, View, Unit> a;
    public final SearchRoundImageView b;

    public void h2(SearchRoundImageView searchImageView) {
        Intrinsics.checkNotNullParameter(searchImageView, "searchImageView");
        searchImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C871160Xzj(View itemView, Function2<? super Integer, ? super View, Unit> function2) {
        SearchRoundImageView searchRoundImageView;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = function2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yjf);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof SearchRoundImageView) {
            searchRoundImageView = (SearchRoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            searchRoundImageView = null;
        }
        this.b = searchRoundImageView;
    }
}
