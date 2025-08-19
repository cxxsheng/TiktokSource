package X;

import com.aweme.storage.DeepCleanManager;
import com.ss.android.ugc.aweme.experiment.MemLowConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jFL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1277760jFL {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (DeepCleanManager.LIZ()) {
            return true;
        }
        return MemLowConfig.LIZ().getBoolean("mem_ttweview_opt", false);
    }
}
