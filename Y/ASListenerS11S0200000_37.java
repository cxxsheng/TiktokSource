package Y;

import X.C1908660zev;
import X.C1908690zey;
import X.C1909230zfq;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.model.poi.resp.PoiDcdProductItem;
import com.bytedance.locallife.poi.dito.poi.component.PoiDetailTagDitoView;
import com.bytedance.locallife.poi.dito.poi.entity.PoiTag;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ASListenerS11S0200000_37 extends RecyclerView.OnScrollListener {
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

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS11S0200000_37(Object obj, PoiDetailTagDitoView poiDetailTagDitoView, List<PoiTag> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = poiDetailTagDitoView;
    }

    public static final void onScrollStateChanged$0(ASListenerS11S0200000_37 aSListenerS11S0200000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            PoiDetailTagDitoView poiDetailTagDitoView = (PoiDetailTagDitoView) aSListenerS11S0200000_37.l0;
            poiDetailTagDitoView.LJJJJIZL(poiDetailTagDitoView.A, (List) aSListenerS11S0200000_37.l1, poiDetailTagDitoView.B);
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS11S0200000_37 aSListenerS11S0200000_37, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView poiDetailTagDitoView = (com.ss.android.ugc.aweme.dito.poi.component.PoiDetailTagDitoView) aSListenerS11S0200000_37.l0;
            poiDetailTagDitoView.LJJJJZI(poiDetailTagDitoView.A, (List) aSListenerS11S0200000_37.l1, poiDetailTagDitoView.B);
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS11S0200000_37 aSListenerS11S0200000_37, RecyclerView recyclerView, int i) {
        String str;
        String str2;
        String spSource;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (((C1908690zey) aSListenerS11S0200000_37.l0).g != i && i == 0) {
            PoiBundle poiBundle = (PoiBundle) aSListenerS11S0200000_37.l1;
            if (poiBundle != null && poiBundle.isFromLive) {
                str = "live";
            } else {
                str = "poi_page";
            }
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LJ("enter_from", str);
            PoiDcdProductItem poiDcdProductItem = ((C1908690zey) aSListenerS11S0200000_37.l0).h;
            String str3 = null;
            if (poiDcdProductItem != null) {
                str2 = poiDcdProductItem.poiId;
            } else {
                str2 = null;
            }
            c1909230zfq.LJ("poi_id", str2);
            PoiDcdProductItem poiDcdProductItem2 = ((C1908690zey) aSListenerS11S0200000_37.l0).h;
            if (poiDcdProductItem2 != null) {
                spSource = poiDcdProductItem2.getSpSource();
            } else {
                spSource = null;
            }
            c1909230zfq.LJ("content_type", spSource);
            PoiBundle poiBundle2 = (PoiBundle) aSListenerS11S0200000_37.l1;
            if (poiBundle2 != null) {
                str3 = poiBundle2.awemeid;
            }
            c1909230zfq.LJ("video_id", str3);
            C1908660zev.LIZIZ(poiBundle, "project_card_slide", c1909230zfq);
        }
        ((C1908690zey) aSListenerS11S0200000_37.l0).g = i;
    }
}
