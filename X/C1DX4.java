package X;

import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.widget.cornermanager.ProfileHolderCornerManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DX4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DX4 {
    public final ProfileHolderCornerManager<Aweme> LIZ;

    public C1DX4() {
        ProfileHolderCornerManager<Aweme> profileHolderCornerManager = new ProfileHolderCornerManager<>();
        this.LIZ = profileHolderCornerManager;
        ArrayList<String> list = C1DX1.LIZIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        if (((HolderCornerConfig) ProfileAwemeHolderCornerAbilityExperiment.LIZIZ.getValue()).getRightTopEnabled()) {
            profileHolderCornerManager.LIZIZ.clear();
            profileHolderCornerManager.LIZIZ.addAll(list);
        }
    }
}
