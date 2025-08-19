package com.bytedance.android.livesdk.link.model;

import X.C0AJD;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLayoutDetailBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IAnchorUpdateLayoutContent extends InterfaceC21248217yn<com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent>, com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent {
    public static final C0AJD Companion = C0AJD.LIZ;

    @Override // com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.IAnchorUpdateLayoutContent, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAnchorLayoutRange();

    int getAnchorUILayout();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    Map<String, IAnchorLayoutDetailBridge> getLayoutDetails();

    int getUpdateLayoutType();

    String getUpdateUserID();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnchorLayoutRange {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorLayoutRange[] $VALUES;
        public static final AnchorLayoutRange AnchorLayoutRangeAllRoom;
        public static final AnchorLayoutRange AnchorLayoutRangeMyRoom;

        public static EnumEntries<AnchorLayoutRange> getEntries() {
            return $ENTRIES;
        }

        public static AnchorLayoutRange[] values() {
            return (AnchorLayoutRange[]) $VALUES.clone();
        }

        static {
            AnchorLayoutRange anchorLayoutRange = new AnchorLayoutRange("AnchorLayoutRangeMyRoom", 0);
            AnchorLayoutRangeMyRoom = anchorLayoutRange;
            AnchorLayoutRange anchorLayoutRange2 = new AnchorLayoutRange("AnchorLayoutRangeAllRoom", 1);
            AnchorLayoutRangeAllRoom = anchorLayoutRange2;
            AnchorLayoutRange[] anchorLayoutRangeArr = {anchorLayoutRange, anchorLayoutRange2};
            $VALUES = anchorLayoutRangeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorLayoutRangeArr);
        }

        public static AnchorLayoutRange valueOf(String str) {
            return (AnchorLayoutRange) Enum.valueOf(AnchorLayoutRange.class, str);
        }

        public AnchorLayoutRange(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnchorUIOperationType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorUIOperationType[] $VALUES;
        public static final AnchorUIOperationType Operation1V3Enlarge;
        public static final AnchorUIOperationType OperationSmall;
        public static final AnchorUIOperationType OperationUnknown;

        public static EnumEntries<AnchorUIOperationType> getEntries() {
            return $ENTRIES;
        }

        public static AnchorUIOperationType[] values() {
            return (AnchorUIOperationType[]) $VALUES.clone();
        }

        static {
            AnchorUIOperationType anchorUIOperationType = new AnchorUIOperationType("OperationUnknown", 0);
            OperationUnknown = anchorUIOperationType;
            AnchorUIOperationType anchorUIOperationType2 = new AnchorUIOperationType("Operation1V3Enlarge", 1);
            Operation1V3Enlarge = anchorUIOperationType2;
            AnchorUIOperationType anchorUIOperationType3 = new AnchorUIOperationType("OperationSmall", 2);
            OperationSmall = anchorUIOperationType3;
            AnchorUIOperationType[] anchorUIOperationTypeArr = {anchorUIOperationType, anchorUIOperationType2, anchorUIOperationType3};
            $VALUES = anchorUIOperationTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorUIOperationTypeArr);
        }

        public static AnchorUIOperationType valueOf(String str) {
            return (AnchorUIOperationType) Enum.valueOf(AnchorUIOperationType.class, str);
        }

        public AnchorUIOperationType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class UpdateAnchorLayoutType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateAnchorLayoutType[] $VALUES;
        public static final UpdateAnchorLayoutType EnlargeAllStream;
        public static final UpdateAnchorLayoutType EnlargeMyStream;
        public static final UpdateAnchorLayoutType UnEnlargeAllStream;
        public static final UpdateAnchorLayoutType UnEnlargeMyStream;
        public static final UpdateAnchorLayoutType UpdateAnchorLayoutTypeUnknown;

        public static EnumEntries<UpdateAnchorLayoutType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateAnchorLayoutType[] values() {
            return (UpdateAnchorLayoutType[]) $VALUES.clone();
        }

        static {
            UpdateAnchorLayoutType updateAnchorLayoutType = new UpdateAnchorLayoutType("UpdateAnchorLayoutTypeUnknown", 0);
            UpdateAnchorLayoutTypeUnknown = updateAnchorLayoutType;
            UpdateAnchorLayoutType updateAnchorLayoutType2 = new UpdateAnchorLayoutType("EnlargeAllStream", 1);
            EnlargeAllStream = updateAnchorLayoutType2;
            UpdateAnchorLayoutType updateAnchorLayoutType3 = new UpdateAnchorLayoutType("UnEnlargeAllStream", 2);
            UnEnlargeAllStream = updateAnchorLayoutType3;
            UpdateAnchorLayoutType updateAnchorLayoutType4 = new UpdateAnchorLayoutType("EnlargeMyStream", 3);
            EnlargeMyStream = updateAnchorLayoutType4;
            UpdateAnchorLayoutType updateAnchorLayoutType5 = new UpdateAnchorLayoutType("UnEnlargeMyStream", 4);
            UnEnlargeMyStream = updateAnchorLayoutType5;
            UpdateAnchorLayoutType[] updateAnchorLayoutTypeArr = {updateAnchorLayoutType, updateAnchorLayoutType2, updateAnchorLayoutType3, updateAnchorLayoutType4, updateAnchorLayoutType5};
            $VALUES = updateAnchorLayoutTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateAnchorLayoutTypeArr);
        }

        public static UpdateAnchorLayoutType valueOf(String str) {
            return (UpdateAnchorLayoutType) Enum.valueOf(UpdateAnchorLayoutType.class, str);
        }

        public UpdateAnchorLayoutType(String str, int i) {
        }
    }
}
