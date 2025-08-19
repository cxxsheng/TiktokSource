package X;

import Y.ARunnableS380S0100000_44;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21453918qs {
    public TTVideoEngine LIZ;
    public final ArrayList<Runnable> LIZIZ = new ArrayList<>();
    public C2351041Gtn LIZJ;

    public C21453918qs(TTVideoEngine tTVideoEngine) {
        this.LIZ = tTVideoEngine;
    }

    public final void LIZ(Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.LIZJ != null) {
            block.invoke();
        } else {
            this.LIZIZ.add(new ARunnableS380S0100000_44(block, 31));
        }
    }

    public final void LIZIZ(C2351041Gtn c2351041Gtn) {
        this.LIZJ = c2351041Gtn;
        if (!this.LIZIZ.isEmpty()) {
            RewardLogUtils.debug("VideoEngineManager execPendingActions() called");
            Iterator it = new ArrayList(this.LIZIZ).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.LIZIZ.clear();
        }
    }
}
