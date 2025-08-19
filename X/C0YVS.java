package X;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.0YVS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVS extends RecyclerView.OnScrollListener {
    public final int a;
    public final int b;

    public C0YVS() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.a = UIUtils.getStatusBarHeight(applicationContext) + ((int) UIUtils.dip2Px(applicationContext, 80.0f));
        this.b = UIUtils.getStatusBarHeight(applicationContext) + ((int) UIUtils.dip2Px(applicationContext, 141.0f));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        int childCount = recyclerView.getChildCount();
        if (childCount > 0) {
            int i3 = 0;
            do {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i3);
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                if (childViewHolder != null && childViewHolder.getItemViewType() == 0) {
                    ((AbstractC874350YBq) childViewHolder).v2((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() - this.a) / (this.b - r1));
                }
                i3++;
            } while (i3 < childCount);
        }
    }
}
