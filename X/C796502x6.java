package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.streak.pet.vh.BaseNoticeCardViewHolder;
import com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetElfCardViewHolder;
import com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardArgeeViewHolder;
import com.ss.android.ugc.aweme.im.streak.pet.vh.FlamePetSynopsisCardSendViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C796502x6 {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        int i2 = i + 1;
        linkedHashMap.put(C1703990uKo.class, new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
        Integer numValueOf = Integer.valueOf(i);
        AbstractC1704780uM5<C1704010uKq> abstractC1704780uM5 = new AbstractC1704780uM5<C1704010uKq>() { // from class: X.0uKp
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d9;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseNoticeCardViewHolder<C1703990uKo>(itemView) { // from class: X.0uKq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i2);
        AbstractC1704780uM5<C1704010uKq> abstractC1704780uM52 = new AbstractC1704780uM5<C1704010uKq>() { // from class: X.0uKp
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19d9;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(final View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseNoticeCardViewHolder<C1703990uKo>(itemView) { // from class: X.0uKq
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(i), "FlameCardData");
        linkedHashMap2.put(Integer.valueOf(i2), "FlameCardData");
        int i3 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i3;
        int i4 = i3 + 1;
        linkedHashMap.put(C1703980uKn.class, new Pair(Integer.valueOf(i3), Integer.valueOf(i4)));
        Integer numValueOf3 = Integer.valueOf(i3);
        AbstractC1704780uM5<FlamePetElfCardViewHolder> abstractC1704780uM53 = new AbstractC1704780uM5<FlamePetElfCardViewHolder>() { // from class: X.0uKr
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1998;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetElfCardViewHolder(itemView);
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i4);
        AbstractC1704780uM5<FlamePetElfCardViewHolder> abstractC1704780uM54 = new AbstractC1704780uM5<FlamePetElfCardViewHolder>() { // from class: X.0uKr
            @Override // X.AbstractC1704780uM5, X.InterfaceC1704800uM7
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1998;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetElfCardViewHolder(itemView);
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(i3), "FlamePetElfCardData");
        linkedHashMap2.put(Integer.valueOf(i4), "FlamePetElfCardData");
        int i5 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i5;
        int i6 = i5 + 1;
        linkedHashMap.put(C1703840uKZ.class, new Pair(Integer.valueOf(i5), Integer.valueOf(i6)));
        Integer numValueOf5 = Integer.valueOf(i5);
        AbstractC1704780uM5<FlamePetSynopsisCardArgeeViewHolder> abstractC1704780uM55 = new AbstractC1704780uM5<FlamePetSynopsisCardArgeeViewHolder>() { // from class: X.0v5V
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1997;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(146);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetSynopsisCardArgeeViewHolder(itemView);
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i6);
        AbstractC1704780uM5<FlamePetSynopsisCardArgeeViewHolder> abstractC1704780uM56 = new AbstractC1704780uM5<FlamePetSynopsisCardArgeeViewHolder>() { // from class: X.0v5V
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1997;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(146);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetSynopsisCardArgeeViewHolder(itemView);
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(i5), "FlamePetSynopsisCardArgeeData");
        linkedHashMap2.put(Integer.valueOf(i6), "FlamePetSynopsisCardArgeeData");
        int i7 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i7;
        int i8 = i7 + 1;
        linkedHashMap.put(C1703850uKa.class, new Pair(Integer.valueOf(i7), Integer.valueOf(i8)));
        Integer numValueOf7 = Integer.valueOf(i7);
        AbstractC1704780uM5<FlamePetSynopsisCardSendViewHolder> abstractC1704780uM57 = new AbstractC1704780uM5<FlamePetSynopsisCardSendViewHolder>() { // from class: X.0v5W
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1997;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(146);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetSynopsisCardSendViewHolder(itemView);
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf7, abstractC1704780uM57);
        Integer numValueOf8 = Integer.valueOf(i8);
        AbstractC1704780uM5<FlamePetSynopsisCardSendViewHolder> abstractC1704780uM58 = new AbstractC1704780uM5<FlamePetSynopsisCardSendViewHolder>() { // from class: X.0v5W
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1997;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(146);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new FlamePetSynopsisCardSendViewHolder(itemView);
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf8, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(i7), "FlamePetSynopsisCardData");
        linkedHashMap2.put(Integer.valueOf(i8), "FlamePetSynopsisCardData");
    }
}
