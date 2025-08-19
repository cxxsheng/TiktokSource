package Y;

import X.C0M6K;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C568850MCq;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ASListenerS2S0200000_13 extends RecyclerView.OnScrollListener {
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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    public ASListenerS2S0200000_13(C568850MCq c568850MCq, int i) {
        this.$t = i;
        this.l1 = c568850MCq;
    }

    public ASListenerS2S0200000_13(FpsTracer fpsTracer, C0M6K c0m6k, int i) {
        this.$t = i;
        this.l0 = fpsTracer;
        this.l1 = c0m6k;
    }

    public static final void onScrollStateChanged$0(ASListenerS2S0200000_13 aSListenerS2S0200000_13, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (!((C0M6K) aSListenerS2S0200000_13.l1).LIZ) {
                    ((FpsTracer) aSListenerS2S0200000_13.l0).start();
                    ((C0M6K) aSListenerS2S0200000_13.l1).LIZ = true;
                    return;
                }
                return;
            }
            if (((C0M6K) aSListenerS2S0200000_13.l1).LIZ) {
                return;
            }
            ((FpsTracer) aSListenerS2S0200000_13.l0).start();
            ((C0M6K) aSListenerS2S0200000_13.l1).LIZ = true;
            return;
        }
        ((FpsTracer) aSListenerS2S0200000_13.l0).stop();
        ((C0M6K) aSListenerS2S0200000_13.l1).LIZ = false;
    }

    public static final void onScrollStateChanged$1(ASListenerS2S0200000_13 aSListenerS2S0200000_13, RecyclerView recyclerView, int i) {
        int size;
        NextLiveData<List<MediaModel>> nextLiveDataUl1;
        List<MediaModel> value;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Integer num = (Integer) aSListenerS2S0200000_13.l0;
        if ((num == null || num.intValue() != i) && i == 0) {
            MediaChooseViewModel2 mediaChooseViewModel2 = ((C568850MCq) aSListenerS2S0200000_13.l1).e;
            if (mediaChooseViewModel2 != null && (nextLiveDataUl1 = mediaChooseViewModel2.ul1()) != null && (value = nextLiveDataUl1.getValue()) != null) {
                size = value.size();
            } else {
                size = 0;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("action_type", "scroll");
            c1849320y7D.LJIL(size, "select_count");
            C1866710yZG.LJFF("quick_album_action", c1849320y7D.builder());
        }
        aSListenerS2S0200000_13.l0 = Integer.valueOf(i);
    }
}
