package X;

import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.widget.cornermanager.ProfileHolderCornerManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DX3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DX3 {
    public final ProfileHolderCornerManager<Aweme> LIZ;

    public C1DX3() {
        ProfileHolderCornerManager<Aweme> profileHolderCornerManager = new ProfileHolderCornerManager<>();
        this.LIZ = profileHolderCornerManager;
        ArrayList<String> list = C1DX1.LIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        if (((HolderCornerConfig) ProfileAwemeHolderCornerAbilityExperiment.LIZIZ.getValue()).getRightTopEnabled()) {
            profileHolderCornerManager.LIZIZ.clear();
            profileHolderCornerManager.LIZIZ.addAll(list);
        }
    }

    public final void LIZ(InterfaceC21293918Es protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        if (!((HolderCornerConfig) ProfileAwemeHolderCornerAbilityExperiment.LIZIZ.getValue()).getRightTopEnabled()) {
            return;
        }
        ProfileHolderCornerManager<Aweme> profileHolderCornerManager = this.LIZ;
        profileHolderCornerManager.getClass();
        if (!profileHolderCornerManager.LIZ.contains(protocol)) {
            profileHolderCornerManager.LIZ.add(protocol);
        }
    }
}
