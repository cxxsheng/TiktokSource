package X;

import Y.ASListenerS0S0200000_6;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301220Bkb extends C286360B4d {
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final RecyclerView f;
    public final C301150BkU g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C301220Bkb(ViewGroup viewGroup) throws Resources.NotFoundException {
        super(R.layout.__res_0x7f0d23de, viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2xt_res_0x7f0abbca);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2w3_res_0x7f0abbac);
        this.e = textView;
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.recycler_view);
        this.f = recyclerView;
        C301150BkU c301150BkU = new C301150BkU();
        this.g = c301150BkU;
        Drawable drawable = this.itemView.getContext().getResources().getDrawable(R.drawable.__res_0x7f084522);
        drawable.setBounds(0, 0, (int) UIUtils.dip2Px(this.itemView.getContext(), 12.0f), (int) UIUtils.dip2Px(this.itemView.getContext(), 12.0f));
        textView.setCompoundDrawables(drawable, null, null, null);
        if (recyclerView != null) {
            WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(viewGroup.getContext());
            wrapLinearLayoutManager.setOrientation(0);
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(wrapLinearLayoutManager);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TA
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, int i, RecyclerView parent) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    if (parent.getLayoutManager() != null) {
                        RecyclerView recyclerView2 = recyclerView;
                        int iDip2Px = (int) UIUtils.dip2Px(recyclerView2.getContext(), 10.0f);
                        if (i == 0) {
                            outRect.left = (int) UIUtils.dip2Px(recyclerView2.getContext(), 16.0f);
                        } else if (i == r3.getItemCount() - 1) {
                            outRect.left = iDip2Px;
                            outRect.right = iDip2Px;
                        } else {
                            outRect.left = iDip2Px;
                        }
                    }
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS0S0200000_6(wrapLinearLayoutManager, this, 2));
            recyclerView.setAdapter(c301150BkU);
        }
        new C301250Bke().LIZ(recyclerView, new InterfaceC301270Bkg() { // from class: X.0Bkc
            public SongListInfo LIZ;

            @Override // X.InterfaceC301270Bkg
            public final void LIZIZ() {
                ICollectClickListener iCollectClickListener = this.LIZIZ.b;
                if (iCollectClickListener != null) {
                    iCollectClickListener.UF(this.LIZ);
                }
            }

            @Override // X.InterfaceC301270Bkg
            public final String LIZ(int i) {
                Object obj = this.LIZIZ.g.a.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                if (obj instanceof SongListInfo) {
                    this.LIZ = (SongListInfo) obj;
                }
                SongListInfo songListInfo = this.LIZ;
                if (songListInfo != null) {
                    return songListInfo.getId();
                }
                return null;
            }
        });
    }

    public final void h2(ArrayList<Object> songListData, long j) {
        boolean z;
        Intrinsics.checkNotNullParameter(songListData, "songListData");
        ICollectClickListener iCollectClickListener = this.b;
        boolean z2 = true;
        if (iCollectClickListener != null && iCollectClickListener.w8()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (j <= 2) {
                this.e.setVisibility(4);
            } else {
                this.e.setVisibility(0);
            }
        }
        this.d.setText(this.itemView.getContext().getString(R.string.__res_0x7f11607e, Long.valueOf(j)));
        C301150BkU c301150BkU = this.g;
        ICollectClickListener iCollectClickListener2 = this.b;
        if (iCollectClickListener2 == null || !iCollectClickListener2.w8()) {
            z2 = false;
        }
        c301150BkU.getClass();
        c301150BkU.a.clear();
        c301150BkU.a.addAll(songListData);
        if (j > 6) {
            c301150BkU.a.add(new C301200BkZ());
        } else if (j <= 2 && z2) {
            c301150BkU.a.add(new C301190BkY());
        }
        c301150BkU.notifyDataSetChanged();
    }
}
