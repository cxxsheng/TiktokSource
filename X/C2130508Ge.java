package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.DislikeAction4FriendExperiment;
import com.ss.android.ugc.aweme.experiment.LongPressPanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2130508Ge {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(LongPressPanelType type, Aweme aweme, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C2130608Gf.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if ((((Number) DislikeAction4FriendExperiment.LIZ.getValue()).intValue() & 4) != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isPanelNewEnable: ");
                    sb.append(z);
                    CrashlyticsWrapper.log("DislikeAction4FriendExperiment", StringBuilderCache.release(sb));
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                if ((((Number) DislikeAction4FriendExperiment.LIZ.getValue()).intValue() & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isPanelSocialEnable: ");
                sb2.append(z);
                CrashlyticsWrapper.log("DislikeAction4FriendExperiment", StringBuilderCache.release(sb2));
            }
        } else {
            if ((((Number) DislikeAction4FriendExperiment.LIZ.getValue()).intValue() & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("isPanelDefaultEnable: ");
            sb3.append(z);
            CrashlyticsWrapper.log("DislikeAction4FriendExperiment", StringBuilderCache.release(sb3));
        }
        if (!z || !C2002007m3.LIZ(aweme) || C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity()) || Intrinsics.areEqual(str, "others_homepage")) {
            return false;
        }
        return true;
    }
}
