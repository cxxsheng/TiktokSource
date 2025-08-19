package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Zpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC915910Zpi {

    @SerializedName("featured_chat")
    public String featuredChat;

    @SerializedName("guide_text")
    public String guideText;

    @SerializedName("type")
    public int type;

    @SerializedName("msg_id")
    public Long msgId = 0L;

    @SerializedName("event_time")
    public Long eventTime = 0L;

    public final Long getEventTime() {
        return this.eventTime;
    }

    public final String getFeaturedChat() {
        return this.featuredChat;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final Long getMsgId() {
        return this.msgId;
    }

    public final int getType() {
        return this.type;
    }

    public final void setEventTime(Long l) {
        this.eventTime = l;
    }

    public final void setFeaturedChat(String str) {
        this.featuredChat = str;
    }

    public final void setGuideText(String str) {
        this.guideText = str;
    }

    public final void setMsgId(Long l) {
        this.msgId = l;
    }

    public final void setType(int i) {
        this.type = i;
    }
}
