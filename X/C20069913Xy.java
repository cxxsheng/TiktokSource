package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20069913Xy {
    public int LIZ = -1;
    public String LIZIZ = "";
    public final ArrayList<Integer> LIZJ = new ArrayList<>();
    public final /* synthetic */ C20069813Xx LIZLLL;

    public C20069913Xy(C20069813Xx c20069813Xx) {
        this.LIZLLL = c20069813Xx;
    }

    public final void LIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.LIZJ.size() > 0) {
            InterfaceC20049613Qd interfaceC20049613Qd = this.LIZLLL.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnginePlaybackTimeHelper: ");
            sb.append(this.LIZIZ);
            sb.append(": ");
            sb.append(reason);
            sb.append(" -> ");
            sb.append(this.LIZ);
            sb.append(", ");
            sb.append(this.LIZJ);
            SimRadar.keyScan(interfaceC20049613Qd, StringBuilderCache.release(sb), new Object[0]);
            this.LIZJ.clear();
        }
    }
}
