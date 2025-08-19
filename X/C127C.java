package X;

import com.bytedance.gamecp.cloudgame_impl.hybrid.CgLynxLayoutGravity;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.127C, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127C {
    public static CgLynxLayoutGravity LIZ(String str) {
        CgLynxLayoutGravity next;
        Iterator<CgLynxLayoutGravity> it = CgLynxLayoutGravity.getEntries().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getValue(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }
}
