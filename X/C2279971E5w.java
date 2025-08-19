package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips2.RipsCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2279971E5w {
    public View LIZ;
    public InterfaceC1738350vEE LIZIZ;
    public boolean LIZJ;
    public final C2279881E5n LIZLLL;
    public final RipsCore LJ;

    public void LIZJ() {
        this.LIZLLL.LIZ.onBootFinished();
    }

    public final InterfaceC1738350vEE LIZ() {
        InterfaceC1738350vEE interfaceC1738350vEE = this.LIZIZ;
        if (interfaceC1738350vEE != null) {
            return interfaceC1738350vEE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ripsLogic should not be null, this is ");
        sb.append(this.LIZLLL.LIZ);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public final View LIZIZ() {
        View view = this.LIZ;
        if (view != null) {
            return view;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view should not be null, this is ");
        sb.append(this.LIZLLL.LIZ);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    public C2279971E5w(C2279881E5n metaInfo, RipsCore ripsCore) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(ripsCore, "ripsCore");
        this.LIZLLL = metaInfo;
        this.LJ = ripsCore;
    }
}
