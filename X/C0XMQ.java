package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedLongSparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0XMQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XMQ implements C0XMK {
    public final C0XMP LIZ;
    public final RenamedLongSparseArray<View> LIZIZ = new RenamedLongSparseArray<>();
    public final C0XML LIZJ;

    @Override // X.C0XMK
    public final void invalidate() {
        this.LIZIZ.clear();
    }

    public C0XMQ(C0XMP c0xmp, C0XMT c0xmt) {
        this.LIZ = c0xmp;
        this.LIZJ = c0xmt;
    }

    @Override // X.C0XMK
    public final View LIZ(RecyclerView recyclerView, int i) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        long jLJIIJJI = this.LIZ.LJIIJJI(i);
        View view = this.LIZIZ.get(jLJIIJJI);
        if (view == null) {
            RecyclerView.ViewHolder viewHolderLLJLLL = this.LIZ.LLJLLL(recyclerView);
            this.LIZ.LJIJJ(i, viewHolderLLJLLL);
            view = viewHolderLLJLLL.itemView;
            if (TextUtils.isEmpty(null)) {
                viewHolderLLJLLL.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(recyclerView.getContext(), R.color.BGPrimary));
            } else {
                viewHolderLLJLLL.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(null));
            }
            if (view.getLayoutParams() == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-2, -2));
            }
            if (this.LIZJ.LIZIZ(recyclerView) == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 0);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824);
            }
            view.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            this.LIZIZ.put(jLJIIJJI, view);
        }
        return view;
    }
}
