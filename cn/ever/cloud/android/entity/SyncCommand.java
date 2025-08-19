package cn.ever.cloud.android.entity;

import cn.ever.cloud.utils.IdGenerator;

/* loaded from: classes6.dex */
public enum SyncCommand {
    TagCreate("tag_create"),
    PredefineTagCreate("predefine_tag_create"),
    TagDelete("tag_delete"),
    TagUpdate("tag_update"),
    AssetRemoveFromTagByLink("asset_remove_from_tag_by_link");

    public final long commandId = IdGenerator.INSTANCE.gen(1);
    public final String commandName;

    public final long getCommandId() {
        return this.commandId;
    }

    public final String getCommandName() {
        return this.commandName;
    }

    SyncCommand(String str) {
        this.commandName = str;
    }
}
