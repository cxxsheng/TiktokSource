package X;

import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcItemStatus;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Kho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528810Kho {
    @JvmStatic
    public static EcItemStatus LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return EcItemStatus.DONE;
                        }
                        return EcItemStatus.FAILED;
                    }
                    return EcItemStatus.CANCEL;
                }
                return EcItemStatus.PAUSED;
            }
            return EcItemStatus.RUNNING;
        }
        return EcItemStatus.IDLE;
    }
}
