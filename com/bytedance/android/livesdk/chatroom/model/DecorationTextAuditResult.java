package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.room.AuditTextV2Response.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class DecorationTextAuditResult extends FlexModelBase<IDecorationTextAuditResult> implements IDecorationTextAuditResult {

    @SerializedName("audit_nopass_warn")
    public String auditNotPassWarnText;

    @SerializedName("audit_status")
    public int auditStatus;

    @SerializedName("can_edit")
    public boolean isCanEdit;

    @SerializedName("prompt")
    public String prompt;

    @Override // com.bytedance.android.livesdk.chatroom.model.IDecorationTextAuditResult
    public String getAuditNotPassWarnText() {
        return this.auditNotPassWarnText;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IDecorationTextAuditResult
    public int getAuditStatus() {
        return this.auditStatus;
    }

    public boolean getCanEdit() {
        return this.isCanEdit;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IDecorationTextAuditResult
    public String getPrompt() {
        return this.prompt;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IDecorationTextAuditResult
    public boolean isIsCanEdit() {
        return this.isCanEdit;
    }

    public DecorationTextAuditResult() {
        super(IDecorationTextAuditResult.class);
        this.prompt = "";
    }

    public void setAuditNotPassWarnText(String str) {
        this.auditNotPassWarnText = str;
    }

    public void setAuditStatus(int i) {
        this.auditStatus = i;
    }
}
