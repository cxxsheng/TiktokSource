package X;

import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.PlayBackgroundRightStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195071Aoo {
    public static PlayBackgroundRightStatus LIZ(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return PlayBackgroundRightStatus.HAS_BACKGROUND_PLAY_COPYRIGHT;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            return PlayBackgroundRightStatus.HAS_FOREGROUND_PLAY_COPYRIGHT;
        }
        return null;
    }
}
