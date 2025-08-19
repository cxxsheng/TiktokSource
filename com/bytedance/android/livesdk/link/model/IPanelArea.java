package com.bytedance.android.livesdk.link.model;

import X.C0AVY;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPanelArea extends FlexModel<IPanelArea> {
    public static final C0AVY Companion = C0AVY.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IContentArea getContent();

    IPKRecordListArea getRecordList();

    IRivalsArea getRivals();

    ITitleArea getTitle();

    Integer getUiType();

    IUserListArea getUserList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class UIType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UIType[] $VALUES;
        public static final UIType Content;
        public static final UIType PKRecordList;
        public static final UIType Rivals;
        public static final UIType Title;
        public static final UIType UserList;

        public static EnumEntries<UIType> getEntries() {
            return $ENTRIES;
        }

        public static UIType[] values() {
            return (UIType[]) $VALUES.clone();
        }

        static {
            UIType uIType = new UIType("Title", 0);
            Title = uIType;
            UIType uIType2 = new UIType("Content", 1);
            Content = uIType2;
            UIType uIType3 = new UIType("Rivals", 2);
            Rivals = uIType3;
            UIType uIType4 = new UIType("UserList", 3);
            UserList = uIType4;
            UIType uIType5 = new UIType("PKRecordList", 4);
            PKRecordList = uIType5;
            UIType[] uITypeArr = {uIType, uIType2, uIType3, uIType4, uIType5};
            $VALUES = uITypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(uITypeArr);
        }

        public static UIType valueOf(String str) {
            return (UIType) Enum.valueOf(UIType.class, str);
        }

        public UIType(String str, int i) {
        }
    }
}
