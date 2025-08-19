package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0be2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985550be2 implements InterfaceC985600be7 {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final ViewGroup LIZJ;
    public final NearbyPageType LIZLLL;
    public C2Feed LJ;
    public C1003410c6q LJFF;

    @Override // X.InterfaceC985600be7
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC985600be7
    public final void LIZJ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC985600be7
    public final RecyclerView getRecyclerView() {
        C2Feed c2Feed = this.LJ;
        if (c2Feed != null) {
            return c2Feed.getRecyclerView();
        }
        return null;
    }

    @Override // X.InterfaceC985600be7
    public final void onDataChanged() {
        OScrollStateHelper oScrollStateHelper;
        C2Feed c2Feed = this.LJ;
        if (c2Feed != null && (oScrollStateHelper = c2Feed.o) != null) {
            oScrollStateHelper.LIZLLL(CardContextState.TriggerReason.DATA_CHANGE);
        }
    }

    @Override // X.InterfaceC985600be7
    public final void update(List<? extends NearbyC2CardData> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        C2Feed c2Feed = this.LJ;
        if (c2Feed != null) {
            C2Feed.feed$default(c2Feed, list, false, false, false, 0, 30, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C985550be2(X.C985570be4 r18) {
        /*
            r17 = this;
            java.lang.String r0 = "builder"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r3 = r17
            r3.<init>()
            X.0bKt r7 = r1.LIZ
            android.content.Context r0 = r1.LIZIZ
            r3.LIZ = r0
            androidx.lifecycle.LifecycleOwner r0 = r1.LIZLLL
            r3.LIZIZ = r0
            android.view.ViewGroup r4 = r1.LIZJ
            r3.LIZJ = r4
            X.0beE r11 = r1.LJFF
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r1.LJ
            if (r0 != 0) goto L22
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
        L22:
            r3.LIZLLL = r0
            X.0c6r r6 = r1.LJI
            X.0bff r5 = r1.LJII
            if (r4 == 0) goto Lc7
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed$Companion r2 = com.ss.android.ugc.aweme.o.c2feed.core.C2Feed.Companion
            kotlin.jvm.internal.ALambdaS930S0100000_46 r1 = new kotlin.jvm.internal.ALambdaS930S0100000_46
            r0 = 78
            r1.<init>(r3, r0)
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r2 = r2.withConfig(r4, r1)
            if (r11 == 0) goto L51
            X.0c6q r4 = new X.0c6q
            int r0 = r11.LIZJ
            int r1 = com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LJ(r0)
            int r0 = r11.LIZLLL
            com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LJ(r0)
            int r0 = r11.LJ
            int r0 = com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LJ(r0)
            r4.<init>(r1, r0, r6, r5)
            r3.LJFF = r4
        L51:
            androidx.recyclerview.widget.RecyclerView r6 = r2.getRecyclerView()
            if (r6 == 0) goto Lc8
            r0 = 2
            r6.setOverScrollMode(r0)
            r5 = 0
            r6.setClipToPadding(r5)
            X.0c6q r0 = r3.LJFF
            if (r0 == 0) goto L66
            r6.addItemDecoration(r0)
        L66:
            if (r11 == 0) goto Lac
            int r0 = r11.LIZJ
            float r0 = (float) r0
            r4 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r4
            int r1 = com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LIZLLL(r0)
            int r0 = r11.LIZJ
            float r0 = (float) r0
            float r0 = r0 / r4
            int r0 = com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt.LIZLLL(r0)
            r6.setPadding(r1, r5, r0, r5)
        L7d:
            if (r7 == 0) goto Lac
            X.0bec r6 = new X.0bec
            r8 = 0
            X.0biC r9 = new X.0biC
            r9.<init>()
            androidx.recyclerview.widget.RecyclerView r13 = r3.getRecyclerView()
            r16 = 3818(0xeea, float:5.35E-42)
            r10 = r8
            r12 = r8
            r14 = r8
            r15 = r8
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            X.0bfq r0 = new X.0bfq
            r0.<init>(r11)
            r2.addCard(r0)
            X.0bg4 r0 = new X.0bg4
            r0.<init>(r6, r11)
            r2.addCard(r0)
            X.0bg6 r0 = new X.0bg6
            r0.<init>(r6, r11)
            r2.addCard(r0)
        Lac:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            X.0beA r0 = new X.0beA
            r0.<init>()
            r1.add(r0)
            r6 = 0
            r10 = 30
            r11 = 0
            r7 = r6
            r8 = r6
            r9 = r6
            r4 = r2
            r5 = r1
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed.feed$default(r4, r5, r6, r7, r8, r9, r10, r11)
            r3.LJ = r2
        Lc7:
            return
        Lc8:
            if (r11 == 0) goto Lac
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985550be2.<init>(X.0be4):void");
    }
}
