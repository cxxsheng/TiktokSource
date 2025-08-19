package com.bytedance.android.live.liveinteract.multianchor.model;

import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AnchorLinkMicIdInfo extends FlexModelBase<IAnchorLinkMicIdInfoBridge> implements IAnchorLinkMicIdInfoBridge {

    @SerializedName("backup_linkmic_id_str")
    public String backupLinkMicId;

    @SerializedName("main_linkmic_id_str")
    public String mainLinkMicId;

    @SerializedName("use_backup_stream")
    public boolean useBackupStream;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge
    public String getBackupLinkMicId() {
        return this.backupLinkMicId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge
    public String getMainLinkMicId() {
        return this.mainLinkMicId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge
    public boolean getUseBackupStream() {
        return this.useBackupStream;
    }

    public AnchorLinkMicIdInfo() {
        super(IAnchorLinkMicIdInfoBridge.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge
    public String getInUseLinkMicId() {
        if (this.useBackupStream) {
            return this.backupLinkMicId;
        }
        return this.mainLinkMicId;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorLinkMicIdInfo{useBackupStream=");
        sb.append(this.useBackupStream);
        sb.append(", mainLinkMicId='");
        sb.append(this.mainLinkMicId);
        sb.append('\'');
        sb.append(", backupLinkMicId='");
        sb.append(this.backupLinkMicId);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
