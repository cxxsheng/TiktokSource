package com.bytedance.android.live.liveinteract.plantform.dynamicframe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class JSEventConsumer {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JSEventConsumer[] $VALUES;
    public static final JSEventConsumer Dual;
    public static final JSEventConsumer FeedRootWidget;
    public static final JSEventConsumer LogicWidget;
    public static final JSEventConsumer RenderWidget;
    public static final JSEventConsumer RootWidget;

    public static EnumEntries<JSEventConsumer> getEntries() {
        return $ENTRIES;
    }

    public static JSEventConsumer[] values() {
        return (JSEventConsumer[]) $VALUES.clone();
    }

    static {
        JSEventConsumer jSEventConsumer = new JSEventConsumer("Dual", 0);
        Dual = jSEventConsumer;
        JSEventConsumer jSEventConsumer2 = new JSEventConsumer("RootWidget", 1);
        RootWidget = jSEventConsumer2;
        JSEventConsumer jSEventConsumer3 = new JSEventConsumer("LogicWidget", 2);
        LogicWidget = jSEventConsumer3;
        JSEventConsumer jSEventConsumer4 = new JSEventConsumer("FeedRootWidget", 3);
        FeedRootWidget = jSEventConsumer4;
        JSEventConsumer jSEventConsumer5 = new JSEventConsumer("RenderWidget", 4);
        RenderWidget = jSEventConsumer5;
        JSEventConsumer[] jSEventConsumerArr = {jSEventConsumer, jSEventConsumer2, jSEventConsumer3, jSEventConsumer4, jSEventConsumer5};
        $VALUES = jSEventConsumerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(jSEventConsumerArr);
    }

    public static JSEventConsumer valueOf(String str) {
        return (JSEventConsumer) Enum.valueOf(JSEventConsumer.class, str);
    }

    public JSEventConsumer(String str, int i) {
    }
}
