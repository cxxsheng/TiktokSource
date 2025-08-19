package X;

import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C664550PvG extends AbstractC664820Pvh {
    public final C0CI6 LJIIJ;
    public LinkmicPositionItem LJIIJJI;
    public C0CIO LJIIL;
    public C664610PvM LJIILIIL;
    public List<Integer> LJIILJJIL;
    public C315250CHg LJIILL;

    public C664550PvG() {
        throw null;
    }

    public String toString() {
        return this.LJIIJ.LIZ.toString();
    }

    public C664550PvG(C0CI6 mergeData, LinkmicPositionItem linkmicPositionItem, int i) {
        linkmicPositionItem = (i & 2) != 0 ? null : linkmicPositionItem;
        Intrinsics.checkNotNullParameter(mergeData, "mergeData");
        this.LJIIJ = mergeData;
        this.LJIIJJI = linkmicPositionItem;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
    }
}
