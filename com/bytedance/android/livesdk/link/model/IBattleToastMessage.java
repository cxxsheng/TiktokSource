package com.bytedance.android.livesdk.link.model;

import X.C2571009vd;
import X.C2571109ve;
import X.C2571209vf;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleToastMessage extends InterfaceC21248217yn<IBattleToastMessageBridget>, IBattleToastMessageBridget {
    public static final C2571009vd Companion = C2571009vd.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IUIConfig extends FlexModel<IUIConfig> {
        public static final C2571109ve Companion = C2571109ve.LIZ;

        @JsonAdapter(FlexModelTypeAdapterFactory.class)
        public interface IText extends FlexModel<IText> {
            public static final C2571209vf Companion = C2571209vf.LIZ;

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castTo(Class cls);

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

            String getColor();

            String getContent();
        }

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IText getText();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBattleId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    String getContent();

    long getDuration();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    int getNotifyType();

    IUIConfig getUiConfig();

    void setBattleId(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleToastMessageBridget
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setContent(String str);

    void setDuration(long j);

    void setNotifyType(int i);

    void setUiConfig(IUIConfig iUIConfig);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NotifyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NotifyType[] $VALUES;
        public static final NotifyType TypeProp;
        public static final NotifyType TypeUndefined;

        public static EnumEntries<NotifyType> getEntries() {
            return $ENTRIES;
        }

        public static NotifyType[] values() {
            return (NotifyType[]) $VALUES.clone();
        }

        static {
            NotifyType notifyType = new NotifyType("TypeUndefined", 0);
            TypeUndefined = notifyType;
            NotifyType notifyType2 = new NotifyType("TypeProp", 1);
            TypeProp = notifyType2;
            NotifyType[] notifyTypeArr = {notifyType, notifyType2};
            $VALUES = notifyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(notifyTypeArr);
        }

        public static NotifyType valueOf(String str) {
            return (NotifyType) Enum.valueOf(NotifyType.class, str);
        }

        public NotifyType(String str, int i) {
        }
    }
}
