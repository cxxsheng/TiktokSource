package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.service.DCardExposureState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007450cDM {
    public DCardExposureState LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardExposureStats(exposureState=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1007450cDM(DCardExposureState exposureState) {
        Intrinsics.checkNotNullParameter(exposureState, "exposureState");
        this.LIZ = exposureState;
    }
}
