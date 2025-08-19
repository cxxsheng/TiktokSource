package X;

import Y.ACallableS399S0100000_12;
import com.ss.android.ugc.aweme.im.abtest.IMRedundantNoticeOffline;
import com.ss.android.ugc.aweme.im.abtest.IMSleepNoticeDisplayExperiment;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MRL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MRL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!IMRedundantNoticeOffline.LIZ() && ((Boolean) IMSleepNoticeDisplayExperiment.LIZ.getValue()).booleanValue()) {
            ImTask.callInBackground("UserSleepRemindHelper_addSleepRemindNoticeMessage", new ACallableS399S0100000_12(list, (List<? extends MediaModel>) 54));
        }
    }
}
