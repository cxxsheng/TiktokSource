package Y;

import X.C1345970l1M;
import X.C423330Gc4;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;

/* loaded from: classes22.dex */
public class ARunnableS11S0100100_28 implements Runnable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS11S0100100_28 aRunnableS11S0100100_28) {
        C1345970l1M c1345970l1M = (C1345970l1M) aRunnableS11S0100100_28.l0;
        long j = aRunnableS11S0100100_28.j1;
        if (c1345970l1M.LJJII == 0) {
            c1345970l1M.LIZLLL(j, "time out");
        }
    }

    public static final void run$1(ARunnableS11S0100100_28 aRunnableS11S0100100_28) {
        String str;
        final C1345970l1M c1345970l1M = (C1345970l1M) aRunnableS11S0100100_28.l0;
        final long j = aRunnableS11S0100100_28.j1;
        c1345970l1M.getClass();
        ToolsLogUtil.i(C423330Gc4.LIZIZ, "extracted");
        c1345970l1M.LJIIJ(j);
        if (TextUtils.isEmpty(c1345970l1M.LJIIL)) {
            str = "duet_with_movie";
        } else {
            str = c1345970l1M.LJIIL;
        }
        final IExternalService orDefault = IExternalService.Companion.getOrDefault();
        orDefault.asyncService(c1345970l1M.LJ, str, new SimpleServiceLoadCallback() { // from class: X.0l0N
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                super.onOK();
                c1345970l1M.LIZLLL(j, "toolService failed");
            }

            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                super.onOK();
                c1345970l1M.LIZLLL(j, "toolService ok");
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService asyncAVService, long j2) {
                if (TextUtils.equals(c1345970l1M.LJIIJ, "duet_page")) {
                    orDefault.duetAndDuetSingService().quitRecordPage();
                    orDefault.duetAndDuetSingService().markRecreate(true);
                }
                C1345970l1M c1345970l1M2 = c1345970l1M;
                Aweme aweme = c1345970l1M2.LJII;
                c1345970l1M2.getClass();
                Video video = aweme.getVideo();
                if ((video.getWidth() * 1.0d) / video.getHeight() > 1.0d) {
                    orDefault.legacyService().setDuetShouldUseVerticalLayout(true);
                    ToolsLogUtil.i(C423330Gc4.LIZIZ, "duetLayout", "download in the record");
                    c1345970l1M.LJI(asyncAVService, Long.valueOf(j2), j);
                } else {
                    orDefault.legacyService().setDuetShouldUseVerticalLayout(false);
                    c1345970l1M.LJI(asyncAVService, Long.valueOf(j2), j);
                }
            }
        });
    }

    public ARunnableS11S0100100_28(C1345970l1M c1345970l1M, long j, int i) {
        this.$t = i;
        this.l0 = c1345970l1M;
        this.j1 = j;
    }
}
