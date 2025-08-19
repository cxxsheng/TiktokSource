package com.bytedance.android.live.browser.jsbridge.event;

/* loaded from: classes25.dex */
public final class OpenEmojiPanelEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final long getCreateTime() {
        return this.LIZJ;
    }

    public final String getEmojiTab() {
        return this.LIZ;
    }

    public final String getMessageSource() {
        return this.LIZIZ;
    }

    public OpenEmojiPanelEvent(String str, String str2, String str3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = jCurrentTimeMillis;
    }
}
