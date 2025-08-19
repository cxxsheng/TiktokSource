package Y;

import X.C0A26;
import X.C1654410t2q;
import X.C21607119aU;
import X.C780170UcG;
import X.C791750Uuw;
import X.C812260Vmv;
import X.C812270Vmw;
import X.C816380VtZ;
import android.view.ViewGroup;
import androidx.core.util.Pair;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.experiment.TopViewFeedModuleDelayOpt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedRootModule;
import com.ss.android.ugc.aweme.flux.builder.FluxComponentBuilder;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.flux.exp.FluxFixBasic;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* loaded from: classes13.dex */
public class AObjectS331S0200000_19 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$1(AObjectS331S0200000_19 aObjectS331S0200000_19) {
        C21607119aU c21607119aU = (C21607119aU) aObjectS331S0200000_19.l0;
        Pair pair = (Pair) aObjectS331S0200000_19.l1;
        c21607119aU.getClass();
        return new C780170UcG(c21607119aU.i, c21607119aU.h, ((Integer) pair.second).intValue());
    }

    public static final Object invoke$2(AObjectS331S0200000_19 aObjectS331S0200000_19) {
        boolean z;
        C812260Vmv c812260Vmv = (C812260Vmv) aObjectS331S0200000_19.l0;
        C812270Vmw c812270Vmw = (C812270Vmw) aObjectS331S0200000_19.l1;
        long j = c812260Vmv.LIZ;
        c812270Vmw.getClass();
        if (j > 3000 * 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object invoke$0(AObjectS331S0200000_19 aObjectS331S0200000_19) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aObjectS331S0200000_19.l0;
        FeedRootModule feedRootModule = (FeedRootModule) aObjectS331S0200000_19.l1;
        videoViewHolder.f9781X.LJIIJ = videoViewHolder.W.LJFF();
        C1654410t2q.LIZIZ(videoViewHolder.c, videoViewHolder.f9781X, feedRootModule, videoViewHolder.I);
        if (FluxExp.LIZIZ()) {
            VideoViewHolderProducerParams videoViewHolderProducerParams = videoViewHolder.H1;
            FeedRootModule feedRootModule2 = videoViewHolder.L1;
            if (feedRootModule2 != null) {
                C791750Uuw c791750Uuw = new C791750Uuw(videoViewHolder, (ViewGroup) videoViewHolderProducerParams.LIZ, (ViewGroup) videoViewHolder.F, videoViewHolderProducerParams.LJIIIIZZ, videoViewHolderProducerParams.LJ, videoViewHolder.c, videoViewHolderProducerParams.LIZIZ, feedRootModule2.i, videoViewHolder.H2, videoViewHolder.U, videoViewHolder.LJJJJLI(), videoViewHolder.mLegacyParams);
                c791750Uuw.LJIIL = videoViewHolder.f9781X.LIZ;
                if (videoViewHolder.Z == null || !FluxFixBasic.LIZ()) {
                    videoViewHolder.Z = new FluxComponentBuilder(c791750Uuw);
                    if (videoViewHolder.W.LJFF()) {
                        videoViewHolder.Z.LIZJ();
                        return null;
                    }
                    String str = videoViewHolder.eventType;
                    AObjectS499S0100000_19 aObjectS499S0100000_19 = new AObjectS499S0100000_19(videoViewHolder, 5);
                    if (TopViewFeedModuleDelayOpt.LIZIZ(C816380VtZ.LIZ.addAndGet(1), str)) {
                        NunkiKt.LIZ(new ALambdaS850S0100000_19(aObjectS499S0100000_19, (Function0<? extends ArrayList<C0A26>>) 425));
                        return null;
                    }
                    aObjectS499S0100000_19.invoke();
                    return null;
                }
            }
            Ensure.ensureNotReachHere("videoViewHolder exist, but fluxPageParams is null");
            return null;
        }
        return null;
    }

    public AObjectS331S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
