package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352530DlA {
    public final View LIZ;
    public final View LIZIZ;
    public final RecyclerView LIZJ;
    public final BuyNowViewModel LIZLLL;
    public boolean LJ;
    public String LJFF;

    public C352530DlA(View titleContainer, View addressStickyContainer, RecyclerView bodyContainer, BuyNowViewModel buyNowViewModel) {
        Intrinsics.checkNotNullParameter(titleContainer, "titleContainer");
        Intrinsics.checkNotNullParameter(addressStickyContainer, "addressStickyContainer");
        Intrinsics.checkNotNullParameter(bodyContainer, "bodyContainer");
        Intrinsics.checkNotNullParameter(buyNowViewModel, "buyNowViewModel");
        this.LIZ = titleContainer;
        this.LIZIZ = addressStickyContainer;
        this.LIZJ = bodyContainer;
        this.LIZLLL = buyNowViewModel;
    }
}
