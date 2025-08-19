package Y;

import X.C1184230goU;
import X.InterfaceC1182950gmQ;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.search.common.filter.FilterSelectStatusViewModel;
import com.ss.android.ugc.aweme.search.filter.FilterViewHolder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ASListenerS2S0300000_26 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS2S0300000_26(Object obj, SelectStatusViewModel selectStatusViewModel, int[] iArr, Ref.ObjectRef<RecyclerView.ViewHolder> objectRef) {
        this.$t = objectRef;
        this.l0 = obj;
        this.l1 = selectStatusViewModel;
        this.l2 = iArr;
    }

    public static final void onScrolled$2(ASListenerS2S0300000_26 aSListenerS2S0300000_26, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (((Ref.IntRef) aSListenerS2S0300000_26.l0).element != i || ((Ref.IntRef) aSListenerS2S0300000_26.l1).element != i2) {
            ((Runnable) aSListenerS2S0300000_26.l2).run();
            ((Ref.IntRef) aSListenerS2S0300000_26.l0).element = i;
            ((Ref.IntRef) aSListenerS2S0300000_26.l1).element = i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object] */
    public static final void onScrolled$0(ASListenerS2S0300000_26 aSListenerS2S0300000_26, RecyclerView recyclerView, int i, int i2) {
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewM;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        WeakReference<InterfaceC1182950gmQ> weakReference = ((SelectStatusViewModel) aSListenerS2S0300000_26.l0).g;
        if (weakReference != null && (interfaceC1182950gmQ = weakReference.get()) != null && (viewM = interfaceC1182950gmQ.m()) != null && (viewM instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) viewM;
            int i3 = 0;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                if (i2 >= 0) {
                    return;
                }
                int length = ((int[]) aSListenerS2S0300000_26.l1).length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        ?? FindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i4);
                        if (FindViewHolderForAdapterPosition != 0 && Intrinsics.areEqual(FindViewHolderForAdapterPosition.getClass(), FilterViewHolder.class)) {
                            ((Ref.ObjectRef) aSListenerS2S0300000_26.l2).element = FindViewHolderForAdapterPosition;
                            break;
                        }
                        i4++;
                    } else {
                        break;
                    }
                }
                T t2 = ((Ref.ObjectRef) aSListenerS2S0300000_26.l2).element;
                if (t2 != 0) {
                    Intrinsics.checkNotNull(t2);
                    int top = ((RecyclerView.ViewHolder) t2).itemView.getTop() - recyclerView.getPaddingTop();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + top > 0) {
                        if (top <= 0) {
                            i3 = top;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationY(i3);
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        if (layoutParams != null) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            layoutParams.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + i3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                        viewGroup.requestLayout();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object] */
    public static final void onScrolled$1(ASListenerS2S0300000_26 aSListenerS2S0300000_26, RecyclerView recyclerView, int i, int i2) {
        InterfaceC1182950gmQ interfaceC1182950gmQ;
        View viewM;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        WeakReference<InterfaceC1182950gmQ> weakReference = ((FilterSelectStatusViewModel) aSListenerS2S0300000_26.l0).c;
        if (weakReference != null && (interfaceC1182950gmQ = weakReference.get()) != null && (viewM = interfaceC1182950gmQ.m()) != null && (viewM instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) viewM;
            int i3 = 0;
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0) != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                if (i2 >= 0) {
                    return;
                }
                int length = ((int[]) aSListenerS2S0300000_26.l1).length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        ?? FindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i4);
                        if (FindViewHolderForAdapterPosition != 0 && Intrinsics.areEqual(FindViewHolderForAdapterPosition.getClass(), C1184230goU.class)) {
                            ((Ref.ObjectRef) aSListenerS2S0300000_26.l2).element = FindViewHolderForAdapterPosition;
                            break;
                        }
                        i4++;
                    } else {
                        break;
                    }
                }
                T t2 = ((Ref.ObjectRef) aSListenerS2S0300000_26.l2).element;
                if (t2 != 0) {
                    Intrinsics.checkNotNull(t2);
                    int top = ((RecyclerView.ViewHolder) t2).itemView.getTop() - recyclerView.getPaddingTop();
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + top > 0) {
                        if (top <= 0) {
                            i3 = top;
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTranslationY(i3);
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        if (layoutParams != null) {
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                            layoutParams.height = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() + i3;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                        viewGroup.requestLayout();
                    }
                }
            }
        }
    }
}
