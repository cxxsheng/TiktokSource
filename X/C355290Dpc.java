package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355290Dpc extends AbstractC356380DrN {
    public final RecyclerView LIZIZ;
    public final LinearLayoutManager LIZJ;
    public final C2260408md LIZLLL;

    @Override // X.AbstractC356380DrN
    public final View LIZ() {
        return this.LIZIZ;
    }

    public final void LIZIZ() {
        RecyclerView.Adapter adapter = this.LIZIZ.getAdapter();
        if (adapter != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0) {
                this.LIZIZ.scrollToPosition(numValueOf.intValue() - 1);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C355290Dpc(RecyclerView bodyContainer) {
        Intrinsics.checkNotNullParameter(bodyContainer, "bodyContainer");
        Context context = bodyContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(context);
        this.LIZIZ = bodyContainer;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(bodyContainer.getContext());
        this.LIZJ = linearLayoutManager;
        C2260408md c2260408md = new C2260408md();
        this.LIZLLL = c2260408md;
        bodyContainer.setLayoutManager(linearLayoutManager);
        bodyContainer.addItemDecoration(c2260408md);
        bodyContainer.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0Dr4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                ViewGroup viewGroup;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.setClipChildren(false);
                }
            }
        });
    }

    public final void LIZJ(View childView, boolean z) {
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(childView, "childView");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(childView, iArr);
        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        if (orNull != null) {
            iIntValue = orNull.intValue();
        } else {
            iIntValue = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.LIZIZ, iArr);
        Integer orNull2 = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        if (orNull2 != null) {
            iIntValue2 = orNull2.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (z) {
            this.LIZIZ.smoothScrollBy(0, iIntValue - iIntValue2);
        } else {
            this.LIZIZ.scrollBy(0, iIntValue - iIntValue2);
        }
    }
}
