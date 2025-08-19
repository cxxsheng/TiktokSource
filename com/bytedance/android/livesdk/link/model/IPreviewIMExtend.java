package com.bytedance.android.livesdk.link.model;

import X.C268250AWm;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPreviewIMExtend extends FlexModel<IPreviewIMExtend> {
    public static final C268250AWm Companion = C268250AWm.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getExtra();

    IImageModel getIcon();

    String getMainTitle();

    String getSubTitle();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class IMFeedPkPlayMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IMFeedPkPlayMode[] $VALUES;
        public static final IMFeedPkPlayMode CONNECTION;
        public static final IMFeedPkPlayMode PK;
        public static final IMFeedPkPlayMode PVE;
        public static final IMFeedPkPlayMode SHELLCONFIG;
        public static final IMFeedPkPlayMode VOTE;

        public static EnumEntries<IMFeedPkPlayMode> getEntries() {
            return $ENTRIES;
        }

        public static IMFeedPkPlayMode[] values() {
            return (IMFeedPkPlayMode[]) $VALUES.clone();
        }

        static {
            IMFeedPkPlayMode iMFeedPkPlayMode = new IMFeedPkPlayMode("PK", 0);
            PK = iMFeedPkPlayMode;
            IMFeedPkPlayMode iMFeedPkPlayMode2 = new IMFeedPkPlayMode("VOTE", 1);
            VOTE = iMFeedPkPlayMode2;
            IMFeedPkPlayMode iMFeedPkPlayMode3 = new IMFeedPkPlayMode("SHELLCONFIG", 2);
            SHELLCONFIG = iMFeedPkPlayMode3;
            IMFeedPkPlayMode iMFeedPkPlayMode4 = new IMFeedPkPlayMode("CONNECTION", 3);
            CONNECTION = iMFeedPkPlayMode4;
            IMFeedPkPlayMode iMFeedPkPlayMode5 = new IMFeedPkPlayMode("PVE", 4);
            PVE = iMFeedPkPlayMode5;
            IMFeedPkPlayMode[] iMFeedPkPlayModeArr = {iMFeedPkPlayMode, iMFeedPkPlayMode2, iMFeedPkPlayMode3, iMFeedPkPlayMode4, iMFeedPkPlayMode5};
            $VALUES = iMFeedPkPlayModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iMFeedPkPlayModeArr);
        }

        public static IMFeedPkPlayMode valueOf(String str) {
            return (IMFeedPkPlayMode) Enum.valueOf(IMFeedPkPlayMode.class, str);
        }

        public IMFeedPkPlayMode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class IMFeedPkViewState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IMFeedPkViewState[] $VALUES;
        public static final IMFeedPkViewState LINK;
        public static final IMFeedPkViewState Other;
        public static final IMFeedPkViewState PENAL;
        public static final IMFeedPkViewState PK;

        public static EnumEntries<IMFeedPkViewState> getEntries() {
            return $ENTRIES;
        }

        public static IMFeedPkViewState[] values() {
            return (IMFeedPkViewState[]) $VALUES.clone();
        }

        static {
            IMFeedPkViewState iMFeedPkViewState = new IMFeedPkViewState("Other", 0);
            Other = iMFeedPkViewState;
            IMFeedPkViewState iMFeedPkViewState2 = new IMFeedPkViewState("PK", 1);
            PK = iMFeedPkViewState2;
            IMFeedPkViewState iMFeedPkViewState3 = new IMFeedPkViewState("PENAL", 2);
            PENAL = iMFeedPkViewState3;
            IMFeedPkViewState iMFeedPkViewState4 = new IMFeedPkViewState("LINK", 3);
            LINK = iMFeedPkViewState4;
            IMFeedPkViewState[] iMFeedPkViewStateArr = {iMFeedPkViewState, iMFeedPkViewState2, iMFeedPkViewState3, iMFeedPkViewState4};
            $VALUES = iMFeedPkViewStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iMFeedPkViewStateArr);
        }

        public static IMFeedPkViewState valueOf(String str) {
            return (IMFeedPkViewState) Enum.valueOf(IMFeedPkViewState.class, str);
        }

        public IMFeedPkViewState(String str, int i) {
        }
    }
}
