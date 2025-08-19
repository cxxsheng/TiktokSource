package com.bytedance.android.livesdk.link.model;

import X.C262340A9t;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerCloseContent extends InterfaceC21248217yn<com.bytedance.android.livesdk.message.linker.ILinkerCloseContent>, com.bytedance.android.livesdk.message.linker.ILinkerCloseContent {
    public static final C262340A9t Companion = C262340A9t.LIZ;

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerCloseContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerCloseContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getReason();

    int getSource();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CloseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CloseReason[] $VALUES;
        public static final CloseReason By2v1ToLink;
        public static final CloseReason ByInvitee2v2ToLink;
        public static final CloseReason ByInviter2v2ToLink;
        public static final CloseReason ByLinkToPK;
        public static final CloseReason Default;
        public final int type;

        public static EnumEntries<CloseReason> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static CloseReason[] values() {
            return (CloseReason[]) $VALUES.clone();
        }

        static {
            CloseReason closeReason = new CloseReason("Default", 0, 0);
            Default = closeReason;
            CloseReason closeReason2 = new CloseReason("ByInviter2v2ToLink", 1, 1);
            ByInviter2v2ToLink = closeReason2;
            CloseReason closeReason3 = new CloseReason("ByInvitee2v2ToLink", 2, 2);
            ByInvitee2v2ToLink = closeReason3;
            CloseReason closeReason4 = new CloseReason("By2v1ToLink", 3, 3);
            By2v1ToLink = closeReason4;
            CloseReason closeReason5 = new CloseReason("ByLinkToPK", 4, 4);
            ByLinkToPK = closeReason5;
            CloseReason[] closeReasonArr = {closeReason, closeReason2, closeReason3, closeReason4, closeReason5};
            $VALUES = closeReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(closeReasonArr);
        }

        public static CloseReason valueOf(String str) {
            return (CloseReason) Enum.valueOf(CloseReason.class, str);
        }

        public CloseReason(String str, int i, int i2) {
            this.type = i2;
        }
    }
}
