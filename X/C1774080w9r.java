package X;

import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentBeautyRepoImpl;
import com.ss.android.ugc.aweme.closefriends.recorder.filter.MomentEffectRepoImpl;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraAbility;
import com.ss.android.ugc.aweme.services.camera.IMomentEffectRepo;
import com.ss.android.ugc.aweme.services.camera.MomentEffectRepoConfig;
import com.ss.android.ugc.aweme.services.camera.effect.IMomentBeautyRepo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774080w9r implements IMomentCameraAbility {
    public static final C1774080w9r LIZ = new C1774080w9r();

    static {
        C1795780wir.LIZ().LJFF().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraAbility
    public final IMomentBeautyRepo createBeautyRepo(String panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return new MomentBeautyRepoImpl(panel);
    }

    @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraAbility
    public final IMomentEffectRepo createEffectRepo(MomentEffectRepoConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new MomentEffectRepoImpl(config);
    }
}
