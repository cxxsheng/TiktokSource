package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.experiment.InteractionIconOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0l5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348650l5g {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(Aweme aweme) {
        boolean zBooleanValue;
        boolean zLIZ = C192240102p.LIZ(aweme);
        InteractionIconOptExperiment.LIZ.getClass();
        Boolean boolLIZ = ((C2062107vk) InteractionIconOptExperiment.LIZJ.getValue()).LIZ();
        if (boolLIZ != null) {
            zBooleanValue = boolLIZ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zLIZ) {
            if (zBooleanValue) {
                return R.drawable.__res_0x7f08143f;
            }
            return R.drawable.__res_0x7f081440;
        }
        if (zBooleanValue) {
            return R.drawable.__res_0x7f08143e;
        }
        return -1;
    }
}
