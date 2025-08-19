package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PC5;
import X.C0PC6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMainLinkChangeAction implements C0PC6 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMainLinkChangeAction[] $VALUES;
    public static final MultiLinkHybMainLinkChangeAction AudienceApplyLink;
    public static final MultiLinkHybMainLinkChangeAction AudienceApplySilenceLink;
    public static final MultiLinkHybMainLinkChangeAction AudienceReplyLink;
    public static final MultiLinkHybMainLinkChangeAction CloseLink;
    public static final C0PC5 Companion;
    public static final MultiLinkHybMainLinkChangeAction InviteLink;
    public static final MultiLinkHybMainLinkChangeAction JoinLink;
    public static final MultiLinkHybMainLinkChangeAction KickOut;
    public static final MultiLinkHybMainLinkChangeAction PermitLink;
    public final String actionType;

    public static EnumEntries<MultiLinkHybMainLinkChangeAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybMainLinkChangeAction[] values() {
        return (MultiLinkHybMainLinkChangeAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0PC5] */
    static {
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction = new MultiLinkHybMainLinkChangeAction("AudienceApplyLink", 0, "audience_apply_link");
        AudienceApplyLink = multiLinkHybMainLinkChangeAction;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction2 = new MultiLinkHybMainLinkChangeAction("PermitLink", 1, "permit_link");
        PermitLink = multiLinkHybMainLinkChangeAction2;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction3 = new MultiLinkHybMainLinkChangeAction("InviteLink", 2, "invite_link");
        InviteLink = multiLinkHybMainLinkChangeAction3;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction4 = new MultiLinkHybMainLinkChangeAction("AudienceReplyLink", 3, "audience_reply_link");
        AudienceReplyLink = multiLinkHybMainLinkChangeAction4;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction5 = new MultiLinkHybMainLinkChangeAction("AudienceApplySilenceLink", 4, "audience_apply_silence_link");
        AudienceApplySilenceLink = multiLinkHybMainLinkChangeAction5;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction6 = new MultiLinkHybMainLinkChangeAction("JoinLink", 5, "join_link");
        JoinLink = multiLinkHybMainLinkChangeAction6;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction7 = new MultiLinkHybMainLinkChangeAction("KickOut", 6, "kick_out");
        KickOut = multiLinkHybMainLinkChangeAction7;
        MultiLinkHybMainLinkChangeAction multiLinkHybMainLinkChangeAction8 = new MultiLinkHybMainLinkChangeAction("CloseLink", 7, "close_link");
        CloseLink = multiLinkHybMainLinkChangeAction8;
        MultiLinkHybMainLinkChangeAction[] multiLinkHybMainLinkChangeActionArr = {multiLinkHybMainLinkChangeAction, multiLinkHybMainLinkChangeAction2, multiLinkHybMainLinkChangeAction3, multiLinkHybMainLinkChangeAction4, multiLinkHybMainLinkChangeAction5, multiLinkHybMainLinkChangeAction6, multiLinkHybMainLinkChangeAction7, multiLinkHybMainLinkChangeAction8};
        $VALUES = multiLinkHybMainLinkChangeActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMainLinkChangeActionArr);
        Companion = new Object() { // from class: X.0PC5
        };
    }

    public static MultiLinkHybMainLinkChangeAction valueOf(String str) {
        return (MultiLinkHybMainLinkChangeAction) Enum.valueOf(MultiLinkHybMainLinkChangeAction.class, str);
    }

    public MultiLinkHybMainLinkChangeAction(String str, int i, String str2) {
        this.actionType = str2;
    }
}
