package X;

import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.cta.BuildReason;
import com.ss.android.ugc.aweme.homepage.cta.model.TopCornerLocation;
import com.ss.android.ugc.aweme.homepage.cta.ui.TopCornerEntranceViewCreator;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20517615Ad {
    public final C20317214Vb LIZ;
    public final TopCornerEntranceViewCreator LIZIZ;
    public final C20518115Ai LIZJ;
    public final Map<String, WeakReference<InterfaceC20517815Af>> LIZLLL;
    public Pair<Integer, Integer> LJ;

    public final void LIZIZ() {
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    public final Map<String, InterfaceC20517815Af> LIZJ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZLLL).entrySet()) {
            Object obj = ((Reference) entry.getValue()).get();
            if (obj != null) {
                linkedHashMap.put(entry.getKey(), obj);
            }
        }
        return linkedHashMap;
    }

    public final InterfaceC20517815Af LIZLLL(String entranceId) {
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Reference reference = (Reference) ((LinkedHashMap) this.LIZLLL).get(entranceId);
        if (reference != null) {
            return (InterfaceC20517815Af) reference.get();
        }
        return null;
    }

    public C20517615Ad(C20317214Vb nodeManager) {
        Intrinsics.checkNotNullParameter(nodeManager, "nodeManager");
        this.LIZ = nodeManager;
        this.LIZIZ = TopCornerEntranceViewCreator.LIZ;
        this.LIZJ = C20518115Ai.LIZ;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = TuplesKt.to(-1, -1);
    }

    public final void LJFF(String entranceId) {
        View view;
        Intrinsics.checkNotNullParameter(entranceId, "entranceId");
        Reference reference = (Reference) ((LinkedHashMap) this.LIZLLL).get(entranceId);
        Object obj = null;
        if (reference != null) {
            obj = (InterfaceC20517815Af) reference.get();
        }
        if ((obj instanceof View) && (view = (View) obj) != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        this.LIZLLL.remove(entranceId);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJ(X.C20317314Vc r26) {
        /*
            Method dump skipped, instructions count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20517615Ad.LJ(X.14Vc):int");
    }

    public final void LIZ(BuildReason buildReason, TopCornerLocation.Position position) {
        int i;
        Intrinsics.checkNotNullParameter(buildReason, "buildReason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildEntranceView: ");
        sb.append(buildReason);
        sb.append(", ");
        sb.append(position);
        Log.i("TopCornerViewManager", StringBuilderCache.release(sb));
        Pair<Integer, Integer> pair = this.LJ;
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        C20317214Vb c20317214Vb = this.LIZ;
        if (position != null && (i = C14VT.LIZ[position.ordinal()]) != -1) {
            if (i != 1) {
                if (i == 2) {
                    iIntValue2 = LJ(c20317214Vb.LIZIZ);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                iIntValue = LJ(c20317214Vb.LIZ);
            }
        } else {
            iIntValue = LJ(c20317214Vb.LIZ);
            iIntValue2 = LJ(c20317214Vb.LIZIZ);
        }
        if (buildReason == BuildReason.REBUILD) {
            if (iIntValue != this.LJ.getFirst().intValue() || iIntValue2 != this.LJ.getSecond().intValue()) {
                Log.i("TopCornerViewManager", "refresh top tab");
                this.LJ = TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    topTabAbility.refreshTabContainer();
                }
            }
        }
    }
}
