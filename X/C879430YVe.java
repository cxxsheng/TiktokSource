package X;

import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;

/* renamed from: X.0YVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879430YVe {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str, String str2) {
        if (!ClickVideoPreOptExperiment.LIZIZ(str)) {
            VideoPreLoadHelper.LIZ(aweme);
            return;
        }
        if (str2 != null) {
            String str3 = C1693360u3f.LIZ;
            C1693360u3f.LIZ = str2;
        }
        C1690690tzM.LIZJ().getClass();
        C20073913Zm.LIZJ(aweme, str, null, DPlayerFeedUtilsKt.LJI());
    }
}
