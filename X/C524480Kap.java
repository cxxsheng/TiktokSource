package X;

import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Kap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524480Kap {
    @JvmStatic
    public static EcTaskStatus LIZ(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    return EcTaskStatus.IDLE;
                }
                return EcTaskStatus.FAILED;
            }
            return EcTaskStatus.PAUSED;
        }
        return EcTaskStatus.RUNNING;
    }
}
