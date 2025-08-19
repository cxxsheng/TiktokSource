package com.bytedance.android.live.browser.jsbridge.event;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes27.dex */
public class RoomBannerBarEvent {
    public String backgroundColor;
    public String color;
    public int fontSize = 9;
    public String title;
    public int visible;

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public String getColor() {
        return this.color;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVisible() {
        return this.visible;
    }

    public boolean isVisible() {
        if (this.visible == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBannerBarEvent{title='");
        sb.append(this.title);
        sb.append('\'');
        sb.append(", visible=");
        sb.append(this.visible);
        sb.append(", backgroundColor='");
        sb.append(this.backgroundColor);
        sb.append('\'');
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(", color='");
        sb.append(this.color);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setColor(String str) {
        this.color = str;
    }

    public void setFontSize(int i) {
        this.fontSize = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVisible(int i) {
        this.visible = i;
    }
}
