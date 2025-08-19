package Y;

import X.C582540MmH;
import X.C614260NwL;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.marketing.sdk.api.IMarketingServiceV2;
import com.bytedance.android.marketing.sdk.impl.MarketingServiceImplV2;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ASListenerS0S0101100_14 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public long j2 = System.currentTimeMillis();
    public int i1 = LivePhotoEditExperiments.DEFAULT;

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

    public ASListenerS0S0101100_14(C582540MmH c582540MmH, int i) {
        this.$t = i;
        this.l0 = c582540MmH;
    }

    public ASListenerS0S0101100_14(C614260NwL c614260NwL, int i) {
        this.$t = i;
        this.l0 = c614260NwL;
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0101100_14 aSListenerS0S0101100_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (!((C582540MmH) aSListenerS0S0101100_14.l0).LIZIZ) {
            return;
        }
        if (i != 1 && i != 2) {
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                String str = ((C582540MmH) aSListenerS0S0101100_14.l0).LIZ;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("pageId", ((C582540MmH) aSListenerS0S0101100_14.l0).LIZ);
                iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.scrollStop", jsonObject, null, null, str);
                return;
            }
            return;
        }
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ2 = MarketingServiceImplV2.LJIIIZ();
        if (iMarketingServiceV2LJIIIZ2 == null) {
            return;
        }
        String str2 = ((C582540MmH) aSListenerS0S0101100_14.l0).LIZ;
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("pageId", ((C582540MmH) aSListenerS0S0101100_14.l0).LIZ);
        iMarketingServiceV2LJIIIZ2.LIZLLL(null, "ecom.marketing.event.scrollStart", jsonObject2, null, null, str2);
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0101100_14 aSListenerS0S0101100_14, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 1 && i != 2) {
            ((C614260NwL) aSListenerS0S0101100_14.l0).getClass();
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                String str = ((C614260NwL) aSListenerS0S0101100_14.l0).LIZ;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("pageId", ((C614260NwL) aSListenerS0S0101100_14.l0).LIZ);
                iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.scrollStop", jsonObject, null, null, str);
                return;
            }
            return;
        }
        ((C614260NwL) aSListenerS0S0101100_14.l0).getClass();
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ2 = MarketingServiceImplV2.LJIIIZ();
        if (iMarketingServiceV2LJIIIZ2 == null) {
            return;
        }
        String str2 = ((C614260NwL) aSListenerS0S0101100_14.l0).LIZ;
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("pageId", ((C614260NwL) aSListenerS0S0101100_14.l0).LIZ);
        iMarketingServiceV2LJIIIZ2.LIZLLL(null, "ecom.marketing.event.scrollStart", jsonObject2, null, null, str2);
    }

    public static final void onScrolled$1(ASListenerS0S0101100_14 aSListenerS0S0101100_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0 && System.currentTimeMillis() - aSListenerS0S0101100_14.j2 >= aSListenerS0S0101100_14.i1) {
            aSListenerS0S0101100_14.j2 = System.currentTimeMillis();
            ((C614260NwL) aSListenerS0S0101100_14.l0).getClass();
            IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
            if (iMarketingServiceV2LJIIIZ != null) {
                iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.scrolling", null, null, null, ((C614260NwL) aSListenerS0S0101100_14.l0).LIZ);
            }
        }
    }

    public static final void onScrolled$0(ASListenerS0S0101100_14 aSListenerS0S0101100_14, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!((C582540MmH) aSListenerS0S0101100_14.l0).LIZIZ || System.currentTimeMillis() - aSListenerS0S0101100_14.j2 < aSListenerS0S0101100_14.i1) {
            return;
        }
        aSListenerS0S0101100_14.j2 = System.currentTimeMillis();
        ((C582540MmH) aSListenerS0S0101100_14.l0).getClass();
        IMarketingServiceV2 iMarketingServiceV2LJIIIZ = MarketingServiceImplV2.LJIIIZ();
        if (iMarketingServiceV2LJIIIZ != null) {
            iMarketingServiceV2LJIIIZ.LIZLLL(null, "ecom.marketing.event.scrolling", null, null, null, ((C582540MmH) aSListenerS0S0101100_14.l0).LIZ);
        }
    }
}
