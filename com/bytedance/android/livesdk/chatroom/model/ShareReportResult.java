package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.livesdkapi.message.Text;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public class ShareReportResult {

    @SerializedName("delta_intimacy")
    public long deltaIntimacy;

    @SerializedName("display_text")
    public Text displayText;

    public long getDeltaIntimacy() {
        return this.deltaIntimacy;
    }

    public Text getDisplayText() {
        return this.displayText;
    }

    @SerializedName("delta_intimacy")
    public void setDeltaIntimacy(long j) {
        this.deltaIntimacy = j;
    }

    @SerializedName("display_text")
    public void setDisplayText(Text text) {
        this.displayText = text;
    }
}
