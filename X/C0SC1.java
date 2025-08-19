package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImageEditingThumbnailContainer;
import com.ss.android.ugc.gamora.editor.image.imagesthumb.widget.ui.ImagesThumbnailRecyclerView;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SC1, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SC1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ImageEditingThumbnailContainer a;

    public C0SC1(ImageEditingThumbnailContainer imageEditingThumbnailContainer) {
        this.a = imageEditingThumbnailContainer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iDip2Px;
        float itemCount = this.a.getAdapter().getItemCount() * UIUtils.dip2Px(58.0f);
        LinearLayout linearLayout = this.a.e;
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            linearLayout = null;
        }
        int measuredWidth = linearLayout.getMeasuredWidth();
        LinearLayout linearLayout2 = this.a.e;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            linearLayout2 = null;
        }
        int paddingLeft = measuredWidth - linearLayout2.getPaddingLeft();
        LinearLayout linearLayout3 = this.a.e;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerViewContainer");
            linearLayout3 = null;
        }
        int paddingRight = paddingLeft - linearLayout3.getPaddingRight();
        if (Intrinsics.areEqual(this.a.u, Boolean.TRUE)) {
            iDip2Px = 0;
        } else {
            iDip2Px = (int) UIUtils.dip2Px(this.a.r);
        }
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView2 = this.a.b;
        if (imagesThumbnailRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView2 = null;
        }
        ViewGroup.LayoutParams layoutParams = imagesThumbnailRecyclerView2.getLayoutParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshUI ---> width = ");
        sb.append(itemCount);
        sb.append(" screenWidth - buttonWidth = ");
        int i = paddingRight - iDip2Px;
        sb.append(i);
        sb.append(" childCount = ");
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView3 = this.a.b;
        if (imagesThumbnailRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            imagesThumbnailRecyclerView3 = null;
        }
        sb.append(imagesThumbnailRecyclerView3.getChildCount());
        StringBuilderCache.release(sb);
        if (itemCount >= i) {
            layoutParams.width = i;
        } else {
            layoutParams.width = -2;
        }
        ImagesThumbnailRecyclerView imagesThumbnailRecyclerView4 = this.a.b;
        if (imagesThumbnailRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            imagesThumbnailRecyclerView = imagesThumbnailRecyclerView4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imagesThumbnailRecyclerView, layoutParams);
    }
}
