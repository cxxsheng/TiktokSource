package Y;

import com.bytedance.user.engagement.hw.search.donate.service.impl.SearchIndexDataRequestServiceImpl;
import com.bytedance.user.engagement.hw.search.donate.service.impl.SearchIndexDataRequestServiceImpl$requestSearchDonationData$3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class ARunnableS38S1000000_10 implements Runnable {
    public final int $t;
    public String s0;

    public static final void run$4(ARunnableS38S1000000_10 aRunnableS38S1000000_10) {
        SearchIndexDataRequestServiceImpl$requestSearchDonationData$3.m645lambda$semisugar$invoke$lambda1$0(aRunnableS38S1000000_10.s0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS38S1000000_10 aRunnableS38S1000000_10) {
        String requestSource = aRunnableS38S1000000_10.s0;
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(false, null, requestSource);
    }

    public static final void run$1(ARunnableS38S1000000_10 aRunnableS38S1000000_10) {
        String requestSource = aRunnableS38S1000000_10.s0;
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(false, null, requestSource);
    }

    public static final void run$2(ARunnableS38S1000000_10 aRunnableS38S1000000_10) {
        String requestSource = aRunnableS38S1000000_10.s0;
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(false, null, requestSource);
    }

    public static final void run$3(ARunnableS38S1000000_10 aRunnableS38S1000000_10) {
        String requestSource = aRunnableS38S1000000_10.s0;
        Intrinsics.checkNotNullParameter(requestSource, "$requestSource");
        SearchIndexDataRequestServiceImpl.LIZ.LIZIZ(false, null, requestSource);
    }

    public ARunnableS38S1000000_10(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
