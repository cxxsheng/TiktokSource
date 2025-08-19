package com.bytedance.android.livesdk.arch.plugin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class Identity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Identity[] $VALUES;
    public static final Identity BizCheckCallback;
    public static final Identity HandleBehavior;
    public static final Identity PreloadContent;
    public static final Identity TracePlugin;
    public static final Identity Unfold2MorePanel;
    public final String desc;

    public static EnumEntries<Identity> getEntries() {
        return $ENTRIES;
    }

    public static Identity[] values() {
        return (Identity[]) $VALUES.clone();
    }

    static {
        Identity identity = new Identity("HandleBehavior", 0, "处理Toolbar的behavior");
        HandleBehavior = identity;
        Identity identity2 = new Identity("Unfold2MorePanel", 1, "处理底部toolbar按钮被挤占到更多面板");
        Unfold2MorePanel = identity2;
        Identity identity3 = new Identity("TracePlugin", 2, "toolbar监控链路");
        TracePlugin = identity3;
        Identity identity4 = new Identity("PreloadContent", 3, "预加载组件内容，不等二次确认结果回来");
        PreloadContent = identity4;
        Identity identity5 = new Identity("BizCheckCallback", 4, "业务二次检查结果回传插件");
        BizCheckCallback = identity5;
        Identity[] identityArr = {identity, identity2, identity3, identity4, identity5};
        $VALUES = identityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(identityArr);
    }

    public static Identity valueOf(String str) {
        return (Identity) Enum.valueOf(Identity.class, str);
    }

    public Identity(String str, int i, String str2) {
        this.desc = str2;
    }
}
