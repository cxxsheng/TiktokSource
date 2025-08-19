package X;

import android.content.res.Resources;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.card.PetFansRedPacketViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.card.ShareRedPacketViewHolder;
import com.ss.android.ugc.aweme.fund.transfer.card.GroupSplitBillViewHolder;
import com.ss.android.ugc.aweme.fund.transfer.card.TransferGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketFaceToFaceContent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703940uKj {
    public static final Map<Class<?>, Pair<Integer, Integer>> LIZ;
    public static final Map<Integer, String> LIZIZ;
    public static final Map<Integer, AbstractC578430Mfe<?>> LIZJ;

    public static int LIZ() {
        int i = C795202wt.LIZ + 2;
        C795202wt.LIZ = i;
        return i;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LIZIZ = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LIZJ = linkedHashMap3;
        int iLIZ = LIZ();
        int i = iLIZ + 1;
        linkedHashMap.put(C1703810uKW.class, new Pair(Integer.valueOf(iLIZ), Integer.valueOf(i)));
        Integer numValueOf = Integer.valueOf(iLIZ);
        AbstractC1704780uM5<PetFansRedPacketViewHolder> abstractC1704780uM5 = new AbstractC1704780uM5<PetFansRedPacketViewHolder>() { // from class: X.0uKk
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1999;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(139);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new PetFansRedPacketViewHolder(itemView);
            }
        };
        abstractC1704780uM5.LIZ = true;
        linkedHashMap3.put(numValueOf, abstractC1704780uM5);
        Integer numValueOf2 = Integer.valueOf(i);
        AbstractC1704780uM5<PetFansRedPacketViewHolder> abstractC1704780uM52 = new AbstractC1704780uM5<PetFansRedPacketViewHolder>() { // from class: X.0uKk
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1999;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(139);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new PetFansRedPacketViewHolder(itemView);
            }
        };
        abstractC1704780uM52.LIZ = false;
        linkedHashMap3.put(numValueOf2, abstractC1704780uM52);
        linkedHashMap2.put(Integer.valueOf(iLIZ), "PetFansRedPacketData");
        linkedHashMap2.put(Integer.valueOf(i), "PetFansRedPacketData");
        int iLIZ2 = LIZ();
        int i2 = iLIZ2 + 1;
        linkedHashMap.put(C1703830uKY.class, new Pair(Integer.valueOf(iLIZ2), Integer.valueOf(i2)));
        Integer numValueOf3 = Integer.valueOf(iLIZ2);
        AbstractC1704780uM5<C1707390uQI> abstractC1704780uM53 = new AbstractC1704780uM5<C1707390uQI>() { // from class: X.0uKl
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a1;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707390uQI(itemView);
            }
        };
        abstractC1704780uM53.LIZ = true;
        linkedHashMap3.put(numValueOf3, abstractC1704780uM53);
        Integer numValueOf4 = Integer.valueOf(i2);
        AbstractC1704780uM5<C1707390uQI> abstractC1704780uM54 = new AbstractC1704780uM5<C1707390uQI>() { // from class: X.0uKl
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a1;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C1707390uQI(itemView);
            }
        };
        abstractC1704780uM54.LIZ = false;
        linkedHashMap3.put(numValueOf4, abstractC1704780uM54);
        linkedHashMap2.put(Integer.valueOf(iLIZ2), "RedPacketExchangeData");
        linkedHashMap2.put(Integer.valueOf(i2), "RedPacketExchangeData");
        int iLIZ3 = LIZ();
        int i3 = iLIZ3 + 1;
        linkedHashMap.put(C1703890uKe.class, new Pair(Integer.valueOf(iLIZ3), Integer.valueOf(i3)));
        Integer numValueOf5 = Integer.valueOf(iLIZ3);
        AbstractC1704780uM5<C1703770uKS> abstractC1704780uM55 = new AbstractC1704780uM5<C1703770uKS>() { // from class: X.0uKg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703890uKe>(itemView) { // from class: X.0uKS
                    public String b5;

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int r4() {
                        return R.drawable.im_msg_red_packet_open_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void p4() {
                        RedPacketFaceToFaceContent redPacketFaceToFaceContent;
                        BaseContent baseContent = this.C1;
                        String bottomTitle = null;
                        if ((baseContent instanceof RedPacketFaceToFaceContent) && (redPacketFaceToFaceContent = (RedPacketFaceToFaceContent) baseContent) != null) {
                            bottomTitle = redPacketFaceToFaceContent.getBottomTitle();
                        }
                        this.b5 = bottomTitle;
                        if (IMExtensionsKt.isNonNullOrEmpty(bottomTitle)) {
                            DmtTextView dmtTextView = this.Q4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(this.b5);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView2 = this.Q4;
                        if (dmtTextView2 == null) {
                            return;
                        }
                        dmtTextView2.setText(R.string.__res_0x7f1147df);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void w4(Message message, BaseRedPacketContent content) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(message, "message");
                        Intrinsics.checkNotNullParameter(content, "content");
                        super.w4(message, content);
                        DmtTextView dmtTextView = this.O4;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM55.LIZ = true;
        linkedHashMap3.put(numValueOf5, abstractC1704780uM55);
        Integer numValueOf6 = Integer.valueOf(i3);
        AbstractC1704780uM5<C1703770uKS> abstractC1704780uM56 = new AbstractC1704780uM5<C1703770uKS>() { // from class: X.0uKg
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703890uKe>(itemView) { // from class: X.0uKS
                    public String b5;

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int r4() {
                        return R.drawable.im_msg_red_packet_open_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void p4() {
                        RedPacketFaceToFaceContent redPacketFaceToFaceContent;
                        BaseContent baseContent = this.C1;
                        String bottomTitle = null;
                        if ((baseContent instanceof RedPacketFaceToFaceContent) && (redPacketFaceToFaceContent = (RedPacketFaceToFaceContent) baseContent) != null) {
                            bottomTitle = redPacketFaceToFaceContent.getBottomTitle();
                        }
                        this.b5 = bottomTitle;
                        if (IMExtensionsKt.isNonNullOrEmpty(bottomTitle)) {
                            DmtTextView dmtTextView = this.Q4;
                            if (dmtTextView != null) {
                                dmtTextView.setText(this.b5);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView2 = this.Q4;
                        if (dmtTextView2 == null) {
                            return;
                        }
                        dmtTextView2.setText(R.string.__res_0x7f1147df);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void w4(Message message, BaseRedPacketContent content) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(message, "message");
                        Intrinsics.checkNotNullParameter(content, "content");
                        super.w4(message, content);
                        DmtTextView dmtTextView = this.O4;
                        if (dmtTextView != null) {
                            dmtTextView.setVisibility(8);
                        }
                    }
                };
            }
        };
        abstractC1704780uM56.LIZ = false;
        linkedHashMap3.put(numValueOf6, abstractC1704780uM56);
        linkedHashMap2.put(Integer.valueOf(iLIZ3), "RedPacketFaceToFaceData");
        linkedHashMap2.put(Integer.valueOf(i3), "RedPacketFaceToFaceData");
        int iLIZ4 = LIZ();
        int i4 = iLIZ4 + 1;
        linkedHashMap.put(C1703900uKf.class, new Pair(Integer.valueOf(iLIZ4), Integer.valueOf(i4)));
        Integer numValueOf7 = Integer.valueOf(iLIZ4);
        AbstractC1704780uM5<C1703730uKO> abstractC1704780uM57 = new AbstractC1704780uM5<C1703730uKO>() { // from class: X.0uKh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703900uKf>(itemView) { // from class: X.0uKO
                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int r4() {
                        return R.drawable.im_msg_red_packet_open_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int s4() {
                        return R.drawable.im_msg_red_packet_password_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int t4() {
                        return R.string.__res_0x7f1147e0;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void o4(BaseRedPacketContent content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        if (Intrinsics.areEqual(content.isShootType(), Boolean.TRUE)) {
                            PlatformAbility.LIZIZ.getCamera().LJIILL();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void v4(DmtTextView dmtTextView, int i5) throws Resources.NotFoundException {
                        String string;
                        if (dmtTextView != null) {
                            try {
                                Resources resources = dmtTextView.getResources();
                                if (resources != null) {
                                    string = resources.getString(i5);
                                } else {
                                    string = null;
                                }
                                dmtTextView.setText(string);
                            } catch (Resources.NotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red37", "seredpac2state", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM57.LIZ = true;
        linkedHashMap3.put(numValueOf7, abstractC1704780uM57);
        Integer numValueOf8 = Integer.valueOf(i4);
        AbstractC1704780uM5<C1703730uKO> abstractC1704780uM58 = new AbstractC1704780uM5<C1703730uKO>() { // from class: X.0uKh
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(140);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703900uKf>(itemView) { // from class: X.0uKO
                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int r4() {
                        return R.drawable.im_msg_red_packet_open_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int s4() {
                        return R.drawable.im_msg_red_packet_password_spring;
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final int t4() {
                        return R.string.__res_0x7f1147e0;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void o4(BaseRedPacketContent content) {
                        Intrinsics.checkNotNullParameter(content, "content");
                        if (Intrinsics.areEqual(content.isShootType(), Boolean.TRUE)) {
                            PlatformAbility.LIZIZ.getCamera().LJIILL();
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.fund.redpacket.card.BaseRedPacketNewStyleViewHolder
                    public final void v4(DmtTextView dmtTextView, int i5) throws Resources.NotFoundException {
                        String string;
                        if (dmtTextView != null) {
                            try {
                                Resources resources = dmtTextView.getResources();
                                if (resources != null) {
                                    string = resources.getString(i5);
                                } else {
                                    string = null;
                                }
                                dmtTextView.setText(string);
                            } catch (Resources.NotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.car.red37", "seredpac2state", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                            }
                        }
                    }
                };
            }
        };
        abstractC1704780uM58.LIZ = false;
        linkedHashMap3.put(numValueOf8, abstractC1704780uM58);
        linkedHashMap2.put(Integer.valueOf(iLIZ4), "RedPacketNewStyleSpringGroupData");
        linkedHashMap2.put(Integer.valueOf(i4), "RedPacketNewStyleSpringGroupData");
        int iLIZ5 = LIZ();
        int i5 = iLIZ5 + 1;
        linkedHashMap.put(C1703880uKd.class, new Pair(Integer.valueOf(iLIZ5), Integer.valueOf(i5)));
        Integer numValueOf9 = Integer.valueOf(iLIZ5);
        AbstractC1704780uM5<C1703740uKP> abstractC1704780uM59 = new AbstractC1704780uM5<C1703740uKP>() { // from class: X.0uKi
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(74);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703880uKd>(itemView) { // from class: X.0uKP
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM59.LIZ = true;
        linkedHashMap3.put(numValueOf9, abstractC1704780uM59);
        Integer numValueOf10 = Integer.valueOf(i5);
        AbstractC1704780uM5<C1703740uKP> abstractC1704780uM510 = new AbstractC1704780uM5<C1703740uKP>() { // from class: X.0uKi
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19a2;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(74);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new BaseRedPacketNewStyleViewHolder<C1703880uKd>(itemView) { // from class: X.0uKP
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(itemView);
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                    }
                };
            }
        };
        abstractC1704780uM510.LIZ = false;
        linkedHashMap3.put(numValueOf10, abstractC1704780uM510);
        linkedHashMap2.put(Integer.valueOf(iLIZ5), "RedPacketNewStyleData");
        linkedHashMap2.put(Integer.valueOf(i5), "RedPacketNewStyleData");
        int iLIZ6 = LIZ();
        int i6 = iLIZ6 + 1;
        linkedHashMap.put(C1703870uKc.class, new Pair(Integer.valueOf(iLIZ6), Integer.valueOf(i6)));
        Integer numValueOf11 = Integer.valueOf(iLIZ6);
        AbstractC1704780uM5<ShareRedPacketViewHolder> abstractC1704780uM511 = new AbstractC1704780uM5<ShareRedPacketViewHolder>() { // from class: X.0uKm
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(74);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (C962810b3M.LIZIZ()) {
                    return R.layout.__res_0x7f0d19c3;
                }
                return R.layout.__res_0x7f0d19c2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareRedPacketViewHolder(itemView);
            }
        };
        abstractC1704780uM511.LIZ = true;
        linkedHashMap3.put(numValueOf11, abstractC1704780uM511);
        Integer numValueOf12 = Integer.valueOf(i6);
        AbstractC1704780uM5<ShareRedPacketViewHolder> abstractC1704780uM512 = new AbstractC1704780uM5<ShareRedPacketViewHolder>() { // from class: X.0uKm
            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(74);
            }

            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                if (C962810b3M.LIZIZ()) {
                    return R.layout.__res_0x7f0d19c3;
                }
                return R.layout.__res_0x7f0d19c2;
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new ShareRedPacketViewHolder(itemView);
            }
        };
        abstractC1704780uM512.LIZ = false;
        linkedHashMap3.put(numValueOf12, abstractC1704780uM512);
        linkedHashMap2.put(Integer.valueOf(iLIZ6), "ShareRedPacketData");
        linkedHashMap2.put(Integer.valueOf(i6), "ShareRedPacketData");
        int iLIZ7 = LIZ();
        int i7 = iLIZ7 + 1;
        linkedHashMap.put(C0MRV.class, new Pair(Integer.valueOf(iLIZ7), Integer.valueOf(i7)));
        Integer numValueOf13 = Integer.valueOf(iLIZ7);
        AbstractC1704780uM5<GroupSplitBillViewHolder> abstractC1704780uM513 = new AbstractC1704780uM5<GroupSplitBillViewHolder>() { // from class: X.0Me5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1963;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(151);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupSplitBillViewHolder(itemView);
            }
        };
        abstractC1704780uM513.LIZ = true;
        linkedHashMap3.put(numValueOf13, abstractC1704780uM513);
        Integer numValueOf14 = Integer.valueOf(i7);
        AbstractC1704780uM5<GroupSplitBillViewHolder> abstractC1704780uM514 = new AbstractC1704780uM5<GroupSplitBillViewHolder>() { // from class: X.0Me5
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1963;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(151);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new GroupSplitBillViewHolder(itemView);
            }
        };
        abstractC1704780uM514.LIZ = false;
        linkedHashMap3.put(numValueOf14, abstractC1704780uM514);
        linkedHashMap2.put(Integer.valueOf(iLIZ7), "GroupSplitBillData");
        linkedHashMap2.put(Integer.valueOf(i7), "GroupSplitBillData");
        int iLIZ8 = LIZ();
        int i8 = iLIZ8 + 1;
        linkedHashMap.put(C572700MRl.class, new Pair(Integer.valueOf(iLIZ8), Integer.valueOf(i8)));
        Integer numValueOf15 = Integer.valueOf(iLIZ8);
        AbstractC1704780uM5<TransferGroupViewHolder> abstractC1704780uM515 = new AbstractC1704780uM5<TransferGroupViewHolder>() { // from class: X.0Me9
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1964;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(149);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TransferGroupViewHolder(itemView);
            }
        };
        abstractC1704780uM515.LIZ = true;
        linkedHashMap3.put(numValueOf15, abstractC1704780uM515);
        Integer numValueOf16 = Integer.valueOf(i8);
        AbstractC1704780uM5<TransferGroupViewHolder> abstractC1704780uM516 = new AbstractC1704780uM5<TransferGroupViewHolder>() { // from class: X.0Me9
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d1964;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(149);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new TransferGroupViewHolder(itemView);
            }
        };
        abstractC1704780uM516.LIZ = false;
        linkedHashMap3.put(numValueOf16, abstractC1704780uM516);
        linkedHashMap2.put(Integer.valueOf(iLIZ8), "TransferGroupData");
        linkedHashMap2.put(Integer.valueOf(i8), "TransferGroupData");
        int iLIZ9 = LIZ();
        int i9 = iLIZ9 + 1;
        linkedHashMap.put(C572630MRe.class, new Pair(Integer.valueOf(iLIZ9), Integer.valueOf(i9)));
        Integer numValueOf17 = Integer.valueOf(iLIZ9);
        AbstractC1704780uM5<C572600MRb> abstractC1704780uM517 = new AbstractC1704780uM5<C572600MRb>() { // from class: X.0MeA
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(135);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C572600MRb(itemView);
            }
        };
        abstractC1704780uM517.LIZ = true;
        linkedHashMap3.put(numValueOf17, abstractC1704780uM517);
        Integer numValueOf18 = Integer.valueOf(i9);
        AbstractC1704780uM5<C572600MRb> abstractC1704780uM518 = new AbstractC1704780uM5<C572600MRb>() { // from class: X.0MeA
            @Override // X.InterfaceC1704800uM7
            public final int getLayoutId() {
                return R.layout.__res_0x7f0d19f0;
            }

            @Override // X.AbstractC1704790uM6
            public final boolean LJ() {
                return C1731250v2m.LIZIZ(135);
            }

            @Override // X.AbstractC1704780uM5
            public final AbstractViewOnClickListenerC1702500uIP LJFF(View itemView) {
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                return new C572600MRb(itemView);
            }
        };
        abstractC1704780uM518.LIZ = false;
        linkedHashMap3.put(numValueOf18, abstractC1704780uM518);
        linkedHashMap2.put(Integer.valueOf(iLIZ9), "TransferData");
        linkedHashMap2.put(Integer.valueOf(i9), "TransferData");
    }
}
