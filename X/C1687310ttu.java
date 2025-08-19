package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardSectionLocationExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687310ttu implements InterfaceC1686980ttN {
    @Override // X.InterfaceC1686980ttN
    public final boolean LJIIJJI() {
        if (CardSectionLocationExp.LIZ().LIZIZ() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1686980ttN
    public final int getTextColor() {
        if (LJIIJJI()) {
            return R.color.ConstTextInverse;
        }
        return R.color.__res_0x7f060198;
    }

    @Override // X.InterfaceC1686980ttN
    public final float getTextSize() {
        C2335201GMh c2335201GMhLJIIIIZZ;
        Integer numLIZIZ;
        C2335241GMl c2335241GMlLIZJ = JXHomePageC2UIExp.LIZJ();
        if (c2335241GMlLIZJ != null && (c2335201GMhLJIIIIZZ = c2335241GMlLIZJ.LJIIIIZZ()) != null && (numLIZIZ = c2335201GMhLJIIIIZZ.LIZIZ()) != null) {
            return numLIZIZ.intValue();
        }
        return 12.0f;
    }

    @Override // X.InterfaceC1686980ttN
    public final String LJIIIIZZ(Aweme aweme) {
        int duration;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        return AnonymousClass0976.LIZJ(duration);
    }
}
