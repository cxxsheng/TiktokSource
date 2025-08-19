package X;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.AccountInfoItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WWS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWS implements SwipeRefreshLayout.OnRefreshListener {
    public final /* synthetic */ C832120Wdr LIZ;
    public final /* synthetic */ SwipeRefreshLayout LIZIZ;

    public C0WWS(C832120Wdr c832120Wdr, SwipeRefreshLayout swipeRefreshLayout) {
        this.LIZ = c832120Wdr;
        this.LIZIZ = swipeRefreshLayout;
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        C0WWH.LIZ(null, 1, new C0WWK() { // from class: X.0WWR
            @Override // X.C0WWK
            public final void onError() {
                SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                swipeRefreshLayout.setRefreshing(false);
            }

            @Override // X.C0WWK
            public final void LIZ(AccountInfo accountInfo) {
                List<AccountInfoItem> data;
                C832120Wdr c832120Wdr = this.LIZ.LIZ;
                if (accountInfo != null) {
                    data = accountInfo.getData();
                } else {
                    data = null;
                }
                c832120Wdr.b = data;
                SwipeRefreshLayout swipeRefreshLayout = this.LIZ.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(swipeRefreshLayout, "swipeRefreshLayout");
                swipeRefreshLayout.setRefreshing(false);
                this.LIZ.LIZ.notifyDataSetChanged();
            }
        });
    }
}
