package Y;

import X.C1362830lSY;
import X.C1434910nKo;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ASListenerS9S0200000_29 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS9S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrollStateChanged$0(ASListenerS9S0200000_29 aSListenerS9S0200000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((Function0) aSListenerS9S0200000_29.l0).invoke();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS9S0200000_29 aSListenerS9S0200000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((Function0) aSListenerS9S0200000_29.l0).invoke();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS9S0200000_29 aSListenerS9S0200000_29, RecyclerView recyclerView, int i) {
        View childAt;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((C1362830lSY) aSListenerS9S0200000_29.l0).itemView, R.id.jxw).setVisibility(0);
                return;
            }
            return;
        }
        C1434910nKo c1434910nKo = (C1434910nKo) aSListenerS9S0200000_29.l1;
        C1362830lSY c1362830lSY = (C1362830lSY) aSListenerS9S0200000_29.l0;
        c1434910nKo.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || layoutManager == null || (childAt = layoutManager.getChildAt(0)) == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1362830lSY.itemView, R.id.jxw);
        if (childAt.getLeft() >= 0) {
            i2 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
    }

    public static final void onScrolled$0(ASListenerS9S0200000_29 aSListenerS9S0200000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i == 0 && i2 == 0) {
            ((Function0) aSListenerS9S0200000_29.l1).invoke();
        }
    }

    public static final void onScrolled$1(ASListenerS9S0200000_29 aSListenerS9S0200000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i == 0 && i2 == 0) {
            ((Function0) aSListenerS9S0200000_29.l1).invoke();
        }
    }
}
