package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Puw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664350Puw implements InterfaceC664060PuT {
    public InterfaceC664060PuT a;

    @Override // X.InterfaceC664330Puu
    public final void LJJLIIIJ() {
        LIZ("LinkSeatAbilityProviderProxy", "handleAvatarVideoDisplay");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJLIIIJ();
        }
    }

    @Override // X.InterfaceC663710Ptu
    public final C666630Pyc getAudioFeedLayerUIConfig() {
        LIZ("LinkSeatAbilityProviderProxy", "getAudioFeedLayerUIConfig");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.getAudioFeedLayerUIConfig();
        }
        return null;
    }

    @Override // X.InterfaceC664060PuT
    public final int getFeedType() {
        LIZ("LinkSeatAbilityProviderProxy", "getFeedType");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.getFeedType();
        }
        return 0;
    }

    @Override // X.InterfaceC664370Puy
    public final Integer getLastSubUILayout() {
        LIZ("LinkSeatAbilityProviderProxy", "getLastSubUILayout");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.getLastSubUILayout();
        }
        return null;
    }

    @Override // X.InterfaceC663710Ptu
    public final LinkWindowLayoutConfig getLinkWindowLayoutConfig() {
        LinkWindowLayoutConfig linkWindowLayoutConfig;
        LIZ("LinkSeatAbilityProviderProxy", "getLinkWindowLayoutConfig");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT == null || (linkWindowLayoutConfig = interfaceC664060PuT.getLinkWindowLayoutConfig()) == null) {
            return new LinkWindowLayoutConfig();
        }
        return linkWindowLayoutConfig;
    }

    @Override // X.InterfaceC664060PuT
    public final RecyclerView getMicSeatRecyclerView() {
        LIZ("LinkSeatAbilityProviderProxy", "getMicSeatRecyclerView");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.getMicSeatRecyclerView();
        }
        return null;
    }

    public final void LIZIZ(InterfaceC664060PuT abilityProvider) {
        Intrinsics.checkNotNullParameter(abilityProvider, "abilityProvider");
        this.a = abilityProvider;
        LIZ("LinkSeatAbilityProviderProxy", "updateRealAbilityProvider");
    }

    @Override // X.InterfaceC662960Psh
    public final void LJJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClickFoldButton isMicSeatFold=");
        sb.append(z);
        LIZ("LinkSeatAbilityProviderProxy", StringBuilderCache.release(sb));
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJ(z);
        }
    }

    @Override // X.InterfaceC663720Ptv
    public final void LJJIIJZLJL(C663570Ptg itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onPreOnlineItemClicked");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJIIJZLJL(itemData);
        }
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onEmptyItemClicked");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJIIZI(itemData);
        }
    }

    @Override // X.InterfaceC664320Put
    public final void LJJLI(C663620Ptl itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onSpecialItemClicked");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJLI(itemData);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIIIJLLLLLLLZ(ILinkMicDynamicEmojiMessage emojiMessage) {
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        LIZ("LinkSeatAbilityProviderProxy", "onDynamicEmojiPlayEnd");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJLIIIJLLLLLLLZ(emojiMessage);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIIJ(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onGuestItemClicked");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJLIIJ(itemData);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIL(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onGuestRankClick");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJLIL(itemData);
        }
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJZ(C662760PsN friendOnlineInviteeInfo) {
        Intrinsics.checkNotNullParameter(friendOnlineInviteeInfo, "friendOnlineInviteeInfo");
        LIZ("LinkSeatAbilityProviderProxy", "onFastInviteButtonClick");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJZ(friendOnlineInviteeInfo);
        }
    }

    @Override // X.InterfaceC664370Puy
    public final C664680PvT LLJILJILJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBasicLayer position=");
        sb.append(i);
        LIZ("LinkSeatAbilityProviderProxy", StringBuilderCache.release(sb));
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.LLJILJILJ(i);
        }
        return null;
    }

    @Override // X.InterfaceC664370Puy
    public final C663160Pt1 d(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAnimLayer position=");
        sb.append(i);
        LIZ("LinkSeatAbilityProviderProxy", StringBuilderCache.release(sb));
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.d(i);
        }
        return null;
    }

    @Override // X.InterfaceC663480PtX
    public final void s(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        LIZ("LinkSeatAbilityProviderProxy", "pcUpdateSingleViewLayer");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.s(interactId);
        }
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJL(C663070Pss itemData, boolean z) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onEmptyStubClickedWithGuideShow");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.LJJL(itemData, z);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void t0(C664550PvG itemData, boolean z) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        LIZ("LinkSeatAbilityProviderProxy", "onMediaTypeChanged");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            interfaceC664060PuT.t0(itemData, z);
        }
    }

    public final void LIZ(String str, String str2) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(", Proxy=");
        sb.append(hashCode());
        sb.append(", realAbilityProvider=");
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            iHashCode = interfaceC664060PuT.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        C668270Q3a.LIZ("LinkSeatAbilityProviderProxy", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC664370Puy
    public final View LLD(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBasicLayerElement position=");
        sb.append(i);
        sb.append(", viewId=");
        sb.append(i2);
        LIZ("LinkSeatAbilityProviderProxy", StringBuilderCache.release(sb));
        InterfaceC664060PuT interfaceC664060PuT = this.a;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.LLD(i, i2);
        }
        return null;
    }
}
