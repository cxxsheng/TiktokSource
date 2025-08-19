package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2453809cj;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface EnlargeGuestInfo extends FlexModel<EnlargeGuestInfo> {
    public static final C2453809cj Companion = C2453809cj.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getEnlargeGuestType();

    long getMaxMemberExceptEnlarge();

    long getSourceUILayoutMaxMembers();

    List<String> get_enlargedOpenIdList();

    List<Long> get_enlargedUserIdList();

    void setEnlargeGuestType(int i);

    void setMaxMemberExceptEnlarge(long j);

    void setSourceUILayoutMaxMembers(long j);

    void set_enlargedOpenIdList(List<String> list);

    void set_enlargedUserIdList(List<Long> list);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes52.dex */
    public static final class EnlargeGuestType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnlargeGuestType[] $VALUES;
        public static final Companion Companion;
        public static final EnlargeGuestType EnlargeGuestType_Double;
        public static final EnlargeGuestType EnlargeGuestType_Single;
        public static final EnlargeGuestType EnlargeGuestType_Unkown;

        public static EnumEntries<EnlargeGuestType> getEntries() {
            return $ENTRIES;
        }

        public static EnlargeGuestType[] values() {
            return (EnlargeGuestType[]) $VALUES.clone();
        }

        static {
            EnlargeGuestType enlargeGuestType = new EnlargeGuestType("EnlargeGuestType_Unkown", 0);
            EnlargeGuestType_Unkown = enlargeGuestType;
            EnlargeGuestType enlargeGuestType2 = new EnlargeGuestType("EnlargeGuestType_Single", 1);
            EnlargeGuestType_Single = enlargeGuestType2;
            EnlargeGuestType enlargeGuestType3 = new EnlargeGuestType("EnlargeGuestType_Double", 2);
            EnlargeGuestType_Double = enlargeGuestType3;
            EnlargeGuestType[] enlargeGuestTypeArr = {enlargeGuestType, enlargeGuestType2, enlargeGuestType3};
            $VALUES = enlargeGuestTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enlargeGuestTypeArr);
            Companion = new Companion();
        }

        public static EnlargeGuestType valueOf(String str) {
            return (EnlargeGuestType) Enum.valueOf(EnlargeGuestType.class, str);
        }

        public static final class Companion {
            public final EnlargeGuestType getEnlargeGuestType(Integer num) {
                EnlargeGuestType enlargeGuestType = EnlargeGuestType.EnlargeGuestType_Unkown;
                int iOrdinal = enlargeGuestType.ordinal();
                if (num == null || num.intValue() != iOrdinal) {
                    EnlargeGuestType enlargeGuestType2 = EnlargeGuestType.EnlargeGuestType_Single;
                    int iOrdinal2 = enlargeGuestType2.ordinal();
                    if (num != null && num.intValue() == iOrdinal2) {
                        return enlargeGuestType2;
                    }
                    EnlargeGuestType enlargeGuestType3 = EnlargeGuestType.EnlargeGuestType_Double;
                    int iOrdinal3 = enlargeGuestType3.ordinal();
                    if (num != null && num.intValue() == iOrdinal3) {
                        return enlargeGuestType3;
                    }
                }
                return enlargeGuestType;
            }
        }

        public EnlargeGuestType(String str, int i) {
        }
    }
}
