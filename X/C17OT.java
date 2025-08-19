package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.net.Uri;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.util.ProfitUtilsKt;
import com.bytedance.android.live.profit.vote.VoteUtilsKt;
import com.bytedance.android.live.profit.vote.ui.VoteIconModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17OT, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17OT {
    public final /* synthetic */ VoteIconModel LIZ;

    public final void LIZ() {
        C17OU c17ou = this.LIZ.k;
        if (c17ou != null && !c17ou.LJIILLIIL) {
            c17ou.LJIILLIIL = true;
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ObjectAnimator.ofFloat(c17ou.LIZJ, "scaleY", 1.0f), ObjectAnimator.ofFloat(c17ou.LIZLLL, "scaleY", 1.0f));
            animatorSet.setDuration(300L);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.start();
        }
    }

    public C17OT(VoteIconModel voteIconModel) {
        this.LIZ = voteIconModel;
    }

    public final void LIZIZ(boolean z) {
        C17OU c17ou = this.LIZ.k;
        if (c17ou != null) {
            if (z) {
                HSImageView hSImageView = c17ou.LJIIIIZZ;
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse("asset://com.ss.android.ies.live.sdk/vote_time.webp"));
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(ProfitUtilsKt.LIZ(null, null, true, 7));
                hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                c17ou.LJ.setVisibility(8);
                c17ou.LIZ().setText("");
                return;
            }
            c17ou.LJIIIIZZ.setController(null);
            c17ou.LJ.setVisibility(0);
        }
    }

    public final void LIZJ(C17OO vote) {
        Intrinsics.checkNotNullParameter(vote, "vote");
        C17OV c17ov = this.LIZ.l;
        if (c17ov != null) {
            List listTake = CollectionsKt___CollectionsKt.take(vote.LIZLLL.c, 2);
            if (listTake.size() == 2) {
                C0AQE c0aqe = (C0AQE) listTake.get(0);
                C0AQE c0aqe2 = (C0AQE) listTake.get(1);
                c17ov.LIZIZ.setText(VoteUtilsKt.LJ(c0aqe));
                c17ov.LIZJ.setText(VoteUtilsKt.LJ(c0aqe2));
                ImageUtil.LJ(c17ov.LIZLLL, c0aqe.LJ, 0);
                ImageUtil.LJ(c17ov.LJ, c0aqe2.LJ, 0);
            }
        }
        C17OU c17ou = this.LIZ.k;
    }
}
