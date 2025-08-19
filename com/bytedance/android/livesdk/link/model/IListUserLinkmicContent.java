package com.bytedance.android.livesdk.link.model;

import X.C265910ANm;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IListUserLinkmicContent extends InterfaceC21248217yn<IListUserLinkmicContentBridge>, IListUserLinkmicContentBridge {
    public static final C265910ANm Companion = C265910ANm.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getFanTicket();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getRole();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IAnchorAuthRole {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IAnchorAuthRole[] $VALUES;
        public static final IAnchorAuthRole AnchorAuthRoleGeneral;
        public static final IAnchorAuthRole AnchorAuthRoleOrganizer;

        public static EnumEntries<IAnchorAuthRole> getEntries() {
            return $ENTRIES;
        }

        public static IAnchorAuthRole[] values() {
            return (IAnchorAuthRole[]) $VALUES.clone();
        }

        static {
            IAnchorAuthRole iAnchorAuthRole = new IAnchorAuthRole("AnchorAuthRoleGeneral", 0);
            AnchorAuthRoleGeneral = iAnchorAuthRole;
            IAnchorAuthRole iAnchorAuthRole2 = new IAnchorAuthRole("AnchorAuthRoleOrganizer", 1);
            AnchorAuthRoleOrganizer = iAnchorAuthRole2;
            IAnchorAuthRole[] iAnchorAuthRoleArr = {iAnchorAuthRole, iAnchorAuthRole2};
            $VALUES = iAnchorAuthRoleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iAnchorAuthRoleArr);
        }

        public static IAnchorAuthRole valueOf(String str) {
            return (IAnchorAuthRole) Enum.valueOf(IAnchorAuthRole.class, str);
        }

        public IAnchorAuthRole(String str, int i) {
        }
    }
}
