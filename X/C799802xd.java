package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatPrivateReceiveViewHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C799802xd {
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
        linkedHashMap.put(C1705190uMk.class, new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
        Integer numValueOf = Integer.valueOf(i);
        AbstractC1704780uM5<IncentiveChatGroupInviteViewHolder> abstractC1704780uM5 = new AbstractC1704780uM5<IncentiveChatGroupInviteViewHolder>() { // from class: X.0v5X
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1968;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatGroupInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i2);
        AbstractC1704780uM5<IncentiveChatGroupInviteViewHolder> abstractC1704780uM52 = new AbstractC1704780uM5<IncentiveChatGroupInviteViewHolder>() { // from class: X.0v5X
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1968;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatGroupInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(i), "IncentiveChatGroupInviteData");
        linkedHashMap2.put(Integer.valueOf(i2), "IncentiveChatGroupInviteData");
        int i3 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i3;
        int i4 = i3 + 1;
        linkedHashMap.put(C0MM7.class, new Pair(Integer.valueOf(i3), Integer.valueOf(i4)));
        Integer numValueOf3 = Integer.valueOf(i3);
        AbstractC1704780uM5<IncentiveChatGroupReceiveViewHolder> abstractC1704780uM53 = new AbstractC1704780uM5<IncentiveChatGroupReceiveViewHolder>() { // from class: X.0v5Y
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1969;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatGroupReceiveViewHolder(itemView);
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i4);
        AbstractC1704780uM5<IncentiveChatGroupReceiveViewHolder> abstractC1704780uM54 = new AbstractC1704780uM5<IncentiveChatGroupReceiveViewHolder>() { // from class: X.0v5Y
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1969;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatGroupReceiveViewHolder(itemView);
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(i3), "IncentiveChatGroupReceiveData");
        linkedHashMap2.put(Integer.valueOf(i4), "IncentiveChatGroupReceiveData");
        int i5 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i5;
        int i6 = i5 + 1;
        linkedHashMap.put(C1705200uMl.class, new Pair(Integer.valueOf(i5), Integer.valueOf(i6)));
        Integer numValueOf5 = Integer.valueOf(i5);
        AbstractC1704780uM5<IncentiveChatPrivateInviteViewHolder> abstractC1704780uM55 = new AbstractC1704780uM5<IncentiveChatPrivateInviteViewHolder>() { // from class: X.0uN1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196a;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatPrivateInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i6);
        AbstractC1704780uM5<IncentiveChatPrivateInviteViewHolder> abstractC1704780uM56 = new AbstractC1704780uM5<IncentiveChatPrivateInviteViewHolder>() { // from class: X.0uN1
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196a;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatPrivateInviteViewHolder(itemView);
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(i5), "IncentiveChatPrivateInviteData");
        linkedHashMap2.put(Integer.valueOf(i6), "IncentiveChatPrivateInviteData");
        int i7 = C795202wt.LIZ + 2;
        C795202wt.LIZ = i7;
        int i8 = i7 + 1;
        linkedHashMap.put(C0MM5.class, new Pair(Integer.valueOf(i7), Integer.valueOf(i8)));
        Integer numValueOf7 = Integer.valueOf(i7);
        AbstractC1704780uM5<IncentiveChatPrivateReceiveViewHolder> abstractC1704780uM57 = new AbstractC1704780uM5<IncentiveChatPrivateReceiveViewHolder>() { // from class: X.0uMz
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatPrivateReceiveViewHolder(itemView);
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf7, abstractC1704780uM57);
        Integer numValueOf8 = Integer.valueOf(i8);
        AbstractC1704780uM5<IncentiveChatPrivateReceiveViewHolder> abstractC1704780uM58 = new AbstractC1704780uM5<IncentiveChatPrivateReceiveViewHolder>() { // from class: X.0uMz
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d196b;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(138);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new IncentiveChatPrivateReceiveViewHolder(itemView);
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf8, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(i7), "IncentiveChatPrivateReceiveData");
        linkedHashMap2.put(Integer.valueOf(i8), "IncentiveChatPrivateReceiveData");
    }
}
