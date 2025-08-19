package com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter;

import X.AbstractC664820Pvh;
import X.C0C7H;
import X.C1621630sBy;
import X.C313670CBe;
import X.C313870CBy;
import X.C659310Pmo;
import X.C659320Pmp;
import X.C662760PsN;
import X.C663070Pss;
import X.C663160Pt1;
import X.C663830Pu6;
import X.C664550PvG;
import X.C664680PvT;
import X.InterfaceC314030CCo;
import X.InterfaceC659200Pmd;
import X.InterfaceC659280Pml;
import X.InterfaceC663840Pu7;
import X.InterfaceC664370Puy;
import X.InterfaceC664380Puz;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.chatroom.bl.MessageConstructHelperKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.layer.KtvRoomEmptyMicSeatBasicLayer;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.layer.KtvRoomGuestMicSeatBasicLayer;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvRoomSeatListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements InterfaceC664380Puz, InterfaceC664370Puy {
    public static final int f = C1621630sBy.LIZJ(76.5f);
    public static final int g = C1621630sBy.LIZJ(48.0f);
    public static final int h = C1621630sBy.LIZJ(32.0f);
    public static final int i = C1621630sBy.LIZJ(52.0f);
    public final RecyclerView a;
    public List<AbstractC664820Pvh> b;
    public final SeatListType c;
    public final SeatAnimEngineWrapper d;
    public final ArrayList<InterfaceC663840Pu7<?>> e;

    @Override // X.InterfaceC664380Puz
    public void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public final void LLLLLLJ(VoiceLiveTheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
    }

    @Override // X.InterfaceC664370Puy
    public Integer getLastSubUILayout() {
        return null;
    }

    public final ArrayList<InterfaceC663840Pu7<?>> LLLLL() {
        return this.e;
    }

    public final List<AbstractC664820Pvh> LLLLLIL() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SeatListType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SeatListType[] $VALUES;
        public static final SeatListType KTV_HOST;
        public static final SeatListType NORMAL_GUEST;
        public static final SeatListType OPUS_GUEST;

        public static EnumEntries<SeatListType> getEntries() {
            return $ENTRIES;
        }

        public static SeatListType[] values() {
            return (SeatListType[]) $VALUES.clone();
        }

        static {
            SeatListType seatListType = new SeatListType("KTV_HOST", 0);
            KTV_HOST = seatListType;
            SeatListType seatListType2 = new SeatListType("NORMAL_GUEST", 1);
            NORMAL_GUEST = seatListType2;
            SeatListType seatListType3 = new SeatListType("OPUS_GUEST", 2);
            OPUS_GUEST = seatListType3;
            SeatListType[] seatListTypeArr = {seatListType, seatListType2, seatListType3};
            $VALUES = seatListTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(seatListTypeArr);
        }

        public static SeatListType valueOf(String str) {
            return (SeatListType) Enum.valueOf(SeatListType.class, str);
        }

        public SeatListType(String str, int i) {
        }
    }

    private final boolean LLLLLJIL() {
        return Intrinsics.areEqual(C313670CBe.LJ().isAnchor(), Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return !(this.b.get(i2) instanceof C663070Pss) ? 1 : 0;
    }

    @Override // X.InterfaceC664380Puz
    public void LJJZ(C662760PsN itemData) {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        InterfaceC659200Pmd linkMicSeatCallback;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (linkMicSeatCallback = interfaceC314030CCoLIZ.getLinkMicSeatCallback()) != null) {
            linkMicSeatCallback.w3(itemData.LIZ, itemData.LIZIZ);
        }
    }

    @Override // X.InterfaceC664370Puy
    public C664680PvT LLJILJILJ(int i2) {
        Object objFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIJJI();
    }

    public final void LLLLLJLJLL(C663830Pu6<?> c663830Pu6) {
        Intrinsics.checkNotNullParameter(c663830Pu6, "<this>");
        C663160Pt1 c663160Pt1LJIILIIL = c663830Pu6.LJIILIIL();
        if (c663160Pt1LJIILIIL != null) {
            this.e.add(c663160Pt1LJIILIIL);
        }
    }

    public final void LLLLLL(final List<AbstractC664820Pvh> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        final List<AbstractC664820Pvh> list = this.b;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(list, newList) { // from class: X.0Pso
            public final C663040Psp a;
            public final List<AbstractC664820Pvh> b;
            public final List<AbstractC664820Pvh> c;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.c.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.b.size();
            }

            public final Boolean LIZ(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
                boolean z;
                VoiceLiveTheme voiceLiveTheme = (VoiceLiveTheme) abstractC664820Pvh.LIZJ;
                IVoiceLiveTheme iVoiceLiveTheme = abstractC664820Pvh2.LIZJ;
                if (voiceLiveTheme != null) {
                    if (iVoiceLiveTheme != null) {
                        return Boolean.valueOf(voiceLiveTheme.equals(iVoiceLiveTheme));
                    }
                } else {
                    if (iVoiceLiveTheme == null) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            }

            {
                C663040Psp c663040Psp = new C663040Psp();
                this.a = c663040Psp;
                c663040Psp.LIZIZ(C663070Pss.class, new AbstractC664780Pvd<C663070Pss>() { // from class: X.0Psr
                    @Override // X.AbstractC664780Pvd
                    public final boolean LIZIZ(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
                        C663070Pss oldItem = (C663070Pss) abstractC664820Pvh;
                        C663070Pss newItem = (C663070Pss) abstractC664820Pvh2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        if (oldItem.LIZIZ() == newItem.LIZIZ()) {
                            return true;
                        }
                        return false;
                    }

                    public final boolean LJ(C662760PsN c662760PsN, C662760PsN c662760PsN2) {
                        Boolean boolValueOf;
                        Boolean boolValueOf2;
                        IBaseUser iBaseUser;
                        if (Intrinsics.areEqual(c662760PsN, c662760PsN2)) {
                            return true;
                        }
                        IBaseUser iBaseUser2 = null;
                        if (c662760PsN != null) {
                            boolValueOf = Boolean.valueOf(c662760PsN.LIZIZ);
                        } else {
                            boolValueOf = null;
                        }
                        if (c662760PsN2 != null) {
                            boolValueOf2 = Boolean.valueOf(c662760PsN2.LIZIZ);
                        } else {
                            boolValueOf2 = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, boolValueOf2) && c662760PsN != null && (iBaseUser = c662760PsN.LIZ) != null) {
                            if (c662760PsN2 != null) {
                                iBaseUser2 = c662760PsN2.LIZ;
                            }
                            if (iBaseUser.equals(iBaseUser2)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.AbstractC664780Pvd
                    public final boolean LIZ(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
                        boolean zEquals;
                        C663070Pss oldItem = (C663070Pss) abstractC664820Pvh;
                        C663070Pss newItem = (C663070Pss) abstractC664820Pvh2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        LinkmicPositionItem linkmicPositionItemLIZJ = oldItem.LIZJ();
                        LinkmicPositionItem linkmicPositionItemLIZJ2 = newItem.LIZJ();
                        if (Intrinsics.areEqual(linkmicPositionItemLIZJ, linkmicPositionItemLIZJ2)) {
                            zEquals = true;
                        } else if (linkmicPositionItemLIZJ != null && linkmicPositionItemLIZJ2 != null) {
                            zEquals = linkmicPositionItemLIZJ.equals(linkmicPositionItemLIZJ2);
                        } else {
                            zEquals = false;
                        }
                        if (!super.LIZ(oldItem, newItem) || !zEquals || oldItem.LJII() != newItem.LJII() || oldItem.LJFF() != newItem.LJFF() || !LJ(oldItem.LIZ(), newItem.LIZ()) || oldItem.LJIIIIZZ() != newItem.LJIIIIZZ()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.AbstractC664780Pvd
                    public final Bundle LIZLLL(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2, int i2, int i3) {
                        C663070Pss oldItem = (C663070Pss) abstractC664820Pvh;
                        C663070Pss newItem = (C663070Pss) abstractC664820Pvh2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        Bundle bundleLIZLLL = super.LIZLLL(oldItem, newItem, i2, i3);
                        LinkmicPositionItem linkmicPositionItemLIZJ = oldItem.LIZJ();
                        LinkmicPositionItem linkmicPositionItemLIZJ2 = newItem.LIZJ();
                        if (!Intrinsics.areEqual(linkmicPositionItemLIZJ, linkmicPositionItemLIZJ2) && (linkmicPositionItemLIZJ == null || linkmicPositionItemLIZJ2 == null || !linkmicPositionItemLIZJ.equals(linkmicPositionItemLIZJ2))) {
                            bundleLIZLLL.putBoolean("payload_key_position_item_update", true);
                        }
                        if (oldItem.LJFF() != newItem.LJFF()) {
                            bundleLIZLLL.putBoolean("payload_key_position_invite_guide_update", newItem.LJFF());
                        }
                        if (oldItem.LJII() != newItem.LJII()) {
                            bundleLIZLLL.putBoolean("payload_key_interact_state_update", newItem.LJII());
                        }
                        if (!LJ(oldItem.LIZ(), newItem.LIZ())) {
                            bundleLIZLLL.putBoolean("payload_key_friend_online_update", true);
                        }
                        return bundleLIZLLL;
                    }
                });
                c663040Psp.LIZIZ(C664550PvG.class, new AbstractC664780Pvd<C664550PvG>() { // from class: X.0Psm
                    public final boolean LJ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2) {
                        IImageModel avatarMedium;
                        IImageModel avatarMedium2;
                        IBaseUser user = iLinkPlayerInfoBridge.getUser();
                        if (user != null && (avatarMedium = user.getAvatarMedium()) != null) {
                            IBaseUser user2 = iLinkPlayerInfoBridge2.getUser();
                            if (user2 != null) {
                                avatarMedium2 = user2.getAvatarMedium();
                            } else {
                                avatarMedium2 = null;
                            }
                            return avatarMedium.equalsOnlyUri(avatarMedium2);
                        }
                        return false;
                    }

                    @Override // X.AbstractC664780Pvd
                    public final boolean LIZIZ(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
                        String idString;
                        C664550PvG oldItem = (C664550PvG) abstractC664820Pvh;
                        C664550PvG newItem = (C664550PvG) abstractC664820Pvh2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        if (oldItem.LIZ == newItem.LIZ) {
                            IBaseUser user = oldItem.LJIIJ.LIZ.getUser();
                            String idString2 = null;
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            IBaseUser user2 = newItem.LJIIJ.LIZ.getUser();
                            if (user2 != null) {
                                idString2 = user2.getIdString();
                            }
                            if (Intrinsics.areEqual(idString, idString2)) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.AbstractC664780Pvd
                    public final boolean LIZ(AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
                        String idString;
                        C664550PvG oldItem = (C664550PvG) abstractC664820Pvh;
                        C664550PvG newItem = (C664550PvG) abstractC664820Pvh2;
                        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                        Intrinsics.checkNotNullParameter(newItem, "newItem");
                        if (oldItem.LJIIJ.LIZ.getUserPosition() == newItem.LJIIJ.LIZ.getUserPosition()) {
                            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = oldItem.LJIIJ.LIZ;
                            ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = newItem.LJIIJ.LIZ;
                            IBaseUser user = iLinkPlayerInfoBridge.getUser();
                            String idString2 = null;
                            if (user != null) {
                                idString = user.getIdString();
                            } else {
                                idString = null;
                            }
                            IBaseUser user2 = iLinkPlayerInfoBridge2.getUser();
                            if (user2 != null) {
                                idString2 = user2.getIdString();
                            }
                            if (Intrinsics.areEqual(idString, idString2) && LJ(oldItem.LJIIJ.LIZ, newItem.LJIIJ.LIZ)) {
                                if (oldItem.LJIIJ.LIZ.getSilenceStatus() == newItem.LJIIJ.LIZ.getSilenceStatus()) {
                                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = oldItem.LJIIJ.LIZ;
                                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge4 = newItem.LJIIJ.LIZ;
                                    if (iLinkPlayerInfoBridge3.isBackground() == iLinkPlayerInfoBridge4.isBackground() && iLinkPlayerInfoBridge3.isSelfBackground() == iLinkPlayerInfoBridge4.isSelfBackground()) {
                                        IMicPosTagInfo micPosTagInfo = oldItem.LJIIJ.LIZ.getMicPosTagInfo();
                                        IMicPosTagInfo micPosTagInfo2 = newItem.LJIIJ.LIZ.getMicPosTagInfo();
                                        if (micPosTagInfo != null ? micPosTagInfo.equals(micPosTagInfo2) : micPosTagInfo2 == null) {
                                            if (newItem.LJIIJ.LIZLLL.get("EXT_KEY_SEAT_ANIM_ACTION") == null && C0CI5.LIZ(oldItem.LJIIJ) == C0CI5.LIZ(newItem.LJIIJ)) {
                                                if (Intrinsics.areEqual(oldItem.LJIIJ.LIZ.getMicDress(), newItem.LJIIJ.LIZ.getMicDress()) && newItem.LJIIJ.LIZLLL.get("EXT_KEY_TAG_LABEL_ACTION") == null) {
                                                    return true;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
                    @Override // X.AbstractC664780Pvd
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final android.os.Bundle LIZLLL(X.AbstractC664820Pvh r7, X.AbstractC664820Pvh r8, int r9, int r10) {
                        /*
                            Method dump skipped, instructions count: 254
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C663010Psm.LIZLLL(X.0Pvh, X.0Pvh, int, int):android.os.Bundle");
                    }
                });
                this.b = list;
                this.c = newList;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i2, int i3) {
                AbstractC664820Pvh abstractC664820Pvh = this.b.get(i2);
                AbstractC664820Pvh abstractC664820Pvh2 = this.c.get(i3);
                if (abstractC664820Pvh.getClass() == abstractC664820Pvh2.getClass() && this.a.LIZ(abstractC664820Pvh).LIZ(abstractC664820Pvh, abstractC664820Pvh2) && LIZ(abstractC664820Pvh, abstractC664820Pvh2).booleanValue()) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i2, int i3) {
                AbstractC664820Pvh abstractC664820Pvh = this.b.get(i2);
                AbstractC664820Pvh abstractC664820Pvh2 = this.c.get(i3);
                if (abstractC664820Pvh.getClass() != abstractC664820Pvh2.getClass() || i2 != i3) {
                    return false;
                }
                return this.a.LIZ(abstractC664820Pvh).LIZIZ(abstractC664820Pvh, abstractC664820Pvh2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i2, int i3) {
                AbstractC664820Pvh abstractC664820Pvh = this.b.get(i2);
                AbstractC664820Pvh abstractC664820Pvh2 = this.c.get(i3);
                if (abstractC664820Pvh.getClass() == abstractC664820Pvh2.getClass()) {
                    Bundle bundleLIZLLL = this.a.LIZ(abstractC664820Pvh).LIZLLL(abstractC664820Pvh, abstractC664820Pvh2, i2, i3);
                    if (!LIZ(abstractC664820Pvh, abstractC664820Pvh2).booleanValue()) {
                        bundleLIZLLL.putBoolean("payload_key_theme_update", true);
                    }
                    return bundleLIZLLL;
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("payload_key_is_not_same_class", true);
                return bundle;
            }
        }, true);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        this.b = newList;
        diffResultCalculateDiff.dispatchUpdatesTo(this);
    }

    @Override // X.InterfaceC664370Puy
    public C663160Pt1 d(int i2) {
        Object objFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIILIIL();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C659310Pmo) {
            ((C659310Pmo) holder).a.onDetach();
        } else if (holder instanceof C659320Pmp) {
            ((C659320Pmp) holder).a.onDetach();
        }
        super.onViewDetachedFromWindow(holder);
    }

    public final int LLLLJI(String userId) {
        String idString;
        Intrinsics.checkNotNullParameter(userId, "userId");
        int i2 = 0;
        for (Object obj : this.b) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
            if (abstractC664820Pvh instanceof C664550PvG) {
                IBaseUser user = ((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                userId.toString();
                if (Intrinsics.areEqual(idString, userId)) {
                    return i2;
                }
            }
            i2 = i3;
        }
        return -1;
    }

    public C664680PvT LLLLLILLIL(int i2, Class<? extends C664680PvT> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    @Override // X.InterfaceC664370Puy
    public View LLD(int i2, int i3) {
        Object objFindViewHolderForAdapterPosition;
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i2);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIL(i3);
    }

    private final void LLLLIL(View view, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = 0;
        marginLayoutParams.rightMargin = 0;
        if (i2 == 0) {
            SeatListType seatListType = this.c;
            if (seatListType == SeatListType.NORMAL_GUEST || seatListType == SeatListType.OPUS_GUEST) {
                marginLayoutParams.leftMargin = C1621630sBy.LIZJ(8.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            }
        } else if (i2 == this.b.size() - 1) {
            marginLayoutParams.rightMargin = C1621630sBy.LIZJ(8.0f);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    @Override // X.InterfaceC664380Puz
    public void LJJL(C663070Pss itemData, boolean z) {
        InterfaceC314030CCo interfaceC314030CCoLIZ;
        InterfaceC659200Pmd linkMicSeatCallback;
        InterfaceC314030CCo interfaceC314030CCoLIZ2;
        InterfaceC659200Pmd linkMicSeatCallback2;
        InterfaceC314030CCo interfaceC314030CCoLIZ3;
        InterfaceC659200Pmd linkMicSeatCallback3;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        if (LLLLLJIL()) {
            if (InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ3 = C313870CBy.LIZ()) != null && (linkMicSeatCallback3 = interfaceC314030CCoLIZ3.getLinkMicSeatCallback()) != null) {
                linkMicSeatCallback3.X0(itemData.LIZIZ(), z);
                return;
            }
            return;
        }
        if (!C0C7H.LJIIJ().LJIIL()) {
            if (InterfaceC314030CCo.LJIIIZ == null || (interfaceC314030CCoLIZ2 = C313870CBy.LIZ()) == null || (linkMicSeatCallback2 = interfaceC314030CCoLIZ2.getLinkMicSeatCallback()) == null) {
                return;
            }
            linkMicSeatCallback2.X0(itemData.LIZIZ(), z);
            return;
        }
        if (!C0C7H.LJIIJ().LJIIL() || InterfaceC314030CCo.LJIIIZ == null || (interfaceC314030CCoLIZ = C313870CBy.LIZ()) == null || (linkMicSeatCallback = interfaceC314030CCoLIZ.getLinkMicSeatCallback()) == null) {
            return;
        }
        linkMicSeatCallback.O5();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Pmg] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i2 == 0) {
            MicSeatScene scene = MicSeatScene.KTV;
            SeatListType type = this.c;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(type, "type");
            KtvRoomEmptyMicSeatBasicLayer ktvRoomEmptyMicSeatBasicLayer = new KtvRoomEmptyMicSeatBasicLayer(scene, type, this);
            C663830Pu6 c663830Pu6 = new C663830Pu6(parent);
            c663830Pu6.LJ(ktvRoomEmptyMicSeatBasicLayer);
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c663830Pu6.LIZ(context);
            return new C659310Pmo(c663830Pu6);
        }
        final MicSeatScene scene2 = MicSeatScene.KTV;
        ?? r1 = new Object() { // from class: X.0Pmg
        };
        final SeatAnimEngineWrapper seatAnimEngineWrapper = this.d;
        Intrinsics.checkNotNullParameter(scene2, "scene");
        KtvRoomGuestMicSeatBasicLayer ktvRoomGuestMicSeatBasicLayer = new KtvRoomGuestMicSeatBasicLayer(scene2, r1);
        C663830Pu6<?> c663830Pu62 = new C663830Pu6<>(parent);
        c663830Pu62.LJ(ktvRoomGuestMicSeatBasicLayer);
        c663830Pu62.LJ(new C663160Pt1(this, seatAnimEngineWrapper, scene2) { // from class: X.0Pmh
            @Override // X.C663160Pt1
            public final void LJJ() {
                SeatAnimationView seatAnimationViewLJJIFFI = LJJIFFI();
                if (seatAnimationViewLJJIFFI != null) {
                    TimonTransmit.android_view_View_post(seatAnimationViewLJJIFFI, new Runnable() { // from class: X.0Pmi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View viewLLD;
                            C659240Pmh c659240Pmh = this.a;
                            InterfaceC664370Puy interfaceC664370Puy = c659240Pmh.e;
                            View viewLLD2 = null;
                            if (interfaceC664370Puy != null) {
                                viewLLD = interfaceC664370Puy.LLD(c659240Pmh.k, R.id._0_v_res_0x7f0ab16b);
                            } else {
                                viewLLD = null;
                            }
                            ImageView imageView = (ImageView) viewLLD;
                            if (imageView != null) {
                                LJJIFFI().setGuestAvatar(imageView);
                            }
                            C659240Pmh c659240Pmh2 = this.a;
                            InterfaceC664370Puy interfaceC664370Puy2 = c659240Pmh2.e;
                            if (interfaceC664370Puy2 != null) {
                                viewLLD2 = interfaceC664370Puy2.LLD(c659240Pmh2.k, R.id._0_c_res_0x7f0ab180);
                            }
                            TextView textView = (TextView) viewLLD2;
                            if (textView != null) {
                                LJJIFFI().setGuestName(textView);
                            }
                        }
                    });
                }
            }

            @Override // X.C663160Pt1, X.InterfaceC663270PtC
            public void onEmojiAnimEvent(AbstractC659210Pme event) {
                C659190Pmc c659190Pmc;
                DynamicEmojiCoreInfo dynamicEmojiCoreInfo;
                TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
                InterfaceC314030CCo interfaceC314030CCoLIZ;
                InterfaceC659200Pmd linkMicSeatCallback;
                Intrinsics.checkNotNullParameter(event, "event");
                if ((event instanceof C659190Pmc) && (dynamicEmojiCoreInfo = (c659190Pmc = (C659190Pmc) event).LIZ) != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isRandomEmoji && InterfaceC314030CCo.LJIIIZ != null && (interfaceC314030CCoLIZ = C313870CBy.LIZ()) != null && (linkMicSeatCallback = interfaceC314030CCoLIZ.getLinkMicSeatCallback()) != null) {
                    linkMicSeatCallback.LJJLIIIJLLLLLLLZ(MessageConstructHelperKt.INSTANCE.getLinkMicDynamicEmojiMessage(c659190Pmc.LIZ));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, 9, seatAnimEngineWrapper, scene2, null);
                Intrinsics.checkNotNullParameter(this, "layerGetter");
                Intrinsics.checkNotNullParameter(scene2, "scene");
            }
        });
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c663830Pu62.LIZ(context2);
        LLLLLJLJLL(c663830Pu62);
        return new C659320Pmp(c663830Pu62);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i2) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C659310Pmo) {
            if (this.b.get(i2) instanceof C663070Pss) {
                C659310Pmo c659310Pmo = (C659310Pmo) holder;
                AbstractC664820Pvh abstractC664820Pvh = this.b.get(i2);
                Intrinsics.checkNotNull(abstractC664820Pvh, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkNormalEmptyViewBinder.EmptyItemData");
                AbstractC664820Pvh abstractC664820Pvh2 = abstractC664820Pvh;
                if (abstractC664820Pvh2.LIZ == 0) {
                    abstractC664820Pvh2.LIZ = i2;
                }
                c659310Pmo.getClass();
                c659310Pmo.a.LIZIZ(abstractC664820Pvh2.LIZ, abstractC664820Pvh2);
            }
        } else if ((holder instanceof C659320Pmp) && (this.b.get(i2) instanceof C664550PvG)) {
            C659320Pmp c659320Pmp = (C659320Pmp) holder;
            AbstractC664820Pvh abstractC664820Pvh3 = this.b.get(i2);
            Intrinsics.checkNotNull(abstractC664820Pvh3, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
            AbstractC664820Pvh itemData = abstractC664820Pvh3;
            c659320Pmp.getClass();
            Intrinsics.checkNotNullParameter(itemData, "itemData");
            c659320Pmp.a.LIZIZ(itemData.LIZ, itemData);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        LLLLIL(itemView, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int i2, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty() && !(holder instanceof C659310Pmo)) {
            if (holder instanceof C659320Pmp) {
                Object obj = payloads.get(0);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
                Bundle payload = (Bundle) obj;
                C659320Pmp c659320Pmp = (C659320Pmp) holder;
                AbstractC664820Pvh abstractC664820Pvh = this.b.get(i2);
                Intrinsics.checkNotNull(abstractC664820Pvh, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.commonwindow.viewbinder.MultiLinkGuestViewBinder.GuestItemData");
                AbstractC664820Pvh itemData = abstractC664820Pvh;
                c659320Pmp.getClass();
                Intrinsics.checkNotNullParameter(itemData, "itemData");
                Intrinsics.checkNotNullParameter(payload, "payload");
                c659320Pmp.a.LJIIIZ(itemData, itemData.LIZ, payload);
            }
        } else {
            onBindViewHolder(holder, i2);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        LLLLIL(itemView, i2);
    }

    public KtvRoomSeatListAdapter(RecyclerView recyclerView, List<AbstractC664820Pvh> guestList, SeatListType type, SeatAnimEngineWrapper seatAnimEngineWrapper) {
        Intrinsics.checkNotNullParameter(guestList, "guestList");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = recyclerView;
        this.b = guestList;
        this.c = type;
        this.d = seatAnimEngineWrapper;
        this.e = new ArrayList<>();
    }
}
