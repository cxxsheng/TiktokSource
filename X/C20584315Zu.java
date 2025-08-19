package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20584315Zu extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final LifecycleOwner a;
    public final C350590Di2 b;
    public final ViewGroup c;
    public final ECStatusView d;

    public final void h2(PagingLoadingStatus pagingLoadingStatus) {
        int i;
        if (pagingLoadingStatus == null) {
            i = -1;
        } else {
            i = C20584515Zw.LIZ[pagingLoadingStatus.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        this.d.reset();
                        this.c.setVisibility(8);
                        return;
                    } else {
                        this.d.reset();
                        this.c.setVisibility(0);
                        return;
                    }
                }
                this.d.reset();
                this.c.setVisibility(8);
                return;
            }
            this.d.reset();
            this.c.setVisibility(8);
            UIUtils.displayToast(this.itemView.getContext(), R.string.__res_0x7f11827d);
            return;
        }
        this.d.showLoading();
        this.c.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20584315Zu(View itemView, LifecycleOwner lifecycleOwner, C350590Di2 viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = lifecycleOwner;
        this.b = viewModel;
        setIsRecyclable(false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pwk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ECStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
