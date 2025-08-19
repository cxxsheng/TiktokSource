package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C795102ws {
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
        linkedHashMap.put(C0MWT.class, new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
        Integer numValueOf = Integer.valueOf(i);
        AbstractC1704780uM5<C1725750utu> abstractC1704780uM5 = new AbstractC1704780uM5<C1725750utu>() { // from class: X.0utv
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0utu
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
        AbstractC1704780uM5<C1725750utu> abstractC1704780uM52 = new AbstractC1704780uM5<C1725750utu>() { // from class: X.0utv
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19e8;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TextOnlyViewHolder(itemView) { // from class: X.0utu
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
        linkedHashMap2.put(Integer.valueOf(i), "GroupAssistantAITextData");
        linkedHashMap2.put(Integer.valueOf(i2), "GroupAssistantAITextData");
    }
}
