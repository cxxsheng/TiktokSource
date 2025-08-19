package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;

/* renamed from: X.0Rjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708360Rjj {
    public static final boolean LIZ(Effect effect) {
        String unzipPath;
        if (effect != null) {
            unzipPath = effect.getUnzipPath();
        } else {
            unzipPath = null;
        }
        if (unzipPath == null) {
            return false;
        }
        String unzipPath2 = effect.getUnzipPath();
        if (!FileUtils.LIZJ(unzipPath2) || VEUtils.checkMVResourceIntegrity(unzipPath2) != 0) {
            return false;
        }
        return true;
    }
}
