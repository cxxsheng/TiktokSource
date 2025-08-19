package X;

import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19821012a5 {
    public C19821112a6 LIZ;

    public final void LIZ(C19821112a6 popViewShowingMsg) {
        Intrinsics.checkNotNullParameter(popViewShowingMsg, "popViewShowingMsg");
        this.LIZ = popViewShowingMsg;
        Lazy lazy = PopViewShowingManager.LIZ;
        PopViewShowingManager.LJFF(popViewShowingMsg.LIZJ, new C856290Xbk(System.currentTimeMillis(), popViewShowingMsg.LIZJ, popViewShowingMsg.LIZLLL, false, new WeakReference(popViewShowingMsg.LIZIZ())));
    }
}
