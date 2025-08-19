package Y;

import X.C1775640wCN;
import X.C1775650wCO;
import X.C1775720wCV;
import X.C1775790wCc;
import X.C1782940wO9;
import X.C1782980wOD;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$ImageInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$MediaInfo;
import com.ixigua.create.publish.video.coverpick.other.entity.AlbumInfoSet$VideoInfo;
import com.ixigua.xgmediachooser.chooser.NewXGMediaChooserFragment;
import com.ixigua.xgmediachooser.chooser.view.buckets.MediaChooserBucketTitleView;
import com.ixigua.xgmediachooser.chooser.view.buckets.MediaChooserBucketsRecyclerView;
import com.ixigua.xgmediachooser.other.GalleryRequest;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AObjectS172S0100000_35 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public AObjectS172S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$3(AObjectS172S0100000_35 aObjectS172S0100000_35, Object obj) {
        ((C1775650wCO) aObjectS172S0100000_35.l0).k = (GalleryRequest) obj;
    }

    public static final void onChanged$4(AObjectS172S0100000_35 aObjectS172S0100000_35, Object obj) {
        List<Integer> list = (List) obj;
        C1782940wO9 c1782940wO9 = ((C1782980wOD) aObjectS172S0100000_35.l0).g;
        if (c1782940wO9 != null) {
            c1782940wO9.n = list;
            c1782940wO9.postInvalidate();
        }
    }

    public static final void onChanged$1(AObjectS172S0100000_35 aObjectS172S0100000_35, Object obj) {
        MediaChooserBucketTitleView mediaChooserBucketTitleView;
        List<C1775640wCN> list = (List) obj;
        NewXGMediaChooserFragment newXGMediaChooserFragment = (NewXGMediaChooserFragment) aObjectS172S0100000_35.l0;
        Intrinsics.checkNotNull(list);
        MediaChooserBucketsRecyclerView mediaChooserBucketsRecyclerView = newXGMediaChooserFragment.p;
        if (mediaChooserBucketsRecyclerView != null) {
            mediaChooserBucketsRecyclerView.setBuckInfoList(list);
        }
        if ((!list.isEmpty()) && (mediaChooserBucketTitleView = newXGMediaChooserFragment.k) != null) {
            mediaChooserBucketTitleView.setText(list.get(0).LIZ);
        }
    }

    public static final void onChanged$0(AObjectS172S0100000_35 aObjectS172S0100000_35, Object obj) {
        List list = (List) obj;
        NewXGMediaChooserFragment newXGMediaChooserFragment = (NewXGMediaChooserFragment) aObjectS172S0100000_35.l0;
        Intrinsics.checkNotNull(list);
        newXGMediaChooserFragment.getClass();
        if (list.isEmpty()) {
            ((C1775720wCV) newXGMediaChooserFragment.f8214t.getValue()).LJJ(false);
        } else {
            ((C1775720wCV) newXGMediaChooserFragment.f8214t.getValue()).LJJ(true);
        }
        C1775720wCV c1775720wCV = (C1775720wCV) newXGMediaChooserFragment.f8214t.getValue();
        c1775720wCV.getClass();
        ((ArrayList) c1775720wCV.a).clear();
        ((ArrayList) c1775720wCV.a).addAll(list);
        Iterator it = ((ArrayList) c1775720wCV.b).iterator();
        while (it.hasNext()) {
            C1775790wCc c1775790wCc = (C1775790wCc) it.next();
            List<AlbumInfoSet$MediaInfo> list2 = c1775720wCV.a;
            c1775790wCc.getClass();
            Intrinsics.checkNotNullParameter(list2, "list");
            c1775790wCc.d.clear();
            c1775790wCc.d.addAll(list2);
        }
    }

    public static final void onChanged$2(AObjectS172S0100000_35 aObjectS172S0100000_35, Object obj) {
        List<? extends AlbumInfoSet$MediaInfo> list = (List) obj;
        C1775650wCO c1775650wCO = (C1775650wCO) aObjectS172S0100000_35.l0;
        Intrinsics.checkNotNull(list);
        if (c1775650wCO.f3744t.contains(c1775650wCO.q)) {
            c1775650wCO.q.setData(list);
        }
        if (c1775650wCO.f3744t.contains(c1775650wCO.r)) {
            C1775790wCc c1775790wCc = c1775650wCO.r;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof AlbumInfoSet$VideoInfo) {
                    arrayList.add(obj2);
                }
            }
            c1775790wCc.setData(arrayList);
        }
        if (c1775650wCO.f3744t.contains(c1775650wCO.s)) {
            C1775790wCc c1775790wCc2 = c1775650wCO.s;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof AlbumInfoSet$ImageInfo) {
                    arrayList2.add(obj3);
                }
            }
            c1775790wCc2.setData(arrayList2);
        }
    }
}
