package Y;

import X.C16H1;
import X.C16H2;
import X.C16HC;
import X.C16HG;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class ASListenerS5S0101000_42 extends RecyclerView.OnScrollListener {
    public final int $t;
    public int i1;
    public Object l0;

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

    public ASListenerS5S0101000_42(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final void onScrolled$0(ASListenerS5S0101000_42 aSListenerS5S0101000_42, RecyclerView recyclerView, int i, int i2) {
        Object obj;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        CustomAlbumViewModel customAlbumViewModel = ((C16HC) aSListenerS5S0101000_42.l0).d;
        if (customAlbumViewModel == null || (obj = customAlbumViewModel.e) == null) {
            obj = 0;
        }
        Intrinsics.areEqual(obj, Integer.valueOf(aSListenerS5S0101000_42.i1));
    }

    public static final void onScrolled$2(ASListenerS5S0101000_42 aSListenerS5S0101000_42, RecyclerView recyclerView, int i, int i2) {
        Object obj;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel customAlbumViewModel = ((C16HG) aSListenerS5S0101000_42.l0).c;
        if (customAlbumViewModel == null || (obj = customAlbumViewModel.e) == null) {
            obj = 0;
        }
        Intrinsics.areEqual(obj, Integer.valueOf(aSListenerS5S0101000_42.i1));
    }

    public static final void onScrolled$1(ASListenerS5S0101000_42 aSListenerS5S0101000_42, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        PoiAlbumTagLayout poiAlbumTagLayout;
        FlowLayout flowLayout;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        Fragment parentFragment = ((PoiAlbumFragment) aSListenerS5S0101000_42.l0).getParentFragment();
        if (parentFragment != null && (parentFragment instanceof C16H2)) {
            C16H2 c16h2 = (C16H2) parentFragment;
            if (!c16h2.uV()) {
                int i3 = c16h2.q + i2;
                c16h2.q = i3;
                if (i3 <= 0) {
                    PoiAlbumTagLayout poiAlbumTagLayout2 = c16h2.d;
                    if (poiAlbumTagLayout2 != null) {
                        poiAlbumTagLayout2.LJI(false);
                    }
                    c16h2.o = 0;
                    c16h2.p = 0;
                }
                PoiAlbumTagLayout poiAlbumTagLayout3 = c16h2.d;
                if (poiAlbumTagLayout3 != null && (flowLayout = poiAlbumTagLayout3.c) != null && flowLayout.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int i4 = c16h2.o + i2;
                    c16h2.o = i4;
                    if (i4 > UIUtils.dip2Px(c16h2.getActivity(), 80.0f) && (poiAlbumTagLayout = c16h2.d) != null) {
                        poiAlbumTagLayout.LJI(true);
                    }
                } else if (i2 < 0) {
                    int iAbs = c16h2.p + Math.abs(i2);
                    c16h2.p = iAbs;
                    if (iAbs > UIUtils.dip2Px(c16h2.getActivity(), 80.0f)) {
                        PoiAlbumTagLayout poiAlbumTagLayout4 = c16h2.d;
                        if (poiAlbumTagLayout4 != null) {
                            poiAlbumTagLayout4.LJI(false);
                        }
                        c16h2.o = 0;
                        c16h2.p = 0;
                    }
                }
                if (Math.abs(c16h2.q) > UIUtils.dip2Px(c16h2.getActivity(), 8.0f)) {
                    PoiAlbumTagLayout poiAlbumTagLayout5 = c16h2.d;
                    if (poiAlbumTagLayout5 != null) {
                        poiAlbumTagLayout5.LIZ(true);
                    }
                } else {
                    PoiAlbumTagLayout poiAlbumTagLayout6 = c16h2.d;
                    if (poiAlbumTagLayout6 != null) {
                        poiAlbumTagLayout6.LIZ(false);
                    }
                }
            }
        }
        PoiAlbumFragment poiAlbumFragment = (PoiAlbumFragment) aSListenerS5S0101000_42.l0;
        C16H1 c16h1 = poiAlbumFragment.d;
        if (c16h1 != null && c16h1.E == aSListenerS5S0101000_42.i1) {
            poiAlbumFragment.uV();
        }
    }
}
