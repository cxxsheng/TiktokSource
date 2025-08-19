package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.VideoCondition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13MW extends C13MY {
    public C13MW(int i) {
        super(i);
    }

    @Override // X.C13MY
    public final C13MZ LIZIZ(C20038913Ma request, C13MZ result) {
        VideoCondition videoCondition;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        int i = this.LIZ;
        if (i != 1) {
            if (i == 2) {
                videoCondition = PlayerSettingCenter.getSharpenStrategyConfig().getVideoCondition();
            }
            result.LIZ(this.LIZ, 4);
            return result;
        }
        videoCondition = PlayerSettingCenter.getSrStrategyConfig().getVideoCondition();
        if (videoCondition != null) {
            int iLIZIZ = C20039313Me.LIZIZ(videoCondition, request.LIZJ);
            if (iLIZIZ != 100) {
                result.LIZ(this.LIZ, iLIZIZ);
            }
            return result;
        }
        result.LIZ(this.LIZ, 4);
        return result;
    }
}
