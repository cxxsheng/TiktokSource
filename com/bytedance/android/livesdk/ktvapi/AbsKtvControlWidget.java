package com.bytedance.android.livesdk.ktvapi;

import X.AbstractC650720PXn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes8.dex */
public abstract class AbsKtvControlWidget extends AbstractC650720PXn {
    @Override // X.AbstractC650720PXn, X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class WidgetType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ WidgetType[] $VALUES;
        public static final WidgetType CHORUS;
        public static final WidgetType KTV_ANCHOR;
        public static final WidgetType KTV_AUDIENCE;
        public static final WidgetType KTV_AUDIO_ROOM;
        public static final WidgetType KTV_COMPONENT_V2_ANCHOR_LOGIC;
        public static final WidgetType KTV_COMPONENT_V2_AUDIENCE_LOGIC;
        public static final WidgetType KTV_COMPONENT_V2_UI_WIDGET;
        public static final WidgetType KTV_MV;
        public static final WidgetType MULTI_CHORUS;

        public static EnumEntries<WidgetType> getEntries() {
            return $ENTRIES;
        }

        public static WidgetType[] values() {
            return (WidgetType[]) $VALUES.clone();
        }

        static {
            WidgetType widgetType = new WidgetType("KTV_AUDIENCE", 0);
            KTV_AUDIENCE = widgetType;
            WidgetType widgetType2 = new WidgetType("KTV_ANCHOR", 1);
            KTV_ANCHOR = widgetType2;
            WidgetType widgetType3 = new WidgetType("KTV_AUDIO_ROOM", 2);
            KTV_AUDIO_ROOM = widgetType3;
            WidgetType widgetType4 = new WidgetType("KTV_COMPONENT_V2_ANCHOR_LOGIC", 3);
            KTV_COMPONENT_V2_ANCHOR_LOGIC = widgetType4;
            WidgetType widgetType5 = new WidgetType("KTV_COMPONENT_V2_AUDIENCE_LOGIC", 4);
            KTV_COMPONENT_V2_AUDIENCE_LOGIC = widgetType5;
            WidgetType widgetType6 = new WidgetType("KTV_COMPONENT_V2_UI_WIDGET", 5);
            KTV_COMPONENT_V2_UI_WIDGET = widgetType6;
            WidgetType widgetType7 = new WidgetType("CHORUS", 6);
            CHORUS = widgetType7;
            WidgetType widgetType8 = new WidgetType("MULTI_CHORUS", 7);
            MULTI_CHORUS = widgetType8;
            WidgetType widgetType9 = new WidgetType("KTV_MV", 8);
            KTV_MV = widgetType9;
            WidgetType[] widgetTypeArr = {widgetType, widgetType2, widgetType3, widgetType4, widgetType5, widgetType6, widgetType7, widgetType8, widgetType9};
            $VALUES = widgetTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(widgetTypeArr);
        }

        public static WidgetType valueOf(String str) {
            return (WidgetType) Enum.valueOf(WidgetType.class, str);
        }

        public WidgetType(String str, int i) {
        }
    }
}
