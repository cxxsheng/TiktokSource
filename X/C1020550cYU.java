package X;

import com.ss.android.ugc.aweme.experiment.LiveAdvancedInitOpt;
import com.ss.android.ugc.aweme.lego.business.live.LiveAdvancedInitCondition;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0cYU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020550cYU {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ(int i) {
        if (i == 0) {
            if (!LiveAdvancedInitOpt.LIZ()) {
                return;
            }
        } else if (i == 1) {
            if (!((Boolean) LiveAdvancedInitOpt.LIZIZ.getValue()).booleanValue()) {
                return;
            }
        } else if (i != 2 || !((Boolean) LiveAdvancedInitOpt.LIZJ.getValue()).booleanValue()) {
            return;
        }
        LiveAdvancedInitCondition.INSTANCE.active();
    }
}
