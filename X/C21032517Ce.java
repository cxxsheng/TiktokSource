package X;

import com.bytedance.android.live.revlink.impl.multianchor.player.utils.LiveType;
import com.bytedance.android.livesdk.revenue.room.RevLiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21032517Ce {
    public static final LiveType LIZ(C17NH c17nh) {
        Intrinsics.checkNotNullParameter(c17nh, "<this>");
        if (c17nh != LiveMode.THIRD_PARTY && c17nh != RevLiveMode.THIRD_PARTY) {
            if (c17nh != LiveMode.VIDEO && c17nh != RevLiveMode.VIDEO) {
                if (c17nh != LiveMode.MEDIA && c17nh != RevLiveMode.MEDIA) {
                    if (c17nh != LiveMode.AUDIO && c17nh != RevLiveMode.AUDIO) {
                        if (c17nh == LiveMode.SCREEN_RECORD) {
                            return LiveType.SCREEN_RECORD;
                        }
                        return LiveType.OTHERS;
                    }
                    return LiveType.AUDIO;
                }
                return LiveType.VIDEO;
            }
            return LiveType.VIDEO;
        }
        return LiveType.PC_LIVE;
    }
}
