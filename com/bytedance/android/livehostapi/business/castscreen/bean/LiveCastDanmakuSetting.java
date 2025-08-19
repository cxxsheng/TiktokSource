package com.bytedance.android.livehostapi.business.castscreen.bean;

import X.C1615500s25;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LiveCastDanmakuSetting {
    public static final C1615500s25 Companion = new Object() { // from class: X.0s25
    };
    public int danmakuArea;
    public int fontSize;
    public float fontAlpha = 100.0f;
    public HashMap<String, Object> extras = new HashMap<>();

    public final int getDanmakuArea() {
        return this.danmakuArea;
    }

    public final HashMap<String, Object> getExtras() {
        return this.extras;
    }

    public final float getFontAlpha() {
        return this.fontAlpha;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastDanmakuSetting(danmakuArea=");
        sb.append(this.danmakuArea);
        sb.append(", fontSize=");
        sb.append(this.fontSize);
        sb.append(", fontAlpha=");
        sb.append(this.fontAlpha);
        sb.append(", extras=");
        sb.append(this.extras);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setDanmakuArea(int i) {
        this.danmakuArea = i;
    }

    public final void setFontAlpha(float f) {
        this.fontAlpha = f;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setExtras(HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extras = map;
    }
}
