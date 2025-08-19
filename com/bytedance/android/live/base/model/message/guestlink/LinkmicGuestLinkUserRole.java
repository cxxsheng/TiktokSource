package com.bytedance.android.live.base.model.message.guestlink;

/* loaded from: classes51.dex */
public enum LinkmicGuestLinkUserRole {
    LinkmicGuestLinkUserRole_Unknown(0),
    LinkmicGuestLinkUserRole_Inviter(1),
    LinkmicGuestLinkUserRole_Invitee(2),
    LinkmicGuestLinkUserRole_MatchMaking(3);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    LinkmicGuestLinkUserRole(int i) {
        this.value = i;
    }
}
