package X;

import com.ss.android.ugc.aweme.hotspot.data.HotSpotRequestType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320520kMJ {
    public final int LIZ;
    public final HotSpotRequestType LIZIZ;

    public C1320520kMJ(int i, HotSpotRequestType type, int i2) {
        String hotword;
        i = (i2 & 2) != 0 ? 0 : i;
        if ((i2 & 4) != 0) {
            hotword = "";
        } else {
            hotword = null;
        }
        type = (i2 & 8) != 0 ? HotSpotRequestType.NORMAL_VIDEO_LIST : type;
        Intrinsics.checkNotNullParameter(hotword, "hotword");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = i;
        this.LIZIZ = type;
    }
}
